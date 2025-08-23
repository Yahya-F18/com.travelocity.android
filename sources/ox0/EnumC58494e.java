package ox0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lox0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ox0.e */
/* loaded from: classes16.dex */
public final class EnumC58494e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC58494e f232637d = new EnumC58494e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC58494e f232638e = new EnumC58494e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC58494e f232639f = new EnumC58494e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC58494e f232640g = new EnumC58494e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC58494e f232641h = new EnumC58494e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC58494e f232642i = new EnumC58494e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC58494e f232643j = new EnumC58494e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC58494e f232644k = new EnumC58494e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC58494e f232645l = new EnumC58494e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC58494e[] f232646m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f232647n;

    static {
        EnumC58494e[] enumC58494eArrM182846a = m182846a();
        f232646m = enumC58494eArrM182846a;
        f232647n = EnumEntriesKt.m123683a(enumC58494eArrM182846a);
    }

    public EnumC58494e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC58494e[] m182846a() {
        return new EnumC58494e[]{f232637d, f232638e, f232639f, f232640g, f232641h, f232642i, f232643j, f232644k, f232645l};
    }

    public static EnumC58494e valueOf(String str) {
        return (EnumC58494e) Enum.valueOf(EnumC58494e.class, str);
    }

    public static EnumC58494e[] values() {
        return (EnumC58494e[]) f232646m.clone();
    }
}
