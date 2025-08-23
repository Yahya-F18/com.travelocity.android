package np2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RoomTravelerSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lnp2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np2.a */
/* loaded from: classes2.dex */
public final class EnumC55835a {

    /* renamed from: d */
    public static final EnumC55835a f221441d = new EnumC55835a("ON_LAP", 0);

    /* renamed from: e */
    public static final EnumC55835a f221442e = new EnumC55835a("IN_SEAT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC55835a[] f221443f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f221444g;

    static {
        EnumC55835a[] enumC55835aArrM174138a = m174138a();
        f221443f = enumC55835aArrM174138a;
        f221444g = EnumEntriesKt.m123683a(enumC55835aArrM174138a);
    }

    public EnumC55835a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55835a[] m174138a() {
        return new EnumC55835a[]{f221441d, f221442e};
    }

    public static EnumC55835a valueOf(String str) {
        return (EnumC55835a) Enum.valueOf(EnumC55835a.class, str);
    }

    public static EnumC55835a[] values() {
        return (EnumC55835a[]) f221443f.clone();
    }
}
