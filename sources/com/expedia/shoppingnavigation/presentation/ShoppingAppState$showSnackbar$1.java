package com.expedia.shoppingnavigation.presentation;

import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import com.expedia.data.SnackbarModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingAppState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.shoppingnavigation.presentation.ShoppingAppState$showSnackbar$1", m123675f = "ShoppingAppState.kt", m123676l = {31}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class ShoppingAppState$showSnackbar$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnackbarModel $snackbar;
    int label;
    final /* synthetic */ ShoppingAppState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingAppState$showSnackbar$1(ShoppingAppState shoppingAppState, SnackbarModel snackbarModel, Continuation<? super ShoppingAppState$showSnackbar$1> continuation) {
        super(2, continuation);
        this.this$0 = shoppingAppState;
        this.$snackbar = snackbarModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShoppingAppState$showSnackbar$1(this.this$0, this.$snackbar, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> onAction;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            C2749h3 snackbarHostState = this.this$0.getSnackbarHostState();
            String message = this.$snackbar.getMessage();
            String actionLabel = this.$snackbar.getActionLabel();
            EnumC2739f3 duration = this.$snackbar.getDuration();
            this.label = 1;
            obj = snackbarHostState.m10862d(message, actionLabel, duration, this);
            if (obj == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        if (((EnumC2754i3) obj) == EnumC2754i3.ActionPerformed && (onAction = this.$snackbar.getOnAction()) != null) {
            onAction.invoke();
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((ShoppingAppState$showSnackbar$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
