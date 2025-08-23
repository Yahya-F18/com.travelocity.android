package com.expedia.creditcard.application.presentation;

import aw3.C5608k;
import aw3.InterfaceC5605i0;
import com.expedia.creditcard.application.data.model.CreditCardApplicationEvent;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardApplicationActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.creditcard.application.presentation.CreditCardApplicationActivity$Content$1$1", m123675f = "CreditCardApplicationActivity.kt", m123676l = {55}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class CreditCardApplicationActivity$Content$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CreditCardApplicationActivity this$0;

    /* compiled from: CreditCardApplicationActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.creditcard.application.presentation.CreditCardApplicationActivity$Content$1$1$1", m123675f = "CreditCardApplicationActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.creditcard.application.presentation.CreditCardApplicationActivity$Content$1$1$1 */
    public static final class C142431 extends SuspendLambda implements Function2<CreditCardApplicationEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CreditCardApplicationActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142431(CreditCardApplicationActivity creditCardApplicationActivity, Continuation<? super C142431> continuation) {
            super(2, continuation);
            this.this$0 = creditCardApplicationActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C142431 c142431 = new C142431(this.this$0, continuation);
            c142431.L$0 = obj;
            return c142431;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CreditCardApplicationEvent creditCardApplicationEvent, Continuation<? super Unit> continuation) {
            return ((C142431) create(creditCardApplicationEvent, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CreditCardApplicationEvent creditCardApplicationEvent = (CreditCardApplicationEvent) this.L$0;
            if (creditCardApplicationEvent instanceof CreditCardApplicationEvent.Navigate) {
                this.this$0.handleNavigateEvent$credit_card_release((CreditCardApplicationEvent.Navigate) creditCardApplicationEvent);
            }
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditCardApplicationActivity$Content$1$1(CreditCardApplicationActivity creditCardApplicationActivity, Continuation<? super CreditCardApplicationActivity$Content$1$1> continuation) {
        super(2, continuation);
        this.this$0 = creditCardApplicationActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreditCardApplicationActivity$Content$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5605i0<CreditCardApplicationEvent> events = this.this$0.getViewModel().getEvents();
            C142431 c142431 = new C142431(this.this$0, null);
            this.label = 1;
            if (C5608k.m25696k(events, c142431, this) == objM68194g) {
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
        return ((CreditCardApplicationActivity$Content$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
