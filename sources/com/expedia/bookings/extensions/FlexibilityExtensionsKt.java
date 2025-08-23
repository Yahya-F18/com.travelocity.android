package com.expedia.bookings.extensions;

import com.expedia.bookings.data.hotels.HotelFlexibleSearchData;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p364jz.PrimaryPropertyCriteria;

/* compiled from: FlexibilityExtensions.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ljz/a$f;", "Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "toHotelFlexibleSearchData", "(Ljz/a$f;)Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "Ljz/a$i;", "", "toStringSearchRange", "(Ljz/a$i;)Ljava/lang/String;", "Lke/z;", "Ljava/time/LocalDate;", "toLocalDate", "(Lke/z;)Ljava/time/LocalDate;", "", "Ljz/a$g;", "toStringFlexibleValue", "(Ljava/util/List;)Ljava/lang/String;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlexibilityExtensionsKt {
    @NotNull
    public static final HotelFlexibleSearchData toHotelFlexibleSearchData(@NotNull PrimaryPropertyCriteria.FlexSearchCriteria flexSearchCriteria) {
        Intrinsics.checkNotNullParameter(flexSearchCriteria, "<this>");
        List<PrimaryPropertyCriteria.Flexibility> listM115018a = flexSearchCriteria.m115018a();
        List listM123527n = null;
        String stringFlexibleValue = listM115018a != null ? toStringFlexibleValue(listM115018a) : null;
        List<String> listM115019b = flexSearchCriteria.m115019b();
        Boolean boolValueOf = listM115019b != null ? Boolean.valueOf(listM115019b.contains("INCLUDE_WEEKEND")) : null;
        List<PrimaryPropertyCriteria.SearchRange> listM115020c = flexSearchCriteria.m115020c();
        if (listM115020c != null) {
            List<PrimaryPropertyCriteria.SearchRange> list = listM115020c;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(toStringSearchRange((PrimaryPropertyCriteria.SearchRange) it.next()));
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new HotelFlexibleSearchData(stringFlexibleValue, boolValueOf, listM123527n);
    }

    private static final LocalDate toLocalDate(Date date) {
        try {
            return LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
        } catch (Exception unused) {
            return LocalDate.now();
        }
    }

    private static final String toStringFlexibleValue(List<PrimaryPropertyCriteria.Flexibility> list) {
        return CollectionsKt.m123302E0(list, ",", null, null, 0, null, new Function1() { // from class: com.expedia.bookings.extensions.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlexibilityExtensionsKt.toStringFlexibleValue$lambda$1((PrimaryPropertyCriteria.Flexibility) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toStringFlexibleValue$lambda$1(PrimaryPropertyCriteria.Flexibility it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.m123302E0(C41063f.m123532s(Integer.valueOf(it.getLength()), it.getUnit().getRawValue(), it.getBound()), "_", null, null, 0, null, null, 62, null);
    }

    private static final String toStringSearchRange(PrimaryPropertyCriteria.SearchRange searchRange) {
        return toLocalDate(searchRange.getStart().getDate()) + "_" + toLocalDate(searchRange.getEnd().getDate());
    }
}
