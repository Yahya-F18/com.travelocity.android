package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeSubstitution.kt */
/* loaded from: classes11.dex */
public final class TypeSubstitutionKt {
    @NotNull
    /* renamed from: a */
    public static final SimpleType m129669a(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        SimpleType simpleType = unwrappedTypeMo129532P0 instanceof SimpleType ? (SimpleType) unwrappedTypeMo129532P0 : null;
        if (simpleType != null) {
            return simpleType;
        }
        throw new IllegalStateException(("This is should be simple type: " + kotlinType).toString());
    }

    @JvmOverloads
    @NotNull
    /* renamed from: b */
    public static final KotlinType m129670b(@NotNull KotlinType kotlinType, @NotNull List<? extends TypeProjection> newArguments, @NotNull Annotations newAnnotations) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return m129673e(kotlinType, newArguments, newAnnotations, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: c */
    public static final KotlinType m129671c(@NotNull KotlinType kotlinType, @NotNull List<? extends TypeProjection> newArguments, @NotNull Annotations newAnnotations, @NotNull List<? extends TypeProjection> newArgumentsForUpperBound) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        Intrinsics.checkNotNullParameter(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == kotlinType.mo128790K0()) && newAnnotations == kotlinType.getAnnotations()) {
            return kotlinType;
        }
        TypeAttributes typeAttributesMo128791L0 = kotlinType.mo128791L0();
        if ((newAnnotations instanceof FilteredAnnotations) && ((FilteredAnnotations) newAnnotations).isEmpty()) {
            newAnnotations = Annotations.f161070o0.m125012b();
        }
        TypeAttributes typeAttributesM129619a = TypeAttributesKt.m129619a(typeAttributesMo128791L0, newAnnotations);
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo129532P0;
            return KotlinTypeFactory.m129536e(m129672d(flexibleType.m129505U0(), newArguments, typeAttributesM129619a), m129672d(flexibleType.m129506V0(), newArgumentsForUpperBound, typeAttributesM129619a));
        }
        if (unwrappedTypeMo129532P0 instanceof SimpleType) {
            return m129672d((SimpleType) unwrappedTypeMo129532P0, newArguments, typeAttributesM129619a);
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmOverloads
    @NotNull
    /* renamed from: d */
    public static final SimpleType m129672d(@NotNull SimpleType simpleType, @NotNull List<? extends TypeProjection> newArguments, @NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(simpleType, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return (newArguments.isEmpty() && newAttributes == simpleType.mo128791L0()) ? simpleType : newArguments.isEmpty() ? simpleType.mo126067S0(newAttributes) : simpleType instanceof ErrorType ? ((ErrorType) simpleType).m129891Y0(newArguments) : KotlinTypeFactory.m129543m(newAttributes, simpleType.mo128792M0(), newArguments, simpleType.mo126119N0(), null, 16, null);
    }

    /* renamed from: e */
    public static /* synthetic */ KotlinType m129673e(KotlinType kotlinType, List list, Annotations annotations, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = kotlinType.mo128790K0();
        }
        if ((i14 & 2) != 0) {
            annotations = kotlinType.getAnnotations();
        }
        if ((i14 & 4) != 0) {
            list2 = list;
        }
        return m129671c(kotlinType, list, annotations, list2);
    }

    /* renamed from: f */
    public static /* synthetic */ SimpleType m129674f(SimpleType simpleType, List list, TypeAttributes typeAttributes, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = simpleType.mo128790K0();
        }
        if ((i14 & 2) != 0) {
            typeAttributes = simpleType.mo128791L0();
        }
        return m129672d(simpleType, list, typeAttributes);
    }
}
