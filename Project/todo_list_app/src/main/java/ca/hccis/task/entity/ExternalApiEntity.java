package ca.hccis.task.entity;

/**
 * Entity class to store flight information from an external API.
 *
 * @author Yasir Al Muhib
 * @since 20261207
 */
public class ExternalApiEntity {

    //Attributes
    private String input;
    private String output;

    private String flightDate;
    private String flightStatus;
    private String flightNumber;
    private String flightIata;

    private String airlineName;
    private String airlineIata;

    private String departureAirport;
    private String departureIata;
    private String departureTimezone;
    private String departureTerminal;
    private String departureGate;
    private String departureDelay;
    private String departureScheduled;
    private String departureEstimated;
    private String departureActual;
    private String arrivalAirport;
    private String arrivalIata;
    private String arrivalTimezone;
    private String arrivalTerminal;
    private String arrivalGate;
    private String arrivalDelay;
    private String arrivalScheduled;
    private String arrivalEstimated;
    private String arrivalActual;
    private String arrivalBaggage;
    private String aircraftRegistration;
    private String aircraftIcao24;


    //Getters & Setters

    public String getOutput() {
        return output;
    }

    public void setOutput(String output) {
        this.output = output;
    }

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getFlightDate() {
        return flightDate;
    }

    public void setFlightDate(String flightDate) {
        this.flightDate = flightDate;
    }

    public String getDepartureTerminal() {
        return departureTerminal;
    }

    public void setDepartureTerminal(String departureTerminal) {
        this.departureTerminal = departureTerminal;
    }

    public String getDepartureIata() {
        return departureIata;
    }

    public void setDepartureIata(String departureIata) {
        this.departureIata = departureIata;
    }

    public String getFlightStatus() {
        return flightStatus;
    }

    public void setFlightStatus(String flightStatus) {
        this.flightStatus = flightStatus;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public String getFlightIata() {
        return flightIata;
    }

    public void setFlightIata(String flightIata) {
        this.flightIata = flightIata;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getAirlineIata() {
        return airlineIata;
    }

    public void setAirlineIata(String airlineIata) {
        this.airlineIata = airlineIata;
    }

    public String getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(String departureAirport) {
        this.departureAirport = departureAirport;
    }

    public String getDepartureTimezone() {
        return departureTimezone;
    }

    public void setDepartureTimezone(String departureTimezone) {
        this.departureTimezone = departureTimezone;
    }

    public String getDepartureGate() {
        return departureGate;
    }

    public void setDepartureGate(String departureGate) {
        this.departureGate = departureGate;
    }

    public String getDepartureDelay() {
        return departureDelay;
    }

    public void setDepartureDelay(String departureDelay) {
        this.departureDelay = departureDelay;
    }

    public String getDepartureScheduled() {
        return departureScheduled;
    }

    public void setDepartureScheduled(String departureScheduled) {
        this.departureScheduled = departureScheduled;
    }

    public String getDepartureEstimated() {
        return departureEstimated;
    }

    public void setDepartureEstimated(String departureEstimated) {
        this.departureEstimated = departureEstimated;
    }

    public String getDepartureActual() {
        return departureActual;
    }

    public void setDepartureActual(String departureActual) {
        this.departureActual = departureActual;
    }

    public String getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public String getArrivalIata() {
        return arrivalIata;
    }

    public void setArrivalIata(String arrivalIata) {
        this.arrivalIata = arrivalIata;
    }

    public String getArrivalTimezone() {
        return arrivalTimezone;
    }

    public void setArrivalTimezone(String arrivalTimezone) {
        this.arrivalTimezone = arrivalTimezone;
    }

    public String getArrivalTerminal() {
        return arrivalTerminal;
    }

    public void setArrivalTerminal(String arrivalTerminal) {
        this.arrivalTerminal = arrivalTerminal;
    }

    public String getArrivalGate() {
        return arrivalGate;
    }

    public void setArrivalGate(String arrivalGate) {
        this.arrivalGate = arrivalGate;
    }

    public String getArrivalDelay() {
        return arrivalDelay;
    }

    public void setArrivalDelay(String arrivalDelay) {
        this.arrivalDelay = arrivalDelay;
    }

    public String getArrivalScheduled() {
        return arrivalScheduled;
    }

    public void setArrivalScheduled(String arrivalScheduled) {
        this.arrivalScheduled = arrivalScheduled;
    }

    public String getArrivalEstimated() {
        return arrivalEstimated;
    }

    public void setArrivalEstimated(String arrivalEstimated) {
        this.arrivalEstimated = arrivalEstimated;
    }

    public String getArrivalBaggage() {
        return arrivalBaggage;
    }

    public void setArrivalBaggage(String arrivalBaggage) {
        this.arrivalBaggage = arrivalBaggage;
    }

    public String getArrivalActual() {
        return arrivalActual;
    }

    public void setArrivalActual(String arrivalActual) {
        this.arrivalActual = arrivalActual;
    }

    public String getAircraftRegistration() {
        return aircraftRegistration;
    }

    public void setAircraftRegistration(String aircraftRegistration) {
        this.aircraftRegistration = aircraftRegistration;
    }

    public String getAircraftIcao24() {
        return aircraftIcao24;
    }

    public void setAircraftIcao24(String aircraftIcao24) {
        this.aircraftIcao24 = aircraftIcao24;
    }


}