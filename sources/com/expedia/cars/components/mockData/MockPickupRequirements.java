package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CardRequirement;
import com.expedia.cars.data.details.PickupRequirements;
import com.expedia.cars.data.details.Url;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: MockPickupRequirements.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockPickupRequirements;", "", "<init>", "()V", "mockPickupRequirement", "Lcom/expedia/cars/data/details/PickupRequirements;", "mockCardRequirement", "Lcom/expedia/cars/data/details/CardRequirement;", TextNodeElement.JSON_PROPERTY_TEXT, "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockPickupRequirements {
    public static final int $stable = 0;

    @NotNull
    public static final MockPickupRequirements INSTANCE = new MockPickupRequirements();

    private MockPickupRequirements() {
    }

    private final CardRequirement mockCardRequirement(String text) {
        return new CardRequirement(CarDetailsMockKt.mockDetailIcon(""), text, new CarActionableItem(CarDetailsMockKt.mockAction(), CarDetailsMockKt.mockDetailIcon(""), null, "Pick-up requirements", new Url("", "")));
    }

    @NotNull
    public final PickupRequirements mockPickupRequirement() {
        return new PickupRequirements("Pick-up requirements", mockCardRequirement("Valid driver's license."), mockCardRequirement("Your credit card. Check rental policies to see if debit cards are accepted."), new CarAnalytics("", "", ""));
    }
}
