package com.expedia.bookings.utils;

import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinExt.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a#\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0001*\u0002H\u00022\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005\u001a+\u0010\u0006\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0001*\u0002H\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, m122960d2 = {"getPrivateProperty", "", "T", "variableName", "", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "setAndReturnPrivateProperty", "data", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class KotlinExtKt {
    public static final <T> Object getPrivateProperty(@NotNull T t14, @NotNull String variableName) throws NoSuchFieldException, SecurityException {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(variableName, "variableName");
        Field declaredField = t14.getClass().getDeclaredField(variableName);
        declaredField.setAccessible(true);
        return declaredField.get(t14);
    }

    public static final <T> Object setAndReturnPrivateProperty(@NotNull T t14, @NotNull String variableName, @NotNull Object data) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(variableName, "variableName");
        Intrinsics.checkNotNullParameter(data, "data");
        Field declaredField = t14.getClass().getDeclaredField(variableName);
        declaredField.setAccessible(true);
        declaredField.set(t14, data);
        return declaredField.get(t14);
    }
}
