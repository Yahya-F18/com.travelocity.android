package dz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ldz0/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dz0.g */
/* loaded from: classes16.dex */
public final class EnumC23701g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC23701g f83028d = new EnumC23701g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC23701g f83029e = new EnumC23701g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC23701g f83030f = new EnumC23701g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC23701g f83031g = new EnumC23701g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC23701g f83032h = new EnumC23701g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC23701g f83033i = new EnumC23701g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC23701g f83034j = new EnumC23701g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC23701g f83035k = new EnumC23701g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC23701g f83036l = new EnumC23701g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC23701g[] f83037m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f83038n;

    static {
        EnumC23701g[] enumC23701gArrM69646a = m69646a();
        f83037m = enumC23701gArrM69646a;
        f83038n = EnumEntriesKt.m123683a(enumC23701gArrM69646a);
    }

    public EnumC23701g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23701g[] m69646a() {
        return new EnumC23701g[]{f83028d, f83029e, f83030f, f83031g, f83032h, f83033i, f83034j, f83035k, f83036l};
    }

    public static EnumC23701g valueOf(String str) {
        return (EnumC23701g) Enum.valueOf(EnumC23701g.class, str);
    }

    public static EnumC23701g[] values() {
        return (EnumC23701g[]) f83037m.clone();
    }
}
