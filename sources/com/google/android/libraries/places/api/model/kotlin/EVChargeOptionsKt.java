package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.ConnectorAggregation;
import com.google.android.libraries.places.api.model.EVChargeOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m122960d2 = {"evChargeOptions", "Lcom/google/android/libraries/places/api/model/EVChargeOptions;", "connectorCount", "", "connectorAggregations", "", "Lcom/google/android/libraries/places/api/model/ConnectorAggregation;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class EVChargeOptionsKt {
    @NotNull
    public static final EVChargeOptions evChargeOptions(int i14, @RecentlyNonNull List<? extends ConnectorAggregation> connectorAggregations) {
        Intrinsics.checkNotNullParameter(connectorAggregations, "connectorAggregations");
        EVChargeOptions eVChargeOptionsNewInstance = EVChargeOptions.newInstance(Integer.valueOf(i14), connectorAggregations);
        Intrinsics.checkNotNullExpressionValue(eVChargeOptionsNewInstance, "newInstance(...)");
        return eVChargeOptionsNewInstance;
    }
}
