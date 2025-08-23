package com.google.android.libraries.places.api.model.kotlin;

import com.google.android.libraries.places.api.model.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0003¨\u0006\u0006"}, m122960d2 = {"localDate", "Lcom/google/android/libraries/places/api/model/LocalDate;", "year", "", "month", "day", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class LocalDateKt {
    @NotNull
    public static final LocalDate localDate(int i14, int i15, int i16) {
        LocalDate localDateNewInstance = LocalDate.newInstance(i14, i15, i16);
        Intrinsics.checkNotNullExpressionValue(localDateNewInstance, "newInstance(...)");
        return localDateNewInstance;
    }
}
