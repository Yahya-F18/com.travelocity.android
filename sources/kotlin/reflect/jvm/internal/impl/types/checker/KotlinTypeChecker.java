package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface KotlinTypeChecker {

    /* renamed from: a */
    public static final KotlinTypeChecker f163875a = NewKotlinTypeChecker.f163890b.m129845a();

    public interface TypeConstructorEquality {
        /* renamed from: a */
        boolean mo91874a(@NotNull TypeConstructor typeConstructor, @NotNull TypeConstructor typeConstructor2);
    }

    /* renamed from: a */
    boolean mo129807a(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2);

    /* renamed from: d */
    boolean mo129808d(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2);
}
