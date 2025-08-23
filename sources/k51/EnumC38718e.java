package k51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lk51/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k51.e */
/* loaded from: classes16.dex */
public final class EnumC38718e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC38718e f149732d = new EnumC38718e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC38718e f149733e = new EnumC38718e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC38718e f149734f = new EnumC38718e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC38718e f149735g = new EnumC38718e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC38718e f149736h = new EnumC38718e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC38718e f149737i = new EnumC38718e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC38718e f149738j = new EnumC38718e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC38718e f149739k = new EnumC38718e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC38718e f149740l = new EnumC38718e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC38718e[] f149741m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f149742n;

    static {
        EnumC38718e[] enumC38718eArrM115795a = m115795a();
        f149741m = enumC38718eArrM115795a;
        f149742n = EnumEntriesKt.m123683a(enumC38718eArrM115795a);
    }

    public EnumC38718e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38718e[] m115795a() {
        return new EnumC38718e[]{f149732d, f149733e, f149734f, f149735g, f149736h, f149737i, f149738j, f149739k, f149740l};
    }

    public static EnumC38718e valueOf(String str) {
        return (EnumC38718e) Enum.valueOf(EnumC38718e.class, str);
    }

    public static EnumC38718e[] values() {
        return (EnumC38718e[]) f149741m.clone();
    }
}
