package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeSignatureMapping.kt */
/* loaded from: classes11.dex */
public interface JvmTypeFactory<T> {
    @NotNull
    /* renamed from: a */
    T mo126391a(@NotNull String str);

    @NotNull
    /* renamed from: b */
    T mo126392b();

    @NotNull
    /* renamed from: c */
    T mo126393c(@NotNull T t14);

    @NotNull
    /* renamed from: d */
    T mo126394d(@NotNull PrimitiveType primitiveType);

    @NotNull
    /* renamed from: e */
    String mo126395e(@NotNull T t14);

    @NotNull
    /* renamed from: f */
    T mo126396f(@NotNull String str);
}
