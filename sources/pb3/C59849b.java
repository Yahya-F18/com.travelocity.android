package pb3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fc3.Week;
import fc3.WeekDay;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: WeekUtil.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001a5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0011\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0080\u0004¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljava/time/YearMonth;", "month", "", "showSiblings", "Ljava/time/LocalDate;", "today", "Ljava/time/DayOfWeek;", "firstDayOfTheWeek", "", "Lfc3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/time/YearMonth;ZLjava/time/LocalDate;Ljava/time/DayOfWeek;Landroidx/compose/runtime/a;I)Ljava/util/List;", "includeSiblingsMonths", "b", "(Ljava/time/YearMonth;ZLjava/time/DayOfWeek;Ljava/time/LocalDate;)Ljava/util/List;", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/DayOfWeek;Ljava/time/DayOfWeek;)I", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pb3.b */
/* loaded from: classes7.dex */
public final class C59849b {
    /* renamed from: a */
    public static final int m187095a(@NotNull DayOfWeek dayOfWeek, @NotNull DayOfWeek other) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return ((dayOfWeek.getValue() - other.getValue()) + 7) % 7;
    }

    @NotNull
    /* renamed from: b */
    public static final List<Week> m187096b(@NotNull YearMonth yearMonth, boolean z14, @NotNull DayOfWeek firstDayOfTheWeek, @NotNull LocalDate today) {
        Pair pairM122991a;
        Intrinsics.checkNotNullParameter(yearMonth, "<this>");
        Intrinsics.checkNotNullParameter(firstDayOfTheWeek, "firstDayOfTheWeek");
        Intrinsics.checkNotNullParameter(today, "today");
        int iLengthOfMonth = yearMonth.lengthOfMonth();
        DayOfWeek dayOfWeek = yearMonth.atDay(1).getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "getDayOfWeek(...)");
        int iM187095a = m187095a(dayOfWeek, firstDayOfTheWeek);
        DayOfWeek dayOfWeek2 = yearMonth.atDay(iLengthOfMonth).getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek2, "getDayOfWeek(...)");
        List listI0 = CollectionsKt.m123335i0(new IntRange(1 - iM187095a, (6 - m187095a(dayOfWeek2, firstDayOfTheWeek)) + iLengthOfMonth), 7);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listI0, 10));
        int i14 = 0;
        for (Object obj : listI0) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            List list = (List) obj;
            boolean z15 = i14 == 0;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                WeekDay weekDay = null;
                if (Integer.MIN_VALUE > iIntValue || iIntValue >= 1) {
                    if (1 <= iIntValue && iIntValue <= iLengthOfMonth) {
                        pairM122991a = TuplesKt.m122991a(yearMonth.atDay(iIntValue), Boolean.TRUE);
                    } else if (z14) {
                        pairM122991a = TuplesKt.m122991a(yearMonth.plusMonths(1L).atDay(iIntValue - iLengthOfMonth), Boolean.FALSE);
                    }
                    LocalDate localDate = (LocalDate) pairM122991a.m122967a();
                    boolean zBooleanValue = ((Boolean) pairM122991a.m122968b()).booleanValue();
                    boolean zEquals = localDate.equals(today);
                    Intrinsics.m123812g(localDate);
                    weekDay = new WeekDay(localDate, zEquals, zBooleanValue);
                } else if (z14) {
                    YearMonth yearMonthMinusMonths = yearMonth.minusMonths(1L);
                    pairM122991a = TuplesKt.m122991a(yearMonthMinusMonths.atDay(yearMonthMinusMonths.lengthOfMonth() + iIntValue), Boolean.FALSE);
                    LocalDate localDate2 = (LocalDate) pairM122991a.m122967a();
                    boolean zBooleanValue2 = ((Boolean) pairM122991a.m122968b()).booleanValue();
                    boolean zEquals2 = localDate2.equals(today);
                    Intrinsics.m123812g(localDate2);
                    weekDay = new WeekDay(localDate2, zEquals2, zBooleanValue2);
                }
                if (weekDay != null) {
                    arrayList2.add(weekDay);
                }
            }
            arrayList.add(new Week(arrayList2, z15));
            i14 = i15;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final List<Week> m187097c(@NotNull YearMonth month, boolean z14, @NotNull LocalDate today, @NotNull DayOfWeek firstDayOfTheWeek, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(firstDayOfTheWeek, "firstDayOfTheWeek");
        interfaceC3048a.mo12271u(114278245);
        if (C3049b.m12463J()) {
            C3049b.m12472S(114278245, i14, -1, "com.expediagroup.egds.components.core.internal.util.calendar.rememberWeeksForMonth (WeekUtil.kt:18)");
        }
        interfaceC3048a.mo12271u(1766631948);
        boolean zMo12268t = interfaceC3048a.mo12268t(month) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32) | interfaceC3048a.mo12268t(today) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(firstDayOfTheWeek)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m187096b(month, z14, firstDayOfTheWeek, today);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        List<Week> list = (List) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return list;
    }
}
