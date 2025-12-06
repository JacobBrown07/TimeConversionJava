//Jacob Andrew Brown

class TimeException extends Exception {
	//these 2 exceptions are checking for invalid times
    public TimeException() {
        super("EXCEPTION: Invalid time entered");
    }

    public TimeException(String message) {
        super(message);
    }
}

