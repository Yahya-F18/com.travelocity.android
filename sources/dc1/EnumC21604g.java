package dc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ldc1/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dc1.g */
/* loaded from: classes16.dex */
public final class EnumC21604g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC21604g f74707d = new EnumC21604g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC21604g f74708e = new EnumC21604g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC21604g f74709f = new EnumC21604g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC21604g f74710g = new EnumC21604g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC21604g f74711h = new EnumC21604g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC21604g f74712i = new EnumC21604g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC21604g f74713j = new EnumC21604g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC21604g f74714k = new EnumC21604g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC21604g f74715l = new EnumC21604g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC21604g[] f74716m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f74717n;

    static {
        EnumC21604g[] enumC21604gArrM63492a = m63492a();
        f74716m = enumC21604gArrM63492a;
        f74717n = EnumEntriesKt.m123683a(enumC21604gArrM63492a);
    }

    public EnumC21604g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21604g[] m63492a() {
        return new EnumC21604g[]{f74707d, f74708e, f74709f, f74710g, f74711h, f74712i, f74713j, f74714k, f74715l};
    }

    public static EnumC21604g valueOf(String str) {
        return (EnumC21604g) Enum.valueOf(EnumC21604g.class, str);
    }

    public static EnumC21604g[] values() {
        return (EnumC21604g[]) f74716m.clone();
    }
}
