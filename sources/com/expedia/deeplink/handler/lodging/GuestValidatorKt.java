package com.expedia.deeplink.handler.lodging;

import com.expedia.bookings.data.SimpleChildTraveler;
import com.expedia.bookings.deeplink.HotelDeepLink;
import com.expedia.bookings.utils.GuestsPickerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: GuestValidator.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\n\u001a\u00020\u0005H\u0002\u001a:\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\rH\u0002¨\u0006\u000f"}, m122960d2 = {"sanitizeGuest", "", "Lcom/expedia/bookings/deeplink/HotelDeepLink;", "setValidAdultsAndChildrenForSingleRoom", "validateAdultCount", "", "adultCount", "validateChildrenAgeAndCount", "", "childrenAges", "validAdults", "setAdultsAndChildrenForMultiRoom", "adults", "", "children", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class GuestValidatorKt {
    public static final void sanitizeGuest(@NotNull HotelDeepLink hotelDeepLink) {
        Intrinsics.checkNotNullParameter(hotelDeepLink, "<this>");
        if (!hotelDeepLink.getMultiRoomAdults().isEmpty()) {
            setAdultsAndChildrenForMultiRoom(hotelDeepLink, hotelDeepLink.getMultiRoomAdults(), hotelDeepLink.getMultiRoomChildren());
            hotelDeepLink.setNumAdults(CollectionsKt.m123334h1(hotelDeepLink.getMultiRoomAdults().values()));
            List listM123538A = C41064g.m123538A(hotelDeepLink.getMultiRoomChildren().values());
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123538A, 10));
            Iterator it = listM123538A.iterator();
            while (it.hasNext()) {
                arrayList.add(new SimpleChildTraveler(((Number) it.next()).intValue()));
            }
            hotelDeepLink.setChildren(arrayList);
        }
        setValidAdultsAndChildrenForSingleRoom(hotelDeepLink);
    }

    private static final void setAdultsAndChildrenForMultiRoom(HotelDeepLink hotelDeepLink, Map<Integer, Integer> map, Map<Integer, List<Integer>> map2) {
        if (map.getOrDefault(1, 0).intValue() <= 0) {
            map.put(1, 1);
        }
        hotelDeepLink.setMultiRoomAdults(C41077t.m123589B(map));
        if (map2.isEmpty()) {
            map2 = null;
        }
        if (map2 == null) {
            map2 = C41077t.m123595o(TuplesKt.m122991a(1, C41063f.m123527n()));
        }
        hotelDeepLink.setMultiRoomChildren(map2);
    }

    private static final void setValidAdultsAndChildrenForSingleRoom(HotelDeepLink hotelDeepLink) {
        List listM123527n;
        List<SimpleChildTraveler> children = hotelDeepLink.getChildren();
        if (children != null) {
            List<SimpleChildTraveler> list = children;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(Integer.valueOf(((SimpleChildTraveler) it.next()).getAge()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        int iValidateAdultCount = validateAdultCount(hotelDeepLink.getNumAdults());
        List<Integer> listValidateChildrenAgeAndCount = validateChildrenAgeAndCount(listM123527n, iValidateAdultCount);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listValidateChildrenAgeAndCount, 10));
        Iterator<T> it4 = listValidateChildrenAgeAndCount.iterator();
        while (it4.hasNext()) {
            arrayList.add(new SimpleChildTraveler(((Number) it4.next()).intValue()));
        }
        hotelDeepLink.setNumAdults(iValidateAdultCount);
        hotelDeepLink.setChildren(arrayList);
    }

    private static final int validateAdultCount(int i14) {
        return C41123b.m123979q(i14, 1, GuestsPickerUtils.getMaxAdults(0));
    }

    private static final List<Integer> validateChildrenAgeAndCount(List<Integer> list, int i14) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < 18) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123336i1(CollectionsKt.m123328e1(arrayList), GuestsPickerUtils.getMaxChildren(i14));
    }
}
