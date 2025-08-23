package p41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lp41/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p41.e */
/* loaded from: classes16.dex */
public final class EnumC59469e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC59469e f236269d = new EnumC59469e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC59469e f236270e = new EnumC59469e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC59469e f236271f = new EnumC59469e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC59469e f236272g = new EnumC59469e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC59469e f236273h = new EnumC59469e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC59469e f236274i = new EnumC59469e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC59469e f236275j = new EnumC59469e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC59469e f236276k = new EnumC59469e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC59469e f236277l = new EnumC59469e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC59469e[] f236278m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f236279n;

    static {
        EnumC59469e[] enumC59469eArrM186008a = m186008a();
        f236278m = enumC59469eArrM186008a;
        f236279n = EnumEntriesKt.m123683a(enumC59469eArrM186008a);
    }

    public EnumC59469e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59469e[] m186008a() {
        return new EnumC59469e[]{f236269d, f236270e, f236271f, f236272g, f236273h, f236274i, f236275j, f236276k, f236277l};
    }

    public static EnumC59469e valueOf(String str) {
        return (EnumC59469e) Enum.valueOf(EnumC59469e.class, str);
    }

    public static EnumC59469e[] values() {
        return (EnumC59469e[]) f236278m.clone();
    }
}
