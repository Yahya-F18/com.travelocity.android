package sp1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CoachMarkStateController.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lsp1/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sp1.f */
/* loaded from: classes18.dex */
public final class EnumC69528f {

    /* renamed from: d */
    public static final EnumC69528f f278680d = new EnumC69528f("HIDDEN", 0);

    /* renamed from: e */
    public static final EnumC69528f f278681e = new EnumC69528f("EXPANDED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC69528f[] f278682f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f278683g;

    static {
        EnumC69528f[] enumC69528fArrM217150a = m217150a();
        f278682f = enumC69528fArrM217150a;
        f278683g = EnumEntriesKt.m123683a(enumC69528fArrM217150a);
    }

    public EnumC69528f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC69528f[] m217150a() {
        return new EnumC69528f[]{f278680d, f278681e};
    }

    public static EnumC69528f valueOf(String str) {
        return (EnumC69528f) Enum.valueOf(EnumC69528f.class, str);
    }

    public static EnumC69528f[] values() {
        return (EnumC69528f[]) f278682f.clone();
    }
}
