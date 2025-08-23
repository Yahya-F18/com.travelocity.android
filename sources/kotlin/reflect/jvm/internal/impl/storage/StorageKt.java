package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: storage.kt */
/* loaded from: classes11.dex */
public final class StorageKt {
    @NotNull
    /* renamed from: a */
    public static final <T> T m129397a(@NotNull NotNullLazyValue<? extends T> notNullLazyValue, Object obj, @NotNull KProperty<?> p14) {
        Intrinsics.checkNotNullParameter(notNullLazyValue, "<this>");
        Intrinsics.checkNotNullParameter(p14, "p");
        return notNullLazyValue.invoke();
    }

    /* renamed from: b */
    public static final <T> T m129398b(@NotNull NullableLazyValue<? extends T> nullableLazyValue, Object obj, @NotNull KProperty<?> p14) {
        Intrinsics.checkNotNullParameter(nullableLazyValue, "<this>");
        Intrinsics.checkNotNullParameter(p14, "p");
        return nullableLazyValue.invoke();
    }
}
