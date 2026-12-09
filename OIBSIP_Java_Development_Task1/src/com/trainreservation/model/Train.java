package com.trainreservation.model;

/**
 * Train.java
 * Represents a train in the system.
 * Maps to the `trains` table in the database.
 */
public class Train {

    private int    trainId;
    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int    totalSeats;
    private int    availableSeats;
    private double farePerSeat;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    public Train() {}

    public Train(String trainNumber, String trainName, String source, String destination,
                 String departureTime, String arrivalTime,
                 int totalSeats, int availableSeats, double farePerSeat) {
        this.trainNumber    = trainNumber;
        this.trainName      = trainName;
        this.source         = source;
        this.destination    = destination;
        this.departureTime  = departureTime;
        this.arrivalTime    = arrivalTime;
        this.totalSeats     = totalSeats;
        this.availableSeats = availableSeats;
        this.farePerSeat    = farePerSeat;
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public int    getTrainId()        { return trainId;        }
    public String getTrainNumber()    { return trainNumber;    }
    public String getTrainName()      { return trainName;      }
    public String getSource()         { return source;         }
    public String getDestination()    { return destination;    }
    public String getDepartureTime()  { return departureTime;  }
    public String getArrivalTime()    { return arrivalTime;    }
    public int    getTotalSeats()     { return totalSeats;     }
    public int    getAvailableSeats() { return availableSeats; }
    public double getFarePerSeat()    { return farePerSeat;    }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    public void setTrainId(int trainId)                { this.trainId        = trainId;        }
    public void setTrainNumber(String trainNumber)     { this.trainNumber    = trainNumber;    }
    public void setTrainName(String trainName)         { this.trainName      = trainName;      }
    public void setSource(String source)               { this.source         = source;         }
    public void setDestination(String destination)     { this.destination    = destination;    }
    public void setDepartureTime(String departureTime) { this.departureTime  = departureTime;  }
    public void setArrivalTime(String arrivalTime)     { this.arrivalTime    = arrivalTime;    }
    public void setTotalSeats(int totalSeats)          { this.totalSeats     = totalSeats;     }
    public void setAvailableSeats(int seats)           { this.availableSeats = seats;          }
    public void setFarePerSeat(double farePerSeat)     { this.farePerSeat    = farePerSeat;    }

    // -------------------------------------------------------------------------
    // Helper
    // -------------------------------------------------------------------------

    public boolean hasAvailableSeats() {
        return availableSeats > 0;
    }

    @Override
    public String toString() {
        return trainNumber + " - " + trainName + " (" + source + " to " + destination + ")";
    }
}