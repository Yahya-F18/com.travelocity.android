package com.expedia.bookings.repo.priceinsight;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jl2.AbstractC37071a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$invokeSuspend$$inlined$flatMapLatest$1", m123675f = "PriceInsightRepoHandler.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$invokeSuspend$$inlined$flatMapLatest$1 */
/* loaded from: classes4.dex */
public final class C12157xb0c891c extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends String>>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PriceInsightRepoHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12157xb0c891c(Continuation continuation, PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl) {
        super(3, continuation);
        this.this$0 = priceInsightRepoHandlerImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super List<? extends String>> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C12157xb0c891c c12157xb0c891c = new C12157xb0c891c(continuation, this.this$0);
        c12157xb0c891c.L$0 = interfaceC5606j;
        c12157xb0c891c.L$1 = bool;
        return c12157xb0c891c.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PriceInsightItem priceInsightItem;
        List<InsightCardContentItem> cardData;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            ArrayList arrayList = null;
            if (((Boolean) this.L$1).booleanValue() && (priceInsightItem = (PriceInsightItem) this.this$0._priceInsight.getValue()) != null && (cardData = priceInsightItem.getCardData()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : cardData) {
                    if (((InsightCardContentItem) obj2).getContent() instanceof AbstractC37071a.PriceInsightsCardContent) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AbstractC37071a content = ((InsightCardContentItem) it.next()).getContent();
                    Intrinsics.m123813h(content, "null cannot be cast to non-null type com.eg.shareduicomponents.priceinsight.InsightCardContent.PriceInsightsCardContent");
                    arrayList3.add(((AbstractC37071a.PriceInsightsCardContent) content).getSubscriptionId().toString());
                }
                arrayList = arrayList3;
            }
            InterfaceC5604i interfaceC5604iM25661L = C5608k.m25661L(arrayList);
            this.label = 1;
            if (C5608k.m25712y(interfaceC5606j, interfaceC5604iM25661L, this) == objM68194g) {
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
}
