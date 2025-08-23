package com.expedia.bookings.deeplink;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.extensions.StringExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsMetaDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\bH\u0002J0\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/FlightsMetaDeepLinkParser;", "", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Lcom/expedia/bookings/features/FeatureSource;)V", "knownParamsMap", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "initKnownParams", "", "parseFlightMetaDeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "data", "Lokhttp3/HttpUrl;", "shouldOpenWebView", "", "setJourneyCriteria", "flightsMetaDeepLink", "Lcom/expedia/bookings/deeplink/FlightsMetaDeepLink;", "getTripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripString", "splitAndMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "value", "getTravelerDetails", "getCabinClass", "cabinCode", "", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightsMetaDeepLinkParser {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final HashSet<String> knownParamsMap;

    /* compiled from: FlightsMetaDeepLinkParser.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/FlightsMetaDeepLinkParser$Companion;", "", "<init>", "()V", "getQueryParams", "", "Lkotlin/Pair;", "", "data", "Lokhttp3/HttpUrl;", "knownParamsMap", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Pair<String, String>> getQueryParams(@NotNull HttpUrl data, @NotNull Set<String> knownParamsMap) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(knownParamsMap, "knownParamsMap");
            IntRange intRangeM123966D = C41123b.m123966D(0, data.querySize());
            ArrayList arrayList = new ArrayList();
            for (Integer num : intRangeM123966D) {
                if (!knownParamsMap.contains(data.queryParameterName(num.intValue()))) {
                    arrayList.add(num);
                }
            }
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                String strQueryParameterName = data.queryParameterName(iIntValue);
                String strQueryParameterValue = data.queryParameterValue(iIntValue);
                if (strQueryParameterValue == null) {
                    strQueryParameterValue = "";
                }
                arrayList2.add(new Pair(strQueryParameterName, strQueryParameterValue));
            }
            return arrayList2;
        }

        private Companion() {
        }
    }

    /* compiled from: FlightsMetaDeepLinkParser.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightSearchParams.TripType.values().length];
            try {
                iArr[FlightSearchParams.TripType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightSearchParams.TripType.RETURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlightSearchParams.TripType.MULTI_DEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FlightsMetaDeepLinkParser(@NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.featureSource = featureSource;
        this.knownParamsMap = new HashSet<>();
    }

    private final String getCabinClass(int cabinCode) {
        return cabinCode != 1 ? cabinCode != 2 ? (cabinCode == 3 || cabinCode != 5) ? "coach" : "premium coach" : "business" : "first";
    }

    private final void getTravelerDetails(HttpUrl data, FlightsMetaDeepLink flightsMetaDeepLink) {
        List<Integer> listM123527n;
        List listS0;
        String strQueryParameter = data.queryParameter("cadt");
        int i14 = strQueryParameter != null ? Integer.parseInt(strQueryParameter) : 0;
        String strQueryParameter2 = data.queryParameter("csen");
        int i15 = i14 + (strQueryParameter2 != null ? Integer.parseInt(strQueryParameter2) : 0);
        String strQueryParameter3 = data.queryParameter("filp");
        if (strQueryParameter3 == null) {
            strQueryParameter3 = "";
        }
        boolean zM123810e = Intrinsics.m123810e(strQueryParameter3, "Y");
        String strQueryParameter4 = data.queryParameter("ages");
        if (strQueryParameter4 == null || (listS0 = StringsKt.m130298S0(strQueryParameter4, new char[]{'|'}, false, 0, 6, null)) == null) {
            listM123527n = null;
        } else {
            List list = listS0;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
        }
        flightsMetaDeepLink.setNumAdults(i15);
        flightsMetaDeepLink.setInfantSeatingInLap(zM123810e);
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        flightsMetaDeepLink.setChildren(listM123527n);
    }

    private final FlightSearchParams.TripType getTripType(String tripString) {
        int iHashCode = tripString.hashCode();
        if (iHashCode == -1959088439) {
            if (tripString.equals("ONEWAY")) {
                return FlightSearchParams.TripType.ONE_WAY;
            }
            return null;
        }
        if (iHashCode == -1512456557) {
            if (tripString.equals("ROUNDTRIP")) {
                return FlightSearchParams.TripType.RETURN;
            }
            return null;
        }
        if (iHashCode == 1488705502 && tripString.equals("MULTIPLEDESTINATION")) {
            return FlightSearchParams.TripType.MULTI_DEST;
        }
        return null;
    }

    private final void initKnownParams() {
        this.knownParamsMap.add("tytr");
        this.knownParamsMap.add("ddte");
        this.knownParamsMap.add("dcty");
        this.knownParamsMap.add("acty");
        this.knownParamsMap.add("adte");
        this.knownParamsMap.add("cadt");
        this.knownParamsMap.add("csen");
        this.knownParamsMap.add("filp");
        this.knownParamsMap.add("ages");
        this.knownParamsMap.add("ccls");
        this.knownParamsMap.add(AppsFlyerConstants.PRICE);
        this.knownParamsMap.add("ccyc");
        this.knownParamsMap.add("piid");
        this.knownParamsMap.add("paandi");
        this.knownParamsMap.add("cchl");
        this.knownParamsMap.add("rfft");
    }

    private final void setJourneyCriteria(HttpUrl data, FlightsMetaDeepLink flightsMetaDeepLink) {
        if (data.queryParameter("ddte") == null || data.queryParameter("dcty") == null || data.queryParameter("acty") == null) {
            return;
        }
        String strQueryParameter = data.queryParameter("ddte");
        Intrinsics.m123812g(strQueryParameter);
        HashMap<String, String> mapSplitAndMap = splitAndMap(strQueryParameter);
        String strQueryParameter2 = data.queryParameter("adte");
        Intrinsics.m123812g(strQueryParameter2);
        HashMap<String, String> mapSplitAndMap2 = splitAndMap(strQueryParameter2);
        String strQueryParameter3 = data.queryParameter("dcty");
        Intrinsics.m123812g(strQueryParameter3);
        HashMap<String, String> mapSplitAndMap3 = splitAndMap(strQueryParameter3);
        String strQueryParameter4 = data.queryParameter("acty");
        Intrinsics.m123812g(strQueryParameter4);
        HashMap<String, String> mapSplitAndMap4 = splitAndMap(strQueryParameter4);
        ArrayList arrayList = new ArrayList();
        for (int i14 = 1; i14 < 6; i14++) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.getDefault(), "L%d", Arrays.copyOf(new Object[]{Integer.valueOf(i14)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Intrinsics.m123812g(mapSplitAndMap3);
            if (!mapSplitAndMap3.containsKey(str)) {
                break;
            }
            Intrinsics.m123812g(mapSplitAndMap);
            if (!mapSplitAndMap.containsKey(str)) {
                break;
            }
            Intrinsics.m123812g(mapSplitAndMap4);
            if (!mapSplitAndMap4.containsKey(str)) {
                break;
            }
            Intrinsics.m123812g(mapSplitAndMap2);
            if (!mapSplitAndMap2.containsKey(str)) {
                break;
            }
            if (i14 == 1) {
                flightsMetaDeepLink.setOrigin(mapSplitAndMap3.get(str));
                flightsMetaDeepLink.setDestination(mapSplitAndMap4.get(str));
                String str2 = mapSplitAndMap.get(str);
                flightsMetaDeepLink.setDepartureDate(str2 != null ? StringExtensionsKt.toLocalDate$default(str2, null, 1, null) : null);
                String str3 = mapSplitAndMap2.get(str);
                flightsMetaDeepLink.setReturnDate(str3 != null ? StringExtensionsKt.toLocalDate$default(str3, null, 1, null) : null);
            }
            String str4 = mapSplitAndMap3.get(str);
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            Pair pairM122991a = TuplesKt.m122991a("origin", str4);
            String str6 = mapSplitAndMap4.get(str);
            if (str6 == null) {
                str6 = "";
            }
            Pair pairM122991a2 = TuplesKt.m122991a("destination", str6);
            String str7 = mapSplitAndMap.get(str);
            if (str7 != null) {
                str5 = str7;
            }
            arrayList.add(C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("departureDate", str5)));
        }
        flightsMetaDeepLink.setTrips(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean shouldOpenWebView(okhttp3.HttpUrl r4) {
        /*
            r3 = this;
            java.lang.String r0 = "ptyp"
            java.lang.String r0 = r4.queryParameter(r0)
            java.lang.String r1 = "air"
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r1)
            r1 = 1
            if (r0 == 0) goto L51
            java.lang.String r0 = "packageType"
            java.lang.String r0 = r4.queryParameter(r0)
            if (r0 == 0) goto L18
            goto L51
        L18:
            java.lang.String r0 = "tytr"
            java.lang.String r4 = r4.queryParameter(r0)
            if (r4 == 0) goto L39
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r2 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.String r4 = r4.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            if (r4 == 0) goto L39
            com.expedia.bookings.data.flights.FlightSearchParams$TripType r3 = r3.getTripType(r4)
            goto L3a
        L39:
            r3 = 0
        L3a:
            if (r3 != 0) goto L3e
            r3 = -1
            goto L46
        L3e:
            int[] r4 = com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
        L46:
            if (r3 == r1) goto L4f
            r4 = 2
            if (r3 == r4) goto L4f
            r4 = 3
            if (r3 == r4) goto L4f
            return r1
        L4f:
            r3 = 0
            return r3
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser.shouldOpenWebView(okhttp3.HttpUrl):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, String> splitAndMap(String value) {
        HashMap<String, String> map = new HashMap<>();
        Iterator it = StringsKt.m130298S0(value, new char[]{'|'}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            List listS0 = StringsKt.m130298S0((String) it.next(), new char[]{':'}, false, 0, 6, null);
            if (listS0.size() == 2) {
                map.put(listS0.get(0), listS0.get(1));
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.bookings.deeplink.DeepLink parseFlightMetaDeepLink(@org.jetbrains.annotations.NotNull okhttp3.HttpUrl r6) {
        /*
            r5 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.expedia.bookings.deeplink.FlightsMetaDeepLink r0 = new com.expedia.bookings.deeplink.FlightsMetaDeepLink
            r0.<init>()
            boolean r1 = r5.shouldOpenWebView(r6)
            r2 = 0
            if (r1 == 0) goto L1c
            com.expedia.bookings.deeplink.WebDeepLink r5 = new com.expedia.bookings.deeplink.WebDeepLink
            java.lang.String r6 = r6.getUrl()
            r0 = 2
            r5.<init>(r6, r2, r0, r2)
            return r5
        L1c:
            r5.initKnownParams()
            java.lang.String r1 = "tytr"
            java.lang.String r1 = r6.queryParameter(r1)
            if (r1 == 0) goto L40
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r4 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            java.lang.String r1 = r1.toUpperCase(r3)
            java.lang.String r3 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            if (r1 == 0) goto L40
            com.expedia.bookings.data.flights.FlightSearchParams$TripType r1 = r5.getTripType(r1)
            goto L41
        L40:
            r1 = r2
        L41:
            r0.setTripType(r1)
            r5.setJourneyCriteria(r6, r0)
            java.lang.String r1 = "ccls"
            java.lang.String r1 = r6.queryParameter(r1)
            if (r1 != 0) goto L51
            java.lang.String r1 = "3"
        L51:
            int r1 = java.lang.Integer.parseInt(r1)
            java.lang.String r1 = r5.getCabinClass(r1)
            r0.setCabinClass(r1)
            java.lang.String r1 = "price"
            java.lang.String r1 = r6.queryParameter(r1)
            if (r1 == 0) goto L6c
            float r1 = java.lang.Float.parseFloat(r1)
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
        L6c:
            r0.setPrice(r2)
            java.lang.String r1 = "ccyc"
            java.lang.String r1 = r6.queryParameter(r1)
            r0.setCurrency(r1)
            java.lang.String r1 = "piid"
            java.lang.String r2 = r6.queryParameter(r1)
            r0.setJourneyIdentifier(r2)
            java.lang.String r1 = r6.queryParameter(r1)
            r0.setPiid(r1)
            r5.getTravelerDetails(r6, r0)
            com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser$Companion r1 = com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser.INSTANCE
            java.util.HashSet<java.lang.String> r5 = r5.knownParamsMap
            java.util.List r5 = r1.getQueryParams(r6, r5)
            r0.setQueryParams(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser.parseFlightMetaDeepLink(okhttp3.HttpUrl):com.expedia.bookings.deeplink.DeepLink");
    }
}
