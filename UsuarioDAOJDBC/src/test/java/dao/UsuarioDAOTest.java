package dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.List;
import org.dbunit.Assertion;
import org.dbunit.IDatabaseTester;
import org.dbunit.JdbcDatabaseTester;
import org.dbunit.dataset.IDataSet;
import org.dbunit.dataset.ITable;
import org.dbunit.dataset.xml.FlatXmlDataSetBuilder;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class UsuarioDAOTest {
    private static final String DRIVER = "org.h2.Driver";
    private static final String URL = "jdbc:h2:mem:coursera;MODE=PostgreSQL;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private IDatabaseTester databaseTester;
    private UsuarioDAO dao;

    @BeforeClass
    public static void criarTabela() throws Exception {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS usuario (" +
                "login text NOT NULL, " +
                "email text, " +
                "nome text, " +
                "senha text, " +
                "pontos integer, " +
                "CONSTRAINT usuario_pkey PRIMARY KEY (login))");
        }
    }

    @Before
    public void setUp() throws Exception {
        databaseTester = new JdbcDatabaseTester(DRIVER, URL, USER, PASSWORD);
        try (InputStream is = getClass().getResourceAsStream("/inicio.xml")) {
            IDataSet dataSet = new FlatXmlDataSetBuilder().build(is);
            databaseTester.setDataSet(dataSet);
            databaseTester.onSetup();
        }
        dao = new UsuarioJdbcDAO(URL, USER, PASSWORD);
    }

    @After
    public void tearDown() throws Exception {
        if (databaseTester != null) {
            databaseTester.onTearDown();
        }
    }

    @Test
    public void deveInserirUsuario() throws Exception {
        Usuario pedro = new Usuario("pedro", "pedro@email.com", "Pedro Lima", "789", 15);
        dao.inserir(pedro);

        IDataSet currentDataSet = databaseTester.getConnection().createDataSet();
        ITable currentTable = currentDataSet.getTable("usuario");

        try (InputStream is = getClass().getResourceAsStream("/aposInsercao.xml")) {
            IDataSet expectedDataSet = new FlatXmlDataSetBuilder().build(is);
            ITable expectedTable = expectedDataSet.getTable("usuario");
            Assertion.assertEquals(expectedTable, currentTable);
        }
    }

    @Test
    public void deveRecuperarUsuarioPorLogin() {
        Usuario joao = dao.recuperar("joao");

        assertNotNull(joao);
        assertEquals("joao@email.com", joao.getEmail());
        assertEquals("Joao Silva", joao.getNome());
        assertEquals(10, joao.getPontos());
    }

    @Test
    public void deveAdicionarPontosAoUsuario() throws Exception {
        dao.adicionarPontos("joao", 5);

        IDataSet currentDataSet = databaseTester.getConnection().createDataSet();
        ITable currentTable = currentDataSet.getTable("usuario");
        assertEquals(15, Integer.parseInt(currentTable.getValue(0, "pontos").toString()));
    }

    @Test
    public void deveRetornarRankingOrdenadoPorPontos() {
        List<Usuario> ranking = dao.ranking();

        assertEquals(2, ranking.size());
        assertEquals("maria", ranking.get(0).getLogin());
        assertEquals("joao", ranking.get(1).getLogin());
    }
}
