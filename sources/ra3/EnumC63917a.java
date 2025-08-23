package ra3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DayTemplateParameters.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lra3/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ra3.a */
/* loaded from: classes7.dex */
public final class EnumC63917a {

    /* renamed from: d */
    public static final EnumC63917a f254857d = new EnumC63917a("UNSELECTED", 0);

    /* renamed from: e */
    public static final EnumC63917a f254858e = new EnumC63917a("MID_RANGE", 1);

    /* renamed from: f */
    public static final EnumC63917a f254859f = new EnumC63917a("SELECTED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC63917a[] f254860g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f254861h;

    static {
        EnumC63917a[] enumC63917aArrM198794a = m198794a();
        f254860g = enumC63917aArrM198794a;
        f254861h = EnumEntriesKt.m123683a(enumC63917aArrM198794a);
    }

    public EnumC63917a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63917a[] m198794a() {
        return new EnumC63917a[]{f254857d, f254858e, f254859f};
    }

    public static EnumC63917a valueOf(String str) {
        return (EnumC63917a) Enum.valueOf(EnumC63917a.class, str);
    }

    public static EnumC63917a[] values() {
        return (EnumC63917a[]) f254860g.clone();
    }
}
