package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.collections.C41080w;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorUtils.kt */
/* loaded from: classes11.dex */
public final class ErrorUtils {

    /* renamed from: a */
    @NotNull
    public static final ErrorUtils f164040a = new ErrorUtils();

    /* renamed from: b */
    @NotNull
    public static final ModuleDescriptor f164041b = ErrorModuleDescriptor.f163920d;

    /* renamed from: c */
    @NotNull
    public static final ErrorClassDescriptor f164042c;

    /* renamed from: d */
    @NotNull
    public static final KotlinType f164043d;

    /* renamed from: e */
    @NotNull
    public static final KotlinType f164044e;

    /* renamed from: f */
    @NotNull
    public static final PropertyDescriptor f164045f;

    /* renamed from: g */
    @NotNull
    public static final Set<PropertyDescriptor> f164046g;

    static {
        String str = String.format(ErrorEntity.f163909e.m129878b(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Name nameM127887r = Name.m127887r(str);
        Intrinsics.checkNotNullExpressionValue(nameM127887r, "special(...)");
        f164042c = new ErrorClassDescriptor(nameM127887r);
        f164043d = m129899d(ErrorTypeKind.f164034y, new String[0]);
        f164044e = m129899d(ErrorTypeKind.f163983P0, new String[0]);
        ErrorPropertyDescriptor errorPropertyDescriptor = new ErrorPropertyDescriptor();
        f164045f = errorPropertyDescriptor;
        f164046g = C41080w.m123628d(errorPropertyDescriptor);
    }

    private ErrorUtils() {
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final ErrorScope m129897a(@NotNull ErrorScopeKind kind, boolean z14, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return z14 ? new ThrowingScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new ErrorScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final ErrorScope m129898b(@NotNull ErrorScopeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return m129897a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final ErrorType m129899d(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return f164040a.m129905g(kind, C41063f.m123527n(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmStatic
    /* renamed from: m */
    public static final boolean m129900m(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            return false;
        }
        ErrorUtils errorUtils = f164040a;
        return errorUtils.m129911n(declarationDescriptor) || errorUtils.m129911n(declarationDescriptor.mo124658b()) || declarationDescriptor == f164041b;
    }

    @JvmStatic
    /* renamed from: o */
    public static final boolean m129901o(KotlinType kotlinType) {
        if (kotlinType == null) {
            return false;
        }
        TypeConstructor typeConstructorMo128792M0 = kotlinType.mo128792M0();
        return (typeConstructorMo128792M0 instanceof ErrorTypeConstructor) && ((ErrorTypeConstructor) typeConstructorMo128792M0).m129892e() == ErrorTypeKind.f163954B;
    }

    @NotNull
    /* renamed from: c */
    public final ErrorType m129902c(@NotNull ErrorTypeKind kind, @NotNull TypeConstructor typeConstructor, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return m129904f(kind, C41063f.m123527n(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: e */
    public final ErrorTypeConstructor m129903e(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new ErrorTypeConstructor(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: f */
    public final ErrorType m129904f(@NotNull ErrorTypeKind kind, @NotNull List<? extends TypeProjection> arguments, @NotNull TypeConstructor typeConstructor, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new ErrorType(typeConstructor, m129898b(ErrorScopeKind.f163935k, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: g */
    public final ErrorType m129905g(@NotNull ErrorTypeKind kind, @NotNull List<? extends TypeProjection> arguments, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return m129904f(kind, arguments, m129903e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: h */
    public final ErrorClassDescriptor m129906h() {
        return f164042c;
    }

    @NotNull
    /* renamed from: i */
    public final ModuleDescriptor m129907i() {
        return f164041b;
    }

    @NotNull
    /* renamed from: j */
    public final Set<PropertyDescriptor> m129908j() {
        return f164046g;
    }

    @NotNull
    /* renamed from: k */
    public final KotlinType m129909k() {
        return f164044e;
    }

    @NotNull
    /* renamed from: l */
    public final KotlinType m129910l() {
        return f164043d;
    }

    /* renamed from: n */
    public final boolean m129911n(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor instanceof ErrorClassDescriptor;
    }

    @NotNull
    /* renamed from: p */
    public final String m129912p(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        TypeUtilsKt.m129953z(type);
        TypeConstructor typeConstructorMo128792M0 = type.mo128792M0();
        Intrinsics.m123813h(typeConstructorMo128792M0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((ErrorTypeConstructor) typeConstructorMo128792M0).m129893g(0);
    }
}
