package com.expedia.bookings.affiliate;

import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import du3.C23268a;
import kotlin.C36771f4;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.affiliate.AffiliateActivity$updateAffiliateTokenOnSuccessfulAccountLink$job$1", m123675f = "AffiliateActivity.kt", m123676l = {84}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.bookings.affiliate.AffiliateActivity$updateAffiliateTokenOnSuccessfulAccountLink$job$1 */
/* loaded from: classes3.dex */
public final class C9974xd8b8e7f7 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AffiliateActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9974xd8b8e7f7(AffiliateActivity affiliateActivity, Continuation<? super C9974xd8b8e7f7> continuation) {
        super(2, continuation);
        this.this$0 = affiliateActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9974xd8b8e7f7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5625s0<String> interfaceC5625s0M110179j = C36771f4.f141304a.m110179j();
            final AffiliateActivity affiliateActivity = this.this$0;
            InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.affiliate.AffiliateActivity$updateAffiliateTokenOnSuccessfulAccountLink$job$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(String str, Continuation<? super Unit> continuation) {
                    if (str != null && str.length() != 0) {
                        affiliateActivity.getAffiliateTokenSource().setToken(str);
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5625s0M110179j.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C9974xd8b8e7f7) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
