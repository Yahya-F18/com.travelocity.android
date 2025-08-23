package om0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lom0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: om0.c */
/* loaded from: classes16.dex */
public final class EnumC57953c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC57953c f230447d = new EnumC57953c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC57953c f230448e = new EnumC57953c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC57953c f230449f = new EnumC57953c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC57953c f230450g = new EnumC57953c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC57953c f230451h = new EnumC57953c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC57953c f230452i = new EnumC57953c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC57953c f230453j = new EnumC57953c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC57953c f230454k = new EnumC57953c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC57953c f230455l = new EnumC57953c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC57953c[] f230456m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f230457n;

    static {
        EnumC57953c[] enumC57953cArrM181243a = m181243a();
        f230456m = enumC57953cArrM181243a;
        f230457n = EnumEntriesKt.m123683a(enumC57953cArrM181243a);
    }

    public EnumC57953c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC57953c[] m181243a() {
        return new EnumC57953c[]{f230447d, f230448e, f230449f, f230450g, f230451h, f230452i, f230453j, f230454k, f230455l};
    }

    public static EnumC57953c valueOf(String str) {
        return (EnumC57953c) Enum.valueOf(EnumC57953c.class, str);
    }

    public static EnumC57953c[] values() {
        return (EnumC57953c[]) f230456m.clone();
    }
}
