package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.C41082y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmBuiltInsSignatures.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmBuiltInsSignatures {

    /* renamed from: a */
    @NotNull
    public static final JvmBuiltInsSignatures f160957a;

    /* renamed from: b */
    @NotNull
    public static final Set<String> f160958b;

    /* renamed from: c */
    @NotNull
    public static final Set<String> f160959c;

    /* renamed from: d */
    @NotNull
    public static final Set<String> f160960d;

    /* renamed from: e */
    @NotNull
    public static final Set<String> f160961e;

    /* renamed from: f */
    @NotNull
    public static final Set<String> f160962f;

    /* renamed from: g */
    @NotNull
    public static final Set<String> f160963g;

    /* renamed from: h */
    @NotNull
    public static final Set<String> f160964h;

    static {
        JvmBuiltInsSignatures jvmBuiltInsSignatures = new JvmBuiltInsSignatures();
        f160957a = jvmBuiltInsSignatures;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f162030a;
        f160958b = C41082y.m123638n(signatureBuildingComponents.m126430f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f160959c = C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(jvmBuiltInsSignatures.m124797b(), signatureBuildingComponents.m126430f("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), signatureBuildingComponents.m126429e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), signatureBuildingComponents.m126429e("Double", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m126429e("Float", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m126429e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), signatureBuildingComponents.m126429e("CharSequence", "isEmpty()Z"));
        f160960d = signatureBuildingComponents.m126430f("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f160961e = C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(signatureBuildingComponents.m126429e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), signatureBuildingComponents.m126430f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), signatureBuildingComponents.m126429e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), signatureBuildingComponents.m126429e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), signatureBuildingComponents.m126430f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), signatureBuildingComponents.m126430f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), signatureBuildingComponents.m126430f("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f160962f = C41082y.m123637m(C41082y.m123637m(signatureBuildingComponents.m126430f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), signatureBuildingComponents.m126430f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), signatureBuildingComponents.m126430f("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set<String> setM124796a = jvmBuiltInsSignatures.m124796a();
        String[] strArrM126426b = signatureBuildingComponents.m126426b("D");
        Set setM123637m = C41082y.m123637m(setM124796a, signatureBuildingComponents.m126429e("Float", (String[]) Arrays.copyOf(strArrM126426b, strArrM126426b.length)));
        String[] strArrM126426b2 = signatureBuildingComponents.m126426b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f160963g = C41082y.m123637m(setM123637m, signatureBuildingComponents.m126429e("String", (String[]) Arrays.copyOf(strArrM126426b2, strArrM126426b2.length)));
        String[] strArrM126426b3 = signatureBuildingComponents.m126426b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f160964h = signatureBuildingComponents.m126429e("Throwable", (String[]) Arrays.copyOf(strArrM126426b3, strArrM126426b3.length));
    }

    private JvmBuiltInsSignatures() {
    }

    /* renamed from: a */
    public final Set<String> m124796a() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f162030a;
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.BYTE;
        List listM123530q = C41063f.m123530q(jvmPrimitiveType, jvmPrimitiveType2, JvmPrimitiveType.DOUBLE, JvmPrimitiveType.FLOAT, jvmPrimitiveType2, JvmPrimitiveType.INT, JvmPrimitiveType.LONG, JvmPrimitiveType.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            String strM127888b = ((JvmPrimitiveType) it.next()).m128932q().m127858g().m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            String[] strArrM126426b = signatureBuildingComponents.m126426b("Ljava/lang/String;");
            C41068k.m123544E(linkedHashSet, signatureBuildingComponents.m126429e(strM127888b, (String[]) Arrays.copyOf(strArrM126426b, strArrM126426b.length)));
        }
        return linkedHashSet;
    }

    /* renamed from: b */
    public final Set<String> m124797b() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f162030a;
        List<JvmPrimitiveType> listM123530q = C41063f.m123530q(JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JvmPrimitiveType jvmPrimitiveType : listM123530q) {
            String strM127888b = jvmPrimitiveType.m128932q().m127858g().m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            C41068k.m123544E(linkedHashSet, signatureBuildingComponents.m126429e(strM127888b, jvmPrimitiveType.m128930m() + "Value()" + jvmPrimitiveType.m128929l()));
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: c */
    public final Set<String> m124798c() {
        return f160960d;
    }

    @NotNull
    /* renamed from: d */
    public final Set<String> m124799d() {
        return f160958b;
    }

    @NotNull
    /* renamed from: e */
    public final Set<String> m124800e() {
        return f160963g;
    }

    @NotNull
    /* renamed from: f */
    public final Set<String> m124801f() {
        return f160959c;
    }

    @NotNull
    /* renamed from: g */
    public final Set<String> m124802g() {
        return f160962f;
    }

    @NotNull
    /* renamed from: h */
    public final Set<String> m124803h() {
        return f160964h;
    }

    @NotNull
    /* renamed from: i */
    public final Set<String> m124804i() {
        return f160961e;
    }

    /* renamed from: j */
    public final boolean m124805j(@NotNull FqNameUnsafe fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return Intrinsics.m123810e(fqName, StandardNames.FqNames.f160792i) || StandardNames.m124618e(fqName);
    }

    /* renamed from: k */
    public final boolean m124806k(@NotNull FqNameUnsafe fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (m124805j(fqName)) {
            return true;
        }
        ClassId classIdM124718n = JavaToKotlinClassMap.f160894a.m124718n(fqName);
        if (classIdM124718n == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(classIdM124718n.m127839a().m127853b()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
