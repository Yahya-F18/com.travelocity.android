package jb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu3.C20692c;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalDateExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0004\b\t\u0010\n\u001a\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "d", "(Ljava/util/Collection;)Ljava/time/LocalDate;", "date", "", "b", "(Ljava/util/Collection;Ljava/time/LocalDate;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", "Ljava/time/YearMonth;", "month", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/time/YearMonth;Ljava/time/YearMonth;)Ljava/util/List;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jb3.c */
/* loaded from: classes7.dex */
public final class C36374c {
    @NotNull
    /* renamed from: a */
    public static final List<LocalDate> m108750a(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        if (Intrinsics.m123810e(localDate, date)) {
            return C41062e.m123518e(date);
        }
        if (localDate.isAfter(date)) {
            return C41063f.m123527n();
        }
        int days = ((int) Duration.between(localDate.atStartOfDay(), date.atStartOfDay()).toDays()) + 1;
        ArrayList arrayList = new ArrayList(days);
        for (int i14 = 0; i14 < days; i14++) {
            arrayList.add(localDate.plusDays(i14));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final List<LocalDate> m108751b(@NotNull Collection<LocalDate> collection, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        Collection<LocalDate> collection2 = collection;
        LocalDate localDate = (LocalDate) CollectionsKt.m123305H0(collection2);
        if (localDate == null) {
            return C41062e.m123518e(date);
        }
        int i14 = 0;
        if (!localDate.isAfter(date)) {
            int days = (int) Duration.between(localDate.atStartOfDay(), date.atStartOfDay()).toDays();
            ArrayList arrayList = new ArrayList(days);
            while (i14 < days) {
                arrayList.add(localDate.plusDays(i14 + 1));
                i14++;
            }
            return CollectionsKt.m123319V0(collection, arrayList);
        }
        LocalDate localDate2 = (LocalDate) C20692c.m60639l((Comparable) CollectionsKt.m123359u0(collection2), date);
        int days2 = ((int) Duration.between(localDate2.atStartOfDay(), date.atStartOfDay()).toDays()) + 1;
        ArrayList arrayList2 = new ArrayList(days2);
        while (i14 < days2) {
            arrayList2.add(localDate2.plusDays(i14));
            i14++;
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: c */
    public static final List<YearMonth> m108752c(@NotNull YearMonth yearMonth, @NotNull YearMonth month) {
        Intrinsics.checkNotNullParameter(yearMonth, "<this>");
        Intrinsics.checkNotNullParameter(month, "month");
        if (Intrinsics.m123810e(yearMonth, month)) {
            return C41062e.m123518e(month);
        }
        if (yearMonth.isAfter(month)) {
            return C41063f.m123527n();
        }
        int iBetween = (int) (ChronoUnit.MONTHS.between(yearMonth, month) + 1);
        ArrayList arrayList = new ArrayList(iBetween);
        for (int i14 = 0; i14 < iBetween; i14++) {
            arrayList.add(yearMonth.plusMonths(i14));
        }
        return Util.toImmutableList(arrayList);
    }

    /* renamed from: d */
    public static final LocalDate m108753d(@NotNull Collection<LocalDate> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        LocalDate localDate = (LocalDate) CollectionsKt.m123363w0(collection);
        return localDate == null ? LocalDate.MAX : localDate;
    }
}
