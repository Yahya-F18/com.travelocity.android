package com.p063eg.shareduicomponents.lodging.dynamicOffer.data;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.EnumC49735ou;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import md0.jc3;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyNaturalKey.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;", "Lmd0/t13;", "toPropertyNaturalKeyInput", "(Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;)Lmd0/t13;", "Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyDate;", "Lmd0/fc0;", "toDateInput", "(Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyDate;)Lmd0/fc0;", "Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyRoom;", "Lmd0/u23;", "toPropertyRoomInput", "(Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyRoom;)Lmd0/u23;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes19.dex */
public final class PropertyNaturalKeyKt {
    @NotNull
    public static final DateInput toDateInput(@NotNull PropertyDate propertyDate) {
        Intrinsics.checkNotNullParameter(propertyDate, "<this>");
        return new DateInput(propertyDate.getDay(), propertyDate.getMonth(), propertyDate.getYear());
    }

    @NotNull
    public static final PropertyNaturalKeyInput toPropertyNaturalKeyInput(@NotNull PropertyNaturalKey propertyNaturalKey) {
        DateInput dateInput;
        DateInput dateInput2;
        List listM123527n;
        Intrinsics.checkNotNullParameter(propertyNaturalKey, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String businessModelType = propertyNaturalKey.getBusinessModelType();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(businessModelType != null ? EnumC49735ou.INSTANCE.m155222b(businessModelType) : null);
        PropertyDate checkIn = propertyNaturalKey.getCheckIn();
        if (checkIn == null || (dateInput = toDateInput(checkIn)) == null) {
            dateInput = new DateInput(0, 0, 0);
        }
        DateInput dateInput3 = dateInput;
        PropertyDate checkOut = propertyNaturalKey.getCheckOut();
        if (checkOut == null || (dateInput2 = toDateInput(checkOut)) == null) {
            dateInput2 = new DateInput(0, 0, 0);
        }
        DateInput dateInput4 = dateInput2;
        String id4 = propertyNaturalKey.getId();
        String str = id4 == null ? "" : id4;
        String inventoryType = propertyNaturalKey.getInventoryType();
        if (inventoryType == null) {
            inventoryType = "UNKNOWN__";
        }
        ax1 ax1VarValueOf = ax1.valueOf(inventoryType);
        AbstractC46506w0.Present present = new AbstractC46506w0.Present(Boolean.valueOf(propertyNaturalKey.getNoCreditCard()));
        AbstractC46506w0.Present present2 = new AbstractC46506w0.Present(Boolean.valueOf(propertyNaturalKey.getPetsIncluded()));
        String ratePlanId = propertyNaturalKey.getRatePlanId();
        String str2 = ratePlanId == null ? "" : ratePlanId;
        AbstractC46506w0.Present present3 = new AbstractC46506w0.Present(propertyNaturalKey.getRatePlanType());
        List<PropertyRoom> rooms = propertyNaturalKey.getRooms();
        if (rooms != null) {
            List<PropertyRoom> list = rooms;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(toPropertyRoomInput((PropertyRoom) it.next()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        String roomTypeId = propertyNaturalKey.getRoomTypeId();
        String str3 = roomTypeId == null ? "" : roomTypeId;
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        String shoppingPath = propertyNaturalKey.getShoppingPath();
        return new PropertyNaturalKeyInput(abstractC46506w0M146519c, dateInput3, dateInput4, null, str, ax1VarValueOf, null, null, null, present, present2, str2, present3, list2, str3, companion2.m146519c(shoppingPath != null ? jc3.INSTANCE.m152102b(shoppingPath) : null), 456, null);
    }

    @NotNull
    public static final PropertyRoomInput toPropertyRoomInput(@NotNull PropertyRoom propertyRoom) {
        Intrinsics.checkNotNullParameter(propertyRoom, "<this>");
        return new PropertyRoomInput(propertyRoom.getChildAges(), propertyRoom.getNumberOfAdults(), AbstractC46506w0.INSTANCE.m146519c(Boolean.valueOf(propertyRoom.getPets())));
    }
}
