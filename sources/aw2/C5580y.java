package aw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import org.jetbrains.annotations.NotNull;
import p755xw.PropertyNaturalKey;

/* compiled from: TripItemsFragmentExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a*\u0010\u0012\u001a\f\u0012\b\u0012\u0006\b\u0002\u0018\u00018\u00000\u0011\"\u0004\b\u0000\u0010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00018\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b9¨\u0006\u0014"}, m122960d2 = {"Lxw/y2;", "Lmd0/t13;", "d", "(Lxw/y2;)Lmd0/t13;", "Lxw/y2$a;", "Lmd0/fc0;", "b", "(Lxw/y2$a;)Lmd0/fc0;", "Lxw/y2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxw/y2$b;)Lmd0/fc0;", "Lxw/y2$c;", "Lmd0/u23;", "e", "(Lxw/y2$c;)Lmd0/u23;", "T", "param", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lma/w0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.y */
/* loaded from: classes2.dex */
public final class C5580y {
    @NotNull
    /* renamed from: a */
    public static final <T> AbstractC46506w0<T> m25558a(T t14) {
        return t14 == null ? AbstractC46506w0.a.f186573b : new AbstractC46506w0.Present(t14);
    }

    @NotNull
    /* renamed from: b */
    public static final DateInput m25559b(@NotNull PropertyNaturalKey.CheckIn checkIn) {
        Intrinsics.checkNotNullParameter(checkIn, "<this>");
        Date date = checkIn.getDate();
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    /* renamed from: c */
    public static final DateInput m25560c(@NotNull PropertyNaturalKey.CheckOut checkOut) {
        Intrinsics.checkNotNullParameter(checkOut, "<this>");
        Date date = checkOut.getDate();
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    /* renamed from: d */
    public static final PropertyNaturalKeyInput m25561d(@NotNull PropertyNaturalKey propertyNaturalKey) {
        Intrinsics.checkNotNullParameter(propertyNaturalKey, "<this>");
        DateInput dateInputM25559b = m25559b(propertyNaturalKey.getCheckIn());
        DateInput dateInputM25560c = m25560c(propertyNaturalKey.getCheckOut());
        String id4 = propertyNaturalKey.getId();
        ax1 inventoryType = propertyNaturalKey.getInventoryType();
        AbstractC46506w0 abstractC46506w0M25558a = m25558a(propertyNaturalKey.getNoCreditCard());
        AbstractC46506w0 abstractC46506w0M25558a2 = m25558a(propertyNaturalKey.getPetsIncluded());
        String ratePlanId = propertyNaturalKey.getRatePlanId();
        AbstractC46506w0 abstractC46506w0M25558a3 = m25558a(propertyNaturalKey.getRatePlanType());
        List<PropertyNaturalKey.Room> listM265126j = propertyNaturalKey.m265126j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM265126j, 10));
        Iterator<T> it = listM265126j.iterator();
        while (it.hasNext()) {
            arrayList.add(m25562e((PropertyNaturalKey.Room) it.next()));
        }
        return new PropertyNaturalKeyInput(null, dateInputM25559b, dateInputM25560c, null, id4, inventoryType, null, null, null, abstractC46506w0M25558a, abstractC46506w0M25558a2, ratePlanId, abstractC46506w0M25558a3, arrayList, propertyNaturalKey.getRoomTypeId(), m25558a(propertyNaturalKey.getShoppingPath()), 457, null);
    }

    @NotNull
    /* renamed from: e */
    public static final PropertyRoomInput m25562e(@NotNull PropertyNaturalKey.Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        return new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), null, 4, null);
    }
}
