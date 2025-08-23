package com.expedia.bookingservicing.changeBooking.flight.utils;

import android.net.UrlQuerySanitizer;
import com.expedia.bookingservicing.changeBooking.flight.data.BookingServicingUrlParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UrlParseUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¨\u0006\u0007"}, m122960d2 = {"getParamsFromUrl", "Lcom/expedia/bookingservicing/changeBooking/flight/data/BookingServicingUrlParams;", "url", "", "getMapFromParam", "", "param", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UrlParseUtilsKt {
    public static final Map<String, String> getMapFromParam(String str) {
        List listSplit$default;
        LinkedHashMap linkedHashMap = null;
        if (str != null && (listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (StringsKt.m130301U((String) obj, ":", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList, 10)), 16));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((String) it.next(), new String[]{":"}, false, 0, 6, null);
                Pair pairM122991a = TuplesKt.m122991a((String) listSplit$default2.get(0), (String) listSplit$default2.get(1));
                linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public static final BookingServicingUrlParams getParamsFromUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.registerParameter(UrlParamsAndKeys.obidParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(UrlParamsAndKeys.jcidParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(UrlParamsAndKeys.passengersParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(UrlParamsAndKeys.optionsParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(UrlParamsAndKeys.legOneParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(UrlParamsAndKeys.legTwoParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(UrlParamsAndKeys.tripParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.parseUrl(url);
        return new BookingServicingUrlParams(urlQuerySanitizer.getValue(UrlParamsAndKeys.jcidParam), urlQuerySanitizer.getValue(UrlParamsAndKeys.obidParam), getMapFromParam(urlQuerySanitizer.getValue(UrlParamsAndKeys.passengersParam)), getMapFromParam(urlQuerySanitizer.getValue(UrlParamsAndKeys.optionsParam)), getMapFromParam(urlQuerySanitizer.getValue(UrlParamsAndKeys.legOneParam)), getMapFromParam(urlQuerySanitizer.getValue(UrlParamsAndKeys.legTwoParam)), urlQuerySanitizer.getValue(UrlParamsAndKeys.tripParam));
    }
}
