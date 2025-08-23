package com.expedia.creditcard.analytics.performance;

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

/* compiled from: CreditCardPillarPageKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/performance/CreditCardPillarPageKeyComponents;", "", "<init>", "()V", "keyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "keyComponentsIds", "", "", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CreditCardPillarPageKeyComponents {
    public static final int $stable = 0;

    @NotNull
    public final Set<KeyComponent> keyComponents() {
        ScreenId screenId = ScreenId.ONE_KEY_CREDIT_CARD_LANDING;
        return C41081x.m123634j(new KeyComponent(screenId, CreditCardPillarPageKeyComponentId.INELIGIBLE_MESSAGE_BANNER, C41062e.m123518e("CreditCardIneligibleMessageBanner"), null, 8, null), new KeyComponent(screenId, CreditCardPillarPageKeyComponentId.COMPARISON_HEADER, C41062e.m123518e("CreditCardComparisonHeader"), null, 8, null));
    }

    @NotNull
    public final List<String> keyComponentsIds() {
        Set<KeyComponent> setKeyComponents = keyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setKeyComponents, 10));
        Iterator<T> it = setKeyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
