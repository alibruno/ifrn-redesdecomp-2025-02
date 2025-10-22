package atividades.ipaddress;

public class IPAddress {
    private int[] enderecoIPv4Array = new int[4];
    private int[] mascaraIPv4Array = new int[4];
    private int[] hostsIPv4 = new int[4];
    private int[] endRedeIPv4Array = new int[4];
    private int[] endBroadIPv4Array = new int[4];
    private int qtdBits1Masc;

    public IPAddress(String enderecoIPv4, String mascaraIPv4) {
        this.enderecoIPv4Array = verificarIPv4Valido(enderecoIPv4, "Endereço IP");
        this.mascaraIPv4Array = verificarIPv4Valido(mascaraIPv4, "Máscara de rede");
        this.qtdBits1Masc = calcularQtdBits1Masc();
        this.hostsIPv4 = calcularHostsIPv4();
        this.endRedeIPv4Array = calcularEndRede();
        this.endBroadIPv4Array = calcularEndBroad();
    }

    private int[] verificarIPv4Valido(String ip, String tipo) {
        String[] ipArray = ip.split("\\.");

        if (ipArray.length != 4) {
            throw new IpInvalidoException("ERRO no \"" + tipo + "\": não possui 4 octetos");
        }

        int[] ipDecArray = new int[4];
        for (int i = 0; i < 4; i++) {
            try {
                int valorOcteto = Integer.parseInt(ipArray[i]);
                if (valorOcteto < 0 || valorOcteto > 255) {
                    throw new IpInvalidoException("ERRO no \"" + tipo + "\": o octeto da posição [" + i + "] está fora do intervalo [0, 255]. Valor: " + valorOcteto);
                }
                ipDecArray[i] = valorOcteto;
            } catch (NumberFormatException e) {
                throw new IpInvalidoException("ERRO no \"" + tipo + "\": o octeto da posição [" + i + "] não é um número válido. Valor: " + ipArray[i]);
            }
        }
        return ipDecArray;
    }

    private int calcularQtdBits1Masc() {
        int qtd = 0;
        for (int octeto : this.mascaraIPv4Array) {
            qtd += Integer.bitCount(octeto);
        }
        return qtd;
    }

    private int[] calcularHostsIPv4() {
        int[] hosts = new int[4];
        for (int i = 0; i < 4; i++) {
            StringBuilder numero = new StringBuilder(Integer.toBinaryString(this.mascaraIPv4Array[i]));

            for (int j = numero.length(); j < 8; j++) {
                numero.insert(0, "0");
            }

            for (int j = 0; j < 8; j++) {
                if (numero.charAt(j) == '1') {
                    numero.replace(j, j + 1, "0");
                } else {
                    numero.replace(j, j + 1, "1");
                }
            }

            hosts[i] = Integer.parseInt(numero.toString(), 2);
        }
        return hosts;
    }

    private int[] calcularEndRede() {
        int[] rede = new int[4];
        for (int i = 0; i < 4; i++) {
            rede[i] = this.enderecoIPv4Array[i] & this.mascaraIPv4Array[i];
        }
        return rede;
    }

    private int[] calcularEndBroad() {
        int[] broad = new int[4];
        for (int i = 0; i < 4; i++) {
            broad[i] = this.endRedeIPv4Array[i] | this.hostsIPv4[i];
        }
        return broad;
    }

    private String converterEnderecoArrayParaString(int[] endereco) {
        return endereco[0] + "." + endereco[1] + "." + endereco[2] + "." + endereco[3];
    }

    public String enderecoRede() {
        return converterEnderecoArrayParaString(this.endRedeIPv4Array);
    }

    public String enderecoBroadcast() {
        return converterEnderecoArrayParaString(this.endBroadIPv4Array);
    }

    public boolean pertence_a_rede(String ip) {
        int[] ipTestArray = verificarIPv4Valido(ip, "IP para teste");
        for (int i = 0; i < 4; i++) {
            if ((ipTestArray[i] & this.mascaraIPv4Array[i]) != this.endRedeIPv4Array[i]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return converterEnderecoArrayParaString(this.enderecoIPv4Array) + "/" + qtdBits1Masc;
    }
}
