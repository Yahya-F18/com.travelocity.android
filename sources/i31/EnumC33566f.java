package i31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Li31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i31.f */
/* loaded from: classes16.dex */
public final class EnumC33566f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC33566f f126780d = new EnumC33566f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC33566f f126781e = new EnumC33566f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC33566f f126782f = new EnumC33566f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC33566f f126783g = new EnumC33566f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC33566f f126784h = new EnumC33566f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC33566f f126785i = new EnumC33566f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC33566f f126786j = new EnumC33566f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC33566f f126787k = new EnumC33566f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC33566f f126788l = new EnumC33566f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC33566f[] f126789m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f126790n;

    static {
        EnumC33566f[] enumC33566fArrM99691a = m99691a();
        f126789m = enumC33566fArrM99691a;
        f126790n = EnumEntriesKt.m123683a(enumC33566fArrM99691a);
    }

    public EnumC33566f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33566f[] m99691a() {
        return new EnumC33566f[]{f126780d, f126781e, f126782f, f126783g, f126784h, f126785i, f126786j, f126787k, f126788l};
    }

    public static EnumC33566f valueOf(String str) {
        return (EnumC33566f) Enum.valueOf(EnumC33566f.class, str);
    }

    public static EnumC33566f[] values() {
        return (EnumC33566f[]) f126789m.clone();
    }
}
