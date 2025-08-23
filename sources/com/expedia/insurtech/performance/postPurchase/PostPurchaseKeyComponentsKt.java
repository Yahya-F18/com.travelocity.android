package com.expedia.insurtech.performance.postPurchase;

import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, m122960d2 = {"getInsurtechPostPurchaseComponentIds", "", "", "getInsurtechPostPurchaseKeyComponent", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "insurtech_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PostPurchaseKeyComponentsKt {
    @NotNull
    public static final List<String> getInsurtechPostPurchaseComponentIds() {
        Set<KeyComponent> insurtechPostPurchaseKeyComponent = getInsurtechPostPurchaseKeyComponent();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(insurtechPostPurchaseKeyComponent, 10));
        Iterator<T> it = insurtechPostPurchaseKeyComponent.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public static final Set<KeyComponent> getInsurtechPostPurchaseKeyComponent() {
        ScreenId screenId = ScreenId.INSURTECH_POST_PURCHASE_CHECKOUT;
        return C41081x.m123632h(new KeyComponent(screenId, PostPurchaseComponentId.POST_PURCHASE_SHOPPING, C41062e.m123518e("InsuranceShoppingComponent"), null, 8, null), new KeyComponent(screenId, PostPurchaseComponentId.POST_PURCHASE_PAYMENT, C41062e.m123518e("PaymentModule"), null, 8, null));
    }
}
