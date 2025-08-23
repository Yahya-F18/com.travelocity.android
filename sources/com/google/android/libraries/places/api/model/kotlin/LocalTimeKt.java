package com.google.android.libraries.places.api.model.kotlin;

import com.expedia.creditcard.utils.CreditCardTimerFormatter;
import com.google.android.libraries.places.api.model.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, m122960d2 = {"localTime", "Lcom/google/android/libraries/places/api/model/LocalTime;", "hours", "", CreditCardTimerFormatter.MINUTES_KEY, "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class LocalTimeKt {
    @NotNull
    public static final LocalTime localTime(int i14, int i15) {
        LocalTime localTimeNewInstance = LocalTime.newInstance(i14, i15);
        Intrinsics.checkNotNullExpressionValue(localTimeNewInstance, "newInstance(...)");
        return localTimeNewInstance;
    }
}
