package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.TitleSubInfo;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: MockTitleSubInfo.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockTitleSubInfo;", "", "<init>", "()V", "titleSubInfo", "Lcom/expedia/cars/data/details/TitleSubInfo;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockTitleSubInfo {
    public static final int $stable = 0;

    @NotNull
    public static final MockTitleSubInfo INSTANCE = new MockTitleSubInfo();

    private MockTitleSubInfo() {
    }

    @NotNull
    public final TitleSubInfo titleSubInfo() {
        return new TitleSubInfo("Save time with Skip-the-counter service", C41063f.m123530q("Skip visiting the counter at the pick-up location", "Save time and go straight to your car", "No paperwork required during pick-up"));
    }
}
