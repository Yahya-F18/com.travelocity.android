package com.expedia.trips.template;

import android.content.Context;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import tv2.C74244j;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTemplateViewFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.TripsTemplateViewFragment$onViewCreated$1$1$1$1$1", m123675f = "TripsTemplateViewFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateViewFragment$onViewCreated$1$1$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC77835d $signalProvider;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TripsTemplateViewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsTemplateViewFragment$onViewCreated$1$1$1$1$1(InterfaceC77835d interfaceC77835d, TripsTemplateViewFragment tripsTemplateViewFragment, Continuation<? super TripsTemplateViewFragment$onViewCreated$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$signalProvider = interfaceC77835d;
        this.this$0 = tripsTemplateViewFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(TripsTemplateViewFragment tripsTemplateViewFragment, C74244j c74244j) {
        TripsTemplateFragmentViewModel viewModel = tripsTemplateViewFragment.getViewModel();
        String payload = c74244j.getPayload();
        Context contextRequireContext = tripsTemplateViewFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        viewModel.launchDeepLinkWebViewActivity(payload, contextRequireContext);
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TripsTemplateViewFragment$onViewCreated$1$1$1$1$1 tripsTemplateViewFragment$onViewCreated$1$1$1$1$1 = new TripsTemplateViewFragment$onViewCreated$1$1$1$1$1(this.$signalProvider, this.this$0, continuation);
        tripsTemplateViewFragment$onViewCreated$1$1$1$1$1.L$0 = obj;
        return tripsTemplateViewFragment$onViewCreated$1$1$1$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
        InterfaceC77835d interfaceC77835d = this.$signalProvider;
        final TripsTemplateViewFragment tripsTemplateViewFragment = this.this$0;
        Function1 function1 = new Function1() { // from class: com.expedia.trips.template.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TripsTemplateViewFragment$onViewCreated$1$1$1$1$1.invokeSuspend$lambda$0(tripsTemplateViewFragment, (C74244j) obj2);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C74244j.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripsTemplateViewFragment$onViewCreated$1$1$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
