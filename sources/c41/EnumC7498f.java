package c41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lc41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c41.f */
/* loaded from: classes16.dex */
public final class EnumC7498f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC7498f f38702d = new EnumC7498f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC7498f f38703e = new EnumC7498f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC7498f f38704f = new EnumC7498f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC7498f f38705g = new EnumC7498f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC7498f f38706h = new EnumC7498f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC7498f f38707i = new EnumC7498f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC7498f f38708j = new EnumC7498f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC7498f f38709k = new EnumC7498f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC7498f f38710l = new EnumC7498f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC7498f[] f38711m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f38712n;

    static {
        EnumC7498f[] enumC7498fArrM31404a = m31404a();
        f38711m = enumC7498fArrM31404a;
        f38712n = EnumEntriesKt.m123683a(enumC7498fArrM31404a);
    }

    public EnumC7498f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7498f[] m31404a() {
        return new EnumC7498f[]{f38702d, f38703e, f38704f, f38705g, f38706h, f38707i, f38708j, f38709k, f38710l};
    }

    public static EnumC7498f valueOf(String str) {
        return (EnumC7498f) Enum.valueOf(EnumC7498f.class, str);
    }

    public static EnumC7498f[] values() {
        return (EnumC7498f[]) f38711m.clone();
    }
}
