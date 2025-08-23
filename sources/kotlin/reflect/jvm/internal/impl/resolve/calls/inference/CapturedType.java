package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CapturedTypeConstructor.kt */
/* loaded from: classes11.dex */
public final class CapturedType extends SimpleType implements CapturedTypeMarker {

    /* renamed from: e */
    @NotNull
    public final TypeProjection f163312e;

    /* renamed from: f */
    @NotNull
    public final CapturedTypeConstructor f163313f;

    /* renamed from: g */
    public final boolean f163314g;

    /* renamed from: h */
    @NotNull
    public final TypeAttributes f163315h;

    public /* synthetic */ CapturedType(TypeProjection typeProjection, CapturedTypeConstructor capturedTypeConstructor, boolean z14, TypeAttributes typeAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i14 & 2) != 0 ? new CapturedTypeConstructorImpl(typeProjection) : capturedTypeConstructor, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? TypeAttributes.f163804e.m129618j() : typeAttributes);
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
        return this.f163315h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return this.f163314g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: U0 */
    public SimpleType mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new CapturedType(this.f163312e, mo128792M0(), mo126119N0(), newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor mo128792M0() {
        return this.f163313f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public CapturedType mo126120T0(boolean z14) {
        return z14 == mo126119N0() ? this : new CapturedType(this.f163312e, mo128792M0(), z14, mo128791L0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public CapturedType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo129574a = this.f163312e.mo129574a(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(typeProjectionMo129574a, "refine(...)");
        return new CapturedType(typeProjectionMo129574a, mo128792M0(), mo126119N0(), mo128791L0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return ErrorUtils.m129897a(ErrorScopeKind.f163929e, true, new String[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Captured(");
        sb4.append(this.f163312e);
        sb4.append(')');
        sb4.append(mo126119N0() ? "?" : "");
        return sb4.toString();
    }

    public CapturedType(@NotNull TypeProjection typeProjection, @NotNull CapturedTypeConstructor constructor, boolean z14, @NotNull TypeAttributes attributes) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f163312e = typeProjection;
        this.f163313f = constructor;
        this.f163314g = z14;
        this.f163315h = attributes;
    }
}
