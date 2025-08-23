package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Leg;
import com.google.android.libraries.places.api.model.RoutingSummary;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, m122960d2 = {"routingSummary", "Lcom/google/android/libraries/places/api/model/RoutingSummary;", "legs", "", "Lcom/google/android/libraries/places/api/model/Leg;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class RoutingSummaryKt {
    @NotNull
    public static final RoutingSummary routingSummary(@RecentlyNonNull List<? extends Leg> legs) {
        Intrinsics.checkNotNullParameter(legs, "legs");
        RoutingSummary routingSummaryNewInstance = RoutingSummary.newInstance(legs);
        Intrinsics.checkNotNullExpressionValue(routingSummaryNewInstance, "newInstance(...)");
        return routingSummaryNewInstance;
    }
}
