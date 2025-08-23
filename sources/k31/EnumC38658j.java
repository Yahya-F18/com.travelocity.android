package k31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lk31/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k31.j */
/* loaded from: classes16.dex */
public final class EnumC38658j {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC38658j f149543d = new EnumC38658j("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC38658j f149544e = new EnumC38658j("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC38658j f149545f = new EnumC38658j("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC38658j f149546g = new EnumC38658j("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC38658j f149547h = new EnumC38658j("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC38658j f149548i = new EnumC38658j("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC38658j f149549j = new EnumC38658j("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC38658j f149550k = new EnumC38658j("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC38658j f149551l = new EnumC38658j("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC38658j[] f149552m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f149553n;

    static {
        EnumC38658j[] enumC38658jArrM115582a = m115582a();
        f149552m = enumC38658jArrM115582a;
        f149553n = EnumEntriesKt.m123683a(enumC38658jArrM115582a);
    }

    public EnumC38658j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38658j[] m115582a() {
        return new EnumC38658j[]{f149543d, f149544e, f149545f, f149546g, f149547h, f149548i, f149549j, f149550k, f149551l};
    }

    public static EnumC38658j valueOf(String str) {
        return (EnumC38658j) Enum.valueOf(EnumC38658j.class, str);
    }

    public static EnumC38658j[] values() {
        return (EnumC38658j[]) f149552m.clone();
    }
}
