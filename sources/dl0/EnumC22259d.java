package dl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ldl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl0.d */
/* loaded from: classes16.dex */
public final class EnumC22259d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC22259d f76898d = new EnumC22259d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC22259d f76899e = new EnumC22259d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC22259d f76900f = new EnumC22259d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC22259d f76901g = new EnumC22259d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC22259d f76902h = new EnumC22259d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC22259d f76903i = new EnumC22259d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC22259d f76904j = new EnumC22259d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC22259d f76905k = new EnumC22259d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC22259d f76906l = new EnumC22259d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC22259d[] f76907m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f76908n;

    static {
        EnumC22259d[] enumC22259dArrM65129a = m65129a();
        f76907m = enumC22259dArrM65129a;
        f76908n = EnumEntriesKt.m123683a(enumC22259dArrM65129a);
    }

    public EnumC22259d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC22259d[] m65129a() {
        return new EnumC22259d[]{f76898d, f76899e, f76900f, f76901g, f76902h, f76903i, f76904j, f76905k, f76906l};
    }

    public static EnumC22259d valueOf(String str) {
        return (EnumC22259d) Enum.valueOf(EnumC22259d.class, str);
    }

    public static EnumC22259d[] values() {
        return (EnumC22259d[]) f76907m.clone();
    }
}
