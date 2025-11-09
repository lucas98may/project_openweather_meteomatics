package poo;

public class Clima {
   
    private double Latitude;
    private double Longitude;
    private String Time = "2025-11-06T13:00:00Z";
    private String Format = "JSON"; 

    public Clima(double Latitude, double Longitude) {
        this.Latitude = Latitude;
        this.Longitude = Longitude;
    }

    public void setTime(String time) {
        this.Time = time;
    }

    public String getTime() {
        return Time;
    }

    public double getLatitude() {
        return this.Latitude;
    }

    public void setLatitude(float latitude) {
        this.Latitude = latitude;
    }

    public double getLongitude() {
        return this.Longitude;
    }

    public void setLongitude(float longitude) {
        this.Longitude = longitude;
    }

  
    public String toString() {
        return "clima [Latitude=" + Latitude + ", Longitude=" + Longitude + ", Time=" + Time + ", Format=" + Format  + "]";
    }

    }


