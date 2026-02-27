package exceptions;

public class TxnException extends RuntimeException{
    public TxnException(String message){
        super(message);
    }
}
