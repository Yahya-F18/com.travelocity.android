package com.expedia.bookings.utils;

import com.expedia.bookings.services.LocalDateTypeAdapter;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CarDataUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/utils/CarDataUtils;", "", "<init>", "()V", "Lcom/google/gson/e;", "generateGson", "()Lcom/google/gson/e;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarDataUtils {
    public static final int $stable = 0;

    @NotNull
    public static final CarDataUtils INSTANCE = new CarDataUtils();

    private CarDataUtils() {
    }

    @JvmStatic
    @NotNull
    public static final C19427e generateGson() {
        C19427e c19427eM53935c = new C19428f().m53937e(LocalDate.class, new LocalDateTypeAdapter("yyyy-MM-dd")).m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
        return c19427eM53935c;
    }
}
