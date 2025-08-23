package com.expedia.data.mappers.productsearch;

import com.expedia.data.lodging.LodgingSearchParams;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.DatePeriodInput;
import md0.DateRangeInput;
import md0.FlexibleSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexibleSearchMappers.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0001\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingSearchParams;", "Lma/w0;", "Lmd0/qx0;", "toFlexibleSearchInput", "(Lcom/expedia/data/lodging/LodgingSearchParams;)Lma/w0;", "T", "", "toOptional", "(Ljava/util/List;)Lma/w0;", "", "selectedFlexibleValue", "Lmd0/ic0;", "getFlexibility", "(Ljava/lang/String;)Ljava/util/List;", "input", "parseFlexiblePeriod", "(Ljava/lang/String;)Lmd0/ic0;", "", "mustIncludeWeekend", "getFlexibleSearchRequirement", "(Ljava/lang/Boolean;)Ljava/util/List;", "rawRanges", "Lmd0/lc0;", "getFlexibleSearchRange", "(Ljava/util/List;)Ljava/util/List;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlexibleSearchMappersKt {
    private static final List<DatePeriodInput> getFlexibility(String str) {
        if (str == null || StringsKt.m130339n0(str)) {
            return C41063f.m123527n();
        }
        List listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            DatePeriodInput flexiblePeriod = parseFlexiblePeriod(StringsKt.m130352t1((String) it.next()).toString());
            if (flexiblePeriod != null) {
                arrayList.add(flexiblePeriod);
            }
        }
        return arrayList;
    }

    private static final List<DateRangeInput> getFlexibleSearchRange(List<String> list) {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"_"}, false, 0, 6, null);
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listSplit$default, 10));
            Iterator it4 = listSplit$default.iterator();
            while (it4.hasNext()) {
                arrayList2.add(StringsKt.m130352t1((String) it4.next()).toString());
            }
            DateRangeInput dateRangeInput = null;
            if (arrayList2.size() == 2) {
                try {
                    String str = (String) arrayList2.get(0);
                    String str2 = (String) arrayList2.get(1);
                    LocalDate localDate = LocalDate.parse(str, dateTimeFormatterOfPattern);
                    LocalDate localDate2 = LocalDate.parse(str2, dateTimeFormatterOfPattern);
                    dateRangeInput = new DateRangeInput(new DateInput(localDate2.getDayOfMonth(), localDate2.getMonthValue(), localDate2.getYear()), new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear()));
                } catch (Exception unused) {
                }
            }
            if (dateRangeInput != null) {
                arrayList.add(dateRangeInput);
            }
        }
        return arrayList;
    }

    private static final List<String> getFlexibleSearchRequirement(Boolean bool) {
        return Intrinsics.m123810e(bool, Boolean.TRUE) ? C41062e.m123518e("INCLUDE_WEEKEND") : C41063f.m123527n();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final md0.DatePeriodInput parseFlexiblePeriod(java.lang.String r7) {
        /*
            java.lang.String r0 = "_"
            java.lang.String[] r2 = new java.lang.String[]{r0}
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            java.util.List r7 = kotlin.text.StringsKt.split$default(r1, r2, r3, r4, r5, r6)
            int r0 = r7.size()
            r1 = 0
            r2 = 2
            if (r2 > r0) goto L7c
            r3 = 4
            if (r0 >= r3) goto L7c
            r0 = 0
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            md0.jc0$a r3 = md0.jc0.INSTANCE
            r4 = 1
            java.lang.Object r4 = r7.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toUpperCase(r5)
            java.lang.String r6 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)
            md0.jc0 r3 = r3.m152092b(r4)
            if (r0 == 0) goto L7c
            int r4 = r0.intValue()
            if (r4 <= 0) goto L7c
            md0.jc0 r4 = md0.jc0.f193590k
            if (r3 != r4) goto L4b
            goto L7c
        L4b:
            java.lang.Object r7 = kotlin.collections.CollectionsKt.m123365x0(r7, r2)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L6d
            java.lang.String r7 = r7.toUpperCase(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            if (r7 == 0) goto L6d
            md0.k10$a r1 = md0.k10.INSTANCE
            md0.k10 r7 = r1.m152482b(r7)
            if (r7 == 0) goto L6d
            ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
            ma.w0$c r7 = r1.m146518b(r7)
            if (r7 == 0) goto L6d
            goto L73
        L6d:
            ma.w0$b r7 = ma.AbstractC46506w0.INSTANCE
            ma.w0$a r7 = r7.m146517a()
        L73:
            md0.ic0 r1 = new md0.ic0
            int r0 = r0.intValue()
            r1.<init>(r7, r0, r3)
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.data.mappers.productsearch.FlexibleSearchMappersKt.parseFlexiblePeriod(java.lang.String):md0.ic0");
    }

    @NotNull
    public static final AbstractC46506w0<FlexibleSearchCriteriaInput> toFlexibleSearchInput(@NotNull LodgingSearchParams lodgingSearchParams) {
        Intrinsics.checkNotNullParameter(lodgingSearchParams, "<this>");
        LodgingSearchParams.LodgingFlexibleSearchData lodgingFlexibleSearchData = lodgingSearchParams.getLodgingFlexibleSearchData();
        if (lodgingFlexibleSearchData == null) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        List<DatePeriodInput> flexibility = getFlexibility(lodgingFlexibleSearchData.getSelectedFlexibleValue());
        List<String> flexibleSearchRequirement = getFlexibleSearchRequirement(lodgingFlexibleSearchData.getMustIncludeWeekend());
        List<DateRangeInput> flexibleSearchRange = getFlexibleSearchRange(lodgingFlexibleSearchData.getSearchRanges());
        return (flexibility.isEmpty() && flexibleSearchRequirement.isEmpty() && flexibleSearchRange.isEmpty()) ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146518b(new FlexibleSearchCriteriaInput(toOptional(flexibility), null, toOptional(flexibleSearchRequirement), null, null, toOptional(flexibleSearchRange), 26, null));
    }

    private static final <T> AbstractC46506w0<List<T>> toOptional(List<? extends T> list) {
        return list.isEmpty() ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146518b(list);
    }
}
