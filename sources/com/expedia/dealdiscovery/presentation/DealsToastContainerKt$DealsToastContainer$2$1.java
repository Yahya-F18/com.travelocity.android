package com.expedia.dealdiscovery.presentation;

import androidx.compose.material.C2749h3;
import com.expedia.account.presenter.Presenter;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DealsToastContainer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.DealsToastContainerKt$DealsToastContainer$2$1", m123675f = "DealsToastContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class DealsToastContainerKt$DealsToastContainer$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC84103o0 $scope;
    final /* synthetic */ C2749h3 $snackBarHostState;
    final /* synthetic */ String $toastMessage;
    int label;

    /* compiled from: DealsToastContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.DealsToastContainerKt$DealsToastContainer$2$1$1", m123675f = "DealsToastContainer.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.dealdiscovery.presentation.DealsToastContainerKt$DealsToastContainer$2$1$1 */
    public static final class C142981 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ C2749h3 $snackBarHostState;
        final /* synthetic */ String $toastMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142981(String str, C2749h3 c2749h3, Continuation<? super C142981> continuation) {
            super(2, continuation);
            this.$toastMessage = str;
            this.$snackBarHostState = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C142981(this.$toastMessage, this.$snackBarHostState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str = this.$toastMessage;
                if (str != null) {
                    C2749h3 c2749h3 = this.$snackBarHostState;
                    this.label = 1;
                    if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((C142981) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealsToastContainerKt$DealsToastContainer$2$1(InterfaceC84103o0 interfaceC84103o0, String str, C2749h3 c2749h3, Continuation<? super DealsToastContainerKt$DealsToastContainer$2$1> continuation) {
        super(2, continuation);
        this.$scope = interfaceC84103o0;
        this.$toastMessage = str;
        this.$snackBarHostState = c2749h3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DealsToastContainerKt$DealsToastContainer$2$1(this.$scope, this.$toastMessage, this.$snackBarHostState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        C84086k.m264625d(this.$scope, null, null, new C142981(this.$toastMessage, this.$snackBarHostState, null), 3, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((DealsToastContainerKt$DealsToastContainer$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
