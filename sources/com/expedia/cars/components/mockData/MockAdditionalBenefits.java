package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.AdditionalBenefits;
import com.expedia.cars.data.details.BenefitItem;
import com.expedia.cars.data.details.Icon;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import org.jetbrains.annotations.NotNull;

/* compiled from: MockAdditionalBenefits.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockAdditionalBenefits;", "", "<init>", "()V", "additionalBenefits", "Lcom/expedia/cars/data/details/AdditionalBenefits;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockAdditionalBenefits {
    public static final int $stable = 0;

    @NotNull
    public static final MockAdditionalBenefits INSTANCE = new MockAdditionalBenefits();

    private MockAdditionalBenefits() {
    }

    @NotNull
    public final AdditionalBenefits additionalBenefits() {
        return new AdditionalBenefits("Additional benefits with this car rental", C41062e.m123518e(new BenefitItem("Skip-the-counter", new Icon("", "done", "icon__done", null, null))));
    }
}
