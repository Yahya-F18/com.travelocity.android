package k71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lk71/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k71.d */
/* loaded from: classes16.dex */
public final class EnumC38798d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC38798d f150108d = new EnumC38798d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC38798d f150109e = new EnumC38798d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC38798d f150110f = new EnumC38798d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC38798d f150111g = new EnumC38798d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC38798d f150112h = new EnumC38798d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC38798d f150113i = new EnumC38798d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC38798d f150114j = new EnumC38798d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC38798d f150115k = new EnumC38798d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC38798d f150116l = new EnumC38798d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC38798d[] f150117m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f150118n;

    static {
        EnumC38798d[] enumC38798dArrM115990a = m115990a();
        f150117m = enumC38798dArrM115990a;
        f150118n = EnumEntriesKt.m123683a(enumC38798dArrM115990a);
    }

    public EnumC38798d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38798d[] m115990a() {
        return new EnumC38798d[]{f150108d, f150109e, f150110f, f150111g, f150112h, f150113i, f150114j, f150115k, f150116l};
    }

    public static EnumC38798d valueOf(String str) {
        return (EnumC38798d) Enum.valueOf(EnumC38798d.class, str);
    }

    public static EnumC38798d[] values() {
        return (EnumC38798d[]) f150117m.clone();
    }
}
