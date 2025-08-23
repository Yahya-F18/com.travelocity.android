package com.expedia.flights.results.oneKeyLoyalty.utils;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import md0.qy0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/utils/OneKeyLoyaltyUtils;", "", "<init>", "()V", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripType", "", FlightsConstants.LEG_NUMBER, "Lmd0/qy0;", "getFlightPage", "(Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;Ljava/lang/Integer;)Lmd0/qy0;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyUtils {
    public static final int $stable = 0;

    @NotNull
    public static final OneKeyLoyaltyUtils INSTANCE = new OneKeyLoyaltyUtils();

    /* compiled from: OneKeyLoyaltyUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightSearchParams.TripType.values().length];
            try {
                iArr[FlightSearchParams.TripType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightSearchParams.TripType.RETURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlightSearchParams.TripType.MULTI_DEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private OneKeyLoyaltyUtils() {
    }

    @NotNull
    public final qy0 getFlightPage(FlightSearchParams.TripType tripType, Integer legNumber) {
        int i14 = tripType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tripType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? qy0.f198732o : (legNumber != null && legNumber.intValue() == 0) ? qy0.f198724g : (legNumber != null && legNumber.intValue() == 1) ? qy0.f198725h : (legNumber != null && legNumber.intValue() == 2) ? qy0.f198726i : (legNumber != null && legNumber.intValue() == 3) ? qy0.f198727j : (legNumber != null && legNumber.intValue() == 4) ? qy0.f198728k : qy0.f198732o : (legNumber != null && legNumber.intValue() == 0) ? qy0.f198731n : (legNumber != null && legNumber.intValue() == 1) ? qy0.f198730m : qy0.f198732o : qy0.f198729l;
    }
}
