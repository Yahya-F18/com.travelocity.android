package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: flexibleTypes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FlexibleTypesKt {
    @NotNull
    /* renamed from: a */
    public static final FlexibleType m129512a(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        Intrinsics.m123813h(unwrappedTypeMo129532P0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (FlexibleType) unwrappedTypeMo129532P0;
    }

    /* renamed from: b */
    public static final boolean m129513b(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return kotlinType.mo129532P0() instanceof FlexibleType;
    }

    @NotNull
    /* renamed from: c */
    public static final SimpleType m129514c(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof FlexibleType) {
            return ((FlexibleType) unwrappedTypeMo129532P0).m129505U0();
        }
        if (unwrappedTypeMo129532P0 instanceof SimpleType) {
            return (SimpleType) unwrappedTypeMo129532P0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: d */
    public static final SimpleType m129515d(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof FlexibleType) {
            return ((FlexibleType) unwrappedTypeMo129532P0).m129506V0();
        }
        if (unwrappedTypeMo129532P0 instanceof SimpleType) {
            return (SimpleType) unwrappedTypeMo129532P0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
