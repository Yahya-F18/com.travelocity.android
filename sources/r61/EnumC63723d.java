package r61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lr61/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r61.d */
/* loaded from: classes16.dex */
public final class EnumC63723d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC63723d f254224d = new EnumC63723d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC63723d f254225e = new EnumC63723d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC63723d f254226f = new EnumC63723d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC63723d f254227g = new EnumC63723d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC63723d f254228h = new EnumC63723d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC63723d f254229i = new EnumC63723d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC63723d f254230j = new EnumC63723d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC63723d f254231k = new EnumC63723d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC63723d f254232l = new EnumC63723d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC63723d[] f254233m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f254234n;

    static {
        EnumC63723d[] enumC63723dArrM198327a = m198327a();
        f254233m = enumC63723dArrM198327a;
        f254234n = EnumEntriesKt.m123683a(enumC63723dArrM198327a);
    }

    public EnumC63723d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63723d[] m198327a() {
        return new EnumC63723d[]{f254224d, f254225e, f254226f, f254227g, f254228h, f254229i, f254230j, f254231k, f254232l};
    }

    public static EnumC63723d valueOf(String str) {
        return (EnumC63723d) Enum.valueOf(EnumC63723d.class, str);
    }

    public static EnumC63723d[] values() {
        return (EnumC63723d[]) f254233m.clone();
    }
}
