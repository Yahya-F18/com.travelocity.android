package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.JavaNullabilityAnnotationsStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaNullabilityAnnotationSettings.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaNullabilityAnnotationSettingsKt {

    /* renamed from: a */
    @NotNull
    public static final FqName f161540a;

    /* renamed from: b */
    @NotNull
    public static final FqName f161541b;

    /* renamed from: c */
    @NotNull
    public static final FqName f161542c;

    /* renamed from: d */
    @NotNull
    public static final FqName f161543d;

    /* renamed from: e */
    @NotNull
    public static final String f161544e;

    /* renamed from: f */
    @NotNull
    public static final FqName[] f161545f;

    /* renamed from: g */
    @NotNull
    public static final NullabilityAnnotationStates<JavaNullabilityAnnotationsStatus> f161546g;

    /* renamed from: h */
    @NotNull
    public static final JavaNullabilityAnnotationsStatus f161547h;

    static {
        FqName fqName = new FqName("org.jspecify.nullness");
        f161540a = fqName;
        FqName fqName2 = new FqName("org.jspecify.annotations");
        f161541b = fqName2;
        FqName fqName3 = new FqName("io.reactivex.rxjava3.annotations");
        f161542c = fqName3;
        FqName fqName4 = new FqName("org.checkerframework.checker.nullness.compatqual");
        f161543d = fqName4;
        String strM127853b = fqName3.m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        f161544e = strM127853b;
        f161545f = new FqName[]{new FqName(strM127853b + ".Nullable"), new FqName(strM127853b + ".NonNull")};
        FqName fqName5 = new FqName("org.jetbrains.annotations");
        JavaNullabilityAnnotationsStatus.Companion companion = JavaNullabilityAnnotationsStatus.f161548d;
        Pair pairM122991a = TuplesKt.m122991a(fqName5, companion.m125578a());
        Pair pairM122991a2 = TuplesKt.m122991a(new FqName("androidx.annotation"), companion.m125578a());
        Pair pairM122991a3 = TuplesKt.m122991a(new FqName("android.support.annotation"), companion.m125578a());
        Pair pairM122991a4 = TuplesKt.m122991a(new FqName("android.annotation"), companion.m125578a());
        Pair pairM122991a5 = TuplesKt.m122991a(new FqName("com.android.annotations"), companion.m125578a());
        Pair pairM122991a6 = TuplesKt.m122991a(new FqName("org.eclipse.jdt.annotation"), companion.m125578a());
        Pair pairM122991a7 = TuplesKt.m122991a(new FqName("org.checkerframework.checker.nullness.qual"), companion.m125578a());
        Pair pairM122991a8 = TuplesKt.m122991a(fqName4, companion.m125578a());
        Pair pairM122991a9 = TuplesKt.m122991a(new FqName("javax.annotation"), companion.m125578a());
        Pair pairM122991a10 = TuplesKt.m122991a(new FqName("edu.umd.cs.findbugs.annotations"), companion.m125578a());
        Pair pairM122991a11 = TuplesKt.m122991a(new FqName("io.reactivex.annotations"), companion.m125578a());
        FqName fqName6 = new FqName("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.f161626g;
        Pair pairM122991a12 = TuplesKt.m122991a(fqName6, new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Pair pairM122991a13 = TuplesKt.m122991a(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Pair pairM122991a14 = TuplesKt.m122991a(new FqName("lombok"), companion.m125578a());
        KotlinVersion kotlinVersion = new KotlinVersion(2, 1);
        ReportLevel reportLevel2 = ReportLevel.f161627h;
        f161546g = new NullabilityAnnotationStatesImpl(C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, pairM122991a11, pairM122991a12, pairM122991a13, pairM122991a14, TuplesKt.m122991a(fqName, new JavaNullabilityAnnotationsStatus(reportLevel, kotlinVersion, reportLevel2)), TuplesKt.m122991a(fqName2, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(2, 1), reportLevel2)), TuplesKt.m122991a(fqName3, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(1, 8), reportLevel2))));
        f161547h = new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null);
    }

    @NotNull
    /* renamed from: a */
    public static final Jsr305Settings m125566a(@NotNull KotlinVersion configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = f161547h;
        ReportLevel reportLevelM125576c = (javaNullabilityAnnotationsStatus.m125577d() == null || javaNullabilityAnnotationsStatus.m125577d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatus.m125576c() : javaNullabilityAnnotationsStatus.m125575b();
        return new Jsr305Settings(reportLevelM125576c, m125568c(reportLevelM125576c), null, 4, null);
    }

    /* renamed from: b */
    public static /* synthetic */ Jsr305Settings m125567b(KotlinVersion kotlinVersion, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            kotlinVersion = KotlinVersion.f159883i;
        }
        return m125566a(kotlinVersion);
    }

    /* renamed from: c */
    public static final ReportLevel m125568c(@NotNull ReportLevel globalReportLevel) {
        Intrinsics.checkNotNullParameter(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == ReportLevel.f161626g) {
            return null;
        }
        return globalReportLevel;
    }

    @NotNull
    /* renamed from: d */
    public static final ReportLevel m125569d(@NotNull FqName annotationFqName) {
        Intrinsics.checkNotNullParameter(annotationFqName, "annotationFqName");
        return m125573h(annotationFqName, NullabilityAnnotationStates.f161618a.m125616a(), null, 4, null);
    }

    @NotNull
    /* renamed from: e */
    public static final FqName m125570e() {
        return f161541b;
    }

    @NotNull
    /* renamed from: f */
    public static final FqName[] m125571f() {
        return f161545f;
    }

    @NotNull
    /* renamed from: g */
    public static final ReportLevel m125572g(@NotNull FqName annotation, @NotNull NullabilityAnnotationStates<? extends ReportLevel> configuredReportLevels, @NotNull KotlinVersion configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(configuredReportLevels, "configuredReportLevels");
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        ReportLevel reportLevelMo125615a = configuredReportLevels.mo125615a(annotation);
        if (reportLevelMo125615a != null) {
            return reportLevelMo125615a;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatusMo125615a = f161546g.mo125615a(annotation);
        return javaNullabilityAnnotationsStatusMo125615a == null ? ReportLevel.f161625f : (javaNullabilityAnnotationsStatusMo125615a.m125577d() == null || javaNullabilityAnnotationsStatusMo125615a.m125577d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatusMo125615a.m125576c() : javaNullabilityAnnotationsStatusMo125615a.m125575b();
    }

    /* renamed from: h */
    public static /* synthetic */ ReportLevel m125573h(FqName fqName, NullabilityAnnotationStates nullabilityAnnotationStates, KotlinVersion kotlinVersion, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            kotlinVersion = new KotlinVersion(1, 7, 20);
        }
        return m125572g(fqName, nullabilityAnnotationStates, kotlinVersion);
    }
}
