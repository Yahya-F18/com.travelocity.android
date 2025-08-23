package com.expedia.bookings.data.flights;

import com.expedia.bookings.data.flights.FlightsCacheHydrateRequest;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCacheHydrateRequest.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lmd0/u40;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;", "getFlightsCacheHydrateRequest", "(Lmd0/u40;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightsCacheHydrateRequestKt {
    @NotNull
    public static final FlightsCacheHydrateRequest getFlightsCacheHydrateRequest(@NotNull ContextInput contextInput, @NotNull IPOSInfoProvider posInfoProvider) {
        AbstractC46506w0<String> abstractC46506w0M148364c;
        String strM146515a;
        AbstractC46506w0<String> abstractC46506w0M148365d;
        String strM146515a2;
        Intrinsics.checkNotNullParameter(contextInput, "<this>");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        String strM146515a3 = contextInput.m158960d().m146515a();
        String locale = contextInput.getLocale();
        String rawValue = contextInput.getDevice().getType().getRawValue();
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        Integer intOrNull = null;
        FlightsCacheHydrateRequest.Context context = new FlightsCacheHydrateRequest.Context(strM146515a3, new FlightsCacheHydrateRequest.Context.DeviceContext(rawValue, identityInputM146515a != null ? identityInputM146515a.getDuaid() : null, null, 4, null), locale);
        FlightsCacheHydrateRequest.PointOfSaleContext pointOfSaleContext = new FlightsCacheHydrateRequest.PointOfSaleContext(new FlightsCacheHydrateRequest.PointOfSaleContext.LegacyPointOfSale(Integer.valueOf(posInfoProvider.getEAPID()), Integer.valueOf(posInfoProvider.getTpId())), Integer.valueOf(contextInput.getSiteId()));
        IdentityInput identityInputM146515a2 = contextInput.m158964h().m146515a();
        Integer intOrNull2 = (identityInputM146515a2 == null || (abstractC46506w0M148365d = identityInputM146515a2.m148365d()) == null || (strM146515a2 = abstractC46506w0M148365d.m146515a()) == null) ? null : StringsKt.toIntOrNull(strM146515a2);
        IdentityInput identityInputM146515a3 = contextInput.m158964h().m146515a();
        if (identityInputM146515a3 != null && (abstractC46506w0M148364c = identityInputM146515a3.m148364c()) != null && (strM146515a = abstractC46506w0M148364c.m146515a()) != null) {
            intOrNull = StringsKt.toIntOrNull(strM146515a);
        }
        return new FlightsCacheHydrateRequest(context, pointOfSaleContext, new FlightsCacheHydrateRequest.UserContext(intOrNull2, intOrNull));
    }
}
