package dv3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FqNamesUtil.kt */
/* renamed from: dv3.a */
/* loaded from: classes11.dex */
public final class EnumC23293a {

    /* renamed from: d */
    public static final EnumC23293a f81244d = new EnumC23293a("BEGINNING", 0);

    /* renamed from: e */
    public static final EnumC23293a f81245e = new EnumC23293a("MIDDLE", 1);

    /* renamed from: f */
    public static final EnumC23293a f81246f = new EnumC23293a("AFTER_DOT", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC23293a[] f81247g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f81248h;

    static {
        EnumC23293a[] enumC23293aArrM68260a = m68260a();
        f81247g = enumC23293aArrM68260a;
        f81248h = EnumEntriesKt.m123683a(enumC23293aArrM68260a);
    }

    public EnumC23293a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23293a[] m68260a() {
        return new EnumC23293a[]{f81244d, f81245e, f81246f};
    }

    public static EnumC23293a valueOf(String str) {
        return (EnumC23293a) Enum.valueOf(EnumC23293a.class, str);
    }

    public static EnumC23293a[] values() {
        return (EnumC23293a[]) f81247g.clone();
    }
}
