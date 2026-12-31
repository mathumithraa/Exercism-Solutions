import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.time.LocalTime;

class AppointmentScheduler {
    
    public LocalDateTime schedule(String appointmentDateDescription) {
        DateTimeFormatter parser = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
        LocalDateTime date = LocalDateTime.parse(appointmentDateDescription, parser);
        return date;
    }

    public boolean hasPassed(LocalDateTime appointmentDate) {
        LocalDateTime currentDate = LocalDateTime.now();
        return appointmentDate.isBefore(currentDate);
    }

    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
        int time = appointmentDate.getHour();
        return (time >= 12 && time<18);
    }

    public String getDescription(LocalDateTime appointmentDate) {
        DateTimeFormatter printer = DateTimeFormatter.ofPattern("cccc, MMMM d, yyyy");
        String  formattedDate = printer.format(appointmentDate);

        DateTimeFormatter time = DateTimeFormatter.ofPattern("h:mm a");
        String formattedTime = time.format(appointmentDate);
        
        return "You have an appointment on "+ formattedDate + ", at "+ formattedTime+ ".";
    }

    public LocalDate getAnniversaryDate() {
        int currentYear = LocalDate.now().getYear();
        LocalDate anniversaryDate = LocalDate.of(2012, 9, 15);
        return anniversaryDate.withYear(currentYear);
    }
}
