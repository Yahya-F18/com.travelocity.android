package u21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lu21/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u21.e */
/* loaded from: classes16.dex */
public final class EnumC74678e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC74678e f301951d = new EnumC74678e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC74678e f301952e = new EnumC74678e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC74678e f301953f = new EnumC74678e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC74678e f301954g = new EnumC74678e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC74678e f301955h = new EnumC74678e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC74678e f301956i = new EnumC74678e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC74678e f301957j = new EnumC74678e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC74678e f301958k = new EnumC74678e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC74678e f301959l = new EnumC74678e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC74678e[] f301960m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f301961n;

    static {
        EnumC74678e[] enumC74678eArrM234856a = m234856a();
        f301960m = enumC74678eArrM234856a;
        f301961n = EnumEntriesKt.m123683a(enumC74678eArrM234856a);
    }

    public EnumC74678e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74678e[] m234856a() {
        return new EnumC74678e[]{f301951d, f301952e, f301953f, f301954g, f301955h, f301956i, f301957j, f301958k, f301959l};
    }

    public static EnumC74678e valueOf(String str) {
        return (EnumC74678e) Enum.valueOf(EnumC74678e.class, str);
    }

    public static EnumC74678e[] values() {
        return (EnumC74678e[]) f301960m.clone();
    }
}
