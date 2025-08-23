package dj2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.DateInput;
import md0.RoomInput;
import org.jetbrains.annotations.NotNull;
import p364jz.PrimaryPropertyCriteria;
import p364jz.PropertyDateRange;

/* compiled from: PrimaryPropertyCriteriaInfo.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Ljz/a;", "primaryPropertyCriteria", "", "Lmd0/y63;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljz/a;)Ljava/util/List;", "Lmd0/fc0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljz/a;)Lmd0/fc0;", "b", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.q */
/* loaded from: classes2.dex */
public final class C22183q {
    /* renamed from: a */
    public static final DateInput m65006a(PrimaryPropertyCriteria primaryPropertyCriteria) {
        PrimaryPropertyCriteria.DateRange dateRange;
        PropertyDateRange propertyDateRange;
        PropertyDateRange.CheckInDate checkInDate;
        if (primaryPropertyCriteria == null || (dateRange = primaryPropertyCriteria.getDateRange()) == null || (propertyDateRange = dateRange.getPropertyDateRange()) == null || (checkInDate = propertyDateRange.getCheckInDate()) == null) {
            return null;
        }
        return new DateInput(checkInDate.getDate().getDay(), checkInDate.getDate().getMonth(), checkInDate.getDate().getYear());
    }

    /* renamed from: b */
    public static final DateInput m65007b(PrimaryPropertyCriteria primaryPropertyCriteria) {
        PrimaryPropertyCriteria.DateRange dateRange;
        PropertyDateRange propertyDateRange;
        PropertyDateRange.CheckOutDate checkOutDate;
        if (primaryPropertyCriteria == null || (dateRange = primaryPropertyCriteria.getDateRange()) == null || (propertyDateRange = dateRange.getPropertyDateRange()) == null || (checkOutDate = propertyDateRange.getCheckOutDate()) == null) {
            return null;
        }
        return new DateInput(checkOutDate.getDate().getDay(), checkOutDate.getDate().getMonth(), checkOutDate.getDate().getYear());
    }

    @NotNull
    /* renamed from: c */
    public static final List<RoomInput> m65008c(PrimaryPropertyCriteria primaryPropertyCriteria) {
        List<PrimaryPropertyCriteria.Room> listM115006d;
        Collection collectionM123527n;
        if (primaryPropertyCriteria == null || (listM115006d = primaryPropertyCriteria.m115006d()) == null) {
            return C41063f.m123527n();
        }
        List<PrimaryPropertyCriteria.Room> list = listM115006d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (PrimaryPropertyCriteria.Room room : list) {
            List<PrimaryPropertyCriteria.Child> listM115025b = room.m115025b();
            if (listM115025b != null) {
                List<PrimaryPropertyCriteria.Child> list2 = listM115025b;
                collectionM123527n = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    collectionM123527n.add(new ChildInput(((PrimaryPropertyCriteria.Child) it.next()).getAge()));
                }
            } else {
                collectionM123527n = C41063f.m123527n();
            }
            arrayList.add(new RoomInput(room.getAdults(), AbstractC46506w0.INSTANCE.m146518b(collectionM123527n)));
        }
        return arrayList;
    }
}
