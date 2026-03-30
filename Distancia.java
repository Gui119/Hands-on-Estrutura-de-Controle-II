public class Distancia{

    public static void main(String[] args) {

        // raio da Terra em km
        double r = 6371.01;

        // dados fornecidos
        double lat1 = 25;
        double lon1 = 35;
        double lat2 = 35.5;
        double lon2 = 25.5;

        // converter graus para radianos
        lat1 = Math.toRadians(lat1);
        lon1 = Math.toRadians(lon1);
        lat2 = Math.toRadians(lat2);
        lon2 = Math.toRadians(lon2);

        // fórmula da distância
        double d = r * Math.acos(
                Math.sin(lat1) * Math.sin(lat2) +
                Math.cos(lat1) * Math.cos(lat2) *
                Math.cos(lon1 - lon2)
        );

        // saída
        System.out.println("A distância entre esses pontos é: " + d + " km");
    }
}