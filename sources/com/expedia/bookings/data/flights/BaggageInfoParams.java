package com.expedia.bookings.data.flights;

import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expedia.bookings.utils.FlightClassType;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageInfoParams.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0012\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b0\u0005j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b`\t2\u0006\u0010\u0013\u001a\u00020\u0014Rb\u0010\u0004\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b0\u0005j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b`\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/BaggageInfoParams;", "", "<init>", "()V", "baggageParams", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "getBaggageParams", "()Ljava/util/ArrayList;", "setBaggageParams", "(Ljava/util/ArrayList;)V", "flightClassType", "Lcom/expedia/bookings/utils/FlightClassType;", "getFlightClassType", "()Lcom/expedia/bookings/utils/FlightClassType;", "makeBaggageParams", "flightLeg", "Lcom/expedia/bookings/data/flights/FlightLeg;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class BaggageInfoParams {
    public ArrayList<HashMap<String, String>> baggageParams;

    @NotNull
    private final FlightClassType flightClassType = new FlightClassType();

    @NotNull
    public final ArrayList<HashMap<String, String>> getBaggageParams() {
        ArrayList<HashMap<String, String>> arrayList = this.baggageParams;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.m123828w("baggageParams");
        return null;
    }

    @NotNull
    public final FlightClassType getFlightClassType() {
        return this.flightClassType;
    }

    @NotNull
    public final ArrayList<HashMap<String, String>> makeBaggageParams(@NotNull FlightLeg flightLeg) {
        Intrinsics.checkNotNullParameter(flightLeg, "flightLeg");
        FlightLeg.BaggageInfoFormData baggageInfoFormData = flightLeg.jsonBaggageFeesUrl;
        int i14 = 0;
        if (baggageInfoFormData != null) {
            ArrayList<HashMap<String, String>> formData = baggageInfoFormData.formData;
            Intrinsics.checkNotNullExpressionValue(formData, "formData");
            for (Object obj : formData) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                ((HashMap) obj).put("traveldate", ApiDateUtils.toMMddyyyy(flightLeg.segments.get(i14).departureTime));
                i14 = i15;
            }
            ArrayList<HashMap<String, String>> formData2 = flightLeg.jsonBaggageFeesUrl.formData;
            Intrinsics.checkNotNullExpressionValue(formData2, "formData");
            return formData2;
        }
        setBaggageParams(new ArrayList<>());
        for (FlightLeg.FlightSegment flightSegment : flightLeg.segments) {
            i14++;
            HashMap<String, String> map = new HashMap<>();
            map.put("farebasis", flightLeg.fareBasisCode);
            map.put("originapt", flightSegment.departureAirportCode);
            map.put("destinationapt", flightSegment.arrivalAirportCode);
            FlightClassType flightClassType = this.flightClassType;
            String str = flightSegment.seatClass;
            if (str == null) {
                str = "coach";
            }
            map.put(UrlParamsAndKeys.cabinKey, flightClassType.getCabinClass(str));
            map.put("mktgcarrier", flightSegment.airlineCode);
            map.put("opcarrier", flightSegment.operatingAirlineCode);
            String str2 = flightSegment.bookingCode;
            if (str2 == null) {
                str2 = "";
            }
            map.put("bookingclass", str2);
            map.put("traveldate", ApiDateUtils.toMMddyyyy(flightSegment.departureTime));
            map.put("flightnumber", flightSegment.flightNumber);
            map.put("segmentnumber", String.valueOf(i14));
            getBaggageParams().add(map);
        }
        return getBaggageParams();
    }

    public final void setBaggageParams(@NotNull ArrayList<HashMap<String, String>> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.baggageParams = arrayList;
    }
}
