package com.expedia.insurtech.presentation;

import com.expedia.bookings.androidcommon.extensions.StringExtensionsKt;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma2.PostPurchaseScrollUISignal;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechPostPurchaseActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$PostPurchaseContent$1$1", m123675f = "InsurtechPostPurchaseActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InsurtechPostPurchaseActivity$PostPurchaseContent$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<String> $toolbarTitle$delegate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InsurtechPostPurchaseActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsurtechPostPurchaseActivity$PostPurchaseContent$1$1(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super InsurtechPostPurchaseActivity$PostPurchaseContent$1$1> continuation) {
        super(2, continuation);
        this.this$0 = insurtechPostPurchaseActivity;
        this.$toolbarTitle$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(InterfaceC53449i1 interfaceC53449i1, PostPurchaseScrollUISignal postPurchaseScrollUISignal) {
        String headingTitle = postPurchaseScrollUISignal.getPayload().getHeadingTitle();
        interfaceC53449i1.setValue(headingTitle != null ? StringExtensionsKt.capitalizeWords(headingTitle) : null);
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InsurtechPostPurchaseActivity$PostPurchaseContent$1$1 insurtechPostPurchaseActivity$PostPurchaseContent$1$1 = new InsurtechPostPurchaseActivity$PostPurchaseContent$1$1(this.this$0, this.$toolbarTitle$delegate, continuation);
        insurtechPostPurchaseActivity$PostPurchaseContent$1$1.L$0 = obj;
        return insurtechPostPurchaseActivity$PostPurchaseContent$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
        InterfaceC77835d signalProvider = this.this$0.getSignalProvider();
        final InterfaceC53449i1<String> interfaceC53449i1 = this.$toolbarTitle$delegate;
        Function1 function1 = new Function1() { // from class: com.expedia.insurtech.presentation.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return InsurtechPostPurchaseActivity$PostPurchaseContent$1$1.invokeSuspend$lambda$0(interfaceC53449i1, (PostPurchaseScrollUISignal) obj2);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(PostPurchaseScrollUISignal.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((InsurtechPostPurchaseActivity$PostPurchaseContent$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
