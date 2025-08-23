package com.expedia.packages.udpContainer.viewmodel;

import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p699wb.PackagesRemoveProductMutation;

/* compiled from: PackageUDPContainerViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/expedia/packages/utils/NetworkResult;", "Lwb/x0$b;", "it", "", "<anonymous>", "(Lcom/expedia/packages/utils/NetworkResult;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleRemoveFromPackage$1$2", m123675f = "PackageUDPContainerViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackageUDPContainerViewModelImpl$handleRemoveFromPackage$1$2 extends SuspendLambda implements Function2<NetworkResult<? extends PackagesRemoveProductMutation.Data>, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PackageUDPContainerViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageUDPContainerViewModelImpl$handleRemoveFromPackage$1$2(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, Continuation<? super PackageUDPContainerViewModelImpl$handleRemoveFromPackage$1$2> continuation) {
        super(2, continuation);
        this.this$0 = packageUDPContainerViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackageUDPContainerViewModelImpl$handleRemoveFromPackage$1$2(this.this$0, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(NetworkResult<PackagesRemoveProductMutation.Data> networkResult, Continuation<? super Unit> continuation) {
        return ((PackageUDPContainerViewModelImpl$handleRemoveFromPackage$1$2) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.this$0.packagesLoaderState.setValue(Boxing.m123669a(false));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(NetworkResult<? extends PackagesRemoveProductMutation.Data> networkResult, Continuation<? super Unit> continuation) {
        return invoke2((NetworkResult<PackagesRemoveProductMutation.Data>) networkResult, continuation);
    }
}
