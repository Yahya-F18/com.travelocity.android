package v31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lv31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v31.f */
/* loaded from: classes16.dex */
public final class EnumC77232f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC77232f f313810d = new EnumC77232f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC77232f f313811e = new EnumC77232f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC77232f f313812f = new EnumC77232f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC77232f f313813g = new EnumC77232f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC77232f f313814h = new EnumC77232f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC77232f f313815i = new EnumC77232f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC77232f f313816j = new EnumC77232f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC77232f f313817k = new EnumC77232f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC77232f f313818l = new EnumC77232f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC77232f[] f313819m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f313820n;

    static {
        EnumC77232f[] enumC77232fArrM242445a = m242445a();
        f313819m = enumC77232fArrM242445a;
        f313820n = EnumEntriesKt.m123683a(enumC77232fArrM242445a);
    }

    public EnumC77232f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77232f[] m242445a() {
        return new EnumC77232f[]{f313810d, f313811e, f313812f, f313813g, f313814h, f313815i, f313816j, f313817k, f313818l};
    }

    public static EnumC77232f valueOf(String str) {
        return (EnumC77232f) Enum.valueOf(EnumC77232f.class, str);
    }

    public static EnumC77232f[] values() {
        return (EnumC77232f[]) f313819m.clone();
    }
}
