package com.expedia.packages.udp;

import du3.C23268a;
import gk2.C30310a;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesUDPFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragment$FlightCardSharedUIComponent$1$1$1$1$1$1", m123675f = "PackagesUDPFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesUDPFragment$FlightCardSharedUIComponent$1$1$1$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ PackagesError $it;
    final /* synthetic */ InterfaceC74590v $tracking;
    int label;
    final /* synthetic */ PackagesUDPFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesUDPFragment$FlightCardSharedUIComponent$1$1$1$1$1$1(PackagesError packagesError, InterfaceC74590v interfaceC74590v, PackagesUDPFragment packagesUDPFragment, Continuation<? super PackagesUDPFragment$FlightCardSharedUIComponent$1$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$it = packagesError;
        this.$tracking = interfaceC74590v;
        this.this$0 = packagesUDPFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesUDPFragment$FlightCardSharedUIComponent$1$1$1$1$1$1(this.$it, this.$tracking, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UiLinkAction action;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        InterfaceC57818k errorType = this.$it.getErrorType();
        if (errorType == InterfaceC57818k.a.f229941d || errorType == InterfaceC57818k.a.f229942e) {
            InterfaceC74590v interfaceC74590v = this.$tracking;
            PackagesErrorButton button = this.$it.getButton();
            C68042r.m213549l(interfaceC74590v, button != null ? button.getClientSideAnalytics() : null);
            PackagesErrorButton button2 = this.$it.getButton();
            if (button2 != null && (action = button2.getAction()) != null) {
                this.this$0.getViewModel().handleChangeFlightClickFromError(C30310a.f113355a.m90566b(action));
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackagesUDPFragment$FlightCardSharedUIComponent$1$1$1$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
