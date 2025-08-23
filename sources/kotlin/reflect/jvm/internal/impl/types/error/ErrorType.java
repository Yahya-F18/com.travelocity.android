package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorType.kt */
/* loaded from: classes11.dex */
public final class ErrorType extends SimpleType {

    /* renamed from: e */
    @NotNull
    public final TypeConstructor f163942e;

    /* renamed from: f */
    @NotNull
    public final MemberScope f163943f;

    /* renamed from: g */
    @NotNull
    public final ErrorTypeKind f163944g;

    /* renamed from: h */
    @NotNull
    public final List<TypeProjection> f163945h;

    /* renamed from: i */
    public final boolean f163946i;

    /* renamed from: j */
    @NotNull
    public final String[] f163947j;

    /* renamed from: k */
    @NotNull
    public final String f163948k;

    public /* synthetic */ ErrorType(TypeConstructor typeConstructor, MemberScope memberScope, ErrorTypeKind errorTypeKind, List list, boolean z14, String[] strArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeConstructor, memberScope, errorTypeKind, (i14 & 8) != 0 ? C41063f.m123527n() : list, (i14 & 16) != 0 ? false : z14, strArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: K0 */
    public List<TypeProjection> mo128790K0() {
        return this.f163945h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: L0 */
    public TypeAttributes mo128791L0() {
        return TypeAttributes.f163804e.m129618j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: M0 */
    public TypeConstructor mo128792M0() {
        return this.f163942e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return this.f163946i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: T0 */
    public SimpleType mo126120T0(boolean z14) {
        TypeConstructor typeConstructorMo128792M0 = mo128792M0();
        MemberScope memberScopeMo126073s = mo126073s();
        ErrorTypeKind errorTypeKind = this.f163944g;
        List<TypeProjection> listMo128790K0 = mo128790K0();
        String[] strArr = this.f163947j;
        return new ErrorType(typeConstructorMo128792M0, memberScopeMo126073s, errorTypeKind, listMo128790K0, z14, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: U0 */
    public SimpleType mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }

    @NotNull
    /* renamed from: V0 */
    public final String m129888V0() {
        return this.f163948k;
    }

    @NotNull
    /* renamed from: W0 */
    public final ErrorTypeKind m129889W0() {
        return this.f163944g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public ErrorType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @NotNull
    /* renamed from: Y0 */
    public final ErrorType m129891Y0(@NotNull List<? extends TypeProjection> newArguments) {
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        TypeConstructor typeConstructorMo128792M0 = mo128792M0();
        MemberScope memberScopeMo126073s = mo126073s();
        ErrorTypeKind errorTypeKind = this.f163944g;
        boolean zMo126119N0 = mo126119N0();
        String[] strArr = this.f163947j;
        return new ErrorType(typeConstructorMo128792M0, memberScopeMo126073s, errorTypeKind, newArguments, zMo126119N0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return this.f163943f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ErrorType(@NotNull TypeConstructor constructor, @NotNull MemberScope memberScope, @NotNull ErrorTypeKind kind, @NotNull List<? extends TypeProjection> arguments, boolean z14, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f163942e = constructor;
        this.f163943f = memberScope;
        this.f163944g = kind;
        this.f163945h = arguments;
        this.f163946i = z14;
        this.f163947j = formatParams;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String strM129895b = kind.m129895b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM129895b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.f163948k = str;
    }
}
