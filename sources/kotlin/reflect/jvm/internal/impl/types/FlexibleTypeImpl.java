package kotlin.reflect.jvm.internal.impl.types;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: flexibleTypes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FlexibleTypeImpl extends FlexibleType implements CustomTypeParameter {

    /* renamed from: h */
    @NotNull
    public static final Companion f163765h = new Companion(null);

    /* renamed from: i */
    @JvmField
    public static boolean f163766i;

    /* renamed from: g */
    public boolean f163767g;

    /* compiled from: flexibleTypes.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleTypeImpl(@NotNull SimpleType lowerBound, @NotNull SimpleType upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* renamed from: H0 */
    public boolean mo126118H0() {
        return (m129505U0().mo128792M0().mo124677c() instanceof TypeParameterDescriptor) && Intrinsics.m123810e(m129505U0().mo128792M0(), m129506V0().mo128792M0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: Q0 */
    public UnwrappedType mo126120T0(boolean z14) {
        return KotlinTypeFactory.m129536e(m129505U0().mo126120T0(z14), m129506V0().mo126120T0(z14));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: S0 */
    public UnwrappedType mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return KotlinTypeFactory.m129536e(m129505U0().mo126067S0(newAttributes), m129506V0().mo126067S0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    @NotNull
    /* renamed from: T0 */
    public SimpleType mo126068T0() {
        m129508Y0();
        return m129505U0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    @NotNull
    /* renamed from: W0 */
    public String mo126069W0(@NotNull DescriptorRenderer renderer, @NotNull DescriptorRendererOptions options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        if (!options.mo128397d()) {
            return renderer.mo128291T(renderer.mo128294W(m129505U0()), renderer.mo128294W(m129506V0()), TypeUtilsKt.m129941n(this));
        }
        return '(' + renderer.mo128294W(m129505U0()) + TypeaheadConstants.TWO_DOT_VALUE + renderer.mo128294W(m129506V0()) + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public FlexibleType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo129471a = kotlinTypeRefiner.mo129471a(m129505U0());
        Intrinsics.m123813h(kotlinTypeMo129471a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType kotlinTypeMo129471a2 = kotlinTypeRefiner.mo129471a(m129506V0());
        Intrinsics.m123813h(kotlinTypeMo129471a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new FlexibleTypeImpl((SimpleType) kotlinTypeMo129471a, (SimpleType) kotlinTypeMo129471a2);
    }

    /* renamed from: Y0 */
    public final void m129508Y0() {
        if (!f163766i || this.f163767g) {
            return;
        }
        this.f163767g = true;
        FlexibleTypesKt.m129513b(m129505U0());
        FlexibleTypesKt.m129513b(m129506V0());
        Intrinsics.m123810e(m129505U0(), m129506V0());
        KotlinTypeChecker.f163875a.mo129808d(m129505U0(), m129506V0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    @NotNull
    /* renamed from: s0 */
    public KotlinType mo126127s0(@NotNull KotlinType replacement) {
        UnwrappedType unwrappedTypeM129536e;
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        UnwrappedType unwrappedTypeMo129532P0 = replacement.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof FlexibleType) {
            unwrappedTypeM129536e = unwrappedTypeMo129532P0;
        } else {
            if (!(unwrappedTypeMo129532P0 instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleType simpleType = (SimpleType) unwrappedTypeMo129532P0;
            unwrappedTypeM129536e = KotlinTypeFactory.m129536e(simpleType, simpleType.mo126120T0(true));
        }
        return TypeWithEnhancementKt.m129725b(unwrappedTypeM129536e, unwrappedTypeMo129532P0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    @NotNull
    public String toString() {
        return '(' + m129505U0() + TypeaheadConstants.TWO_DOT_VALUE + m129506V0() + ')';
    }
}
