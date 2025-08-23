package fc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfc1/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc1.f */
/* loaded from: classes16.dex */
public final class EnumC26977f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC26977f f98878d = new EnumC26977f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC26977f f98879e = new EnumC26977f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC26977f f98880f = new EnumC26977f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC26977f f98881g = new EnumC26977f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC26977f f98882h = new EnumC26977f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC26977f f98883i = new EnumC26977f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC26977f f98884j = new EnumC26977f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC26977f f98885k = new EnumC26977f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC26977f f98886l = new EnumC26977f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC26977f[] f98887m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f98888n;

    static {
        EnumC26977f[] enumC26977fArrM80079a = m80079a();
        f98887m = enumC26977fArrM80079a;
        f98888n = EnumEntriesKt.m123683a(enumC26977fArrM80079a);
    }

    public EnumC26977f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC26977f[] m80079a() {
        return new EnumC26977f[]{f98878d, f98879e, f98880f, f98881g, f98882h, f98883i, f98884j, f98885k, f98886l};
    }

    public static EnumC26977f valueOf(String str) {
        return (EnumC26977f) Enum.valueOf(EnumC26977f.class, str);
    }

    public static EnumC26977f[] values() {
        return (EnumC26977f[]) f98887m.clone();
    }
}
