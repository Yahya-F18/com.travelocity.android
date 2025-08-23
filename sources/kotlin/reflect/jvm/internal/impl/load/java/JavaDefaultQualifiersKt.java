package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaDefaultQualifiers.kt */
/* loaded from: classes11.dex */
public final class JavaDefaultQualifiersKt {

    /* renamed from: a */
    @NotNull
    public static final List<AnnotationQualifierApplicabilityType> f161530a;

    /* renamed from: b */
    @NotNull
    public static final List<AnnotationQualifierApplicabilityType> f161531b;

    /* renamed from: c */
    @NotNull
    public static final Map<FqName, JavaDefaultQualifiers> f161532c;

    /* renamed from: d */
    @NotNull
    public static final Map<FqName, JavaDefaultQualifiers> f161533d;

    /* renamed from: e */
    @NotNull
    public static final Map<FqName, JavaDefaultQualifiers> f161534e;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.f161502g;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = AnnotationQualifierApplicabilityType.f161500e;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = AnnotationQualifierApplicabilityType.f161501f;
        List<AnnotationQualifierApplicabilityType> listM123530q = C41063f.m123530q(annotationQualifierApplicabilityType, annotationQualifierApplicabilityType2, annotationQualifierApplicabilityType3, AnnotationQualifierApplicabilityType.f161504i, AnnotationQualifierApplicabilityType.f161503h);
        f161530a = listM123530q;
        List<AnnotationQualifierApplicabilityType> listM123518e = C41062e.m123518e(annotationQualifierApplicabilityType3);
        f161531b = listM123518e;
        FqName fqNameM125609k = JvmAnnotationNamesKt.m125609k();
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.f161903f;
        Map<FqName, JavaDefaultQualifiers> mapM123594n = C41077t.m123594n(TuplesKt.m122991a(fqNameM125609k, new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, false, 2, null), listM123530q, false)), TuplesKt.m122991a(JvmAnnotationNamesKt.m125607i(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, false, 2, null), listM123530q, false)), TuplesKt.m122991a(JvmAnnotationNamesKt.m125608j(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.f161901d, false, 2, null), listM123530q, false, 4, null)));
        f161532c = mapM123594n;
        Map<FqName, JavaDefaultQualifiers> mapM123594n2 = C41077t.m123594n(TuplesKt.m122991a(JvmAnnotationNamesKt.m125602d(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, false, 2, null), listM123518e, false, 4, null)), TuplesKt.m122991a(JvmAnnotationNamesKt.m125603e(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.f161902e, false, 2, null), listM123518e, false, 4, null)));
        f161533d = mapM123594n2;
        f161534e = C41077t.m123597q(mapM123594n, mapM123594n2);
    }

    @NotNull
    /* renamed from: a */
    public static final Map<FqName, JavaDefaultQualifiers> m125549a() {
        return f161534e;
    }

    @NotNull
    /* renamed from: b */
    public static final Map<FqName, JavaDefaultQualifiers> m125550b() {
        return f161532c;
    }
}
