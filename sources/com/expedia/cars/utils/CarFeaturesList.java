package com.expedia.cars.utils;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/cars/utils/CarFeaturesList;", "", "<init>", "()V", "FEATURES_ROW_SET", "", "", "getFEATURES_ROW_SET", "()Ljava/util/Set;", "FEATURES_COLUMN_SET", "getFEATURES_COLUMN_SET", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarFeaturesList {

    @NotNull
    public static final CarFeaturesList INSTANCE = new CarFeaturesList();

    @NotNull
    private static final Set<String> FEATURES_ROW_SET = C41081x.m123634j("person", "transmission");

    @NotNull
    private static final Set<String> FEATURES_COLUMN_SET = C41081x.m123634j("speed", "cleanliness", "flight_takeoff", "done");
    public static final int $stable = 8;

    private CarFeaturesList() {
    }

    @NotNull
    public final Set<String> getFEATURES_COLUMN_SET() {
        return FEATURES_COLUMN_SET;
    }

    @NotNull
    public final Set<String> getFEATURES_ROW_SET() {
        return FEATURES_ROW_SET;
    }
}
