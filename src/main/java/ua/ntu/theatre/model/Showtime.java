package ua.ntu.theatre.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record Showtime(long id, long playId, String title, long hallId, String hallName, LocalDateTime startsAt, BigDecimal basePrice, int capacity, int occupied) {
    public int available() { return capacity - occupied; }
    public long getId(){return id;}public long getPlayId(){return playId;}public String getTitle(){return title;}public long getHallId(){return hallId;}public String getHallName(){return hallName;}public LocalDateTime getStartsAt(){return startsAt;}public BigDecimal getBasePrice(){return basePrice;}public int getCapacity(){return capacity;}public int getOccupied(){return occupied;}public int getAvailable(){return available();}
}
