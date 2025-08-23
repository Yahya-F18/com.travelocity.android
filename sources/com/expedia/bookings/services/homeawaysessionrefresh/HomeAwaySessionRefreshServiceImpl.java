package com.expedia.bookings.services.homeawaysessionrefresh;

import com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: HomeAwaySessionRefreshService.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshServiceImpl;", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshApi;", "refreshApi", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lxv3/k0;", "ioDispatcher", "<init>", "(Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshApi;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lxv3/k0;)V", "Lcom/expedia/bookings/data/homeawaysessionrefresh/HomeAwaySessionRefreshAction;", "refreshSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshApi;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lxv3/k0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HomeAwaySessionRefreshServiceImpl implements HomeAwaySessionRefreshService {

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    @NotNull
    private final HomeAwaySessionRefreshApi refreshApi;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: HomeAwaySessionRefreshService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/data/homeawaysessionrefresh/HomeAwaySessionRefreshAction;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/data/homeawaysessionrefresh/HomeAwaySessionRefreshAction;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshServiceImpl$refreshSession$2", m123675f = "HomeAwaySessionRefreshService.kt", m123676l = {25}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshServiceImpl$refreshSession$2 */
    public static final class C125482 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super HomeAwaySessionRefreshAction>, Object> {
        int label;

        public C125482(Continuation<? super C125482> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeAwaySessionRefreshServiceImpl.this.new C125482(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    HomeAwaySessionRefreshApi homeAwaySessionRefreshApi = HomeAwaySessionRefreshServiceImpl.this.refreshApi;
                    this.label = 1;
                    obj = homeAwaySessionRefreshApi.refreshSession(true, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return ((Response) obj).code() == 200 ? HomeAwaySessionRefreshAction.PROCEED : HomeAwaySessionRefreshAction.LOGOUT;
            } catch (Exception e14) {
                SystemEventLogger.DefaultImpls.log$default(HomeAwaySessionRefreshServiceImpl.this.systemEventLogger, new HomeAwaySessionRefreshFailureEvent(), null, e14, 2, null);
                return HomeAwaySessionRefreshAction.LOGOUT;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super HomeAwaySessionRefreshAction> continuation) {
            return ((C125482) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public HomeAwaySessionRefreshServiceImpl(@NotNull HomeAwaySessionRefreshApi refreshApi, @NotNull SystemEventLogger systemEventLogger, @NotNull AbstractC84087k0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(refreshApi, "refreshApi");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.refreshApi = refreshApi;
        this.systemEventLogger = systemEventLogger;
        this.ioDispatcher = ioDispatcher;
    }

    @Override // com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshService
    public Object refreshSession(@NotNull Continuation<? super HomeAwaySessionRefreshAction> continuation) {
        return C84078i.m264606g(this.ioDispatcher, new C125482(null), continuation);
    }
}
