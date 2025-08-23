package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialTypes.kt */
/* loaded from: classes11.dex */
public final class DefinitelyNotNullType extends DelegatingSimpleType implements CustomTypeParameter, DefinitelyNotNullTypeMarker {

    /* renamed from: g */
    @NotNull
    public static final Companion f163751g = new Companion(null);

    /* renamed from: e */
    @NotNull
    public final SimpleType f163752e;

    /* renamed from: f */
    public final boolean f163753f;

    /* compiled from: SpecialTypes.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ DefinitelyNotNullType m129486c(Companion companion, UnwrappedType unwrappedType, boolean z14, boolean z15, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            return companion.m129488b(unwrappedType, z14, z15);
        }

        /* renamed from: a */
        public final boolean m129487a(UnwrappedType unwrappedType) {
            return (unwrappedType.mo128792M0() instanceof NewTypeVariableConstructor) || (unwrappedType.mo128792M0().mo124677c() instanceof TypeParameterDescriptor) || (unwrappedType instanceof NewCapturedType) || (unwrappedType instanceof StubTypeForBuilderInference);
        }

        @JvmOverloads
        /* renamed from: b */
        public final DefinitelyNotNullType m129488b(@NotNull UnwrappedType type, boolean z14, boolean z15) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (type instanceof DefinitelyNotNullType) {
                return (DefinitelyNotNullType) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z15 && !m129489d(type, z14)) {
                return null;
            }
            if (type instanceof FlexibleType) {
                FlexibleType flexibleType = (FlexibleType) type;
                Intrinsics.m123810e(flexibleType.m129505U0().mo128792M0(), flexibleType.m129506V0().mo128792M0());
            }
            return new DefinitelyNotNullType(FlexibleTypesKt.m129514c(type).mo126120T0(false), z14, defaultConstructorMarker);
        }

        /* renamed from: d */
        public final boolean m129489d(UnwrappedType unwrappedType, boolean z14) {
            if (!m129487a(unwrappedType)) {
                return false;
            }
            if (unwrappedType instanceof StubTypeForBuilderInference) {
                return TypeUtils.m129710l(unwrappedType);
            }
            ClassifierDescriptor classifierDescriptorMo124677c = unwrappedType.mo128792M0().mo124677c();
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = classifierDescriptorMo124677c instanceof TypeParameterDescriptorImpl ? (TypeParameterDescriptorImpl) classifierDescriptorMo124677c : null;
            if (typeParameterDescriptorImpl == null || typeParameterDescriptorImpl.m125298T0()) {
                return (z14 && (unwrappedType.mo128792M0().mo124677c() instanceof TypeParameterDescriptor)) ? TypeUtils.m129710l(unwrappedType) : !NullabilityChecker.f163896a.m129850a(unwrappedType);
            }
            return true;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DefinitelyNotNullType(SimpleType simpleType, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(simpleType, z14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* renamed from: H0 */
    public boolean mo126118H0() {
        return (mo126122V0().mo128792M0() instanceof NewTypeVariableConstructor) || (mo126122V0().mo128792M0().mo124677c() instanceof TypeParameterDescriptor);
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
        return z14 ? mo126122V0().mo126120T0(z14) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: U0 */
    public SimpleType mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new DefinitelyNotNullType(mo126122V0().mo126067S0(newAttributes), this.f163753f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    @NotNull
    /* renamed from: V0 */
    public SimpleType mo126122V0() {
        return this.f163752e;
    }

    @NotNull
    /* renamed from: Y0 */
    public final SimpleType m129484Y0() {
        return this.f163752e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    @NotNull
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public DefinitelyNotNullType mo126123X0(@NotNull SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new DefinitelyNotNullType(delegate, this.f163753f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    @NotNull
    /* renamed from: s0 */
    public KotlinType mo126127s0(@NotNull KotlinType replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        return SpecialTypesKt.m129567e(replacement.mo129532P0(), this.f163753f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    @NotNull
    public String toString() {
        return mo126122V0() + " & Any";
    }

    public DefinitelyNotNullType(SimpleType simpleType, boolean z14) {
        this.f163752e = simpleType;
        this.f163753f = z14;
    }
}
