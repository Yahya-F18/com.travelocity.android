package ha1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lha1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ha1.d */
/* loaded from: classes16.dex */
public final class EnumC31656d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC31656d f119034d = new EnumC31656d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC31656d f119035e = new EnumC31656d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC31656d f119036f = new EnumC31656d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC31656d f119037g = new EnumC31656d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC31656d f119038h = new EnumC31656d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC31656d f119039i = new EnumC31656d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC31656d f119040j = new EnumC31656d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC31656d f119041k = new EnumC31656d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC31656d f119042l = new EnumC31656d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC31656d[] f119043m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f119044n;

    static {
        EnumC31656d[] enumC31656dArrM94055a = m94055a();
        f119043m = enumC31656dArrM94055a;
        f119044n = EnumEntriesKt.m123683a(enumC31656dArrM94055a);
    }

    public EnumC31656d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31656d[] m94055a() {
        return new EnumC31656d[]{f119034d, f119035e, f119036f, f119037g, f119038h, f119039i, f119040j, f119041k, f119042l};
    }

    public static EnumC31656d valueOf(String str) {
        return (EnumC31656d) Enum.valueOf(EnumC31656d.class, str);
    }

    public static EnumC31656d[] values() {
        return (EnumC31656d[]) f119043m.clone();
    }
}
