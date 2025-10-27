public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("""
                    Por favor, vaya introduciendo número enteros.
                    Puede terminar mediante la introducción de un número negativo.""");
            int num;
            double media = 0;
            int max = 0;
            int contador = 0;
            int contadorImpares = 0;
            do {
                num = Integer.parseInt(System.console().readLine());

                if (num % 2 != 0) {
                    media += num;
                    contadorImpares++;
                } else if (num > max) {
                    max = num;
                }

                if (num > 0) {
                    contador++;
                }

            } while (num >= 0);
            if (contadorImpares != 0) {
                media = media / contadorImpares;
            }

            System.out.printf("""
                    Ha introducido %d números positivos.
                    La media de los impares es %.2f.
                    El máximo de los pares es %d.
                    """, contador, media, max);
        } catch (NumberFormatException e) {
            System.out.println("Introduce un valor válido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }

    }
}
