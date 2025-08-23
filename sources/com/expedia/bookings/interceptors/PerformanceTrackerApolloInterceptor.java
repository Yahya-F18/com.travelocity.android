package com.expedia.bookings.interceptors;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.expedia.bookings.androidcommon.performance.ScreenIdentifier;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.InterfaceC72640c0;

/* compiled from: PerformanceTrackerApolloInterceptor.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u001f\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R \u0010\u001a\u001a\u00020\u00198\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor;", "Lbb/a;", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "Lkotlin/jvm/JvmSuppressWildcards;", "allScreensKeyComponents", "<init>", "(Ltj0/c0;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Ljava/util/Set;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Ltj0/c0;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Ljava/util/Set;", "Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor$PerformanceTrackerApolloInterceptorEvent;", "performanceInterceptorSystemEvent", "Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor$PerformanceTrackerApolloInterceptorEvent;", "getPerformanceInterceptorSystemEvent$project_travelocityRelease", "()Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor$PerformanceTrackerApolloInterceptorEvent;", "getPerformanceInterceptorSystemEvent$project_travelocityRelease$annotations", "()V", "Companion", "PerformanceTrackerApolloInterceptorEvent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PerformanceTrackerApolloInterceptor implements InterfaceC6282a {

    @NotNull
    public static final String COMPONENT_ID = "ComponentId";

    @NotNull
    public static final String REASON = "Reason";

    @NotNull
    public static final String SCREEN_ID = "ScreenId";

    @NotNull
    private final Set<ScreenKeyComponent> allScreensKeyComponents;

    @NotNull
    private final PerformanceTrackerApolloInterceptorEvent performanceInterceptorSystemEvent;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final SystemEventLogger systemEventLogger;
    public static final int $stable = 8;

    /* compiled from: PerformanceTrackerApolloInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor$PerformanceTrackerApolloInterceptorEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PerformanceTrackerApolloInterceptorEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: PerformanceTrackerApolloInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor$intercept$2", m123675f = "PerformanceTrackerApolloInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor$intercept$2 */
    public static final class C113342<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ScreenKeyComponent> $keyComponentsToProcess;
        int label;
        final /* synthetic */ PerformanceTrackerApolloInterceptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C113342(List<? extends ScreenKeyComponent> list, PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor, Continuation<? super C113342> continuation) {
            super(2, continuation);
            this.$keyComponentsToProcess = list;
            this.this$0 = performanceTrackerApolloInterceptor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C113342(this.$keyComponentsToProcess, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<ScreenKeyComponent> list = this.$keyComponentsToProcess;
            PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor = this.this$0;
            for (ScreenKeyComponent screenKeyComponent : list) {
                performanceTrackerApolloInterceptor.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(screenKeyComponent.getScreenId().getId(), screenKeyComponent.getComponentId().getId(), 0, null, 12, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((C113342) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: PerformanceTrackerApolloInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor$intercept$3", m123675f = "PerformanceTrackerApolloInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor$intercept$3 */
    public static final class C113353<D> extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<D>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ScreenKeyComponent> $keyComponentsToProcess;
        final /* synthetic */ String $operationName;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PerformanceTrackerApolloInterceptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C113353(List<? extends ScreenKeyComponent> list, PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor, String str, Continuation<? super C113353> continuation) {
            super(3, continuation);
            this.$keyComponentsToProcess = list;
            this.this$0 = performanceTrackerApolloInterceptor;
            this.$operationName = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C113353 c113353 = new C113353(this.$keyComponentsToProcess, this.this$0, this.$operationName, continuation);
            c113353.L$0 = th4;
            return c113353.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Throwable th4 = (Throwable) this.L$0;
            List<ScreenKeyComponent> list = this.$keyComponentsToProcess;
            PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor = this.this$0;
            String str = this.$operationName;
            for (ScreenKeyComponent screenKeyComponent : list) {
                performanceTrackerApolloInterceptor.rumTrackerProvider.trackEvent(new ComponentFailed(screenKeyComponent.getScreenId().getId(), screenKeyComponent.getComponentId().getId(), 0, th4, null, 20, null));
                SystemEventLogger.DefaultImpls.log$default(performanceTrackerApolloInterceptor.systemEventLogger, performanceTrackerApolloInterceptor.getPerformanceInterceptorSystemEvent(), C41077t.m123594n(TuplesKt.m122991a(PerformanceTrackerApolloInterceptor.SCREEN_ID, screenKeyComponent.getScreenId().toString()), TuplesKt.m122991a(PerformanceTrackerApolloInterceptor.COMPONENT_ID, screenKeyComponent.getComponentId().toString()), TuplesKt.m122991a(PerformanceTrackerApolloInterceptor.REASON, str + " " + th4)), null, 4, null);
            }
            throw th4;
        }
    }

    public PerformanceTrackerApolloInterceptor(@NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull SystemEventLogger systemEventLogger, @NotNull Set<ScreenKeyComponent> allScreensKeyComponents) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(allScreensKeyComponents, "allScreensKeyComponents");
        this.rumTrackerProvider = rumTrackerProvider;
        this.systemEventLogger = systemEventLogger;
        this.allScreensKeyComponents = allScreensKeyComponents;
        this.performanceInterceptorSystemEvent = new PerformanceTrackerApolloInterceptorEvent();
    }

    @NotNull
    /* renamed from: getPerformanceInterceptorSystemEvent$project_travelocityRelease, reason: from getter */
    public final PerformanceTrackerApolloInterceptorEvent getPerformanceInterceptorSystemEvent() {
        return this.performanceInterceptorSystemEvent;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        C46467d<D> c46467dM146385d;
        ScreenIdentifier screenId;
        String id4;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC46502u0<D> interfaceC46502u0M146376g = request.m146376g();
        String strName = interfaceC46502u0M146376g.name();
        Set<ScreenKeyComponent> set = this.allScreensKeyComponents;
        ArrayList<ScreenKeyComponent> arrayList = new ArrayList();
        for (Object obj : set) {
            if (((ScreenKeyComponent) obj).getKeyComponentByOperation(interfaceC46502u0M146376g) != null) {
                arrayList.add(obj);
            }
        }
        ScreenKeyComponent screenKeyComponent = (ScreenKeyComponent) CollectionsKt.firstOrNull(arrayList);
        if (screenKeyComponent == null || (screenId = screenKeyComponent.getScreenId()) == null || (id4 = screenId.getId()) == null) {
            c46467dM146385d = null;
        } else {
            C46467d.a<D> aVarM146381l = request.m146381l();
            for (Map.Entry<String, String> entry : this.rumTrackerProvider.getParentContextHeaders(id4).entrySet()) {
                aVarM146381l.m146384c(entry.getKey(), entry.getValue());
            }
            c46467dM146385d = aVarM146381l.m146385d();
        }
        for (ScreenKeyComponent screenKeyComponent2 : arrayList) {
            this.rumTrackerProvider.trackEvent(new ComponentStart(screenKeyComponent2.getScreenId().getId(), screenKeyComponent2.getComponentId().getId(), null, 4, null));
        }
        if (c46467dM146385d != null) {
            request = c46467dM146385d;
        }
        return C5608k.m25688g(C5608k.m25669T(chain.mo27580a(request), new C113342(arrayList, this, null)), new C113353(arrayList, this, strName, null));
    }

    /* renamed from: getPerformanceInterceptorSystemEvent$project_travelocityRelease$annotations */
    public static /* synthetic */ void m41052xb35fbf91() {
    }
}
