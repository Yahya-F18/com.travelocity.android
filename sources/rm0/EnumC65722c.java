package rm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lrm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm0.c */
/* loaded from: classes16.dex */
public final class EnumC65722c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC65722c f263819d = new EnumC65722c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC65722c f263820e = new EnumC65722c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC65722c f263821f = new EnumC65722c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC65722c f263822g = new EnumC65722c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC65722c f263823h = new EnumC65722c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC65722c f263824i = new EnumC65722c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC65722c f263825j = new EnumC65722c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC65722c f263826k = new EnumC65722c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC65722c f263827l = new EnumC65722c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC65722c[] f263828m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f263829n;

    static {
        EnumC65722c[] enumC65722cArrM206007a = m206007a();
        f263828m = enumC65722cArrM206007a;
        f263829n = EnumEntriesKt.m123683a(enumC65722cArrM206007a);
    }

    public EnumC65722c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65722c[] m206007a() {
        return new EnumC65722c[]{f263819d, f263820e, f263821f, f263822g, f263823h, f263824i, f263825j, f263826k, f263827l};
    }

    public static EnumC65722c valueOf(String str) {
        return (EnumC65722c) Enum.valueOf(EnumC65722c.class, str);
    }

    public static EnumC65722c[] values() {
        return (EnumC65722c[]) f263828m.clone();
    }
}
