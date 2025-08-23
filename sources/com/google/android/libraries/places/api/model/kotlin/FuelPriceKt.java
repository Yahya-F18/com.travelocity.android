package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.google.android.libraries.places.api.model.FuelPrice;
import com.google.android.libraries.places.api.model.Money;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"fuelPrice", "Lcom/google/android/libraries/places/api/model/FuelPrice;", "type", "Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;", AppsFlyerConstants.PRICE, "Lcom/google/android/libraries/places/api/model/Money;", "updateTime", "Ljava/time/Instant;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class FuelPriceKt {
    @NotNull
    public static final FuelPrice fuelPrice(@RecentlyNonNull FuelPrice.FuelType type, @RecentlyNonNull Money price, @RecentlyNonNull Instant updateTime) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        FuelPrice fuelPriceNewInstance = FuelPrice.newInstance(type, price, updateTime);
        Intrinsics.checkNotNullExpressionValue(fuelPriceNewInstance, "newInstance(...)");
        return fuelPriceNewInstance;
    }
}
