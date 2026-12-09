package com.trainreservation.model;

import java.util.Date;

/**
 * Booking.java
 * Represents a seat reservation made by a user.
 * Maps to the `bookings` table in the database.
 */
public class Booking {

    private int    bookingId;
    private int    userId;
    private int    trainId;
    private int    numberOfSeats;
    private double totalFare;
    private Date   bookingDate;
    private Date   journeyDate;
    private String status;     // "CONFIRMED", "CANCELLED", "PENDING"

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    public Booking() {}

    public Booking(int userId, int trainId, int numberOfSeats,
                   double totalFare, Date journeyDate) {
        this.userId        = userId;
        this.trainId       = trainId;
        this.numberOfSeats = numberOfSeats;
        this.totalFare     = totalFare;
        this.journeyDate   = journeyDate;
        this.status        = "CONFIRMED";
        this.bookingDate   = new Date();
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public int    getBookingId()     { return bookingId;     }
    public int    getUserId()        { return userId;        }
    public int    getTrainId()       { return trainId;       }
    public int    getNumberOfSeats() { return numberOfSeats; }
    public double getTotalFare()     { return totalFare;     }
    public Date   getBookingDate()   { return bookingDate;   }
    public Date   getJourneyDate()   { return journeyDate;   }
    public String getStatus()        { return status;        }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    public void setBookingId(int bookingId)         { this.bookingId     = bookingId;     }
    public void setUserId(int userId)               { this.userId        = userId;        }
    public void setTrainId(int trainId)             { this.trainId       = trainId;       }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public void setTotalFare(double totalFare)      { this.totalFare     = totalFare;     }
    public void setBookingDate(Date bookingDate)    { this.bookingDate   = bookingDate;   }
    public void setJourneyDate(Date journeyDate)    { this.journeyDate   = journeyDate;   }
    public void setStatus(String status)            { this.status        = status;        }

    // -------------------------------------------------------------------------
    // Helper
    // -------------------------------------------------------------------------

    public boolean isActive() {
        return "CONFIRMED".equalsIgnoreCase(status) || "PENDING".equalsIgnoreCase(status);
    }

    @Override
    public String toString() {
        return "Booking{id=" + bookingId + ", userId=" + userId +
               ", trainId=" + trainId + ", seats=" + numberOfSeats +
               ", fare=" + totalFare + ", status='" + status + "'}";
    }
}