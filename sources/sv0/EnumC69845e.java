package sv0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lsv0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sv0.e */
/* loaded from: classes16.dex */
public final class EnumC69845e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC69845e f279754d = new EnumC69845e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC69845e f279755e = new EnumC69845e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC69845e f279756f = new EnumC69845e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC69845e f279757g = new EnumC69845e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC69845e f279758h = new EnumC69845e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC69845e f279759i = new EnumC69845e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC69845e f279760j = new EnumC69845e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC69845e f279761k = new EnumC69845e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC69845e f279762l = new EnumC69845e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC69845e[] f279763m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f279764n;

    static {
        EnumC69845e[] enumC69845eArrM217980a = m217980a();
        f279763m = enumC69845eArrM217980a;
        f279764n = EnumEntriesKt.m123683a(enumC69845eArrM217980a);
    }

    public EnumC69845e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC69845e[] m217980a() {
        return new EnumC69845e[]{f279754d, f279755e, f279756f, f279757g, f279758h, f279759i, f279760j, f279761k, f279762l};
    }

    public static EnumC69845e valueOf(String str) {
        return (EnumC69845e) Enum.valueOf(EnumC69845e.class, str);
    }

    public static EnumC69845e[] values() {
        return (EnumC69845e[]) f279763m.clone();
    }
}
