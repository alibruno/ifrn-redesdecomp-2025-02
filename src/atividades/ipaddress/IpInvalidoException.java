package atividades.ipaddress;

public class IpInvalidoException extends RuntimeException {
    public IpInvalidoException(String message) {
        super(message);
    }
}