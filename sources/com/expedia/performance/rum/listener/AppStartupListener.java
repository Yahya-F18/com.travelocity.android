package com.expedia.performance.rum.listener;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.performance.rum.reportable.Reportable;
import com.expedia.performance.rum.reportable.ReporterContext;
import com.expedia.performance.trace.BexTraceMetadata;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72669x;
import tj0.SingleAction;
import tj0.ViewInit;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AppStartupListener.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u00015BC\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001b2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010 R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R4\u00100\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020.0-\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f0/0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00066"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/AppStartupListener;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "", "Lcom/expedia/performance/rum/reportable/Reportable;", "reporters", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "clock", "Lcom/expedia/performance/trace/BexTraceMetadata;", "bexTraceMetadata", "Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "appStartupTimeRecorder", "Law3/i0;", "", "splashScreenLaunchFlow", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/androidcommon/BexSystemClock;Lcom/expedia/performance/trace/BexTraceMetadata;Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;Law3/i0;Lkotlin/coroutines/CoroutineContext;)V", "Ltj0/f0;", "viewInitEvent", "", "componentId", "reportAppStartup", "(Ltj0/f0;Ljava/lang/String;)V", "viewName", "", "appStartupTime", "", "contextAttributes", "(Ljava/lang/String;DLjava/lang/String;)Ljava/util/Map;", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "handleSingleAction", "(Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;)V", "handleComponentReadyForInteraction", "onEvent", "Ljava/util/List;", "getReporters", "()Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "Lcom/expedia/performance/trace/BexTraceMetadata;", "Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "Law3/i0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "alreadyReported", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlin/reflect/KClass;", "Ltj0/x;", "Lkotlin/Function1;", "eventHandlers", "Ljava/util/Map;", "getMetricName", "()Ljava/lang/String;", "metricName", "Companion", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AppStartupListener implements RumPerformanceEventListener {

    @NotNull
    public static final String ACTION_APP_STARTUP_END = "AppStartup-end";

    @NotNull
    private final AtomicBoolean alreadyReported;

    @NotNull
    private final AppStartupTimeRecorder appStartupTimeRecorder;

    @NotNull
    private final BexTraceMetadata bexTraceMetadata;

    @NotNull
    private final BexSystemClock clock;

    @NotNull
    private final Map<KClass<? extends InterfaceC72669x>, Function1<RumPerformanceEventContext, Unit>> eventHandlers;

    @NotNull
    private final List<Reportable> reporters;

    @NotNull
    private final InterfaceC5605i0<Unit> splashScreenLaunchFlow;

    /* compiled from: AppStartupListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.performance.rum.listener.AppStartupListener$1", m123675f = "AppStartupListener.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.performance.rum.listener.AppStartupListener$1 */
    public static final class C171261 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C171261(Continuation<? super C171261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppStartupListener.this.new C171261(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = AppStartupListener.this.splashScreenLaunchFlow;
                final AppStartupListener appStartupListener = AppStartupListener.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.performance.rum.listener.AppStartupListener.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        appStartupListener.alreadyReported.set(false);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5605i0.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171261) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppStartupListener(@NotNull List<? extends Reportable> reporters, @NotNull BexSystemClock clock, @NotNull BexTraceMetadata bexTraceMetadata, @NotNull AppStartupTimeRecorder appStartupTimeRecorder, @NotNull InterfaceC5605i0<Unit> splashScreenLaunchFlow, @NotNull CoroutineContext context) {
        Intrinsics.checkNotNullParameter(reporters, "reporters");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(bexTraceMetadata, "bexTraceMetadata");
        Intrinsics.checkNotNullParameter(appStartupTimeRecorder, "appStartupTimeRecorder");
        Intrinsics.checkNotNullParameter(splashScreenLaunchFlow, "splashScreenLaunchFlow");
        Intrinsics.checkNotNullParameter(context, "context");
        this.reporters = reporters;
        this.clock = clock;
        this.bexTraceMetadata = bexTraceMetadata;
        this.appStartupTimeRecorder = appStartupTimeRecorder;
        this.splashScreenLaunchFlow = splashScreenLaunchFlow;
        this.alreadyReported = new AtomicBoolean(false);
        C84086k.m264625d(C84107p0.m264714a(context), null, null, new C171261(null), 3, null);
        this.eventHandlers = C41077t.m123594n(TuplesKt.m122991a(Reflection.m123839c(SingleAction.class), new AppStartupListener$eventHandlers$1(this)), TuplesKt.m122991a(Reflection.m123839c(ComponentReadyForInteraction.class), new AppStartupListener$eventHandlers$2(this)));
    }

    private final Map<String, String> contextAttributes(String viewName, double appStartupTime, String componentId) {
        Map<String, String> launchMetadata = this.bexTraceMetadata.getLaunchMetadata(getMetricName());
        Log.m40552d("STARTUP_NTTI", "startup_ntti=" + appStartupTime + " first_interactive_screen=" + viewName + " component=" + componentId + " metadata=" + launchMetadata);
        Map<String, String> mapM123595o = C41077t.m123595o(TuplesKt.m122991a("operation", AppStartupConstants.TRACE_APP_STARTUP_END), TuplesKt.m122991a("first_interactive_screen", viewName));
        if (componentId != null) {
            mapM123595o.put("component_id", componentId);
        }
        mapM123595o.putAll(launchMetadata);
        return mapM123595o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleComponentReadyForInteraction(RumPerformanceEventContext context) {
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.ComponentReadyForInteraction");
        ComponentReadyForInteraction componentReadyForInteraction = (ComponentReadyForInteraction) currentEvent;
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        if (viewInit == null || !this.alreadyReported.compareAndSet(false, true)) {
            return;
        }
        reportAppStartup(viewInit, componentReadyForInteraction.getComponentId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSingleAction(RumPerformanceEventContext context) {
        InterfaceC72669x currentEvent = context.getCurrentEvent();
        Intrinsics.m123813h(currentEvent, "null cannot be cast to non-null type com.eg.android.core.metrics.SingleAction");
        List<InterfaceC72669x> events = context.getViewTimeline().getEvents();
        if (!Intrinsics.m123810e(((SingleAction) currentEvent).getActionName(), ACTION_APP_STARTUP_END) || this.alreadyReported.get()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof ViewInit) {
                arrayList.add(obj);
            }
        }
        ViewInit viewInit = (ViewInit) CollectionsKt.m123306I0(arrayList);
        if (viewInit == null || !this.alreadyReported.compareAndSet(false, true)) {
            return;
        }
        reportAppStartup$default(this, viewInit, null, 2, null);
    }

    private final void reportAppStartup(ViewInit viewInitEvent, String componentId) {
        if (this.appStartupTimeRecorder.getLaunchActivityStartTime() != null) {
            double dUptimeMillis = (this.clock.uptimeMillis() - r0.longValue()) / 1000.0d;
            Iterator<T> it = this.reporters.iterator();
            while (it.hasNext()) {
                ((Reportable) it.next()).report(new ReporterContext(viewInitEvent.getViewId(), viewInitEvent.getViewName(), getMetricName(), Double.valueOf(dUptimeMillis), contextAttributes(viewInitEvent.getViewName(), dUptimeMillis, componentId)));
            }
        }
    }

    public static /* synthetic */ void reportAppStartup$default(AppStartupListener appStartupListener, ViewInit viewInit, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        appStartupListener.reportAppStartup(viewInit, str);
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    @NotNull
    public String getMetricName() {
        return AppStartupConstants.METRIC_NAME;
    }

    @NotNull
    public final List<Reportable> getReporters() {
        return this.reporters;
    }

    @Override // com.expedia.performance.rum.listener.RumPerformanceEventListener
    public void onEvent(@NotNull RumPerformanceEventContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.alreadyReported.get()) {
            return;
        }
        Function1<RumPerformanceEventContext, Unit> function1 = this.eventHandlers.get(Reflection.m123839c(context.getCurrentEvent().getClass()));
        if (function1 != null) {
            function1.invoke(context);
        }
    }
}
