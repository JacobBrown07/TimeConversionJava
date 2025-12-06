// Jacob Andrew Brown
class TimeConverter {
    private int hours;
    private int minutes;
    private int seconds;
    private boolean notPM; 

    public TimeConverter() {
        this.hours = 0;
        this.minutes = 0;
        this.seconds = 0;
        this.notPM = true; 
    }

    public TimeConverter(int hours, int minutes, int seconds) throws TimeException {
        this.setHours(hours);
        this.setMinutes(minutes);
        this.setSeconds(seconds);
        this.notPM = true; 
    }

    // Accessors
    public int getHours() { return hours; }
    public int getMinutes() { return minutes; }
    public int getSeconds() { return seconds; }
    public boolean getNotPM() { return notPM; }

    // Mutators the following mutators are checking for valid times and setting the variables to the designated integer
    public void setHours(int hours) throws TimeException {
        if(hours >= 0 && hours <= 23) {
            this.hours = hours;
        } else {
            throw new TimeException();
        }
    }

    public void setMinutes(int minutes) throws TimeException {
        if(minutes >= 0 && minutes <= 59) {
            this.minutes = minutes;
        } else {
            throw new TimeException();
        }
    }

    public void setSeconds(int seconds) throws TimeException {
        if(seconds >= 0 && seconds <= 59) {
            this.seconds = seconds;
        } else {
            throw new TimeException();
        }
    }

    public void setNotPM(boolean notPM) {
        this.notPM = notPM;
    }

    // Method to update time with integers
    public void updateTime(int hours, int minutes, int seconds) throws TimeException {
        this.setHours(hours);
        this.setMinutes(minutes);
        this.setSeconds(seconds);

        // Convert to 12-hour format
        if(this.hours == 0) {
            this.hours = 12;
            this.notPM = true; // midnight = AM
        } else if(this.hours == 12) {
            this.notPM = false; // noon = PM
        } else if(this.hours > 12) {
            this.hours -= 12;
            this.notPM = false; // PM
        } else {
            this.notPM = true; // AM
        }
    }

    // the following lines are changing the time and checking for exceptions
    public void updateTime(String timeString) throws TimeException {
        try {
            String[] parts = timeString.split(":");
            int h = Integer.parseInt(parts[0]);
            int m = Integer.parseInt(parts[1]);
            int s = (parts.length > 2) ? Integer.parseInt(parts[2]) : 0;

            updateTime(h, m, s);
        } catch(NumberFormatException e) {
            throw new TimeException("EXCEPTION: Non-numeric value entered");
        } catch(ArrayIndexOutOfBoundsException e) {
            throw new TimeException("EXCEPTION: Invalid format entered");
        }
    }

    // Displays the time in 12-hour format
    public void displayTime() {
        String timeOfDay = notPM ? "AM" : "PM";
        System.out.printf("%d:%02d:%02d %s%n", hours, minutes, seconds, timeOfDay);
    }
}
