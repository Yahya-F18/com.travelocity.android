package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: JavaTypeFlexibility.kt */
/* loaded from: classes11.dex */
public final class JavaTypeFlexibility {

    /* renamed from: d */
    public static final JavaTypeFlexibility f161861d = new JavaTypeFlexibility("INFLEXIBLE", 0);

    /* renamed from: e */
    public static final JavaTypeFlexibility f161862e = new JavaTypeFlexibility("FLEXIBLE_UPPER_BOUND", 1);

    /* renamed from: f */
    public static final JavaTypeFlexibility f161863f = new JavaTypeFlexibility("FLEXIBLE_LOWER_BOUND", 2);

    /* renamed from: g */
    public static final /* synthetic */ JavaTypeFlexibility[] f161864g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f161865h;

    static {
        JavaTypeFlexibility[] javaTypeFlexibilityArrM126031a = m126031a();
        f161864g = javaTypeFlexibilityArrM126031a;
        f161865h = EnumEntriesKt.m123683a(javaTypeFlexibilityArrM126031a);
    }

    public JavaTypeFlexibility(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ JavaTypeFlexibility[] m126031a() {
        return new JavaTypeFlexibility[]{f161861d, f161862e, f161863f};
    }

    public static JavaTypeFlexibility valueOf(String str) {
        return (JavaTypeFlexibility) Enum.valueOf(JavaTypeFlexibility.class, str);
    }

    public static JavaTypeFlexibility[] values() {
        return (JavaTypeFlexibility[]) f161864g.clone();
    }
}
