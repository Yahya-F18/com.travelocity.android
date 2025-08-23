package com.expedia.bookings.launch;

import com.p063eg.android.core.template.models.TemplateState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/eg/android/core/template/models/TemplateState;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1 extends SuspendLambda implements Function2<TemplateState, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1(Continuation<? super PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1 phoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1 = new PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1(continuation);
        phoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1.L$0 = obj;
        return phoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(TemplateState templateState, Continuation<? super Boolean> continuation) {
        return ((PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1) create(templateState, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        TemplateState templateState = (TemplateState) this.L$0;
        return Boxing.m123669a((templateState instanceof TemplateState.Loaded) || (templateState instanceof TemplateState.Error));
    }
}
