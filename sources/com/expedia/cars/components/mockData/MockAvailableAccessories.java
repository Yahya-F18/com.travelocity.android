package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.Accessory;
import com.expedia.cars.data.details.AvailableAccessories;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import md0.EnumC52003zu;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: MockAvailableAccessories.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockAvailableAccessories;", "", "<init>", "()V", "mockAvailableAccessories", "Lcom/expedia/cars/data/details/AvailableAccessories;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockAvailableAccessories {
    public static final int $stable = 0;

    @NotNull
    public static final MockAvailableAccessories INSTANCE = new MockAvailableAccessories();

    private MockAvailableAccessories() {
    }

    @NotNull
    public final AvailableAccessories mockAvailableAccessories() {
        return new AvailableAccessories(C41062e.m123518e(new Accessory("Infant Seat", new CarAnalytics("", "", ""), "InfantChildSeat", "Infant Seat", "$13", "per day", EnumC52003zu.f207886g, null)), "Requests cannot be guaranteed as they are subject to availability. Payment due at pick-up.", "Extras");
    }
}
