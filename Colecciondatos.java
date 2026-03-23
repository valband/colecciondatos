
package colecciondatos;
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class Colecciondatos {

        public static void main(String[] args) {
         ArrayList<String> estudiantes = new ArrayList<>();

        estudiantes.add("Pedro Trejo");
        estudiantes.add("Juan Diaz");
        estudiantes.add("Maria Peña");
        estudiantes.add("Karen Mera");

        System.out.println("Listado de estudiantes:");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println("Posición " + i + ": " + estudiantes.get(i));
        }
    }
    
}
