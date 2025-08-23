package ec1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lec1/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ec1.f */
/* loaded from: classes16.dex */
public final class EnumC24577f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC24577f f87543d = new EnumC24577f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC24577f f87544e = new EnumC24577f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC24577f f87545f = new EnumC24577f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC24577f f87546g = new EnumC24577f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC24577f f87547h = new EnumC24577f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC24577f f87548i = new EnumC24577f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC24577f f87549j = new EnumC24577f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC24577f f87550k = new EnumC24577f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC24577f f87551l = new EnumC24577f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC24577f[] f87552m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f87553n;

    static {
        EnumC24577f[] enumC24577fArrM72594a = m72594a();
        f87552m = enumC24577fArrM72594a;
        f87553n = EnumEntriesKt.m123683a(enumC24577fArrM72594a);
    }

    public EnumC24577f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24577f[] m72594a() {
        return new EnumC24577f[]{f87543d, f87544e, f87545f, f87546g, f87547h, f87548i, f87549j, f87550k, f87551l};
    }

    public static EnumC24577f valueOf(String str) {
        return (EnumC24577f) Enum.valueOf(EnumC24577f.class, str);
    }

    public static EnumC24577f[] values() {
        return (EnumC24577f[]) f87552m.clone();
    }
}
