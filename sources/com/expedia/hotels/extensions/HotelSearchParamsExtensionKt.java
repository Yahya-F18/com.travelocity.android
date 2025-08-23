package com.expedia.hotels.extensions;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.utils.StrUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSearchParamsExtension.kt */
@Metadata(m122959d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\b\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\t\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0010\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u0004\u001a8\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b0\u0011\u001a\f\u0010\u0013\u001a\u00020\u0001*\u00020\u0004H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"ONE_ROOM", "", "getRoomAndGuestString", "", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getGuestString", "getTravelerAndRoomString", "getTravelerString", "toTravelerParams", "", "Lcom/expedia/bookings/data/TravelerParams;", "setValidMultiRoomAdultsChildren", "", "Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "adults", "", "children", "getMultiRoomTotalGuest", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelSearchParamsExtensionKt {
    public static final int ONE_ROOM = 1;

    @NotNull
    public static final String getGuestString(@NotNull HotelSearchParams hotelSearchParams, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return hotelSearchParams.getMultiRoomAdults().isEmpty() ? StrUtils.formatGuestString(stringSource, hotelSearchParams.getGuests()) : StrUtils.INSTANCE.formatOnlyGuestsString(stringSource, getMultiRoomTotalGuest(hotelSearchParams));
    }

    private static final int getMultiRoomTotalGuest(HotelSearchParams hotelSearchParams) {
        Iterator<T> it = hotelSearchParams.getMultiRoomAdults().keySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Integer num = hotelSearchParams.getMultiRoomAdults().get(Integer.valueOf(iIntValue));
            int iIntValue2 = size + (num != null ? num.intValue() : 0);
            List<Integer> list = hotelSearchParams.getMultiRoomChildren().get(Integer.valueOf(iIntValue));
            size = iIntValue2 + (list != null ? list.size() : 0);
        }
        return size;
    }

    @NotNull
    public static final String getRoomAndGuestString(@NotNull HotelSearchParams hotelSearchParams, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return hotelSearchParams.getMultiRoomAdults().isEmpty() ? StrUtils.formatGuestString(stringSource, hotelSearchParams.getGuests()) : StrUtils.INSTANCE.formatRoomsAndGuestsString(stringSource, hotelSearchParams.getMultiRoomAdults().size(), getMultiRoomTotalGuest(hotelSearchParams));
    }

    @NotNull
    public static final String getTravelerAndRoomString(@NotNull HotelSearchParams hotelSearchParams, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return hotelSearchParams.getMultiRoomAdults().isEmpty() ? StrUtils.INSTANCE.formatTravelerAndRoomStringV2(stringSource, 1, hotelSearchParams.getGuests()) : StrUtils.INSTANCE.formatTravelerAndRoomStringV2(stringSource, hotelSearchParams.getMultiRoomAdults().size(), getMultiRoomTotalGuest(hotelSearchParams));
    }

    @NotNull
    public static final String getTravelerString(@NotNull HotelSearchParams hotelSearchParams, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return hotelSearchParams.getMultiRoomAdults().isEmpty() ? StrUtils.INSTANCE.formatTravelerStringV2(stringSource, hotelSearchParams.getGuests()) : StrUtils.INSTANCE.formatTravelerStringV2(stringSource, getMultiRoomTotalGuest(hotelSearchParams));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setValidMultiRoomAdultsChildren(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.hotels.HotelSearchParams.Builder r2, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.Integer, java.lang.Integer> r3, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> r4) {
        /*
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "adults"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r1 = "children"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L2a
            java.lang.Object r1 = r3.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L27
            int r1 = r1.intValue()
            goto L28
        L27:
            r1 = 0
        L28:
            if (r1 > 0) goto L2d
        L2a:
            r3.put(r0, r0)
        L2d:
            r2.multiRoomAdults(r3)
            r2.multiRoomChildren(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.extensions.HotelSearchParamsExtensionKt.setValidMultiRoomAdultsChildren(com.expedia.bookings.data.hotels.HotelSearchParams$Builder, java.util.Map, java.util.Map):void");
    }

    @NotNull
    public static final List<TravelerParams> toTravelerParams(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : hotelSearchParams.getMultiRoomAdults().values()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            int iIntValue = ((Number) obj).intValue();
            List listM123527n = (List) CollectionsKt.m123351q0(hotelSearchParams.getMultiRoomChildren().values(), i14);
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            arrayList.add(new TravelerParams(iIntValue, listM123527n, C41063f.m123527n(), C41063f.m123527n()));
            i14 = i15;
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new TravelerParams(hotelSearchParams.getAdults(), hotelSearchParams.getChildren(), C41063f.m123527n(), C41063f.m123527n()));
        }
        return arrayList;
    }
}
