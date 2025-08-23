package com.expedia.bookings.cookiecleanup;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.ICookieManager;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CookieCleanupManager.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\u00102\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00150\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\u00020\u00102\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00150\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J7\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00142\u001e\u0010\u001c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00150\u00130\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00150\u0013H\u0002¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00150\u0013H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010$*\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u00107R\u0014\u0010<\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u00107¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/cookiecleanup/CookieCleanupManagerImpl;", "Lcom/expedia/bookings/cookiecleanup/CookieCleanupManager;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "persistentCookieManager", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "e3EndpointProviderInterface", "Lcom/expedia/bookings/utils/ICookieManager;", "cookieManager", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "Lxv3/o0;", "ioScope", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/utils/PersistentCookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/utils/ICookieManager;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lxv3/o0;)V", "", "cleanUpSESSID", "()V", "", "", "", "duplicates", "cleanUpSessionRelatedOnly", "(Ljava/util/Map;)V", "cleanUpAllDuplicates", "eventName", "Lkotlin/Function0;", "duplicateCookiesCallback", "logEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "duplicateCookiesMap", "dataForTelemetry", "(Ljava/util/Map;)Ljava/util/Map;", "getDuplicateCookies", "()Ljava/util/Map;", "Lkotlin/Pair;", "toKeyValuePair", "(Ljava/lang/String;)Lkotlin/Pair;", "cleanUpCookieStore", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/utils/ICookieManager;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lxv3/o0;", "", "sessionCookies", "Ljava/util/Set;", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "getGate", "()Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "gate", "", "getShouldCleanupOnlySESSID", "()Z", "shouldCleanupOnlySESSID", "getShouldCleanupSessionRelatedOnly", "shouldCleanupSessionRelatedOnly", "getShouldCleanupAllDuplicated", "shouldCleanupAllDuplicated", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CookieCleanupManagerImpl implements CookieCleanupManager {

    @NotNull
    private static final String ACC_TYPE = "accttype";

    @NotNull
    private static final String AUTH_KEY = "auth_key";

    @NotNull
    private static final String HASESSIONV3 = "HASESSIONV3";

    @NotNull
    private static final String HASESSIONV3_STG = "HASESSIONV3_STG";

    @NotNull
    private static final String HATGC_LOTC = "HATGC_LOTC";

    @NotNull
    private static final String MINFO = "minfo";

    @NotNull
    private static final String SESS_ID = "SESSID";

    @NotNull
    private static final String USER = "user";

    @NotNull
    private final ICookieManager cookieManager;

    @NotNull
    private final EndpointProviderInterface e3EndpointProviderInterface;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private final PersistentCookieManager persistentCookieManager;

    @NotNull
    private final Set<String> sessionCookies;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CookieCleanupManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/cookiecleanup/CookieCleanupManagerImpl$Companion;", "", "<init>", "()V", "SESS_ID", "", "USER", "MINFO", "ACC_TYPE", CookieCleanupManagerImpl.HASESSIONV3, CookieCleanupManagerImpl.HASESSIONV3_STG, "HATGC_LOTC", "AUTH_KEY", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: CookieCleanupManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.cookiecleanup.CookieCleanupManagerImpl$logEvent$1", m123675f = "CookieCleanupManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.cookiecleanup.CookieCleanupManagerImpl$logEvent$1 */
    public static final class C107031 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Map<String, List<String>>> $duplicateCookiesCallback;
        final /* synthetic */ String $eventName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C107031(Function0<? extends Map<String, ? extends List<String>>> function0, String str, Continuation<? super C107031> continuation) {
            super(2, continuation);
            this.$duplicateCookiesCallback = function0;
            this.$eventName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CookieCleanupManagerImpl.this.new C107031(this.$duplicateCookiesCallback, this.$eventName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            SystemEventLogger.DefaultImpls.log$default(CookieCleanupManagerImpl.this.logger, new CookieStoreCleanupEvent(null, 1, null), C41077t.m123598r(CookieCleanupManagerImpl.this.dataForTelemetry(this.$duplicateCookiesCallback.invoke()), TuplesKt.m122991a("event", this.$eventName)), null, 4, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C107031) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CookieCleanupManagerImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull PersistentCookieManager persistentCookieManager, @NotNull EndpointProviderInterface e3EndpointProviderInterface, @NotNull ICookieManager cookieManager, @NotNull SystemEventLogger logger, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(persistentCookieManager, "persistentCookieManager");
        Intrinsics.checkNotNullParameter(e3EndpointProviderInterface, "e3EndpointProviderInterface");
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.tnLEvaluator = tnLEvaluator;
        this.persistentCookieManager = persistentCookieManager;
        this.e3EndpointProviderInterface = e3EndpointProviderInterface;
        this.cookieManager = cookieManager;
        this.logger = logger;
        this.ioScope = ioScope;
        this.sessionCookies = C41081x.m123634j("EG_SESSIONTOKEN", SESS_ID, "user", MINFO, ACC_TYPE, HASESSIONV3, HASESSIONV3_STG, "HATGC_LOTC", AUTH_KEY);
    }

    private final void cleanUpAllDuplicates(Map<String, ? extends List<String>> duplicates) {
        Iterator<Map.Entry<String, ? extends List<String>>> it = duplicates.entrySet().iterator();
        while (it.hasNext()) {
            this.persistentCookieManager.removeCookieForGivenEndpoint(this.e3EndpointProviderInterface.getE3EndpointUrl(), it.next().getKey());
        }
    }

    private final void cleanUpSESSID() {
        this.persistentCookieManager.removeCookieForGivenEndpoint(this.e3EndpointProviderInterface.getE3EndpointUrl(), SESS_ID);
    }

    private final void cleanUpSessionRelatedOnly(Map<String, ? extends List<String>> duplicates) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends List<String>> entry : duplicates.entrySet()) {
            if (this.sessionCookies.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            this.persistentCookieManager.removeCookieForGivenEndpoint(this.e3EndpointProviderInterface.getE3EndpointUrl(), (String) ((Map.Entry) it.next()).getKey());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> dataForTelemetry(Map<String, ? extends List<String>> duplicateCookiesMap) {
        ArrayList arrayList = new ArrayList(duplicateCookiesMap.size());
        for (Map.Entry<String, ? extends List<String>> entry : duplicateCookiesMap.entrySet()) {
            arrayList.add(TuplesKt.m122991a(entry.getKey(), CollectionsKt.m123302E0(entry.getValue(), null, "[", "]", 0, null, null, 57, null)));
        }
        return C41077t.m123602v(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, List<String>> getDuplicateCookies() {
        String cookie = this.cookieManager.getCookie(this.e3EndpointProviderInterface.getE3EndpointUrl());
        List listSplit$default = cookie != null ? StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, null) : null;
        if (listSplit$default == null) {
            listSplit$default = C41063f.m123527n();
        }
        ArrayList<Pair> arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Pair<String, String> keyValuePair = toKeyValuePair((String) it.next());
            if (keyValuePair != null) {
                arrayList.add(keyValuePair);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            String str = (String) pair.m122970e();
            Object arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add(C41407m.m130429H1((String) pair.m122971f(), 20));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Collection) entry.getValue()).size() > 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    private final EvaluationData getGate() {
        return this.tnLEvaluator.evaluateAndLog(TnLMVTValue.CLEANUP_SESSION_RELATED_DUPLICATE_COOKIES.getExperimentId());
    }

    private final boolean getShouldCleanupAllDuplicated() {
        return EvaluationDataExtensionsKt.isVariantThree(getGate());
    }

    private final boolean getShouldCleanupOnlySESSID() {
        return EvaluationDataExtensionsKt.isVariantOne(getGate());
    }

    private final boolean getShouldCleanupSessionRelatedOnly() {
        return EvaluationDataExtensionsKt.isVariantTwo(getGate());
    }

    private final void logEvent(String eventName, Function0<? extends Map<String, ? extends List<String>>> duplicateCookiesCallback) {
        C84086k.m264625d(this.ioScope, null, null, new C107031(duplicateCookiesCallback, eventName, null), 3, null);
    }

    private final Pair<String, String> toKeyValuePair(String str) {
        List listSplit$default = StringsKt.split$default(str, new String[]{"="}, false, 2, 2, null);
        String str2 = (String) CollectionsKt.m123365x0(listSplit$default, 0);
        String string = str2 != null ? StringsKt.m130352t1(str2).toString() : null;
        String str3 = (String) CollectionsKt.m123365x0(listSplit$default, 1);
        String string2 = str3 != null ? StringsKt.m130352t1(str3).toString() : null;
        if (string == null || StringsKt.m130339n0(string) || string2 == null || StringsKt.m130339n0(string2)) {
            return null;
        }
        return TuplesKt.m122991a(string, string2);
    }

    @Override // com.expedia.bookings.cookiecleanup.CookieCleanupManager
    public void cleanUpCookieStore() {
        if (EvaluationDataExtensionsKt.isControl(getGate())) {
            return;
        }
        final Map<String, List<String>> duplicateCookies = getDuplicateCookies();
        if (duplicateCookies.isEmpty()) {
            return;
        }
        if (getShouldCleanupOnlySESSID()) {
            logEvent("CLEANUP_START", new Function0() { // from class: com.expedia.bookings.cookiecleanup.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CookieCleanupManagerImpl.cleanUpCookieStore$lambda$6$lambda$0(duplicateCookies);
                }
            });
            cleanUpSESSID();
            logEvent("CLEANUP_FINISH_SESSID", new Function0() { // from class: com.expedia.bookings.cookiecleanup.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f48209d.getDuplicateCookies();
                }
            });
        }
        if (getShouldCleanupSessionRelatedOnly()) {
            logEvent("CLEANUP_START", new Function0() { // from class: com.expedia.bookings.cookiecleanup.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CookieCleanupManagerImpl.cleanUpCookieStore$lambda$6$lambda$2(duplicateCookies);
                }
            });
            cleanUpSessionRelatedOnly(duplicateCookies);
            logEvent("CLEANUP_FINISH_USER_SESSION_ONLY", new Function0() { // from class: com.expedia.bookings.cookiecleanup.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f48211d.getDuplicateCookies();
                }
            });
        }
        if (getShouldCleanupAllDuplicated()) {
            logEvent("CLEANUP_START", new Function0() { // from class: com.expedia.bookings.cookiecleanup.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CookieCleanupManagerImpl.cleanUpCookieStore$lambda$6$lambda$4(duplicateCookies);
                }
            });
            cleanUpAllDuplicates(duplicateCookies);
            logEvent("CLEANUP_FINISH_ALL", new Function0() { // from class: com.expedia.bookings.cookiecleanup.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f48213d.getDuplicateCookies();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map cleanUpCookieStore$lambda$6$lambda$0(Map map) {
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map cleanUpCookieStore$lambda$6$lambda$2(Map map) {
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map cleanUpCookieStore$lambda$6$lambda$4(Map map) {
        return map;
    }
}
