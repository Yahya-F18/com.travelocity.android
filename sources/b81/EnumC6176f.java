package b81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lb81/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b81.f */
/* loaded from: classes16.dex */
public final class EnumC6176f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC6176f f32318d = new EnumC6176f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC6176f f32319e = new EnumC6176f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC6176f f32320f = new EnumC6176f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC6176f f32321g = new EnumC6176f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC6176f f32322h = new EnumC6176f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC6176f f32323i = new EnumC6176f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC6176f f32324j = new EnumC6176f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC6176f f32325k = new EnumC6176f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC6176f f32326l = new EnumC6176f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC6176f[] f32327m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f32328n;

    static {
        EnumC6176f[] enumC6176fArrM27330a = m27330a();
        f32327m = enumC6176fArrM27330a;
        f32328n = EnumEntriesKt.m123683a(enumC6176fArrM27330a);
    }

    public EnumC6176f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6176f[] m27330a() {
        return new EnumC6176f[]{f32318d, f32319e, f32320f, f32321g, f32322h, f32323i, f32324j, f32325k, f32326l};
    }

    public static EnumC6176f valueOf(String str) {
        return (EnumC6176f) Enum.valueOf(EnumC6176f.class, str);
    }

    public static EnumC6176f[] values() {
        return (EnumC6176f[]) f32327m.clone();
    }
}
