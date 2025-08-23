package com.expedia.bookings.storefront.priceinsight;

import com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import java.util.ArrayList;
import java.util.List;
import jl2.AbstractC37071a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItemFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\rJ;\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactoryImpl;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "<init>", "()V", "priceInsightItem", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "data", "priceInsightLivePrices", "", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "isFnFVersion", "", "shouldAddBottomPadding", "(Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "refreshLivePriceItem", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceInsightItemFactoryImpl implements PriceInsightItemFactory {
    public static final int $stable = 0;

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.ArrayList, java.util.Collection] */
    private final PriceInsightItem refreshLivePriceItem(PriceInsightItem data, List<PriceInsightLivePriceItem> priceInsightLivePrices, Boolean isFnFVersion, Boolean shouldAddBottomPadding) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = data.getCardData();
        for (PriceInsightLivePriceItem priceInsightLivePriceItem : priceInsightLivePrices) {
            Iterable<InsightCardContentItem> iterable = (Iterable) objectRef.f160328d;
            ?? arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
            for (InsightCardContentItem insightCardContentItemCopy$default : iterable) {
                AbstractC37071a content = insightCardContentItemCopy$default.getContent();
                if (!(content instanceof AbstractC37071a.DealsInsightsCardContent)) {
                    if (!(content instanceof AbstractC37071a.PriceInsightsCardContent)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC37071a content2 = insightCardContentItemCopy$default.getContent();
                    Intrinsics.m123813h(content2, "null cannot be cast to non-null type com.eg.shareduicomponents.priceinsight.InsightCardContent.PriceInsightsCardContent");
                    AbstractC37071a.PriceInsightsCardContent priceInsightsCardContent = (AbstractC37071a.PriceInsightsCardContent) content2;
                    if (Intrinsics.m123810e(priceInsightsCardContent.getSubscriptionId(), priceInsightLivePriceItem.getLivePriceContent().getSubscriptionId())) {
                        insightCardContentItemCopy$default = InsightCardContentItem.copy$default(insightCardContentItemCopy$default, AbstractC37071a.PriceInsightsCardContent.m110914b(priceInsightsCardContent, null, null, null, null, priceInsightLivePriceItem.getLivePriceContent(), null, false, null, 239, null), null, null, null, null, 30, null);
                    }
                }
                arrayList.add(insightCardContentItemCopy$default);
            }
            objectRef.f160328d = arrayList;
        }
        return PriceInsightItem.copy$default(data, null, (List) objectRef.f160328d, null, isFnFVersion, shouldAddBottomPadding, 5, null);
    }

    public static /* synthetic */ PriceInsightItem refreshLivePriceItem$default(PriceInsightItemFactoryImpl priceInsightItemFactoryImpl, PriceInsightItem priceInsightItem, List list, Boolean bool, Boolean bool2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            bool = null;
        }
        if ((i14 & 8) != 0) {
            bool2 = null;
        }
        return priceInsightItemFactoryImpl.refreshLivePriceItem(priceInsightItem, list, bool, bool2);
    }

    @Override // com.expedia.bookings.storefront.priceinsight.PriceInsightItemFactory
    @NotNull
    public PriceInsightItem priceInsightItem(@NotNull PriceInsightItem data, @NotNull List<PriceInsightLivePriceItem> priceInsightLivePrices, Boolean isFnFVersion, Boolean shouldAddBottomPadding) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(priceInsightLivePrices, "priceInsightLivePrices");
        return refreshLivePriceItem(data, priceInsightLivePrices, isFnFVersion, shouldAddBottomPadding);
    }
}
