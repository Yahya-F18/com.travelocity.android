package com.expedia.dealdiscovery.util;

import com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeeplinkExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m122960d2 = {"getDealDestinationParams", "Lcom/expedia/dealdiscovery/util/DealDestinationParams;", "Lokhttp3/HttpUrl;", "deal-discovery_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DeeplinkExtensionKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList, java.util.Collection] */
    public static final DealDestinationParams getDealDestinationParams(@NotNull HttpUrl httpUrl) {
        int iIntValue;
        Integer intOrNull;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(httpUrl, "<this>");
        HashSet hashSetM123630f = C41081x.m123630f(UrlParamsAndKeys.passengersParam, UrlParamsAndKeys.optionsParam, "sortby", CarSearchUrlQueryParams.PARAM_LANGID, UrlParamsAndKeys.tripParam, UrlParamsAndKeys.jcidParam, "destinationCode", "originAirportCode");
        String strQueryParameter = httpUrl.queryParameter("originAirportCode");
        String strQueryParameter2 = httpUrl.queryParameter("destinationCode");
        T arrayList = 0;
        arrayList = 0;
        if (strQueryParameter == null || strQueryParameter.length() == 0 || strQueryParameter2 == null || strQueryParameter2.length() == 0) {
            return null;
        }
        String strQueryParameter3 = httpUrl.queryParameter(UrlParamsAndKeys.passengersParam);
        List<Pair<String, String>> queryParams = FlightsMetaDeepLinkParser.INSTANCE.getQueryParams(httpUrl, hashSetM123630f);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        int i14 = 1;
        if (strQueryParameter3 != null) {
            Matcher matcher = DealSearchUtils.INSTANCE.getCHILDREN().matcher(strQueryParameter3);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                if (strGroup != null && (listSplit$default = StringsKt.split$default(strGroup, new String[]{";"}, false, 0, 6, null)) != null) {
                    arrayList = new ArrayList();
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        Integer intOrNull2 = StringsKt.toIntOrNull((String) it.next());
                        if (intOrNull2 != null) {
                            arrayList.add(intOrNull2);
                        }
                    }
                }
                objectRef.f160328d = arrayList;
            }
            DealSearchUtils dealSearchUtils = DealSearchUtils.INSTANCE;
            Matcher matcher2 = dealSearchUtils.getNUM_ADULTS().matcher(strQueryParameter3);
            if (matcher2.find()) {
                String strGroup2 = matcher2.group(1);
                iIntValue = (strGroup2 == null || (intOrNull = StringsKt.toIntOrNull(strGroup2)) == null) ? 0 : intOrNull.intValue();
            } else {
                iIntValue = 1;
            }
            Matcher matcher3 = dealSearchUtils.getINFANT_IN_LAP().matcher(strQueryParameter3);
            zM123810e = matcher3.find() ? Intrinsics.m123810e(matcher3.group(1), "Y") : false;
            i14 = iIntValue;
        }
        boolean z14 = zM123810e;
        List listM123527n = (List) objectRef.f160328d;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new DealDestinationParams(strQueryParameter, strQueryParameter2, i14, listM123527n, z14, queryParams);
    }
}
