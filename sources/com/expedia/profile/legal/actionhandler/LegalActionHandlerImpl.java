package com.expedia.profile.legal.actionhandler;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.account.presenter.Presenter;
import com.expedia.profile.common.NavEvent;
import com.expedia.profile.common.UniversalProfileDefaultRouteHandler;
import du3.C23268a;
import kotlin.InterfaceC88686p0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LegalActionHandler.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/profile/legal/actionhandler/LegalActionHandlerImpl;", "Lcom/expedia/profile/legal/actionhandler/LegalActionHandler;", "Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler;", "legalLinksRouteHandler", "Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;", "defaultRouteHandler", "Lxv3/o0;", "coroutineScope", "<init>", "(Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler;Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;Lxv3/o0;)V", "Lzv1/p0$b;", "action", "Lcom/expedia/profile/common/NavEvent;", "handleRedirect", "(Lzv1/p0$b;)Lcom/expedia/profile/common/NavEvent;", "Lzv1/p0;", "", "handle", "(Lzv1/p0;)V", "Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler;", "Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;", "Lxv3/o0;", "Law3/d0;", "navigationEventFlow", "Law3/d0;", "Law3/i0;", "getNavigationEvent", "()Law3/i0;", "navigationEvent", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegalActionHandlerImpl implements LegalActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final UniversalProfileDefaultRouteHandler defaultRouteHandler;

    @NotNull
    private final LegalLinksRouteHandler legalLinksRouteHandler;

    @NotNull
    private final InterfaceC5595d0<NavEvent> navigationEventFlow;

    /* compiled from: LegalActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.legal.actionhandler.LegalActionHandlerImpl$handle$1", m123675f = "LegalActionHandler.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.legal.actionhandler.LegalActionHandlerImpl$handle$1 */
    public static final class C176681 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC88686p0 $action;
        int label;
        final /* synthetic */ LegalActionHandlerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C176681(InterfaceC88686p0 interfaceC88686p0, LegalActionHandlerImpl legalActionHandlerImpl, Continuation<? super C176681> continuation) {
            super(2, continuation);
            this.$action = interfaceC88686p0;
            this.this$0 = legalActionHandlerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C176681(this.$action, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objHandleRedirect;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88686p0 interfaceC88686p0 = this.$action;
                if (Intrinsics.m123810e(interfaceC88686p0, InterfaceC88686p0.a.f366859a)) {
                    objHandleRedirect = NavEvent.Back.INSTANCE;
                } else {
                    if (!(interfaceC88686p0 instanceof InterfaceC88686p0.Redirect)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    objHandleRedirect = this.this$0.handleRedirect((InterfaceC88686p0.Redirect) this.$action);
                }
                InterfaceC5595d0 interfaceC5595d0 = this.this$0.navigationEventFlow;
                this.label = 1;
                if (interfaceC5595d0.emit(objHandleRedirect, this) == objM68194g) {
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
            return ((C176681) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LegalActionHandlerImpl(@NotNull LegalLinksRouteHandler legalLinksRouteHandler, @NotNull UniversalProfileDefaultRouteHandler defaultRouteHandler, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(legalLinksRouteHandler, "legalLinksRouteHandler");
        Intrinsics.checkNotNullParameter(defaultRouteHandler, "defaultRouteHandler");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.legalLinksRouteHandler = legalLinksRouteHandler;
        this.defaultRouteHandler = defaultRouteHandler;
        this.coroutineScope = coroutineScope;
        this.navigationEventFlow = C5609k0.m25715b(0, 0, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavEvent handleRedirect(InterfaceC88686p0.Redirect action) {
        String route = action.getRoute();
        NavEvent navEvent = this.legalLinksRouteHandler.getNavEvent(route);
        return navEvent == null ? this.defaultRouteHandler.getNavEvent(route) : navEvent;
    }

    @Override // com.expedia.profile.legal.actionhandler.LegalActionHandler
    @NotNull
    public InterfaceC5605i0<NavEvent> getNavigationEvent() {
        return this.navigationEventFlow;
    }

    @Override // com.expedia.profile.legal.actionhandler.LegalActionHandler, kotlin.InterfaceC88689q0
    public void handle(@NotNull InterfaceC88686p0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C84086k.m264625d(this.coroutineScope, null, null, new C176681(action, this, null), 3, null);
    }
}
