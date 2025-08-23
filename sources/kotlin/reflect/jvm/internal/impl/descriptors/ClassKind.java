package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ClassKind.kt */
/* loaded from: classes11.dex */
public final class ClassKind {

    /* renamed from: e */
    public static final ClassKind f160970e = new ClassKind("CLASS", 0, "class");

    /* renamed from: f */
    public static final ClassKind f160971f = new ClassKind("INTERFACE", 1, "interface");

    /* renamed from: g */
    public static final ClassKind f160972g = new ClassKind("ENUM_CLASS", 2, "enum class");

    /* renamed from: h */
    public static final ClassKind f160973h = new ClassKind("ENUM_ENTRY", 3, null);

    /* renamed from: i */
    public static final ClassKind f160974i = new ClassKind("ANNOTATION_CLASS", 4, "annotation class");

    /* renamed from: j */
    public static final ClassKind f160975j = new ClassKind("OBJECT", 5, "object");

    /* renamed from: k */
    public static final /* synthetic */ ClassKind[] f160976k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f160977l;

    /* renamed from: d */
    public final String f160978d;

    static {
        ClassKind[] classKindArrM124827a = m124827a();
        f160976k = classKindArrM124827a;
        f160977l = EnumEntriesKt.m123683a(classKindArrM124827a);
    }

    public ClassKind(String str, int i14, String str2) {
        this.f160978d = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ClassKind[] m124827a() {
        return new ClassKind[]{f160970e, f160971f, f160972g, f160973h, f160974i, f160975j};
    }

    public static ClassKind valueOf(String str) {
        return (ClassKind) Enum.valueOf(ClassKind.class, str);
    }

    public static ClassKind[] values() {
        return (ClassKind[]) f160976k.clone();
    }

    /* renamed from: b */
    public final boolean m124828b() {
        return this == f160975j || this == f160973h;
    }
}
