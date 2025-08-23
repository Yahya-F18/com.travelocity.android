package w21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lw21/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w21.e */
/* loaded from: classes16.dex */
public final class EnumC78711e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC78711e f322775d = new EnumC78711e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC78711e f322776e = new EnumC78711e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC78711e f322777f = new EnumC78711e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC78711e f322778g = new EnumC78711e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC78711e f322779h = new EnumC78711e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC78711e f322780i = new EnumC78711e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC78711e f322781j = new EnumC78711e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC78711e f322782k = new EnumC78711e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC78711e f322783l = new EnumC78711e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC78711e[] f322784m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f322785n;

    static {
        EnumC78711e[] enumC78711eArrM247119a = m247119a();
        f322784m = enumC78711eArrM247119a;
        f322785n = EnumEntriesKt.m123683a(enumC78711eArrM247119a);
    }

    public EnumC78711e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78711e[] m247119a() {
        return new EnumC78711e[]{f322775d, f322776e, f322777f, f322778g, f322779h, f322780i, f322781j, f322782k, f322783l};
    }

    public static EnumC78711e valueOf(String str) {
        return (EnumC78711e) Enum.valueOf(EnumC78711e.class, str);
    }

    public static EnumC78711e[] values() {
        return (EnumC78711e[]) f322784m.clone();
    }
}
