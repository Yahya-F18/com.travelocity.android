package com.expedia.packages.psr.common.sharedUI.compose.map;

import bk2.AbstractC6678a;
import du3.C23268a;
import kotlin.AbstractC21841u;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesMap.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$PackagesMap$2$1$1", m123675f = "PackagesMap.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesMapKt$PackagesMap$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<AbstractC6678a, Unit> $mapInteraction;
    final /* synthetic */ InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> $selectedPackageCard;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PackagesMapKt$PackagesMap$2$1$1(InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> interfaceC53449i1, Function1<? super AbstractC6678a, Unit> function1, Continuation<? super PackagesMapKt$PackagesMap$2$1$1> continuation) {
        super(2, continuation);
        this.$selectedPackageCard = interfaceC53449i1;
        this.$mapInteraction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesMapKt$PackagesMap$2$1$1(this.$selectedPackageCard, this.$mapInteraction, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        PackagesMapKt.PackagesMap$hideCard(this.$selectedPackageCard, this.$mapInteraction);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackagesMapKt$PackagesMap$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
