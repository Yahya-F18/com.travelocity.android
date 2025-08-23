package sm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lsm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sm0.c */
/* loaded from: classes16.dex */
public final class EnumC69343c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC69343c f277863d = new EnumC69343c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC69343c f277864e = new EnumC69343c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC69343c f277865f = new EnumC69343c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC69343c f277866g = new EnumC69343c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC69343c f277867h = new EnumC69343c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC69343c f277868i = new EnumC69343c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC69343c f277869j = new EnumC69343c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC69343c f277870k = new EnumC69343c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC69343c f277871l = new EnumC69343c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC69343c[] f277872m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f277873n;

    static {
        EnumC69343c[] enumC69343cArrM216580a = m216580a();
        f277872m = enumC69343cArrM216580a;
        f277873n = EnumEntriesKt.m123683a(enumC69343cArrM216580a);
    }

    public EnumC69343c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC69343c[] m216580a() {
        return new EnumC69343c[]{f277863d, f277864e, f277865f, f277866g, f277867h, f277868i, f277869j, f277870k, f277871l};
    }

    public static EnumC69343c valueOf(String str) {
        return (EnumC69343c) Enum.valueOf(EnumC69343c.class, str);
    }

    public static EnumC69343c[] values() {
        return (EnumC69343c[]) f277872m.clone();
    }
}
