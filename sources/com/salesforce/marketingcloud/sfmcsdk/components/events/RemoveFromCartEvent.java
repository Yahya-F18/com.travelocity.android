package com.salesforce.marketingcloud.sfmcsdk.components.events;

import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CartEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/components/events/RemoveFromCartEvent;", "Lcom/salesforce/marketingcloud/sfmcsdk/components/events/CartEvent;", "lineItem", "Lcom/salesforce/marketingcloud/sfmcsdk/components/events/LineItem;", "(Lcom/salesforce/marketingcloud/sfmcsdk/components/events/LineItem;)V", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class RemoveFromCartEvent extends CartEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveFromCartEvent(@NotNull LineItem lineItem) {
        super("Remove From Cart", C41062e.m123518e(lineItem), null);
        Intrinsics.checkNotNullParameter(lineItem, "lineItem");
    }
}
