package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewCapturedType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class NewCapturedType extends SimpleType implements CapturedTypeMarker {

    /* renamed from: e */
    @NotNull
    public final CaptureStatus f163879e;

    /* renamed from: f */
    @NotNull
    public final NewCapturedTypeConstructor f163880f;

    /* renamed from: g */
    public final UnwrappedType f163881g;

    /* renamed from: h */
    @NotNull
    public final TypeAttributes f163882h;

    /* renamed from: i */
    public final boolean f163883i;

    /* renamed from: j */
    public final boolean f163884j;

    public /* synthetic */ NewCapturedType(CaptureStatus captureStatus, NewCapturedTypeConstructor newCapturedTypeConstructor, UnwrappedType unwrappedType, TypeAttributes typeAttributes, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(captureStatus, newCapturedTypeConstructor, unwrappedType, (i14 & 8) != 0 ? TypeAttributes.f163804e.m129618j() : typeAttributes, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? false : z15);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: K0 */
    public List<TypeProjection> mo128790K0() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: L0 */
    public TypeAttributes mo128791L0() {
        return this.f163882h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return this.f163883i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: U0 */
    public SimpleType mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new NewCapturedType(this.f163879e, mo128792M0(), this.f163881g, newAttributes, mo126119N0(), this.f163884j);
    }

    @NotNull
    /* renamed from: V0 */
    public final CaptureStatus m129822V0() {
        return this.f163879e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public NewCapturedTypeConstructor mo128792M0() {
        return this.f163880f;
    }

    /* renamed from: X0 */
    public final UnwrappedType m129824X0() {
        return this.f163881g;
    }

    /* renamed from: Y0 */
    public final boolean m129825Y0() {
        return this.f163884j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    @NotNull
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo126120T0(boolean z14) {
        return new NewCapturedType(this.f163879e, mo128792M0(), this.f163881g, mo128791L0(), z14, false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        CaptureStatus captureStatus = this.f163879e;
        NewCapturedTypeConstructor newCapturedTypeConstructorMo125051a = mo128792M0().mo125051a(kotlinTypeRefiner);
        UnwrappedType unwrappedType = this.f163881g;
        return new NewCapturedType(captureStatus, newCapturedTypeConstructorMo125051a, unwrappedType != null ? kotlinTypeRefiner.mo129471a(unwrappedType).mo129532P0() : null, mo128791L0(), mo126119N0(), false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return ErrorUtils.m129897a(ErrorScopeKind.f163929e, true, new String[0]);
    }

    public NewCapturedType(@NotNull CaptureStatus captureStatus, @NotNull NewCapturedTypeConstructor constructor, UnwrappedType unwrappedType, @NotNull TypeAttributes attributes, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f163879e = captureStatus;
        this.f163880f = constructor;
        this.f163881g = unwrappedType;
        this.f163882h = attributes;
        this.f163883i = z14;
        this.f163884j = z15;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewCapturedType(@NotNull CaptureStatus captureStatus, UnwrappedType unwrappedType, @NotNull TypeProjection projection, @NotNull TypeParameterDescriptor typeParameter) {
        this(captureStatus, new NewCapturedTypeConstructor(projection, null, null, typeParameter, 6, null), unwrappedType, null, false, false, 56, null);
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
    }
}
