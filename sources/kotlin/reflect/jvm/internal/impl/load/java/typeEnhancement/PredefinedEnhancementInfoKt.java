package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import bv3.C7059a0;
import bv3.C7061b0;
import bv3.C7063c0;
import bv3.C7065d0;
import bv3.C7067e0;
import bv3.C7068f;
import bv3.C7069f0;
import bv3.C7070g;
import bv3.C7071g0;
import bv3.C7072h;
import bv3.C7073h0;
import bv3.C7074i;
import bv3.C7075i0;
import bv3.C7076j;
import bv3.C7077j0;
import bv3.C7078k;
import bv3.C7079k0;
import bv3.C7080l;
import bv3.C7081l0;
import bv3.C7082m;
import bv3.C7083m0;
import bv3.C7084n;
import bv3.C7085n0;
import bv3.C7086o;
import bv3.C7087o0;
import bv3.C7088p;
import bv3.C7090q;
import bv3.C7092r;
import bv3.C7094s;
import bv3.C7096t;
import bv3.C7098u;
import bv3.C7100v;
import bv3.C7101w;
import bv3.C7102x;
import bv3.C7103y;
import bv3.C7104z;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementBuilder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* compiled from: predefinedEnhancementInfo.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class PredefinedEnhancementInfoKt {

    /* renamed from: a */
    @NotNull
    public static final JavaTypeQualifiers f161908a = new JavaTypeQualifiers(NullabilityQualifier.f161902e, null, false, false, 8, null);

    /* renamed from: b */
    @NotNull
    public static final JavaTypeQualifiers f161909b;

    /* renamed from: c */
    @NotNull
    public static final JavaTypeQualifiers f161910c;

    /* renamed from: d */
    @NotNull
    public static final Map<String, PredefinedFunctionEnhancementInfo> f161911d;

    static {
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.f161903f;
        f161909b = new JavaTypeQualifiers(nullabilityQualifier, null, false, false, 8, null);
        f161910c = new JavaTypeQualifiers(nullabilityQualifier, null, true, false, 8, null);
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f162030a;
        String strM126432h = signatureBuildingComponents.m126432h("Object");
        String strM126431g = signatureBuildingComponents.m126431g("Predicate");
        String strM126431g2 = signatureBuildingComponents.m126431g("Function");
        String strM126431g3 = signatureBuildingComponents.m126431g("Consumer");
        String strM126431g4 = signatureBuildingComponents.m126431g("BiFunction");
        String strM126431g5 = signatureBuildingComponents.m126431g("BiConsumer");
        String strM126431g6 = signatureBuildingComponents.m126431g("UnaryOperator");
        String strM126433i = signatureBuildingComponents.m126433i("stream/Stream");
        String strM126433i2 = signatureBuildingComponents.m126433i("Optional");
        SignatureEnhancementBuilder signatureEnhancementBuilder = new SignatureEnhancementBuilder();
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126433i("Iterator")), "forEachRemaining", null, new C7068f(strM126431g3), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126432h("Iterable")), "spliterator", null, new C7090q(signatureBuildingComponents), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126433i("Collection"));
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder, "removeIf", null, new C7061b0(strM126431g), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder, "stream", null, new C7075i0(strM126433i), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder, "parallelStream", null, new C7077j0(strM126433i), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder2 = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126433i("List"));
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder2, "replaceAll", null, new C7079k0(strM126431g6), 2, null);
        classEnhancementBuilder2.m126234a("addFirst", "2.1", new C7081l0(strM126432h));
        classEnhancementBuilder2.m126234a("addLast", "2.1", new C7083m0(strM126432h));
        classEnhancementBuilder2.m126234a("removeFirst", "2.1", new C7085n0(strM126432h));
        classEnhancementBuilder2.m126234a("removeLast", "2.1", new C7087o0(strM126432h));
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder3 = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126433i("LinkedList"));
        classEnhancementBuilder3.m126234a("addFirst", "2.1", new C7070g(strM126432h));
        classEnhancementBuilder3.m126234a("addLast", "2.1", new C7072h(strM126432h));
        classEnhancementBuilder3.m126234a("removeFirst", "2.1", new C7074i(strM126432h));
        classEnhancementBuilder3.m126234a("removeLast", "2.1", new C7076j(strM126432h));
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder4 = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126433i("Map"));
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "forEach", null, new C7078k(strM126431g5), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "putIfAbsent", null, new C7080l(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "replace", null, new C7082m(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "replace", null, new C7084n(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "replaceAll", null, new C7086o(strM126431g4), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "compute", null, new C7088p(strM126432h, strM126431g4), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "computeIfAbsent", null, new C7092r(strM126432h, strM126431g2), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "computeIfPresent", null, new C7094s(strM126432h, strM126431g4), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder4, "merge", null, new C7096t(strM126432h, strM126431g4), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder classEnhancementBuilder5 = new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strM126433i2);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder5, "empty", null, new C7098u(strM126433i2), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder5, "of", null, new C7100v(strM126432h, strM126433i2), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder5, "ofNullable", null, new C7101w(strM126432h, strM126433i2), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder5, "get", null, new C7102x(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(classEnhancementBuilder5, "ifPresent", null, new C7103y(strM126431g3), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126432h("ref/Reference")), "get", null, new C7104z(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strM126431g), "test", null, new C7059a0(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126431g("BiPredicate")), "test", null, new C7063c0(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strM126431g3), "accept", null, new C7065d0(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strM126431g5), "accept", null, new C7067e0(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strM126431g2), "apply", null, new C7069f0(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, strM126431g4), "apply", null, new C7071g0(strM126432h), 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.m126233b(new SignatureEnhancementBuilder.ClassEnhancementBuilder(signatureEnhancementBuilder, signatureBuildingComponents.m126431g("Supplier")), "get", null, new C7073h0(strM126432h), 2, null);
        f161911d = signatureEnhancementBuilder.m126232b();
    }

    /* renamed from: A */
    public static final Unit m126133A(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161909b);
        function.m126239d(JvmPrimitiveType.BOOLEAN);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m126134B(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str, javaTypeQualifiers);
        function.m126239d(JvmPrimitiveType.BOOLEAN);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m126135C(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m126136D(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m126137E(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126238c(str, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m126138F(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str, javaTypeQualifiers);
        function.m126238c(str, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m126139G(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m126140H(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers, javaTypeQualifiers);
        function.m126239d(JvmPrimitiveType.BOOLEAN);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m126141I(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126238c(str, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m126142J(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126238c(str, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: a */
    public static final Unit m126159a(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: b */
    public static final Unit m126161b(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: c */
    public static final Unit m126163c(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m126165d(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m126167e(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m126169f(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m126171g(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m126173h(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m126175i(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m126177j(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161909b);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m126179k(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m126181l(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str, javaTypeQualifiers);
        function.m126238c(str, f161908a);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m126183m(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str, javaTypeQualifiers);
        function.m126238c(str, f161908a);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m126185n(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str, javaTypeQualifiers);
        function.m126239d(JvmPrimitiveType.BOOLEAN);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m126187o(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m126189p(String str, String str2, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        JavaTypeQualifiers javaTypeQualifiers2 = f161908a;
        function.m126237b(str2, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers2, javaTypeQualifiers2);
        function.m126238c(str, javaTypeQualifiers2);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m126191q(String str, String str2, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        function.m126237b(str2, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers);
        function.m126238c(str, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m126193r(String str, String str2, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        JavaTypeQualifiers javaTypeQualifiers2 = f161910c;
        JavaTypeQualifiers javaTypeQualifiers3 = f161908a;
        function.m126237b(str2, javaTypeQualifiers, javaTypeQualifiers, javaTypeQualifiers2, javaTypeQualifiers3);
        function.m126238c(str, javaTypeQualifiers3);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m126195s(String str, String str2, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126237b(str, javaTypeQualifiers);
        JavaTypeQualifiers javaTypeQualifiers2 = f161910c;
        function.m126237b(str, javaTypeQualifiers2);
        JavaTypeQualifiers javaTypeQualifiers3 = f161908a;
        function.m126237b(str2, javaTypeQualifiers, javaTypeQualifiers2, javaTypeQualifiers2, javaTypeQualifiers3);
        function.m126238c(str, javaTypeQualifiers3);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m126197t(SignatureBuildingComponents signatureBuildingComponents, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        String strM126433i = signatureBuildingComponents.m126433i("Spliterator");
        JavaTypeQualifiers javaTypeQualifiers = f161909b;
        function.m126238c(strM126433i, javaTypeQualifiers, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m126199u(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161909b, f161910c);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: u0 */
    public static final Map<String, PredefinedFunctionEnhancementInfo> m126200u0() {
        return f161911d;
    }

    /* renamed from: v */
    public static final Unit m126201v(String str, String str2, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        JavaTypeQualifiers javaTypeQualifiers = f161910c;
        function.m126237b(str, javaTypeQualifiers);
        function.m126238c(str2, f161909b, javaTypeQualifiers);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m126202w(String str, String str2, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161908a);
        function.m126238c(str2, f161909b, f161910c);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m126203x(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161910c);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m126204y(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126237b(str, f161909b, f161910c);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m126205z(String str, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m126238c(str, f161908a);
        return Unit.f159932a;
    }
}
