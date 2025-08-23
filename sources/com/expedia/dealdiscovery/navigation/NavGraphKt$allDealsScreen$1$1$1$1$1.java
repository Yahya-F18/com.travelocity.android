package com.expedia.dealdiscovery.navigation;

import androidx.view.C4135s0;
import com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel;
import du3.C23268a;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.InterfaceC84103o0;

/* compiled from: NavGraph.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.dealdiscovery.navigation.NavGraphKt$allDealsScreen$1$1$1$1$1", m123675f = "NavGraph.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class NavGraphKt$allDealsScreen$1$1$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C33721b0 $navController;
    final /* synthetic */ DealDiscoveryActivityViewModel $viewmodel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraphKt$allDealsScreen$1$1$1$1$1(C33721b0 c33721b0, DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, Continuation<? super NavGraphKt$allDealsScreen$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$navController = c33721b0;
        this.$viewmodel = dealDiscoveryActivityViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavGraphKt$allDealsScreen$1$1$1$1$1(this.$navController, this.$viewmodel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C4135s0 c4135s0M100218i;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        C33744n c33744nM100249A = this.$navController.m100249A();
        C4135s0 c4135s0M100218i2 = c33744nM100249A != null ? c33744nM100249A.m100218i() : null;
        if (c4135s0M100218i2 != null ? Intrinsics.m123810e(c4135s0M100218i2.m18773g(DealDiscoveryActivityViewModel.KEY_PERSIST_FILTER), Boxing.m123669a(true)) : false) {
            DealDiscoveryActivityViewModel.fetchDealsData$default(this.$viewmodel, null, 1, null);
            C33744n c33744nM100249A2 = this.$navController.m100249A();
            if (c33744nM100249A2 != null && (c4135s0M100218i = c33744nM100249A2.m100218i()) != null) {
                c4135s0M100218i.m18777l(DealDiscoveryActivityViewModel.KEY_PERSIST_FILTER, Boxing.m123669a(false));
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((NavGraphKt$allDealsScreen$1$1$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
