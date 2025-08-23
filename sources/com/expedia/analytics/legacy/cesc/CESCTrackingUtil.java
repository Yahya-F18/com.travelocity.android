package com.expedia.analytics.legacy.cesc;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateRangeUtils;
import com.expedia.bookings.utils.PersistentCookieManager;
import cu3.C20691b;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41079v;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Days;

/* compiled from: CESCTrackingUtil.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\"\u0010\u001e\u001a\u00020\u00192\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u001c\u001a\u00020\u001dJ|\u0010 \u001a\u00020\u00192B\u0010!\u001a>\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00120\"j\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012`#2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u001e\u0010$\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u00120\u0016H\u0002Jl\u0010%\u001a\u00020\u00192B\u0010!\u001a>\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00120\"j\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012`#2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002Jt\u0010(\u001a\u00020\u00192B\u0010!\u001a>\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00120\"j\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012`#2\u001e\u0010$\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u00120\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J|\u0010)\u001a\u00020\u00192B\u0010!\u001a>\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00120\"j\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012`#2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u001e\u0010$\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u00120\u0016H\u0002J*\u0010*\u001a\u00020+2\u0018\u0010,\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00122\u0006\u0010-\u001a\u00020\u001dH\u0002J*\u0010.\u001a\u00020+2\u0018\u0010,\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00122\u0006\u0010-\u001a\u00020\u001dH\u0002J@\u0010/\u001a\u00020\u00192\u001e\u0010$\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u00120\u00162\u0006\u0010&\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0017H\u0002J\n\u00102\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u00103\u001a\u0004\u0018\u00010\u0010J\b\u00104\u001a\u0004\u0018\u00010\u0010J\u0006\u00105\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u00120\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, m122960d2 = {"Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;", "", "persistenceProvider", "Lcom/expedia/analytics/legacy/cesc/CESCPersistenceProvider;", "cookieManager", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "matchHandler", "Lcom/expedia/analytics/legacy/cesc/MatchHandler;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/analytics/legacy/cesc/CESCPersistenceProvider;Lcom/expedia/bookings/utils/PersistentCookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/analytics/legacy/cesc/MatchHandler;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "cidMap", "", "", "lidDtlMap", "Lkotlin/Pair;", "cescEvarMap", "", "tempCescCookies", "", "", "setEvars", "", "s", "Lcom/expedia/analytics/legacy/AppAnalytics;", "dateNow", "Lorg/joda/time/DateTime;", "storeMarketingCode", "deepLinkMap", "setCidEvars", "allData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "valueToSaveMap", "setLidOrDtlEvar", SharedPrefsCESCPersistenceProvider.sharedPrefAndHashMapName, "evarNum", "setMatchCodes", "setPushCid", "shouldTrackVisitLength", "", "cescStoredData", "dateTime", "shouldTrackThirtyDaysLength", "saveTrackVisitLengthData", "evarValue", "dateNowMillis", "generateSerializedCookieString", "getMarketingCode", "getSearchEngineMarketingCode", "setMatchValueToCescCookieAppOpenManually", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CESCTrackingUtil {

    @NotNull
    private final Map<String, Integer> cescEvarMap;

    @NotNull
    private final Map<String, String> cidMap;

    @NotNull
    private final PersistentCookieManager cookieManager;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final Map<String, Pair<String, String>> lidDtlMap;

    @NotNull
    private final MatchHandler matchHandler;

    @NotNull
    private final CESCPersistenceProvider persistenceProvider;

    @NotNull
    private Map<String, Pair<String, Long>> tempCescCookies;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CESCTrackingUtil(@NotNull CESCPersistenceProvider persistenceProvider, @NotNull PersistentCookieManager cookieManager, @NotNull EndpointProviderInterface endpointProvider, @NotNull MatchHandler matchHandler, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(matchHandler, "matchHandler");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.persistenceProvider = persistenceProvider;
        this.cookieManager = cookieManager;
        this.endpointProvider = endpointProvider;
        this.matchHandler = matchHandler;
        this.tnLEvaluator = tnLEvaluator;
        this.cidMap = C41077t.m123594n(TuplesKt.m122991a("affcid", "AFF"), TuplesKt.m122991a("brandcid", "Brand"), TuplesKt.m122991a("emlcid", "EML"), TuplesKt.m122991a("icmcid", "ICM"), TuplesKt.m122991a(Constants.AFFILIATE_MDPCID_PARAM, "MDP"), TuplesKt.m122991a("olacid", "OLA"), TuplesKt.m122991a("semcid", "SEM"), TuplesKt.m122991a("seocid", "SEO"));
        this.lidDtlMap = C41077t.m123594n(TuplesKt.m122991a("affcid", new Pair("afflid", "aff")), TuplesKt.m122991a("emlcid", new Pair("emldtl", "eml")), TuplesKt.m122991a("icmcid", new Pair("icmdtl", "icm")), TuplesKt.m122991a(Constants.AFFILIATE_MDPCID_PARAM, new Pair("mdpdtl", "dps")), TuplesKt.m122991a("olacid", new Pair("oladtl", "ola")), TuplesKt.m122991a("semcid", new Pair("kword", "sem")));
        this.cescEvarMap = C41077t.m123594n(TuplesKt.m122991a("aff", 16), TuplesKt.m122991a("eml", 13), TuplesKt.m122991a("icm", 21), TuplesKt.m122991a("dps", 14), TuplesKt.m122991a("ola", 19), TuplesKt.m122991a("semdtl", 36), TuplesKt.m122991a("sem", 15), TuplesKt.m122991a("gclid", 26));
        this.tempCescCookies = new LinkedHashMap();
    }

    private final String generateSerializedCookieString() {
        Map allStoredData = this.tempCescCookies;
        if (allStoredData.isEmpty()) {
            allStoredData = this.persistenceProvider.getAllStoredData();
        }
        if (allStoredData.isEmpty()) {
            return null;
        }
        List listM123624D = C41079v.m123624D(allStoredData);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM123624D) {
            Pair pair = (Pair) obj;
            if (((Pair) pair.m122971f()).m122970e() != null && ((Pair) pair.m122971f()).m122971f() != null) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123302E0(CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.analytics.legacy.cesc.CESCTrackingUtil$generateSerializedCookieString$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d((String) ((Pair) t14).m122970e(), (String) ((Pair) t15).m122970e());
            }
        }), ",", "{", "}", 0, null, new Function1() { // from class: i53.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return CESCTrackingUtil.generateSerializedCookieString$lambda$14((Pair) obj2);
            }
        }, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateSerializedCookieString$lambda$14(Pair cescData) {
        Intrinsics.checkNotNullParameter(cescData, "cescData");
        return "\"" + cescData.m122970e() + "\":[\"" + ((Pair) cescData.m122971f()).m122970e() + "\"," + ((Pair) cescData.m122971f()).m122971f() + "]";
    }

    private final void saveTrackVisitLengthData(Map<String, Pair<String, Long>> valueToSaveMap, String cesc, String evarValue, long dateNowMillis) {
        valueToSaveMap.put(cesc, new Pair<>(evarValue, Long.valueOf(dateNowMillis)));
    }

    private final void setCidEvars(HashMap<String, Pair<String, Long>> allData, DateTime dateNow, AppAnalytics s14, Map<String, Pair<String, Long>> valueToSaveMap) {
        String strM122970e;
        String strM122970e2;
        Pair<String, Long> pair = allData.get("cidVisit");
        Pair<String, Long> pair2 = allData.get("cid");
        if (!shouldTrackVisitLength(pair, dateNow)) {
            if (!shouldTrackThirtyDaysLength(pair2, dateNow) || pair2 == null || (strM122970e = pair2.m122970e()) == null) {
                return;
            }
            s14.setEvar(10, strM122970e);
            return;
        }
        if (pair == null || (strM122970e2 = pair.m122970e()) == null) {
            return;
        }
        s14.setEvar(0, strM122970e2);
        s14.setEvar(10, strM122970e2);
        saveTrackVisitLengthData(valueToSaveMap, "cidVisit", strM122970e2, dateNow.getMillis());
    }

    private final void setLidOrDtlEvar(HashMap<String, Pair<String, Long>> allData, String cesc, int evarNum, DateTime dateNow, AppAnalytics s14) {
        Pair<String, Long> pair = allData.get(cesc);
        if (shouldTrackThirtyDaysLength(pair, dateNow)) {
            s14.setEvar(evarNum, pair != null ? pair.m122970e() : null);
        }
    }

    private final void setMatchCodes(HashMap<String, Pair<String, Long>> allData, Map<String, Pair<String, Long>> valueToSaveMap, DateTime dateNow) {
        if (allData.isEmpty()) {
            this.matchHandler.generateMATCHData(valueToSaveMap, dateNow);
        } else {
            this.matchHandler.updateDatesMatchCodes(valueToSaveMap, allData);
        }
    }

    private final void setPushCid(HashMap<String, Pair<String, Long>> allData, DateTime dateNow, AppAnalytics s14, Map<String, Pair<String, Long>> valueToSaveMap) {
        String strM122970e;
        Pair<String, Long> pair = allData.get("push");
        if (!shouldTrackVisitLength(pair, dateNow) || pair == null || (strM122970e = pair.m122970e()) == null) {
            return;
        }
        s14.setEvar(11, strM122970e);
        saveTrackVisitLengthData(valueToSaveMap, "push", strM122970e, dateNow.getMillis());
    }

    private final boolean shouldTrackThirtyDaysLength(Pair<String, Long> cescStoredData, DateTime dateTime) {
        Long lM122971f;
        return (cescStoredData == null || (lM122971f = cescStoredData.m122971f()) == null || Days.daysBetween(new DateTime(lM122971f.longValue()), dateTime).getDays() > 30) ? false : true;
    }

    private final boolean shouldTrackVisitLength(Pair<String, Long> cescStoredData, DateTime dateTime) {
        Long lM122971f;
        return (cescStoredData == null || (lM122971f = cescStoredData.m122971f()) == null || DateRangeUtils.getMinutesBetween(new DateTime(lM122971f.longValue()), dateTime) > 30) ? false : true;
    }

    public final String getMarketingCode() {
        Pair<String, Long> pair = this.persistenceProvider.getAllStoredData().get("cid");
        if (pair != null) {
            return pair.m122970e();
        }
        return null;
    }

    public final String getSearchEngineMarketingCode() {
        Pair<String, Long> pair = this.persistenceProvider.getAllStoredData().get("sem");
        if (pair != null) {
            return pair.m122970e();
        }
        return null;
    }

    public final void setEvars(@NotNull AppAnalytics s14, @NotNull DateTime dateNow) {
        Intrinsics.checkNotNullParameter(s14, "s");
        Intrinsics.checkNotNullParameter(dateNow, "dateNow");
        HashMap<String, Pair<String, Long>> allStoredData = this.persistenceProvider.getAllStoredData();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        setCidEvars(allStoredData, dateNow, s14, linkedHashMap);
        for (Map.Entry<String, Integer> entry : this.cescEvarMap.entrySet()) {
            setLidOrDtlEvar(allStoredData, entry.getKey(), entry.getValue().intValue(), dateNow, s14);
        }
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.MATCH_SUPPORT_CESC_COOKIE, false, 2, null)) {
            setMatchCodes(allStoredData, linkedHashMap, dateNow);
        }
        setPushCid(allStoredData, dateNow, s14, linkedHashMap);
        this.persistenceProvider.put(linkedHashMap);
    }

    public final void setMatchValueToCescCookieAppOpenManually() throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.matchHandler.updateMatchCodesAppOpenManually(this.persistenceProvider.getAllStoredData(), linkedHashMap);
        this.persistenceProvider.put(linkedHashMap);
        String strGenerateSerializedCookieString = generateSerializedCookieString();
        if (strGenerateSerializedCookieString != null) {
            URI uri = new URI(this.endpointProvider.getE3EndpointUrl());
            Cookie.Builder builderName = new Cookie.Builder().name(SharedPrefsCESCPersistenceProvider.sharedPrefAndHashMapName);
            String strEncode = URLEncoder.encode(strGenerateSerializedCookieString, StandardCharsets.UTF_8.toString());
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            this.cookieManager.put(uri, C41076s.m123584f(TuplesKt.m122991a("Set-Cookie", C41062e.m123518e(builderName.value(strEncode).domain(this.endpointProvider.getDomainUrl()).expiresAt(DateTime.now().plusDays(30).getMillis()).build().toString()))));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void storeMarketingCode(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r21, @org.jetbrains.annotations.NotNull org.joda.time.DateTime r22) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.analytics.legacy.cesc.CESCTrackingUtil.storeMarketingCode(java.util.Map, org.joda.time.DateTime):void");
    }
}
