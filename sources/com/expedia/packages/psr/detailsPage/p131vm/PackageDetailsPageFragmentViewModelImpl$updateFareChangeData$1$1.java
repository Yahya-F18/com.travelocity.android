package com.expedia.packages.psr.detailsPage.p131vm;

import aw3.InterfaceC5606j;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p699wb.AndroidMishopSharedUIUpdateProductMutation;

/* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/d$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$updateFareChangeData$1$1", m123675f = "PackageDetailsPageFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackageDetailsPageFragmentViewModelImpl$updateFareChangeData$1$1 extends SuspendLambda implements Function2<InterfaceC5606j<? super NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data>>, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PackageDetailsPageFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageDetailsPageFragmentViewModelImpl$updateFareChangeData$1$1(PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl, Continuation<? super PackageDetailsPageFragmentViewModelImpl$updateFareChangeData$1$1> continuation) {
        super(2, continuation);
        this.this$0 = packageDetailsPageFragmentViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackageDetailsPageFragmentViewModelImpl$updateFareChangeData$1$1(this.this$0, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC5606j<? super NetworkResult<AndroidMishopSharedUIUpdateProductMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
        return ((PackageDetailsPageFragmentViewModelImpl$updateFareChangeData$1$1) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.this$0.setState(new Function1<PackageDetailsPageState, PackageDetailsPageState>() { // from class: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$updateFareChangeData$1$1.1
            @Override // kotlin.jvm.functions.Function1
            public final PackageDetailsPageState invoke(PackageDetailsPageState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return PackageDetailsPageState.copy$default(setState, true, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, false, 131070, null);
            }
        });
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
        return invoke2((InterfaceC5606j<? super NetworkResult<AndroidMishopSharedUIUpdateProductMutation.Data>>) interfaceC5606j, continuation);
    }
}
