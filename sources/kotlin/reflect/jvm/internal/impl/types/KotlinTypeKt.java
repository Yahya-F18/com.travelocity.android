package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinType.kt */
/* loaded from: classes11.dex */
public final class KotlinTypeKt {
    /* renamed from: a */
    public static final boolean m129553a(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof ErrorType) {
            return true;
        }
        return (unwrappedTypeMo129532P0 instanceof FlexibleType) && (((FlexibleType) unwrappedTypeMo129532P0).mo126068T0() instanceof ErrorType);
    }

    /* renamed from: b */
    public static final boolean m129554b(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return TypeUtils.m129710l(kotlinType);
    }
}
