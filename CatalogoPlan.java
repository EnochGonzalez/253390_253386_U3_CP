import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Datos del plan de estudios de Ingenieria en TI e Innovacion Digital (UPChiapas). */
public class CatalogoPlan {
    public static final int TOTAL_CUATRIMESTRES = 10;

    private static Materia m(String clave, String nombre, int cuat, String... pre) {
        return new Materia(clave, nombre, cuat, Arrays.asList(pre));
    }

    public static List<Materia> cargar() {
        List<Materia> l = new ArrayList<>();
        // 1.º
        l.add(m("E-CYHD-1", "Comunicación y habilidades digitales", 1));
        l.add(m("T-DHU-1", "Desarrollo humano y valores", 1));
        l.add(m("B-FIS-1", "Física", 1));
        l.add(m("E-FDP-1", "Fundamentos de programación", 1));
        l.add(m("E-FDR-1", "Fundamentos de redes", 1));
        l.add(m("B-FMA-1", "Fundamentos matemáticos", 1));
        l.add(m("B-ING1-1", "Inglés I", 1));
        // 2.º
        l.add(m("B-CDI-1", "Cálculo diferencial", 2, "B-FMA-1"));
        l.add(m("E-CTER-1", "Conmutación y enrutamiento de redes", 2, "E-FDR-1"));
        l.add(m("T-HSMC-1", "Habilidades socioemocionales y manejo de conflictos", 2));
        l.add(m("B-ING2-1", "Inglés II", 2, "B-ING1-1"));
        l.add(m("B-PES-F-1", "Probabilidad y estadística", 2));
        l.add(m("E-PRE-1", "Programación estructurada", 2, "E-FDP-1"));
        l.add(m("E-SIOP-1", "Sistemas operativos", 2));
        // 3.º
        l.add(m("E-BDD-1", "Bases de datos", 3));
        l.add(m("B-CIN-1", "Cálculo integral", 3, "B-CDI-1"));
        l.add(m("T-DPTD-1", "Desarrollo del pensamiento y toma de decisiones", 3));
        l.add(m("B-ING3-1", "Inglés III", 3, "B-ING2-1"));
        l.add(m("E-POAO-1", "Programación orientada a objetos", 3, "E-PRE-1"));
        l.add(m("E-PIN1-1", "Proyecto integrador I", 3));
        l.add(m("E-TCDS-1", "Tópicos de calidad para el diseño de software", 3));
        // 4.º
        l.add(m("E-AYDS-2", "Análisis y diseño de software", 4, "E-TCDS-1"));
        l.add(m("E-APWB-2", "Aplicaciones web", 4, "E-BDD-1", "E-POAO-1"));
        l.add(m("B-CVV-2", "Cálculo de varias variables", 4, "B-CIN-1"));
        l.add(m("E-DAPM-2", "Desarrollo de aplicaciones móviles", 4, "E-POAO-1"));
        l.add(m("E-ETD-2", "Estructura de datos", 4, "E-POAO-1"));
        l.add(m("T-EPR-2", "Ética profesional", 4));
        l.add(m("B-ING4-2", "Inglés IV", 4, "B-ING3-1"));
        // 5.º
        l.add(m("E-AWOS-2", "Aplicaciones web orientadas a servicios", 5, "E-APWB-2"));
        l.add(m("E-BDAV-2", "Bases de datos avanzadas", 5, "E-BDD-1"));
        l.add(m("B-EDI-2", "Ecuaciones diferenciales", 5, "B-CVV-2"));
        l.add(m("E-EMDS-2", "Estándares y métricas para el desarrollo de software", 5, "E-TCDS-1", "E-AYDS-2"));
        l.add(m("B-ING5-2", "Inglés V", 5, "B-ING4-2"));
        l.add(m("T-LEAD-2", "Liderazgo de equipos de alto desempeño", 5));
        l.add(m("E-PIN2-2", "Proyecto integrador II", 5, "E-PIN1-1"));
        // 6.º
        l.add(m("NA", "Estadía (TSU en Desarrollo de Software Multiplataforma)", 6));
        // 7.º
        l.add(m("E-ELTI-3", "Ética y legislación en tecnologías de la información", 7, "T-EPR-2"));
        l.add(m("E-FPT-3", "Formulación de proyectos de tecnología", 7));
        l.add(m("E-FIA-3", "Fundamentos de inteligencia artificial", 7, "B-PES-F-1", "E-ETD-2"));
        l.add(m("T-HGE-3", "Habilidades gerenciales", 7, "T-LEAD-2"));
        l.add(m("B-ING6-3", "Inglés VI", 7, "B-ING5-2"));
        l.add(m("O-BDEN-3", "Optativa I", 7));
        l.add(m("E-SEIN-3", "Seguridad informática", 7, "E-CTER-1", "E-SIOP-1"));
        // 8.º
        l.add(m("E-ADS-3", "Administración de servidores", 8, "E-SIOP-1", "E-SEIN-3"));
        l.add(m("E-ELDG-3", "Electrónica digital", 8, "B-FIS-1"));
        l.add(m("E-GPT-3", "Gestión de proyectos de tecnología", 8, "E-FPT-3"));
        l.add(m("E-IFOR-3", "Informática forense", 8, "E-SEIN-3"));
        l.add(m("B-ING7-3", "Inglés VII", 8, "B-ING6-3"));
        l.add(m("O-PMOA-3", "Optativa II", 8, "O-BDEN-3"));
        l.add(m("E-PPIA-3", "Programación para inteligencia artificial", 8, "E-FIA-3"));
        // 9.º
        l.add(m("E-CIDA-3", "Ciencia de datos", 9, "B-PES-F-1", "E-PPIA-3"));
        l.add(m("E-EPT-3", "Evaluación de proyectos de tecnología", 9, "E-GPT-3"));
        l.add(m("B-ING8-3", "Inglés VIII", 9, "B-ING7-3"));
        l.add(m("E-IDC-3", "Internet de las cosas", 9, "E-ELDG-3"));
        l.add(m("O-FWDM-3", "Optativa III", 9, "O-PMOA-3"));
        l.add(m("E-PIN3-3", "Proyecto integrador III", 9, "E-PIN2-2"));
        l.add(m("E-TECD-3", "Tecnologías disruptivas", 9));
        // 10.º
        l.add(m("E2", "Estadía (Ingeniería en TI e Innovación Digital)", 10));
        return l;
    }
}
