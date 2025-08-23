package n31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ln31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n31.f */
/* loaded from: classes16.dex */
public final class EnumC53656f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC53656f f214969d = new EnumC53656f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC53656f f214970e = new EnumC53656f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC53656f f214971f = new EnumC53656f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC53656f f214972g = new EnumC53656f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC53656f f214973h = new EnumC53656f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC53656f f214974i = new EnumC53656f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC53656f f214975j = new EnumC53656f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC53656f f214976k = new EnumC53656f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC53656f f214977l = new EnumC53656f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC53656f[] f214978m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f214979n;

    static {
        EnumC53656f[] enumC53656fArrM168271a = m168271a();
        f214978m = enumC53656fArrM168271a;
        f214979n = EnumEntriesKt.m123683a(enumC53656fArrM168271a);
    }

    public EnumC53656f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53656f[] m168271a() {
        return new EnumC53656f[]{f214969d, f214970e, f214971f, f214972g, f214973h, f214974i, f214975j, f214976k, f214977l};
    }

    public static EnumC53656f valueOf(String str) {
        return (EnumC53656f) Enum.valueOf(EnumC53656f.class, str);
    }

    public static EnumC53656f[] values() {
        return (EnumC53656f[]) f214978m.clone();
    }
}
