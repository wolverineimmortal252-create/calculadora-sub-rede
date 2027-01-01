import java.util.Scanner;

// Calculadora de sub-rede (IPv4)
public class redes {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o IP (ex: 192.168.1.10): ");
        int[] ip = lerEndereco(teclado.nextLine());

        System.out.print("Digite a mascara (ex: 255.255.255.0): ");
        int[] mascara = lerEndereco(teclado.nextLine());

        teclado.close();

        if (ip == null || mascara == null || !mascaraValida(mascara)) {
            System.out.println("IP ou mascara invalidos.");
            return;
        }

        int[] rede = new int[4];
        int[] broadcast = new int[4];
        int bitsDeRede = 0;

        for (int i = 0; i < 4; i++) {
            // Rede: operacao E (AND) entre o IP e a mascara
            rede[i] = ip[i] & mascara[i];
            // Broadcast: coloca 1 em todos os bits de host
            broadcast[i] = rede[i] | (255 - mascara[i]);
            // Conta quantos bits 1 a mascara tem
            bitsDeRede += Integer.bitCount(mascara[i]);
        }

        // Hosts = 2 elevado aos bits de host, menos rede e broadcast
        long hosts = (long) Math.pow(2, 32 - bitsDeRede) - 2;
        if (hosts < 0) {
            hosts = 0; // caso da mascara /32
        }
        if (bitsDeRede == 31) {
            hosts = 2; // /31: ligacao ponto a ponto, sem broadcast
        }

        System.out.println();
        System.out.println("CIDR:      /" + bitsDeRede);
        System.out.println("Rede:      " + formatar(rede));
        if (bitsDeRede >= 31) {
            System.out.println("Broadcast: nao se aplica");
        } else {
            System.out.println("Broadcast: " + formatar(broadcast));
        }
        System.out.println("Hosts:     " + hosts);
    }

    // Transforma "192.168.1.10" em um vetor de 4 numeros
    static int[] lerEndereco(String texto) {
        String[] partes = texto.trim().split("\\.", -1);
        if (partes.length != 4) {
            return null;
        }

        int[] numeros = new int[4];
        for (int i = 0; i < 4; i++) {
            // aceita somente de 1 a 3 digitos
            if (!partes[i].matches("[0-9]{1,3}")) {
                return null;
            }
            numeros[i] = Integer.parseInt(partes[i]);
            if (numeros[i] > 255) {
                return null;
            }
        }
        return numeros;
    }

    // Uma mascara valida tem todos os bits 1 antes dos bits 0
    static boolean mascaraValida(int[] mascara) {
        boolean achouZero = false;
        for (int i = 0; i < 4; i++) {
            for (int bit = 7; bit >= 0; bit--) {
                boolean ligado = (mascara[i] & (1 << bit)) != 0;
                if (!ligado) {
                    achouZero = true;
                } else if (achouZero) {
                    return false;
                }
            }
        }
        return true;
    }

    // Transforma o vetor de volta em texto
    static String formatar(int[] e) {
        return e[0] + "." + e[1] + "." + e[2] + "." + e[3];
    }
}
