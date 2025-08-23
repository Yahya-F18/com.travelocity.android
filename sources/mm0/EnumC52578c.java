package mm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lmm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mm0.c */
/* loaded from: classes16.dex */
public final class EnumC52578c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC52578c f210524d = new EnumC52578c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC52578c f210525e = new EnumC52578c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC52578c f210526f = new EnumC52578c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC52578c f210527g = new EnumC52578c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC52578c f210528h = new EnumC52578c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC52578c f210529i = new EnumC52578c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC52578c f210530j = new EnumC52578c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC52578c f210531k = new EnumC52578c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC52578c f210532l = new EnumC52578c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC52578c[] f210533m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f210534n;

    static {
        EnumC52578c[] enumC52578cArrM165182a = m165182a();
        f210533m = enumC52578cArrM165182a;
        f210534n = EnumEntriesKt.m123683a(enumC52578cArrM165182a);
    }

    public EnumC52578c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52578c[] m165182a() {
        return new EnumC52578c[]{f210524d, f210525e, f210526f, f210527g, f210528h, f210529i, f210530j, f210531k, f210532l};
    }

    public static EnumC52578c valueOf(String str) {
        return (EnumC52578c) Enum.valueOf(EnumC52578c.class, str);
    }

    public static EnumC52578c[] values() {
        return (EnumC52578c[]) f210533m.clone();
    }
}
