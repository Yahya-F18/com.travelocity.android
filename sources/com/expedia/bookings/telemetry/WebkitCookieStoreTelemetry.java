package com.expedia.bookings.telemetry;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.ICookieManager;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: WebkitCookieStoreTelemetry.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e*\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00100\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR&\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00100\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/telemetry/WebkitCookieStoreTelemetry;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/utils/ICookieManager;", "cookieManager", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lxv3/o0;", "ioScope", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/utils/ICookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lxv3/o0;)V", "", "", "", "dataForTelemetry", "(Ljava/util/Map;)Ljava/util/Map;", "", "log", "()V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/utils/ICookieManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lxv3/o0;", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "getGate", "()Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "gate", "getDuplicatedCookies", "()Ljava/util/Map;", "duplicatedCookies", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class WebkitCookieStoreTelemetry {
    public static final int $stable = 8;

    @NotNull
    private final ICookieManager cookieManager;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: WebkitCookieStoreTelemetry.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.telemetry.WebkitCookieStoreTelemetry$log$1", m123675f = "WebkitCookieStoreTelemetry.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.telemetry.WebkitCookieStoreTelemetry$log$1 */
    public static final class C127581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C127581(Continuation<? super C127581> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebkitCookieStoreTelemetry.this.new C127581(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (EvaluationDataExtensionsKt.isVariantOne(WebkitCookieStoreTelemetry.this.getGate())) {
                Map duplicatedCookies = WebkitCookieStoreTelemetry.this.getDuplicatedCookies();
                WebkitCookieStoreTelemetry webkitCookieStoreTelemetry = WebkitCookieStoreTelemetry.this;
                if (!duplicatedCookies.isEmpty()) {
                    SystemEventLogger.DefaultImpls.log$default(webkitCookieStoreTelemetry.systemEventLogger, new SystemEvent() { // from class: com.expedia.bookings.telemetry.WebkitCookieStoreTelemetry$log$1$1$1
                        private final SystemEventLogLevel level = SystemEventLogLevel.WARN;
                        private final String name = "WebkitCookieStoreTelemetry";

                        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
                        public SystemEventLogLevel getLevel() {
                            return this.level;
                        }

                        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
                        public String getName() {
                            return this.name;
                        }
                    }, webkitCookieStoreTelemetry.dataForTelemetry(duplicatedCookies), null, 4, null);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C127581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public WebkitCookieStoreTelemetry(@NotNull TnLEvaluator tnLEvaluator, @NotNull SystemEventLogger systemEventLogger, @NotNull ICookieManager cookieManager, @NotNull EndpointProviderInterface endpointProvider, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.tnLEvaluator = tnLEvaluator;
        this.systemEventLogger = systemEventLogger;
        this.cookieManager = cookieManager;
        this.endpointProvider = endpointProvider;
        this.ioScope = ioScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> dataForTelemetry(Map<String, ? extends List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
            arrayList.add(TuplesKt.m122991a(entry.getKey(), CollectionsKt.m123302E0(entry.getValue(), null, "[", "]", 0, null, null, 57, null)));
        }
        return C41077t.m123602v(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, List<String>> getDuplicatedCookies() {
        String cookie = this.cookieManager.getCookie(this.endpointProvider.getE3EndpointUrl());
        List listSplit$default = cookie != null ? StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, null) : null;
        if (listSplit$default == null) {
            listSplit$default = C41063f.m123527n();
        }
        ArrayList<Pair> arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Pair keyValuePair = WebkitCookieStoreTelemetryKt.toKeyValuePair((String) it.next());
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

    /* JADX INFO: Access modifiers changed from: private */
    public final EvaluationData getGate() {
        return this.tnLEvaluator.evaluate(TnLMVTValue.LOG_WEBKIT_COOKIE_STORE_STATE.getExperimentId());
    }

    public final void log() {
        C84086k.m264625d(this.ioScope, null, null, new C127581(null), 3, null);
    }
}
