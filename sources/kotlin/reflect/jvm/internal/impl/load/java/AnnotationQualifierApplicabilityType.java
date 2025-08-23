package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnnotationQualifierApplicabilityType.kt */
/* loaded from: classes11.dex */
public final class AnnotationQualifierApplicabilityType {

    /* renamed from: e */
    public static final AnnotationQualifierApplicabilityType f161500e = new AnnotationQualifierApplicabilityType("METHOD_RETURN_TYPE", 0, "METHOD");

    /* renamed from: f */
    public static final AnnotationQualifierApplicabilityType f161501f = new AnnotationQualifierApplicabilityType("VALUE_PARAMETER", 1, "PARAMETER");

    /* renamed from: g */
    public static final AnnotationQualifierApplicabilityType f161502g = new AnnotationQualifierApplicabilityType("FIELD", 2, "FIELD");

    /* renamed from: h */
    public static final AnnotationQualifierApplicabilityType f161503h = new AnnotationQualifierApplicabilityType("TYPE_USE", 3, "TYPE_USE");

    /* renamed from: i */
    public static final AnnotationQualifierApplicabilityType f161504i = new AnnotationQualifierApplicabilityType("TYPE_PARAMETER_BOUNDS", 4, "TYPE_USE");

    /* renamed from: j */
    public static final AnnotationQualifierApplicabilityType f161505j = new AnnotationQualifierApplicabilityType("TYPE_PARAMETER", 5, "TYPE_PARAMETER");

    /* renamed from: k */
    public static final /* synthetic */ AnnotationQualifierApplicabilityType[] f161506k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f161507l;

    /* renamed from: d */
    @NotNull
    public final String f161508d;

    static {
        AnnotationQualifierApplicabilityType[] annotationQualifierApplicabilityTypeArrM125495a = m125495a();
        f161506k = annotationQualifierApplicabilityTypeArrM125495a;
        f161507l = EnumEntriesKt.m123683a(annotationQualifierApplicabilityTypeArrM125495a);
    }

    public AnnotationQualifierApplicabilityType(String str, int i14, String str2) {
        this.f161508d = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ AnnotationQualifierApplicabilityType[] m125495a() {
        return new AnnotationQualifierApplicabilityType[]{f161500e, f161501f, f161502g, f161503h, f161504i, f161505j};
    }

    public static AnnotationQualifierApplicabilityType valueOf(String str) {
        return (AnnotationQualifierApplicabilityType) Enum.valueOf(AnnotationQualifierApplicabilityType.class, str);
    }

    public static AnnotationQualifierApplicabilityType[] values() {
        return (AnnotationQualifierApplicabilityType[]) f161506k.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m125496b() {
        return this.f161508d;
    }
}
