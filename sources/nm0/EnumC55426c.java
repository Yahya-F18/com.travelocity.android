package nm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lnm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nm0.c */
/* loaded from: classes16.dex */
public final class EnumC55426c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC55426c f219488d = new EnumC55426c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC55426c f219489e = new EnumC55426c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC55426c f219490f = new EnumC55426c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC55426c f219491g = new EnumC55426c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC55426c f219492h = new EnumC55426c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC55426c f219493i = new EnumC55426c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC55426c f219494j = new EnumC55426c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC55426c f219495k = new EnumC55426c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC55426c f219496l = new EnumC55426c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC55426c[] f219497m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f219498n;

    static {
        EnumC55426c[] enumC55426cArrM172625a = m172625a();
        f219497m = enumC55426cArrM172625a;
        f219498n = EnumEntriesKt.m123683a(enumC55426cArrM172625a);
    }

    public EnumC55426c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55426c[] m172625a() {
        return new EnumC55426c[]{f219488d, f219489e, f219490f, f219491g, f219492h, f219493i, f219494j, f219495k, f219496l};
    }

    public static EnumC55426c valueOf(String str) {
        return (EnumC55426c) Enum.valueOf(EnumC55426c.class, str);
    }

    public static EnumC55426c[] values() {
        return (EnumC55426c[]) f219497m.clone();
    }
}
