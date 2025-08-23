package com.expedia.bookings.server;

import com.expedia.bookings.androidcommon.flights.data.Airport;
import com.expedia.bookings.androidcommon.flights.data.FlightRoutes;
import com.expedia.bookings.data.RoutesResponse;
import com.expedia.bookings.data.ServerError;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RoutesResponseHandler extends JsonResponseHandler<RoutesResponse> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.bookings.server.JsonResponseHandler
    public RoutesResponse handleJson(JSONObject jSONObject) {
        RoutesResponse routesResponse = new RoutesResponse();
        ParserUtils.logActivityId(jSONObject);
        try {
            routesResponse.addErrors(ParserUtils.parseErrors(ServerError.ApiMethod.FLIGHT_ROUTES, jSONObject));
            if (!routesResponse.isSuccess()) {
                return routesResponse;
            }
            FlightRoutes flightRoutes = new FlightRoutes();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("airports");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i14 = 0; i14 < length; i14++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i14);
                    Airport airport = new Airport();
                    airport.mAirportCode = jSONObjectOptJSONObject.optString("airportCode");
                    airport.mName = jSONObjectOptJSONObject.optString("name");
                    airport.mCountryCode = jSONObjectOptJSONObject.optString("country");
                    airport.mCountry = jSONObjectOptJSONObject.optString("country");
                    airport.mRegionId = jSONObjectOptJSONObject.optString("regionId");
                    flightRoutes.addAirport(airport);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("routes");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i15 = 0; i15 < length2; i15++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i15);
                    flightRoutes.addRoutes(jSONObjectOptJSONObject2.optString("origin"), JSONUtils.getStringList(jSONObjectOptJSONObject2, "destinations"));
                }
            }
            flightRoutes.markCreationTime();
            routesResponse.setFlightRoutes(flightRoutes);
            return routesResponse;
        } catch (JSONException unused) {
            return null;
        }
    }
}
