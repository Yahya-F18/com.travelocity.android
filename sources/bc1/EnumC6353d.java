package bc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lbc1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bc1.d */
/* loaded from: classes16.dex */
public final class EnumC6353d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC6353d f33134d = new EnumC6353d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC6353d f33135e = new EnumC6353d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC6353d f33136f = new EnumC6353d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC6353d f33137g = new EnumC6353d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC6353d f33138h = new EnumC6353d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC6353d f33139i = new EnumC6353d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC6353d f33140j = new EnumC6353d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC6353d f33141k = new EnumC6353d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC6353d f33142l = new EnumC6353d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC6353d[] f33143m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f33144n;

    static {
        EnumC6353d[] enumC6353dArrM27712a = m27712a();
        f33143m = enumC6353dArrM27712a;
        f33144n = EnumEntriesKt.m123683a(enumC6353dArrM27712a);
    }

    public EnumC6353d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6353d[] m27712a() {
        return new EnumC6353d[]{f33134d, f33135e, f33136f, f33137g, f33138h, f33139i, f33140j, f33141k, f33142l};
    }

    public static EnumC6353d valueOf(String str) {
        return (EnumC6353d) Enum.valueOf(EnumC6353d.class, str);
    }

    public static EnumC6353d[] values() {
        return (EnumC6353d[]) f33143m.clone();
    }
}
