package com.expedia.bookings.itin.tripstore.extensions;

import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.LxItinLocation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LxExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"buildFullAddress", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinLx;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LxExtensionsKt {
    @NotNull
    public static final String buildFullAddress(@NotNull ItinLx itinLx) {
        Intrinsics.checkNotNullParameter(itinLx, "<this>");
        List<LxItinLocation> redemptionLocations = itinLx.getRedemptionLocations();
        LxItinLocation lxItinLocation = redemptionLocations != null ? (LxItinLocation) CollectionsKt.firstOrNull(redemptionLocations) : null;
        String[] strArr = {lxItinLocation != null ? lxItinLocation.getAddressLine1() : null, lxItinLocation != null ? lxItinLocation.getCity() : null, lxItinLocation != null ? lxItinLocation.getCountrySubdivisionCode() : null, lxItinLocation != null ? lxItinLocation.getCountryCode() : null, lxItinLocation != null ? lxItinLocation.getPostalCode() : null};
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < 5; i14++) {
            String str = strArr[i14];
            if (str != null && !StringsKt.m130339n0(str)) {
                arrayList.add(str);
            }
        }
        return CollectionsKt.m123302E0(arrayList, null, null, null, 0, null, null, 63, null);
    }
}
