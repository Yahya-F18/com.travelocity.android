package com.expedia.android.maps.compose;

import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: UpdatedEffect.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.compose.UpdatedEffectKt$UpdatedEffect$1$1", m123675f = "UpdatedEffect.kt", m123676l = {21}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class UpdatedEffectKt$UpdatedEffect$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isTriggered$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UpdatedEffectKt$UpdatedEffect$1$1(Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super UpdatedEffectKt$UpdatedEffect$1$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$isTriggered$delegate = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UpdatedEffectKt$UpdatedEffect$1$1 updatedEffectKt$UpdatedEffect$1$1 = new UpdatedEffectKt$UpdatedEffect$1$1(this.$block, this.$isTriggered$delegate, continuation);
        updatedEffectKt$UpdatedEffect$1$1.L$0 = obj;
        return updatedEffectKt$UpdatedEffect$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            if (UpdatedEffectKt.UpdatedEffect$lambda$1(this.$isTriggered$delegate)) {
                Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (function2.invoke(interfaceC84103o0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                UpdatedEffectKt.UpdatedEffect$lambda$2(this.$isTriggered$delegate, true);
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
        return ((UpdatedEffectKt$UpdatedEffect$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
