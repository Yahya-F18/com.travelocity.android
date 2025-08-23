package com.expedia.packages.psr.network.details;

import aw3.InterfaceC5606j;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import eg.PackageDetailsQuery;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import uz2.AbstractC76863d;

/* compiled from: PSRDetailsPageNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "Leg/d$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.network.details.PSRDetailsPageNetworkDataSource$packageDetails$packagesDetailQuery$1", m123675f = "PSRDetailsPageNetworkDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.packages.psr.network.details.PSRDetailsPageNetworkDataSource$packageDetails$packagesDetailQuery$1 */
/* loaded from: classes6.dex */
public final class C16732xd7e19b82 extends SuspendLambda implements Function2<InterfaceC5606j<? super NetworkResult<? extends PackageDetailsQuery.Data>>, Continuation<? super Unit>, Object> {
    int label;

    public C16732xd7e19b82(Continuation<? super C16732xd7e19b82> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C16732xd7e19b82(continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC5606j<? super NetworkResult<PackageDetailsQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
        return ((C16732xd7e19b82) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        new NetworkResult(new AbstractC76863d.Error(null, new Throwable("Incorrect Params"), null, null, C41077t.m123590j(), 12, null), null, 2, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super NetworkResult<? extends PackageDetailsQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
        return invoke2((InterfaceC5606j<? super NetworkResult<PackageDetailsQuery.Data>>) interfaceC5606j, continuation);
    }
}
