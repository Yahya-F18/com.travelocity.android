package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeEnhancement.kt */
/* loaded from: classes11.dex */
public final class NotNullTypeParameterImpl extends DelegatingSimpleType implements NotNullTypeParameter {

    /* renamed from: e */
    @NotNull
    public final SimpleType f161900e;

    public NotNullTypeParameterImpl(@NotNull SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f161900e = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* renamed from: H0 */
    public boolean mo126118H0() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: T0 */
    public SimpleType mo126120T0(boolean z14) {
        return z14 ? mo126122V0().mo126120T0(true) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    @NotNull
    /* renamed from: V0 */
    public SimpleType mo126122V0() {
        return this.f161900e;
    }

    /* renamed from: Y0 */
    public final SimpleType m126124Y0(SimpleType simpleType) {
        SimpleType simpleTypeMo126120T0 = simpleType.mo126120T0(false);
        return !TypeUtilsKt.m129952y(simpleType) ? simpleTypeMo126120T0 : new NotNullTypeParameterImpl(simpleTypeMo126120T0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    @NotNull
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public NotNullTypeParameterImpl mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new NotNullTypeParameterImpl(mo126122V0().mo126067S0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    @NotNull
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public NotNullTypeParameterImpl mo126123X0(@NotNull SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new NotNullTypeParameterImpl(delegate);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    @NotNull
    /* renamed from: s0 */
    public KotlinType mo126127s0(@NotNull KotlinType replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        UnwrappedType unwrappedTypeMo129532P0 = replacement.mo129532P0();
        if (!TypeUtilsKt.m129952y(unwrappedTypeMo129532P0) && !TypeUtils.m129710l(unwrappedTypeMo129532P0)) {
            return unwrappedTypeMo129532P0;
        }
        if (unwrappedTypeMo129532P0 instanceof SimpleType) {
            return m126124Y0((SimpleType) unwrappedTypeMo129532P0);
        }
        if (unwrappedTypeMo129532P0 instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo129532P0;
            return TypeWithEnhancementKt.m129727d(KotlinTypeFactory.m129536e(m126124Y0(flexibleType.m129505U0()), m126124Y0(flexibleType.m129506V0())), TypeWithEnhancementKt.m129724a(unwrappedTypeMo129532P0));
        }
        throw new IllegalStateException(("Incorrect type: " + unwrappedTypeMo129532P0).toString());
    }
}
