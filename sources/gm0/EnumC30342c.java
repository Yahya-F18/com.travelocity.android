package gm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lgm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm0.c */
/* loaded from: classes16.dex */
public final class EnumC30342c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC30342c f113517d = new EnumC30342c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC30342c f113518e = new EnumC30342c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC30342c f113519f = new EnumC30342c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC30342c f113520g = new EnumC30342c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC30342c f113521h = new EnumC30342c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC30342c f113522i = new EnumC30342c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC30342c f113523j = new EnumC30342c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC30342c f113524k = new EnumC30342c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC30342c f113525l = new EnumC30342c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC30342c[] f113526m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f113527n;

    static {
        EnumC30342c[] enumC30342cArrM90665a = m90665a();
        f113526m = enumC30342cArrM90665a;
        f113527n = EnumEntriesKt.m123683a(enumC30342cArrM90665a);
    }

    public EnumC30342c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30342c[] m90665a() {
        return new EnumC30342c[]{f113517d, f113518e, f113519f, f113520g, f113521h, f113522i, f113523j, f113524k, f113525l};
    }

    public static EnumC30342c valueOf(String str) {
        return (EnumC30342c) Enum.valueOf(EnumC30342c.class, str);
    }

    public static EnumC30342c[] values() {
        return (EnumC30342c[]) f113526m.clone();
    }
}
