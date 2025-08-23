package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeComponentPosition.kt */
/* loaded from: classes11.dex */
public final class TypeComponentPosition {

    /* renamed from: d */
    public static final TypeComponentPosition f161925d = new TypeComponentPosition("FLEXIBLE_LOWER", 0);

    /* renamed from: e */
    public static final TypeComponentPosition f161926e = new TypeComponentPosition("FLEXIBLE_UPPER", 1);

    /* renamed from: f */
    public static final TypeComponentPosition f161927f = new TypeComponentPosition("INFLEXIBLE", 2);

    /* renamed from: g */
    public static final /* synthetic */ TypeComponentPosition[] f161928g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f161929h;

    static {
        TypeComponentPosition[] typeComponentPositionArrM126240a = m126240a();
        f161928g = typeComponentPositionArrM126240a;
        f161929h = EnumEntriesKt.m123683a(typeComponentPositionArrM126240a);
    }

    public TypeComponentPosition(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ TypeComponentPosition[] m126240a() {
        return new TypeComponentPosition[]{f161925d, f161926e, f161927f};
    }

    public static TypeComponentPosition valueOf(String str) {
        return (TypeComponentPosition) Enum.valueOf(TypeComponentPosition.class, str);
    }

    public static TypeComponentPosition[] values() {
        return (TypeComponentPosition[]) f161928g.clone();
    }
}
