package com.expedia.cars.dropoff;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: DropOffSelectionScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.dropoff.DropOffSelectionScreenKt$DropOffSelectionScreen$1$1", m123675f = "DropOffSelectionScreen.kt", m123676l = {77}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class DropOffSelectionScreenKt$DropOffSelectionScreen$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC5604i<DropOffSelectionViewEffect> $effect;
    final /* synthetic */ Function0<Unit> $onBackPressed;
    final /* synthetic */ Function1<String, Unit> $onNavigate;
    final /* synthetic */ Function1<String, Unit> $openWeb;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DropOffSelectionScreenKt$DropOffSelectionScreen$1$1(InterfaceC5604i<? extends DropOffSelectionViewEffect> interfaceC5604i, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function0<Unit> function0, Continuation<? super DropOffSelectionScreenKt$DropOffSelectionScreen$1$1> continuation) {
        super(2, continuation);
        this.$effect = interfaceC5604i;
        this.$onNavigate = function1;
        this.$openWeb = function12;
        this.$onBackPressed = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DropOffSelectionScreenKt$DropOffSelectionScreen$1$1(this.$effect, this.$onNavigate, this.$openWeb, this.$onBackPressed, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<DropOffSelectionViewEffect> interfaceC5604i = this.$effect;
            final Function1<String, Unit> function1 = this.$onNavigate;
            final Function1<String, Unit> function12 = this.$openWeb;
            final Function0<Unit> function0 = this.$onBackPressed;
            InterfaceC5606j<? super DropOffSelectionViewEffect> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.dropoff.DropOffSelectionScreenKt$DropOffSelectionScreen$1$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DropOffSelectionViewEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(DropOffSelectionViewEffect dropOffSelectionViewEffect, Continuation<? super Unit> continuation) {
                    DropOffSelectionScreenKt.observeDetailEffect(dropOffSelectionViewEffect, function1, function12, function0);
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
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
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((DropOffSelectionScreenKt$DropOffSelectionScreen$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
