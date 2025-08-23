package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorageManager.kt */
/* loaded from: classes11.dex */
public interface StorageManager {
    @NotNull
    /* renamed from: a */
    <T> NotNullLazyValue<T> mo129355a(@NotNull Function0<? extends T> function0, @NotNull T t14);

    @NotNull
    /* renamed from: b */
    <T> NotNullLazyValue<T> mo129356b(@NotNull Function0<? extends T> function0, Function1<? super Boolean, ? extends T> function1, @NotNull Function1<? super T, Unit> function12);

    @NotNull
    /* renamed from: c */
    <K, V> MemoizedFunctionToNullable<K, V> mo129357c(@NotNull Function1<? super K, ? extends V> function1);

    @NotNull
    /* renamed from: d */
    <K, V> CacheWithNotNullValues<K, V> mo129358d();

    @NotNull
    /* renamed from: e */
    <T> NotNullLazyValue<T> mo129359e(@NotNull Function0<? extends T> function0);

    /* renamed from: f */
    <T> T mo129360f(@NotNull Function0<? extends T> function0);

    @NotNull
    /* renamed from: g */
    <T> NullableLazyValue<T> mo129361g(@NotNull Function0<? extends T> function0);

    @NotNull
    /* renamed from: h */
    <K, V> CacheWithNullableValues<K, V> mo129362h();

    @NotNull
    /* renamed from: i */
    <K, V> MemoizedFunctionToNotNull<K, V> mo129363i(@NotNull Function1<? super K, ? extends V> function1);
}
