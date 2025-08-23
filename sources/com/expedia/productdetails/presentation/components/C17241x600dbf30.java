package com.expedia.productdetails.presentation.components;

import com.expedia.productdetails.presentation.components.GuestChoiceV2Component;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: SignalExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.productdetails.presentation.components.ProductHighlightedBenefitsComponent$ComponentView$$inlined$subscribeComposable$1 */
/* loaded from: classes6.dex */
public final class C17241x600dbf30 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $onError;
    final /* synthetic */ Function1 $onSignal;
    final /* synthetic */ CoroutineContext $signalDispatcher;
    final /* synthetic */ InterfaceC77835d $this_subscribeComposable;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17241x600dbf30(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
        super(2, continuation);
        this.$this_subscribeComposable = interfaceC77835d;
        this.$signalDispatcher = coroutineContext;
        this.$onError = function1;
        this.$onSignal = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C17241x600dbf30 c17241x600dbf30 = new C17241x600dbf30(this.$this_subscribeComposable, this.$signalDispatcher, this.$onError, this.$onSignal, continuation);
        c17241x600dbf30.L$0 = obj;
        return c17241x600dbf30;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
        this.$this_subscribeComposable.subscribe(Reflection.m123839c(GuestChoiceV2Component.GuestChoiceV2Signal.class), interfaceC84103o0, this.$signalDispatcher, this.$onError, this.$onSignal);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C17241x600dbf30) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
