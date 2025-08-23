package com.expedia.destination.travelguide;

import androidx.compose.foundation.gestures.C1931p;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p165d1.C21061g;
import p165d1.C21062h;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;

/* compiled from: TravelGuideScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.destination.travelguide.TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1", m123675f = "TravelGuideScreen.kt", m123676l = {123}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1 extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callbackBackButton;
    final /* synthetic */ InterfaceC53449i1<Boolean> $hasNavigatedBack$delegate;
    final /* synthetic */ InterfaceC53449i1<C21061g> $offsetX;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1(InterfaceC53449i1<C21061g> interfaceC53449i1, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1> continuation) {
        super(2, continuation);
        this.$offsetX = interfaceC53449i1;
        this.$callbackBackButton = function0;
        this.$hasNavigatedBack$delegate = interfaceC53449i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(InterfaceC53449i1 interfaceC53449i1, Function0 function0, InterfaceC53449i1 interfaceC53449i12, PointerInputChange pointerInputChange, float f14) {
        interfaceC53449i1.setValue(C21061g.m61887d(C21062h.m61909a(f14, 0.0f)));
        if (f14 > 150.0f && !TravelGuideScreenKt.TravelGuideScreen$lambda$11(interfaceC53449i12)) {
            TravelGuideScreenKt.TravelGuideScreen$lambda$12(interfaceC53449i12, true);
            function0.invoke();
        }
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1 travelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1 = new TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1(this.$offsetX, this.$callbackBackButton, this.$hasNavigatedBack$delegate, continuation);
        travelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1.L$0 = obj;
        return travelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.L$0;
            final InterfaceC53449i1<C21061g> interfaceC53449i1 = this.$offsetX;
            final Function0<Unit> function0 = this.$callbackBackButton;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$hasNavigatedBack$delegate;
            Function2 function2 = new Function2() { // from class: com.expedia.destination.travelguide.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1.invokeSuspend$lambda$0(interfaceC53449i1, function0, interfaceC53449i12, (PointerInputChange) obj2, ((Float) obj3).floatValue());
                }
            };
            this.label = 1;
            if (C1931p.m6990l(interfaceC45853e0, null, null, null, function2, this, 7, null) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
        return ((TravelGuideScreenKt$TravelGuideScreen$gestureModifier$1$1) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
