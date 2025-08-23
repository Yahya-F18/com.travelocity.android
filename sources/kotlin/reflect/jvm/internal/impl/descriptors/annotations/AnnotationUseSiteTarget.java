package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnnotationUseSiteTarget.kt */
/* loaded from: classes11.dex */
public final class AnnotationUseSiteTarget {

    /* renamed from: e */
    public static final AnnotationUseSiteTarget f161053e = new AnnotationUseSiteTarget("FIELD", 0, null, 1, null);

    /* renamed from: f */
    public static final AnnotationUseSiteTarget f161054f = new AnnotationUseSiteTarget("FILE", 1, null, 1, null);

    /* renamed from: g */
    public static final AnnotationUseSiteTarget f161055g = new AnnotationUseSiteTarget("PROPERTY", 2, null, 1, null);

    /* renamed from: h */
    public static final AnnotationUseSiteTarget f161056h = new AnnotationUseSiteTarget("PROPERTY_GETTER", 3, "get");

    /* renamed from: i */
    public static final AnnotationUseSiteTarget f161057i = new AnnotationUseSiteTarget("PROPERTY_SETTER", 4, "set");

    /* renamed from: j */
    public static final AnnotationUseSiteTarget f161058j = new AnnotationUseSiteTarget("RECEIVER", 5, 0 == true ? 1 : 0, 1, null);

    /* renamed from: k */
    public static final AnnotationUseSiteTarget f161059k = new AnnotationUseSiteTarget("CONSTRUCTOR_PARAMETER", 6, "param");

    /* renamed from: l */
    public static final AnnotationUseSiteTarget f161060l = new AnnotationUseSiteTarget("SETTER_PARAMETER", 7, "setparam");

    /* renamed from: m */
    public static final AnnotationUseSiteTarget f161061m = new AnnotationUseSiteTarget("PROPERTY_DELEGATE_FIELD", 8, "delegate");

    /* renamed from: n */
    public static final /* synthetic */ AnnotationUseSiteTarget[] f161062n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f161063o;

    /* renamed from: d */
    @NotNull
    public final String f161064d;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        AnnotationUseSiteTarget[] annotationUseSiteTargetArrM125005a = m125005a();
        f161062n = annotationUseSiteTargetArrM125005a;
        f161063o = EnumEntriesKt.m123683a(annotationUseSiteTargetArrM125005a);
    }

    public AnnotationUseSiteTarget(String str, int i14, String str2) {
        this.f161064d = str2 == null ? CapitalizeDecapitalizeKt.m130020f(name()) : str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ AnnotationUseSiteTarget[] m125005a() {
        return new AnnotationUseSiteTarget[]{f161053e, f161054f, f161055g, f161056h, f161057i, f161058j, f161059k, f161060l, f161061m};
    }

    public static AnnotationUseSiteTarget valueOf(String str) {
        return (AnnotationUseSiteTarget) Enum.valueOf(AnnotationUseSiteTarget.class, str);
    }

    public static AnnotationUseSiteTarget[] values() {
        return (AnnotationUseSiteTarget[]) f161062n.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m125006b() {
        return this.f161064d;
    }

    public /* synthetic */ AnnotationUseSiteTarget(String str, int i14, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, (i15 & 1) != 0 ? null : str2);
    }
}
