package ca.hccis.task.controllers;

import ca.hccis.task.entity.ExternalApiEntity;
import ca.hccis.task.util.CisUtilityNetwork;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ResourceBundle;

/**
 * Controller to administer call to API for external flight information.
 *
 * @author Yasir Al Muhib
 * @since 20261207
 */
@Controller
@RequestMapping("/flighttracker")
public class ExternalApiController {

    private static final Logger logger = LoggerFactory.getLogger(ExternalApiController.class);

    /**
     * Send the user to the flight tracker view
     *
     * @param model
     * @param session
     * @return To the appropriate view
     * @author Yasir Al Muhib
     * @since 20261207
     */
    @RequestMapping("")
    public String home(Model model, HttpSession session) {

        model.addAttribute("externalApiEntity", new ExternalApiEntity());

        return "externalapi/flighttracker";
    }

    /**
     * Process the external API call
     *
     * @param model
     * @param externalApiEntity Object containing inputs for the flight search
     * @return View to show result
     * @author Yasir Al Muhib
     * @since 20261207
     */
    @RequestMapping("/submit")
    public String submitExternalApiCall(Model model,
                                        @ModelAttribute("externalApiEntity") ExternalApiEntity externalApiEntity) {

        //Validate the flight number
        if (externalApiEntity.getInput() == null ||
                externalApiEntity.getInput().trim().isEmpty()) {

            model.addAttribute("messageError", "Please enter a flight number.");

            return "externalapi/flighttracker";
        }

        //URL encode the string
        String textToSend = "";

        try {
            textToSend = URLEncoder.encode(
                    externalApiEntity.getInput().trim().toUpperCase(),
                    StandardCharsets.UTF_8.toString()
            );
        } catch (UnsupportedEncodingException e) {
            logger.error("Error encoding" + e.getMessage());
        }

        //Retrieve the API key from secret properties
        String propFileName = "secret";
        ResourceBundle rb = ResourceBundle.getBundle(propFileName);
        String key = rb.getString("key_flight_api");

        //Connect to the network to get JSON
        final String api = "https://api.aviationstack.com/v1/flights?access_key="
                + key + "&flight_iata=" + textToSend + "&limit=1";

        String result = CisUtilityNetwork.connectToApi(api, null);

        //Check if the API returned a response
        if (result == null || result.isEmpty()) {

            model.addAttribute("messageError", "Unable to connect to the flight API.");

            return "externalapi/flighttracker";
        }

        //Use JSON object to get the flight information
        JSONObject jsonObject = new JSONObject(result);

        //Get the data array
        JSONArray data = jsonObject.optJSONArray("data");

        //Check if flight information was found
        if (data == null || data.length() == 0) {

            model.addAttribute("messageError", "No flight information found. Please try another flight number.");

            return "externalapi/flighttracker";
        }

        //Get the first flight object from the array
        JSONObject flightObject = data.getJSONObject(0);

        //Get general flight information
        externalApiEntity.setFlightDate(flightObject.optString("flight_date", "N/A"));
        externalApiEntity.setFlightStatus(flightObject.optString("flight_status", "N/A"));

        //Get departure information
        JSONObject departure = flightObject.getJSONObject("departure");

        externalApiEntity.setDepartureAirport(departure.optString("airport", "N/A"));
        externalApiEntity.setDepartureIata(departure.optString("iata", "N/A"));
        externalApiEntity.setDepartureTimezone(departure.optString("timezone", "N/A"));
        externalApiEntity.setDepartureTerminal(departure.optString("terminal", "N/A"));
        externalApiEntity.setDepartureGate(departure.optString("gate", "N/A"));
        externalApiEntity.setDepartureDelay(departure.optString("delay", "N/A"));
        externalApiEntity.setDepartureScheduled(departure.optString("scheduled", "N/A"));
        externalApiEntity.setDepartureEstimated(departure.optString("estimated", "N/A"));
        externalApiEntity.setDepartureActual(departure.optString("actual", "N/A"));

        //Get arrival information
        JSONObject arrival = flightObject.getJSONObject("arrival");

        externalApiEntity.setArrivalAirport(arrival.optString("airport", "N/A"));
        externalApiEntity.setArrivalIata(arrival.optString("iata", "N/A"));
        externalApiEntity.setArrivalTimezone(arrival.optString("timezone", "N/A"));
        externalApiEntity.setArrivalTerminal(arrival.optString("terminal", "N/A"));
        externalApiEntity.setArrivalGate(arrival.optString("gate", "N/A"));
        externalApiEntity.setArrivalDelay(arrival.optString("delay", "N/A"));
        externalApiEntity.setArrivalScheduled(arrival.optString("scheduled", "N/A"));
        externalApiEntity.setArrivalEstimated(arrival.optString("estimated", "N/A"));
        externalApiEntity.setArrivalActual(arrival.optString("actual", "N/A"));
        externalApiEntity.setArrivalBaggage(arrival.optString("baggage", "N/A"));

        //Get airline information
        JSONObject airline = flightObject.getJSONObject("airline");

        externalApiEntity.setAirlineName(airline.optString("name", "N/A"));
        externalApiEntity.setAirlineIata(airline.optString("iata", "N/A"));

        //Get flight information
        JSONObject flight = flightObject.getJSONObject("flight");

        externalApiEntity.setFlightNumber(flight.optString("number", "N/A"));
        externalApiEntity.setFlightIata(flight.optString("iata", "N/A"));

        //Get aircraft information
        JSONObject aircraft = flightObject.optJSONObject("aircraft");

        if (aircraft != null) {
            externalApiEntity.setAircraftRegistration(aircraft.optString("registration", "N/A"));
            externalApiEntity.setAircraftIcao24(aircraft.optString("icao24", "N/A"));
        } else {
            externalApiEntity.setAircraftRegistration("N/A");
            externalApiEntity.setAircraftIcao24("N/A");
        }

        //Put object in model so it can be used on the view (html)
        externalApiEntity.setOutput(externalApiEntity.getFlightStatus());
        model.addAttribute("externalApiEntity", externalApiEntity);

        return "externalapi/flighttracker";
    }

}