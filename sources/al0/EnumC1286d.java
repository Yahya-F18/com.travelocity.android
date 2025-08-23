package al0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lal0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: al0.d */
/* loaded from: classes16.dex */
public final class EnumC1286d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC1286d f6545d = new EnumC1286d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC1286d f6546e = new EnumC1286d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC1286d f6547f = new EnumC1286d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC1286d f6548g = new EnumC1286d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC1286d f6549h = new EnumC1286d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC1286d f6550i = new EnumC1286d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC1286d f6551j = new EnumC1286d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC1286d f6552k = new EnumC1286d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC1286d f6553l = new EnumC1286d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC1286d[] f6554m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f6555n;

    static {
        EnumC1286d[] enumC1286dArrM4178a = m4178a();
        f6554m = enumC1286dArrM4178a;
        f6555n = EnumEntriesKt.m123683a(enumC1286dArrM4178a);
    }

    public EnumC1286d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC1286d[] m4178a() {
        return new EnumC1286d[]{f6545d, f6546e, f6547f, f6548g, f6549h, f6550i, f6551j, f6552k, f6553l};
    }

    public static EnumC1286d valueOf(String str) {
        return (EnumC1286d) Enum.valueOf(EnumC1286d.class, str);
    }

    public static EnumC1286d[] values() {
        return (EnumC1286d[]) f6554m.clone();
    }
}
