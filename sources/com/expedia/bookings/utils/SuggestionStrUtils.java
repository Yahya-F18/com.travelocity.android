package com.expedia.bookings.utils;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.flights.shared.FlightsConstants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class SuggestionStrUtils {
    private static final Pattern CITY_STATE_PATTERN = Pattern.compile("^([^,]+,[^,]+)");
    private static final Pattern CITY_COUNTRY_PATTERN = Pattern.compile("^([^,]+,[^,]+(?= \\(.*\\)))");
    private static final Pattern AIRPORT_CODE_PATTERN = Pattern.compile("\\((.*?)\\)");
    private static final Pattern DASH_WITHOUT_SPACES = Pattern.compile("\\S-\\S");

    public static String formatAirport(SuggestionV4 suggestionV4) {
        SuggestionV4.Airport airport;
        String airportName = formatAirportName(suggestionV4.regionNames.fullName);
        SuggestionV4.HierarchyInfo hierarchyInfo = suggestionV4.hierarchyInfo;
        return (hierarchyInfo == null || (airport = hierarchyInfo.airport) == null || airportName.equals(airport.airportCode)) ? formatCityName(suggestionV4.regionNames.fullName) : airportName;
    }

    public static String formatAirportName(String str) {
        Matcher matcher = AIRPORT_CODE_PATTERN.matcher(str);
        if (matcher.find()) {
            str = matcher.group(1);
        }
        return formatDashWithoutSpace(str);
    }

    public static String formatCityName(String str) {
        Matcher matcher = CITY_COUNTRY_PATTERN.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        Matcher matcher2 = CITY_STATE_PATTERN.matcher(str);
        return matcher2.find() ? matcher2.group(1) : str;
    }

    public static String formatDashWithoutSpace(String str) {
        return DASH_WITHOUT_SPACES.matcher(str).find() ? str.replace(FlightsConstants.MINUS_OPERATOR, " - ") : str;
    }
}
