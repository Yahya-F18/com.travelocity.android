package i41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Li41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i41.f */
/* loaded from: classes16.dex */
public final class EnumC33639f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC33639f f126953d = new EnumC33639f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC33639f f126954e = new EnumC33639f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC33639f f126955f = new EnumC33639f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC33639f f126956g = new EnumC33639f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC33639f f126957h = new EnumC33639f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC33639f f126958i = new EnumC33639f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC33639f f126959j = new EnumC33639f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC33639f f126960k = new EnumC33639f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC33639f f126961l = new EnumC33639f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC33639f[] f126962m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f126963n;

    static {
        EnumC33639f[] enumC33639fArrM99805a = m99805a();
        f126962m = enumC33639fArrM99805a;
        f126963n = EnumEntriesKt.m123683a(enumC33639fArrM99805a);
    }

    public EnumC33639f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33639f[] m99805a() {
        return new EnumC33639f[]{f126953d, f126954e, f126955f, f126956g, f126957h, f126958i, f126959j, f126960k, f126961l};
    }

    public static EnumC33639f valueOf(String str) {
        return (EnumC33639f) Enum.valueOf(EnumC33639f.class, str);
    }

    public static EnumC33639f[] values() {
        return (EnumC33639f[]) f126962m.clone();
    }
}
