package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmAnnotationNames.kt */
/* loaded from: classes11.dex */
public final class JvmAnnotationNamesKt {

    /* renamed from: a */
    @NotNull
    public static final FqName f161593a;

    /* renamed from: b */
    @NotNull
    public static final FqName f161594b;

    /* renamed from: c */
    @NotNull
    public static final FqName f161595c;

    /* renamed from: d */
    @NotNull
    public static final FqName f161596d;

    /* renamed from: e */
    @NotNull
    public static final FqName f161597e;

    /* renamed from: f */
    @NotNull
    public static final FqName f161598f;

    /* renamed from: g */
    @NotNull
    public static final FqName f161599g;

    /* renamed from: h */
    @NotNull
    public static final FqName f161600h;

    /* renamed from: i */
    @NotNull
    public static final FqName f161601i;

    /* renamed from: j */
    @NotNull
    public static final FqName f161602j;

    /* renamed from: k */
    @NotNull
    public static final FqName f161603k;

    /* renamed from: l */
    @NotNull
    public static final FqName f161604l;

    /* renamed from: m */
    @NotNull
    public static final FqName f161605m;

    /* renamed from: n */
    @NotNull
    public static final FqName f161606n;

    /* renamed from: o */
    @NotNull
    public static final FqName f161607o;

    /* renamed from: p */
    @NotNull
    public static final FqName f161608p;

    /* renamed from: q */
    @NotNull
    public static final Set<FqName> f161609q;

    /* renamed from: r */
    @NotNull
    public static final Set<FqName> f161610r;

    /* renamed from: s */
    @NotNull
    public static final Set<FqName> f161611s;

    /* renamed from: t */
    @NotNull
    public static final Set<FqName> f161612t;

    /* renamed from: u */
    @NotNull
    public static final Set<FqName> f161613u;

    /* renamed from: v */
    @NotNull
    public static final Set<FqName> f161614v;

    /* renamed from: w */
    @NotNull
    public static final Set<FqName> f161615w;

    /* renamed from: x */
    @NotNull
    public static final Map<FqName, FqName> f161616x;

    /* renamed from: y */
    @NotNull
    public static final FqName f161617y;

    static {
        FqName fqName = new FqName("org.jspecify.nullness.Nullable");
        f161593a = fqName;
        FqName fqName2 = new FqName("org.jspecify.nullness.NullMarked");
        f161594b = fqName2;
        FqName fqName3 = new FqName("org.jspecify.nullness.NullnessUnspecified");
        f161595c = fqName3;
        FqName fqName4 = new FqName("org.jspecify.annotations.NonNull");
        f161596d = fqName4;
        FqName fqName5 = new FqName("org.jspecify.annotations.Nullable");
        f161597e = fqName5;
        FqName fqName6 = new FqName("org.jspecify.annotations.NullMarked");
        f161598f = fqName6;
        FqName fqName7 = new FqName("org.jspecify.annotations.NullnessUnspecified");
        f161599g = fqName7;
        FqName fqName8 = new FqName("org.jspecify.annotations.NullUnmarked");
        f161600h = fqName8;
        f161601i = new FqName("javax.annotation.meta.TypeQualifier");
        f161602j = new FqName("javax.annotation.meta.TypeQualifierNickname");
        f161603k = new FqName("javax.annotation.meta.TypeQualifierDefault");
        FqName fqName9 = new FqName("javax.annotation.Nonnull");
        f161604l = fqName9;
        FqName fqName10 = new FqName("javax.annotation.Nullable");
        f161605m = fqName10;
        FqName fqName11 = new FqName("javax.annotation.CheckForNull");
        f161606n = fqName11;
        f161607o = new FqName("javax.annotation.ParametersAreNonnullByDefault");
        f161608p = new FqName("javax.annotation.ParametersAreNullableByDefault");
        f161609q = C41081x.m123634j(fqName9, fqName11);
        Set<FqName> setM123634j = C41081x.m123634j(JvmAnnotationNames.f161581l, fqName4, new FqName("android.annotation.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("androidx.annotation.RecentlyNonNull"), new FqName("android.support.annotation.NonNull"), new FqName("com.android.annotations.NonNull"), new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new FqName("org.checkerframework.checker.nullness.qual.NonNull"), new FqName("edu.umd.cs.findbugs.annotations.NonNull"), new FqName("io.reactivex.annotations.NonNull"), new FqName("io.reactivex.rxjava3.annotations.NonNull"), new FqName("org.eclipse.jdt.annotation.NonNull"), new FqName("lombok.NonNull"));
        f161610r = setM123634j;
        Set<FqName> setM123634j2 = C41081x.m123634j(JvmAnnotationNames.f161582m, fqName, fqName5, fqName10, fqName11, new FqName("android.annotation.Nullable"), new FqName("androidx.annotation.Nullable"), new FqName("androidx.annotation.RecentlyNullable"), new FqName("android.support.annotation.Nullable"), new FqName("com.android.annotations.Nullable"), new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new FqName("org.checkerframework.checker.nullness.qual.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"), new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"), new FqName("io.reactivex.annotations.Nullable"), new FqName("io.reactivex.rxjava3.annotations.Nullable"), new FqName("org.eclipse.jdt.annotation.Nullable"));
        f161611s = setM123634j2;
        f161612t = C41081x.m123634j(fqName3, fqName7);
        f161613u = C41082y.m123638n(C41082y.m123638n(C41082y.m123638n(C41082y.m123638n(C41082y.m123637m(C41082y.m123637m(new LinkedHashSet(), setM123634j), setM123634j2), fqName9), fqName2), fqName6), fqName8);
        f161614v = C41081x.m123634j(JvmAnnotationNames.f161584o, JvmAnnotationNames.f161585p);
        f161615w = C41081x.m123634j(JvmAnnotationNames.f161583n, JvmAnnotationNames.f161586q);
        f161616x = C41077t.m123594n(TuplesKt.m122991a(JvmAnnotationNames.f161573d, StandardNames.FqNames.f160749H), TuplesKt.m122991a(JvmAnnotationNames.f161575f, StandardNames.FqNames.f160757L), TuplesKt.m122991a(JvmAnnotationNames.f161577h, StandardNames.FqNames.f160824y), TuplesKt.m122991a(JvmAnnotationNames.f161578i, StandardNames.FqNames.f160765P));
        f161617y = new FqName("kotlin.annotations.jvm.UnderMigration");
    }

    @NotNull
    /* renamed from: a */
    public static final Set<FqName> m125599a() {
        return f161609q;
    }

    @NotNull
    /* renamed from: b */
    public static final Set<FqName> m125600b() {
        return f161612t;
    }

    @NotNull
    /* renamed from: c */
    public static final FqName m125601c() {
        return f161604l;
    }

    @NotNull
    /* renamed from: d */
    public static final FqName m125602d() {
        return f161607o;
    }

    @NotNull
    /* renamed from: e */
    public static final FqName m125603e() {
        return f161608p;
    }

    @NotNull
    /* renamed from: f */
    public static final FqName m125604f() {
        return f161601i;
    }

    @NotNull
    /* renamed from: g */
    public static final FqName m125605g() {
        return f161603k;
    }

    @NotNull
    /* renamed from: h */
    public static final FqName m125606h() {
        return f161602j;
    }

    @NotNull
    /* renamed from: i */
    public static final FqName m125607i() {
        return f161598f;
    }

    @NotNull
    /* renamed from: j */
    public static final FqName m125608j() {
        return f161600h;
    }

    @NotNull
    /* renamed from: k */
    public static final FqName m125609k() {
        return f161594b;
    }

    @NotNull
    /* renamed from: l */
    public static final Set<FqName> m125610l() {
        return f161615w;
    }

    @NotNull
    /* renamed from: m */
    public static final Set<FqName> m125611m() {
        return f161610r;
    }

    @NotNull
    /* renamed from: n */
    public static final Set<FqName> m125612n() {
        return f161611s;
    }

    @NotNull
    /* renamed from: o */
    public static final Set<FqName> m125613o() {
        return f161614v;
    }

    @NotNull
    /* renamed from: p */
    public static final FqName m125614p() {
        return f161617y;
    }
}
