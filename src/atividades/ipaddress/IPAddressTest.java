package atividades.ipaddress;

public class IPAddressTest {
    public static void main(String[] args) {
        IPAddress ipAddress = new IPAddress("192.168.1.10", "255.255.255.0");
        System.out.println(ipAddress);
        System.out.println(ipAddress.enderecoRede());
        System.out.println(ipAddress.enderecoBroadcast());
        System.out.println(ipAddress.pertence_a_rede("192.168.1.55"));
        System.out.println(ipAddress.pertence_a_rede("192.168.2.1"));
    }
}
