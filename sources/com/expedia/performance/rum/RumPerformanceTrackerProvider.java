package com.expedia.performance.rum;

import af0.C0755b;
import android.webkit.WebView;
import androidx.collection.C1738a0;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.performance.rum.listener.RumPerformanceEventContext;
import com.expedia.performance.rum.listener.RumPerformanceEventListener;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.utils.EgCoreToDatadogTypeConverterKt;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.performance.rum.utils.RumPerformanceTrackerWarnLoggerEvent;
import com.expedia.performance.rum.validation.RumPerformanceState;
import com.expedia.performance.rum.validation.ViewTimeline;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import li0.C44030a;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import tj0.AbstractC72649h;
import tj0.AbstractC72660o;
import tj0.C72655k;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.EnumC72665t;
import tj0.EnumC72668w;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewStop;
import tj0.ViewUnload;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84091l0;
import xv3.InterfaceC84103o0;
import zg0.C87222a;

/* compiled from: RumPerformanceTrackerProvider.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 j2\u00020\u0001:\u0001jBY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J#\u0010(\u001a\u00020\u00172\n\b\u0002\u0010*\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010+J\u0017\u0010,\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b,\u0010\u0019J!\u00100\u001a\u00020\u00172\u0006\u0010-\u001a\u00020&2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J-\u00105\u001a\u00020\u00172\u0006\u00102\u001a\u00020&2\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010.03H\u0017¢\u0006\u0004\b5\u00106J5\u00109\u001a\u00020\u00172\u0006\u00108\u001a\u0002072\u0006\u00102\u001a\u00020&2\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010.03H\u0017¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&032\u0006\u0010;\u001a\u00020&H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00172\u0006\u0010-\u001a\u00020&H\u0016¢\u0006\u0004\b>\u0010?J5\u0010A\u001a\u00020\u00172\u0006\u0010@\u001a\u00020&2\u0006\u0010*\u001a\u00020&2\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010.03H\u0017¢\u0006\u0004\bA\u0010BJ-\u0010C\u001a\u00020\u00172\u0006\u0010@\u001a\u00020&2\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010.03H\u0017¢\u0006\u0004\bC\u00106J\u0017\u0010F\u001a\u00020\u00172\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJK\u0010,\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020H2\u0006\u0010I\u001a\u00020&2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010.032\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010.03H\u0017¢\u0006\u0004\b,\u0010KJ \u0010N\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0081@¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010PR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010RR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010SR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010TR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010UR#\u0010[\u001a\n V*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020 0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR,\u0010d\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001a0c8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bd\u0010e\u0012\u0004\bh\u0010i\u001a\u0004\bf\u0010g¨\u0006k"}, m122960d2 = {"Lcom/expedia/performance/rum/RumPerformanceTrackerProvider;", "Ltj0/c0;", "Lxv3/k0;", "coroutineDispatcher", "Lxv3/l0;", "coroutineExceptionHandler", "", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "listeners", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLoggerLazy", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "", "timelinesCacheSize", "eventsBufferSize", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "datadogRumTraceProvider", "<init>", "(Lxv3/k0;Lxv3/l0;Ljava/util/List;Lmr3/a;Lcom/expedia/bookings/server/EndpointProviderInterface;IILcom/expedia/performance/rum/providers/DatadogRumTraceProvider;)V", "Ltj0/x;", "event", "", "manageTimelineStatePre", "(Ltj0/x;)V", "Lcom/expedia/performance/rum/validation/ViewTimeline;", "viewTimeline", "manageTimelineStatePost", "(Ltj0/x;Lcom/expedia/performance/rum/validation/ViewTimeline;)V", "startInitialLoadTimeout", "(Lcom/expedia/performance/rum/validation/ViewTimeline;Ltj0/x;)V", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "context", "emitEvents", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyListeners", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", GrowthMobileProviderImpl.MESSAGE, "logWarningToSplunk", "(Ltj0/x;Ljava/lang/String;)V", "viewName", "(Ljava/lang/String;Ljava/lang/String;)V", "trackEvent", Element.JSON_PROPERTY_KEY, "", "value", "addAttribute", "(Ljava/lang/String;Ljava/lang/Object;)V", "name", "", C20314k.a.f69536h, "addTiming", "(Ljava/lang/String;Ljava/util/Map;)V", "Ltj0/t;", "type", "addUserAction", "(Ltj0/t;Ljava/lang/String;Ljava/util/Map;)V", "parentSpanName", "getParentContextHeaders", "(Ljava/lang/String;)Ljava/util/Map;", "removeAttribute", "(Ljava/lang/String;)V", "viewKey", "startView", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "stopView", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "trackWebView", "(Landroid/webkit/WebView;)V", "Ltj0/w;", "pageName", "eventContext", "(Ltj0/w;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "trackPerformanceEvent$PerformanceTracker_release", "(Lcom/expedia/performance/rum/validation/ViewTimeline;Ltj0/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackPerformanceEvent", "Lxv3/k0;", "Lxv3/l0;", "Ljava/util/List;", "Lmr3/a;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "I", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "kotlin.jvm.PlatformType", "systemEventLogger$delegate", "Lkotlin/Lazy;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Law3/d0;", "eventFlow", "Law3/d0;", "Law3/e0;", "", "isDatadogInitialised", "Law3/e0;", "Landroidx/collection/a0;", "eventsTimelineByViewId", "Landroidx/collection/a0;", "getEventsTimelineByViewId$PerformanceTracker_release", "()Landroidx/collection/a0;", "getEventsTimelineByViewId$PerformanceTracker_release$annotations", "()V", "Companion", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RumPerformanceTrackerProvider implements InterfaceC72640c0 {
    public static final long POLLING_TIME = 500;

    @NotNull
    private final AbstractC84087k0 coroutineDispatcher;

    @NotNull
    private final InterfaceC84091l0 coroutineExceptionHandler;

    @NotNull
    private final DatadogRumTraceProvider datadogRumTraceProvider;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    @NotNull
    private final InterfaceC5595d0<RumPerformanceEventContext> eventFlow;

    @NotNull
    private final C1738a0<String, ViewTimeline> eventsTimelineByViewId;

    @NotNull
    private final InterfaceC5597e0<Boolean> isDatadogInitialised;

    @NotNull
    private final List<RumPerformanceEventListener> listeners;

    /* renamed from: systemEventLogger$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy systemEventLogger;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLoggerLazy;
    private final int timelinesCacheSize;

    /* compiled from: RumPerformanceTrackerProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.performance.rum.RumPerformanceTrackerProvider$1", m123675f = "RumPerformanceTrackerProvider.kt", m123676l = {81, 83}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.performance.rum.RumPerformanceTrackerProvider$1 */
    public static final class C171171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C171171(Continuation<? super C171171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RumPerformanceTrackerProvider.this.new C171171(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        
            if (r7.notifyListeners(r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1a
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L57
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
            L1d:
                com.expedia.performance.rum.RumPerformanceTrackerProvider r7 = com.expedia.performance.rum.RumPerformanceTrackerProvider.this
                aw3.e0 r7 = com.expedia.performance.rum.RumPerformanceTrackerProvider.access$isDatadogInitialised$p(r7)
                java.lang.Object r7 = r7.getValue()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 != 0) goto L4c
                com.expedia.performance.rum.RumPerformanceTrackerProvider r7 = com.expedia.performance.rum.RumPerformanceTrackerProvider.this
                aw3.e0 r7 = com.expedia.performance.rum.RumPerformanceTrackerProvider.access$isDatadogInitialised$p(r7)
                r1 = 0
                boolean r1 = af0.C0755b.m2493g(r1, r3, r1)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)
                r7.setValue(r1)
                r6.label = r3
                r4 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                if (r7 != r0) goto L1d
                goto L56
            L4c:
                com.expedia.performance.rum.RumPerformanceTrackerProvider r7 = com.expedia.performance.rum.RumPerformanceTrackerProvider.this
                r6.label = r2
                java.lang.Object r6 = com.expedia.performance.rum.RumPerformanceTrackerProvider.access$notifyListeners(r7, r6)
                if (r6 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.performance.rum.RumPerformanceTrackerProvider.C171171.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RumPerformanceTrackerProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.performance.rum.RumPerformanceTrackerProvider", m123675f = "RumPerformanceTrackerProvider.kt", m123676l = {273}, m123677m = "notifyListeners")
    /* renamed from: com.expedia.performance.rum.RumPerformanceTrackerProvider$notifyListeners$1 */
    public static final class C171181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C171181(Continuation<? super C171181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RumPerformanceTrackerProvider.this.notifyListeners(this);
        }
    }

    /* compiled from: RumPerformanceTrackerProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.performance.rum.RumPerformanceTrackerProvider$startInitialLoadTimeout$1", m123675f = "RumPerformanceTrackerProvider.kt", m123676l = {261, 264}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.performance.rum.RumPerformanceTrackerProvider$startInitialLoadTimeout$1 */
    public static final class C171201 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC72669x $event;
        final /* synthetic */ ViewTimeline $viewTimeline;
        int label;
        final /* synthetic */ RumPerformanceTrackerProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C171201(InterfaceC72669x interfaceC72669x, ViewTimeline viewTimeline, RumPerformanceTrackerProvider rumPerformanceTrackerProvider, Continuation<? super C171201> continuation) {
            super(2, continuation);
            this.$event = interfaceC72669x;
            this.$viewTimeline = viewTimeline;
            this.this$0 = rumPerformanceTrackerProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C171201(this.$event, this.$viewTimeline, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (r10.emitEvents(r3, r9) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r10)
                goto L51
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1a:
                kotlin.ResultKt.m122984b(r10)
                goto L2c
            L1e:
                kotlin.ResultKt.m122984b(r10)
                r9.label = r3
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r10 = xv3.C84143y0.m264760b(r3, r9)
                if (r10 != r0) goto L2c
                goto L50
            L2c:
                tj0.p r4 = new tj0.p
                tj0.x r10 = r9.$event
                java.lang.String r10 = r10.getViewId()
                r4.<init>(r10)
                com.expedia.performance.rum.validation.ViewTimeline r10 = r9.$viewTimeline
                r10.handleEvent(r4)
                com.expedia.performance.rum.RumPerformanceTrackerProvider r10 = r9.this$0
                com.expedia.performance.rum.listener.RumPerformanceEventContext r3 = new com.expedia.performance.rum.listener.RumPerformanceEventContext
                com.expedia.performance.rum.validation.ViewTimeline r5 = r9.$viewTimeline
                r7 = 4
                r8 = 0
                r6 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                r9.label = r2
                java.lang.Object r9 = com.expedia.performance.rum.RumPerformanceTrackerProvider.access$emitEvents(r10, r3, r9)
                if (r9 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.performance.rum.RumPerformanceTrackerProvider.C171201.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171201) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RumPerformanceTrackerProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.performance.rum.RumPerformanceTrackerProvider$trackEvent$2", m123675f = "RumPerformanceTrackerProvider.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.performance.rum.RumPerformanceTrackerProvider$trackEvent$2 */
    public static final class C171212 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC72669x $event;
        final /* synthetic */ ViewTimeline $viewTimelineCopy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C171212(ViewTimeline viewTimeline, InterfaceC72669x interfaceC72669x, Continuation<? super C171212> continuation) {
            super(2, continuation);
            this.$viewTimelineCopy = viewTimeline;
            this.$event = interfaceC72669x;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RumPerformanceTrackerProvider.this.new C171212(this.$viewTimelineCopy, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                RumPerformanceTrackerProvider rumPerformanceTrackerProvider = RumPerformanceTrackerProvider.this;
                ViewTimeline viewTimeline = this.$viewTimelineCopy;
                InterfaceC72669x interfaceC72669x = this.$event;
                this.label = 1;
                if (rumPerformanceTrackerProvider.trackPerformanceEvent$PerformanceTracker_release(viewTimeline, interfaceC72669x, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171212) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RumPerformanceTrackerProvider(@NotNull AbstractC84087k0 coroutineDispatcher, @NotNull InterfaceC84091l0 coroutineExceptionHandler, @NotNull List<? extends RumPerformanceEventListener> listeners, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLoggerLazy, @NotNull EndpointProviderInterface endpointProviderInterface, final int i14, int i15, @NotNull DatadogRumTraceProvider datadogRumTraceProvider) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(coroutineExceptionHandler, "coroutineExceptionHandler");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(systemEventLoggerLazy, "systemEventLoggerLazy");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(datadogRumTraceProvider, "datadogRumTraceProvider");
        this.coroutineDispatcher = coroutineDispatcher;
        this.coroutineExceptionHandler = coroutineExceptionHandler;
        this.listeners = listeners;
        this.systemEventLoggerLazy = systemEventLoggerLazy;
        this.endpointProviderInterface = endpointProviderInterface;
        this.timelinesCacheSize = i14;
        this.datadogRumTraceProvider = datadogRumTraceProvider;
        this.systemEventLogger = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.performance.rum.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RumPerformanceTrackerProvider.systemEventLogger_delegate$lambda$0(this.f54124d);
            }
        });
        this.eventFlow = C5609k0.m25715b(i15, 0, null, 6, null);
        this.isDatadogInitialised = C5629u0.m25784a(Boolean.valueOf(C0755b.m2493g(null, 1, null)));
        this.eventsTimelineByViewId = new C1738a0<String, ViewTimeline>(i14) { // from class: com.expedia.performance.rum.RumPerformanceTrackerProvider$eventsTimelineByViewId$1
            @Override // androidx.collection.C1738a0
            public void entryRemoved(boolean evicted, String key, ViewTimeline oldValue, ViewTimeline newValue) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                if (evicted) {
                    InterfaceC84046b2 job = oldValue.getJob();
                    if (job != null) {
                        InterfaceC84046b2.a.m264439a(job, null, 1, null);
                    }
                    List<InterfaceC72669x> events = oldValue.getEvents();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : events) {
                        if (obj instanceof ViewInit) {
                            arrayList.add(obj);
                        }
                    }
                    ViewInit viewInit = (ViewInit) CollectionsKt.firstOrNull(arrayList);
                    String viewName = viewInit != null ? viewInit.getViewName() : null;
                    if (viewName == null) {
                        viewName = "";
                    }
                    this.this$0.logWarningToSplunk(viewName, "View timeline evicted from cache");
                }
            }
        };
        C84086k.m264625d(C84107p0.m264714a(coroutineDispatcher.plus(coroutineExceptionHandler)), null, null, new C171171(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitEvents(RumPerformanceEventContext rumPerformanceEventContext, Continuation<? super Unit> continuation) {
        Object objEmit = this.eventFlow.emit(rumPerformanceEventContext, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    private final SystemEventLogger getSystemEventLogger() {
        return (SystemEventLogger) this.systemEventLogger.getValue();
    }

    private final void logWarningToSplunk(InterfaceC72669x event, String message) {
        SystemEventLogger systemEventLogger = getSystemEventLogger();
        if (systemEventLogger != null) {
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, RumPerformanceTrackerWarnLoggerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a(RumPerformanceTrackerConstants.EVENT, String.valueOf(event)), TuplesKt.m122991a("Message", "[RumPerformanceTracker]: " + message)), null, 4, null);
        }
    }

    public static /* synthetic */ void logWarningToSplunk$default(RumPerformanceTrackerProvider rumPerformanceTrackerProvider, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        rumPerformanceTrackerProvider.logWarningToSplunk(str, str2);
    }

    private final void manageTimelineStatePost(InterfaceC72669x event, ViewTimeline viewTimeline) {
        InterfaceC84046b2 job;
        if ((event instanceof ViewUnload) || (event instanceof ViewStop)) {
            this.eventsTimelineByViewId.remove(((AbstractC72660o) event).getViewId());
            return;
        }
        if (event instanceof ComponentStart) {
            if (viewTimeline.getStateMachine().getCurrentState() == RumPerformanceState.INITIAL_LOAD && viewTimeline.getStateMachine().getLastTransitionValid() && (job = viewTimeline.getJob()) != null) {
                InterfaceC84046b2.a.m264439a(job, null, 1, null);
                return;
            }
            return;
        }
        boolean z14 = event instanceof ViewInit;
        if ((z14 || (event instanceof ComponentReadyForInteraction) || (event instanceof ComponentFailed)) && viewTimeline.getStateMachine().getCurrentState() == RumPerformanceState.INITIAL_LOAD && viewTimeline.getStateMachine().getLastTransitionValid()) {
            List<InterfaceC72669x> events = viewTimeline.getEvents();
            ArrayList arrayList = new ArrayList();
            for (Object obj : events) {
                if (obj instanceof ComponentStart) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ComponentStart) it.next()).getComponentId());
            }
            Set setV1 = CollectionsKt.m123362v1(arrayList2);
            List<InterfaceC72669x> events2 = viewTimeline.getEvents();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : events2) {
                InterfaceC72669x interfaceC72669x = (InterfaceC72669x) obj2;
                if ((interfaceC72669x instanceof ComponentFailed) || (interfaceC72669x instanceof ComponentReadyForInteraction)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : arrayList3) {
                if (obj3 instanceof AbstractC72649h) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(arrayList4, 10));
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                arrayList5.add(((AbstractC72649h) it4.next()).getComponentId());
            }
            Set setV12 = CollectionsKt.m123362v1(arrayList5);
            if (z14 || Intrinsics.m123810e(setV1, setV12)) {
                startInitialLoadTimeout(viewTimeline, event);
            }
        }
    }

    private final void manageTimelineStatePre(InterfaceC72669x event) {
        ViewTimeline viewTimeline;
        InterfaceC84046b2 job;
        if ((!(event instanceof ViewUnload) && !(event instanceof ViewStop)) || (viewTimeline = this.eventsTimelineByViewId.get(((AbstractC72660o) event).getViewId())) == null || (job = viewTimeline.getJob()) == null) {
            return;
        }
        InterfaceC84046b2.a.m264439a(job, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object notifyListeners(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.performance.rum.RumPerformanceTrackerProvider.C171181
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.performance.rum.RumPerformanceTrackerProvider$notifyListeners$1 r0 = (com.expedia.performance.rum.RumPerformanceTrackerProvider.C171181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.performance.rum.RumPerformanceTrackerProvider$notifyListeners$1 r0 = new com.expedia.performance.rum.RumPerformanceTrackerProvider$notifyListeners$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r5)
            goto L44
        L31:
            kotlin.ResultKt.m122984b(r5)
            aw3.d0<com.expedia.performance.rum.listener.RumPerformanceEventContext> r5 = r4.eventFlow
            com.expedia.performance.rum.RumPerformanceTrackerProvider$notifyListeners$2 r2 = new com.expedia.performance.rum.RumPerformanceTrackerProvider$notifyListeners$2
            r2.<init>()
            r0.label = r3
            java.lang.Object r4 = r5.collect(r2, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.performance.rum.RumPerformanceTrackerProvider.notifyListeners(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void startInitialLoadTimeout(ViewTimeline viewTimeline, InterfaceC72669x event) {
        InterfaceC84046b2 job = viewTimeline.getJob();
        if (job != null) {
            InterfaceC84046b2.a.m264439a(job, null, 1, null);
        }
        viewTimeline.setJob(C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher.plus(this.coroutineExceptionHandler)), null, null, new C171201(event, viewTimeline, this, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemEventLogger systemEventLogger_delegate$lambda$0(RumPerformanceTrackerProvider rumPerformanceTrackerProvider) {
        return rumPerformanceTrackerProvider.systemEventLoggerLazy.get();
    }

    @Override // tj0.InterfaceC72640c0
    public void addAttribute(@NotNull String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C0755b.m2493g(null, 1, null)) {
            C87222a.m274016b(null, 1, null).addAttribute(key, value);
            return;
        }
        logWarningToSplunk$default(this, null, "Datadog is not initialized, skipping adding attribute: " + key + " with value: " + value, 1, null);
    }

    @Deprecated
    public void addTiming(@NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        if (C0755b.m2493g(null, 1, null)) {
            C87222a.m274016b(null, 1, null).mo171561a(name);
            return;
        }
        logWarningToSplunk$default(this, null, "Datadog is not initialized, skipping adding timing: " + name, 1, null);
    }

    @Deprecated
    public void addUserAction(@NotNull EnumC72665t type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        if (C0755b.m2493g(null, 1, null)) {
            C87222a.m274016b(null, 1, null).mo171573y(EgCoreToDatadogTypeConverterKt.toDatadogRumActionType(type), name, attributes);
            return;
        }
        logWarningToSplunk$default(this, null, "Datadog is not initialized, skipping adding user action: " + name, 1, null);
    }

    @NotNull
    public final C1738a0<String, ViewTimeline> getEventsTimelineByViewId$PerformanceTracker_release() {
        return this.eventsTimelineByViewId;
    }

    @Override // tj0.InterfaceC72640c0
    @NotNull
    public Map<String, String> getParentContextHeaders(@NotNull String parentSpanName) {
        Intrinsics.checkNotNullParameter(parentSpanName, "parentSpanName");
        return this.datadogRumTraceProvider.getParentContextHeaders(parentSpanName);
    }

    public void removeAttribute(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C0755b.m2493g(null, 1, null)) {
            C87222a.m274016b(null, 1, null).removeAttribute(key);
            return;
        }
        logWarningToSplunk$default(this, null, "Datadog is not initialized, skipping removing attribute: " + key, 1, null);
    }

    @Deprecated
    public void startView(@NotNull String viewKey, @NotNull String viewName, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(viewKey, "viewKey");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        if (C0755b.m2493g(null, 1, null)) {
            C87222a.m274016b(null, 1, null).mo171572w(viewKey, viewName, attributes);
        } else {
            logWarningToSplunk(viewName, "Datadog is not initialized, skipping starting view");
        }
    }

    @Deprecated
    public void stopView(@NotNull String viewKey, @NotNull Map<String, ? extends Object> attributes) {
        List<InterfaceC72669x> events;
        Intrinsics.checkNotNullParameter(viewKey, "viewKey");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        String viewName = null;
        if (C0755b.m2493g(null, 1, null)) {
            C87222a.m274016b(null, 1, null).mo171564f(viewKey, attributes);
            return;
        }
        ViewTimeline viewTimeline = this.eventsTimelineByViewId.get(viewKey);
        if (viewTimeline != null && (events = viewTimeline.getEvents()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : events) {
                if (obj instanceof ViewInit) {
                    arrayList.add(obj);
                }
            }
            ViewInit viewInit = (ViewInit) CollectionsKt.firstOrNull(arrayList);
            if (viewInit != null) {
                viewName = viewInit.getViewName();
            }
        }
        logWarningToSplunk(viewName, "Datadog is not initialized, skipping stopping view");
    }

    @Override // tj0.InterfaceC72640c0
    public void trackEvent(@NotNull InterfaceC72669x event) {
        ViewTimeline viewTimelineCopy$default;
        Intrinsics.checkNotNullParameter(event, "event");
        C72655k c72655kValidate = event.validate();
        Iterator<T> it = c72655kValidate.m228897a().iterator();
        while (it.hasNext()) {
            logWarningToSplunk(event, (String) it.next());
        }
        if (c72655kValidate.getIsValid()) {
            synchronized (this) {
                try {
                    ViewTimeline viewTimeline = this.eventsTimelineByViewId.get(event.getViewId());
                    if (viewTimeline == null) {
                        viewTimeline = new ViewTimeline(null, null, null, 7, null);
                    }
                    viewTimeline.handleEvent(event);
                    this.eventsTimelineByViewId.put(event.getViewId(), viewTimeline);
                    viewTimelineCopy$default = ViewTimeline.copy$default(viewTimeline, viewTimeline.getEvents(), null, null, 6, null);
                    this.eventsTimelineByViewId.put(event.getViewId(), viewTimelineCopy$default);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher.plus(this.coroutineExceptionHandler)), null, null, new C171212(viewTimelineCopy$default, event, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object trackPerformanceEvent$PerformanceTracker_release(@org.jetbrains.annotations.NotNull com.expedia.performance.rum.validation.ViewTimeline r11, @org.jetbrains.annotations.NotNull tj0.InterfaceC72669x r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.expedia.performance.rum.RumPerformanceTrackerProvider$trackPerformanceEvent$1
            if (r0 == 0) goto L13
            r0 = r13
            com.expedia.performance.rum.RumPerformanceTrackerProvider$trackPerformanceEvent$1 r0 = (com.expedia.performance.rum.RumPerformanceTrackerProvider$trackPerformanceEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.performance.rum.RumPerformanceTrackerProvider$trackPerformanceEvent$1 r0 = new com.expedia.performance.rum.RumPerformanceTrackerProvider$trackPerformanceEvent$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r10 = r0.L$2
            r12 = r10
            tj0.x r12 = (tj0.InterfaceC72669x) r12
            java.lang.Object r10 = r0.L$1
            r11 = r10
            com.expedia.performance.rum.validation.ViewTimeline r11 = (com.expedia.performance.rum.validation.ViewTimeline) r11
            java.lang.Object r10 = r0.L$0
            com.expedia.performance.rum.RumPerformanceTrackerProvider r10 = (com.expedia.performance.rum.RumPerformanceTrackerProvider) r10
            kotlin.ResultKt.m122984b(r13)
            goto L60
        L37:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3f:
            kotlin.ResultKt.m122984b(r13)
            r10.manageTimelineStatePre(r12)
            com.expedia.performance.rum.listener.RumPerformanceEventContext r4 = new com.expedia.performance.rum.listener.RumPerformanceEventContext
            r8 = 4
            r9 = 0
            r7 = 0
            r6 = r11
            r5 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r10
            r0.L$1 = r6
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r11 = r10.emitEvents(r4, r0)
            if (r11 != r1) goto L5e
            return r1
        L5e:
            r12 = r5
            r11 = r6
        L60:
            r10.manageTimelineStatePost(r12, r11)
            kotlin.Unit r10 = kotlin.Unit.f159932a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.performance.rum.RumPerformanceTrackerProvider.trackPerformanceEvent$PerformanceTracker_release(com.expedia.performance.rum.validation.ViewTimeline, tj0.x, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void trackWebView(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (C0755b.m2493g(null, 1, null)) {
            C44030a.m138429c(webView, C41062e.m123518e(this.endpointProviderInterface.getDomainUrl()), 0.0f, null, 12, null);
            return;
        }
        logWarningToSplunk$default(this, null, "Datadog is not initialized, skipping tracking WebView for " + webView.getUrl(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logWarningToSplunk(String viewName, String message) {
        Map mapM123595o = C41077t.m123595o(TuplesKt.m122991a("Message", "[RumPerformanceTracker]: " + message));
        if (viewName != null && viewName.length() != 0) {
            mapM123595o.put(RumPerformanceTrackerConstants.VIEW_NAME, viewName);
        }
        SystemEventLogger systemEventLogger = getSystemEventLogger();
        if (systemEventLogger != null) {
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, RumPerformanceTrackerWarnLoggerEvent.INSTANCE, mapM123595o, null, 4, null);
        }
    }

    public /* synthetic */ RumPerformanceTrackerProvider(AbstractC84087k0 abstractC84087k0, InterfaceC84091l0 interfaceC84091l0, List list, InterfaceC53109a interfaceC53109a, EndpointProviderInterface endpointProviderInterface, int i14, int i15, DatadogRumTraceProvider datadogRumTraceProvider, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC84087k0, interfaceC84091l0, list, interfaceC53109a, endpointProviderInterface, (i16 & 32) != 0 ? 100 : i14, (i16 & 64) != 0 ? 500 : i15, datadogRumTraceProvider);
    }

    @Override // tj0.InterfaceC72636a0
    @Deprecated
    public void trackEvent(@NotNull EnumC72668w event, @NotNull String pageName, @NotNull Map<String, ? extends Object> eventContext, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC72669x interfaceC72669xCreateEvent = RumPerformanceEventFactory.INSTANCE.createEvent(event, pageName, eventContext, attributes);
        if (interfaceC72669xCreateEvent != null) {
            trackEvent(interfaceC72669xCreateEvent);
            return;
        }
        logWarningToSplunk(pageName, "Failed to create event with type '" + event + "', eventContext '" + eventContext + "' and attributes '" + attributes + "'");
    }

    public static /* synthetic */ void getEventsTimelineByViewId$PerformanceTracker_release$annotations() {
    }
}
