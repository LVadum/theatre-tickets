package ua.ntu.theatre.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record Ticket(long id, String playTitle, LocalDateTime startsAt, String hallName, int rowNo, int seatNo, BigDecimal price, String status) {public long getId(){return id;}public String getPlayTitle(){return playTitle;}public LocalDateTime getStartsAt(){return startsAt;}public String getHallName(){return hallName;}public int getRowNo(){return rowNo;}public int getSeatNo(){return seatNo;}public BigDecimal getPrice(){return price;}public String getStatus(){return status;}}
