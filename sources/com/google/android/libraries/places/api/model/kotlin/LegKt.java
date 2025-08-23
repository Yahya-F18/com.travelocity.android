package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.google.android.libraries.places.api.model.Leg;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"leg", "Lcom/google/android/libraries/places/api/model/Leg;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "Ljava/time/Duration;", "distanceMeters", "", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class LegKt {
    @NotNull
    public static final Leg leg(@RecentlyNonNull Duration duration, int i14) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Leg legNewInstance = Leg.newInstance(duration, i14);
        Intrinsics.checkNotNullExpressionValue(legNewInstance, "newInstance(...)");
        return legNewInstance;
    }
}
