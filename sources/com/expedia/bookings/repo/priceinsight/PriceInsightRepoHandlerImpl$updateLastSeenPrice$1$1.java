package com.expedia.bookings.repo.priceinsight;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import fw3.C28469j;
import jl2.PriceInsightLivePriceContent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import ma.C46469e;
import p457nx.UpdateLastSeenPriceMutation;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightRepoHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1", m123675f = "PriceInsightRepoHandler.kt", m123676l = {141}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $lastSeenPrice;
    final /* synthetic */ PriceInsightLivePriceContent $priceInsightLivePriceItem;
    int label;
    final /* synthetic */ PriceInsightRepoHandlerImpl this$0;

    /* compiled from: PriceInsightRepoHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u00030\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Law3/j;", "Lma/e;", "Lnx/d$b;", "Lkotlin/jvm/internal/EnhancedNullability;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1$1", m123675f = "PriceInsightRepoHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1$1 */
    public static final class C121621 extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<UpdateLastSeenPriceMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        public C121621(Continuation<? super C121621> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super C46469e<UpdateLastSeenPriceMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return new C121621(continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceInsightRepoHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/e;", "Lnx/d$b;", "Lkotlin/jvm/internal/EnhancedNullability;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1$2", m123675f = "PriceInsightRepoHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1$2 */
    public static final class C121632 extends SuspendLambda implements Function2<C46469e<UpdateLastSeenPriceMutation.Data>, Continuation<? super Unit>, Object> {
        int label;

        public C121632(Continuation<? super C121632> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C121632(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<UpdateLastSeenPriceMutation.Data> c46469e, Continuation<? super Unit> continuation) {
            return ((C121632) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1(PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl, PriceInsightLivePriceContent priceInsightLivePriceContent, String str, Continuation<? super PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1> continuation) {
        super(2, continuation);
        this.this$0 = priceInsightRepoHandlerImpl;
        this.$priceInsightLivePriceItem = priceInsightLivePriceContent;
        this.$lastSeenPrice = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1(this.this$0, this.$priceInsightLivePriceItem, this.$lastSeenPrice, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i interfaceC5604iM25688g = C5608k.m25688g(C28469j.m84800b(this.this$0.priceInsightRepo.updateLastSeenPrice(this.$priceInsightLivePriceItem.getSubscriptionId(), this.$lastSeenPrice)), new C121621(null));
            C121632 c121632 = new C121632(null);
            this.label = 1;
            if (C5608k.m25696k(interfaceC5604iM25688g, c121632, this) == objM68194g) {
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
        return ((PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
