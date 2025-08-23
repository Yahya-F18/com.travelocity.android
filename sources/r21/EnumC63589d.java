package r21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lr21/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r21.d */
/* loaded from: classes16.dex */
public final class EnumC63589d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC63589d f253732d = new EnumC63589d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC63589d f253733e = new EnumC63589d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC63589d f253734f = new EnumC63589d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC63589d f253735g = new EnumC63589d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC63589d f253736h = new EnumC63589d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC63589d f253737i = new EnumC63589d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC63589d f253738j = new EnumC63589d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC63589d f253739k = new EnumC63589d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC63589d f253740l = new EnumC63589d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC63589d[] f253741m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f253742n;

    static {
        EnumC63589d[] enumC63589dArrM198017a = m198017a();
        f253741m = enumC63589dArrM198017a;
        f253742n = EnumEntriesKt.m123683a(enumC63589dArrM198017a);
    }

    public EnumC63589d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63589d[] m198017a() {
        return new EnumC63589d[]{f253732d, f253733e, f253734f, f253735g, f253736h, f253737i, f253738j, f253739k, f253740l};
    }

    public static EnumC63589d valueOf(String str) {
        return (EnumC63589d) Enum.valueOf(EnumC63589d.class, str);
    }

    public static EnumC63589d[] values() {
        return (EnumC63589d[]) f253741m.clone();
    }
}
