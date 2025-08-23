package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.Url;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: MockLocationDetails.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/bv;", "actionType", "Lcom/expedia/cars/data/details/Url;", "url", "Lcom/expedia/cars/data/details/CarActionableItem;", "getMockCarActionableItem", "(Ljava/lang/String;Lmd0/bv;Lcom/expedia/cars/data/details/Url;)Lcom/expedia/cars/data/details/CarActionableItem;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockLocationDetailsKt {
    @NotNull
    public static final CarActionableItem getMockCarActionableItem(@NotNull String text, @NotNull EnumC47048bv actionType, Url url) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new CarActionableItem(new Action("Pick-up location map view", actionType, new CarAnalytics("", "click-details-pickup-ViewInMap-clicked", "CAR.Details.PickUp.ViewInMap.Clicked")), null, null, text, url);
    }
}
