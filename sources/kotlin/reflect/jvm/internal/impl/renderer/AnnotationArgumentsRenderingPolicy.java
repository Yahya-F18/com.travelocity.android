package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public final class AnnotationArgumentsRenderingPolicy {

    /* renamed from: f */
    public static final AnnotationArgumentsRenderingPolicy f163142f = new AnnotationArgumentsRenderingPolicy("NO_ARGUMENTS", 0, false, false, 3, null);

    /* renamed from: g */
    public static final AnnotationArgumentsRenderingPolicy f163143g = new AnnotationArgumentsRenderingPolicy("UNLESS_EMPTY", 1, true, false, 2, null);

    /* renamed from: h */
    public static final AnnotationArgumentsRenderingPolicy f163144h = new AnnotationArgumentsRenderingPolicy("ALWAYS_PARENTHESIZED", 2, true, true);

    /* renamed from: i */
    public static final /* synthetic */ AnnotationArgumentsRenderingPolicy[] f163145i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f163146j;

    /* renamed from: d */
    public final boolean f163147d;

    /* renamed from: e */
    public final boolean f163148e;

    static {
        AnnotationArgumentsRenderingPolicy[] annotationArgumentsRenderingPolicyArrM128260a = m128260a();
        f163145i = annotationArgumentsRenderingPolicyArrM128260a;
        f163146j = EnumEntriesKt.m123683a(annotationArgumentsRenderingPolicyArrM128260a);
    }

    public AnnotationArgumentsRenderingPolicy(String str, int i14, boolean z14, boolean z15) {
        this.f163147d = z14;
        this.f163148e = z15;
    }

    /* renamed from: a */
    public static final /* synthetic */ AnnotationArgumentsRenderingPolicy[] m128260a() {
        return new AnnotationArgumentsRenderingPolicy[]{f163142f, f163143g, f163144h};
    }

    public static AnnotationArgumentsRenderingPolicy valueOf(String str) {
        return (AnnotationArgumentsRenderingPolicy) Enum.valueOf(AnnotationArgumentsRenderingPolicy.class, str);
    }

    public static AnnotationArgumentsRenderingPolicy[] values() {
        return (AnnotationArgumentsRenderingPolicy[]) f163145i.clone();
    }

    /* renamed from: b */
    public final boolean m128261b() {
        return this.f163147d;
    }

    /* renamed from: i */
    public final boolean m128262i() {
        return this.f163148e;
    }

    public /* synthetic */ AnnotationArgumentsRenderingPolicy(String str, int i14, boolean z14, boolean z15, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, (i15 & 1) != 0 ? false : z14, (i15 & 2) != 0 ? false : z15);
    }
}
