package ya3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SeatButtonModifierExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lya3/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ya3.e */
/* loaded from: classes7.dex */
public final class EnumC85177e {

    /* renamed from: d */
    public static final EnumC85177e f350631d = new EnumC85177e("NORMAL", 0);

    /* renamed from: e */
    public static final EnumC85177e f350632e = new EnumC85177e("BOLD", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC85177e[] f350633f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f350634g;

    static {
        EnumC85177e[] enumC85177eArrM267785a = m267785a();
        f350633f = enumC85177eArrM267785a;
        f350634g = EnumEntriesKt.m123683a(enumC85177eArrM267785a);
    }

    public EnumC85177e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85177e[] m267785a() {
        return new EnumC85177e[]{f350631d, f350632e};
    }

    public static EnumC85177e valueOf(String str) {
        return (EnumC85177e) Enum.valueOf(EnumC85177e.class, str);
    }

    public static EnumC85177e[] values() {
        return (EnumC85177e[]) f350633f.clone();
    }
}
