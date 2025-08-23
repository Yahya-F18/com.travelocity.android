package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"timeOfWeek", "Lcom/google/android/libraries/places/api/model/TimeOfWeek;", "day", "Lcom/google/android/libraries/places/api/model/DayOfWeek;", "localTime", "Lcom/google/android/libraries/places/api/model/LocalTime;", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/model/TimeOfWeek$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class TimeOfWeekKt {
    @NotNull
    public static final TimeOfWeek timeOfWeek(@RecentlyNonNull DayOfWeek day, @RecentlyNonNull LocalTime localTime, Function1<? super TimeOfWeek.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(day, "day");
        Intrinsics.checkNotNullParameter(localTime, "localTime");
        TimeOfWeek.Builder builder = TimeOfWeek.builder(day, localTime);
        if (function1 != null) {
            function1.invoke(builder);
        }
        TimeOfWeek timeOfWeekBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(timeOfWeekBuild, "build(...)");
        return timeOfWeekBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ TimeOfWeek timeOfWeek$default(@RecentlyNonNull DayOfWeek dayOfWeek, @RecentlyNonNull LocalTime localTime, @RecentlyNonNull Function1 function1, int i14, @RecentlyNonNull Object obj) {
        if ((i14 & 4) != 0) {
            function1 = null;
        }
        return timeOfWeek(dayOfWeek, localTime, function1);
    }
}
