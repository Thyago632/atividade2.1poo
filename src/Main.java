
public class Main {
    public static void main(String[] args) {
        // Teste LSP
        Shape s1 = new Rectangle(5, 10);
        Shape s2 = new Square(10);

        System.out.println("Área do retângulo: " + s1.getArea()); // 50
        System.out.println("Área do quadrado: " + s2.getArea());  // 100

        // Teste ISP
        Printer impressoraSimples = new BasicPrinter();
        impressoraSimples.print("Contrato 123");

        OfficeAllInOne multifuncional = new OfficeAllInOne();
        multifuncional.print("estou tendo muita dificuldade mas irei consequir ");
        multifuncional.scan("Documento RG");
        multifuncional.fax("011922", "olaaa");
    }
}
