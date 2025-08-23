package p31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lp31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p31.f */
/* loaded from: classes16.dex */
public final class EnumC59421f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC59421f f236062d = new EnumC59421f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC59421f f236063e = new EnumC59421f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC59421f f236064f = new EnumC59421f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC59421f f236065g = new EnumC59421f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC59421f f236066h = new EnumC59421f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC59421f f236067i = new EnumC59421f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC59421f f236068j = new EnumC59421f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC59421f f236069k = new EnumC59421f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC59421f f236070l = new EnumC59421f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC59421f[] f236071m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f236072n;

    static {
        EnumC59421f[] enumC59421fArrM185859a = m185859a();
        f236071m = enumC59421fArrM185859a;
        f236072n = EnumEntriesKt.m123683a(enumC59421fArrM185859a);
    }

    public EnumC59421f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59421f[] m185859a() {
        return new EnumC59421f[]{f236062d, f236063e, f236064f, f236065g, f236066h, f236067i, f236068j, f236069k, f236070l};
    }

    public static EnumC59421f valueOf(String str) {
        return (EnumC59421f) Enum.valueOf(EnumC59421f.class, str);
    }

    public static EnumC59421f[] values() {
        return (EnumC59421f[]) f236071m.clone();
    }
}
