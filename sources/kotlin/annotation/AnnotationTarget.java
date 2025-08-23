package kotlin.annotation;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Annotations.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lkotlin/annotation/AnnotationTarget;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AnnotationTarget {

    /* renamed from: d */
    public static final AnnotationTarget f159941d = new AnnotationTarget("CLASS", 0);

    /* renamed from: e */
    public static final AnnotationTarget f159942e = new AnnotationTarget("ANNOTATION_CLASS", 1);

    /* renamed from: f */
    public static final AnnotationTarget f159943f = new AnnotationTarget("TYPE_PARAMETER", 2);

    /* renamed from: g */
    public static final AnnotationTarget f159944g = new AnnotationTarget("PROPERTY", 3);

    /* renamed from: h */
    public static final AnnotationTarget f159945h = new AnnotationTarget("FIELD", 4);

    /* renamed from: i */
    public static final AnnotationTarget f159946i = new AnnotationTarget("LOCAL_VARIABLE", 5);

    /* renamed from: j */
    public static final AnnotationTarget f159947j = new AnnotationTarget("VALUE_PARAMETER", 6);

    /* renamed from: k */
    public static final AnnotationTarget f159948k = new AnnotationTarget("CONSTRUCTOR", 7);

    /* renamed from: l */
    public static final AnnotationTarget f159949l = new AnnotationTarget("FUNCTION", 8);

    /* renamed from: m */
    public static final AnnotationTarget f159950m = new AnnotationTarget("PROPERTY_GETTER", 9);

    /* renamed from: n */
    public static final AnnotationTarget f159951n = new AnnotationTarget("PROPERTY_SETTER", 10);

    /* renamed from: o */
    public static final AnnotationTarget f159952o = new AnnotationTarget("TYPE", 11);

    /* renamed from: p */
    public static final AnnotationTarget f159953p = new AnnotationTarget("EXPRESSION", 12);

    /* renamed from: q */
    public static final AnnotationTarget f159954q = new AnnotationTarget("FILE", 13);

    /* renamed from: r */
    @SinceKotlin
    public static final AnnotationTarget f159955r = new AnnotationTarget("TYPEALIAS", 14);

    /* renamed from: s */
    public static final /* synthetic */ AnnotationTarget[] f159956s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f159957t;

    static {
        AnnotationTarget[] annotationTargetArrM123091a = m123091a();
        f159956s = annotationTargetArrM123091a;
        f159957t = EnumEntriesKt.m123683a(annotationTargetArrM123091a);
    }

    public AnnotationTarget(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ AnnotationTarget[] m123091a() {
        return new AnnotationTarget[]{f159941d, f159942e, f159943f, f159944g, f159945h, f159946i, f159947j, f159948k, f159949l, f159950m, f159951n, f159952o, f159953p, f159954q, f159955r};
    }

    public static AnnotationTarget valueOf(String str) {
        return (AnnotationTarget) Enum.valueOf(AnnotationTarget.class, str);
    }

    public static AnnotationTarget[] values() {
        return (AnnotationTarget[]) f159956s.clone();
    }
}
