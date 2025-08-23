package ie3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamSegmentedControlsType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lie3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie3.b */
/* loaded from: classes8.dex */
public final class EnumC34185b {

    /* renamed from: d */
    public static final EnumC34185b f129811d = new EnumC34185b("FIXED_WIDTH", 0);

    /* renamed from: e */
    public static final EnumC34185b f129812e = new EnumC34185b("NATURAL_WIDTH", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC34185b[] f129813f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f129814g;

    static {
        EnumC34185b[] enumC34185bArrM101854a = m101854a();
        f129813f = enumC34185bArrM101854a;
        f129814g = EnumEntriesKt.m123683a(enumC34185bArrM101854a);
    }

    public EnumC34185b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC34185b[] m101854a() {
        return new EnumC34185b[]{f129811d, f129812e};
    }

    public static EnumC34185b valueOf(String str) {
        return (EnumC34185b) Enum.valueOf(EnumC34185b.class, str);
    }

    public static EnumC34185b[] values() {
        return (EnumC34185b[]) f129813f.clone();
    }
}
