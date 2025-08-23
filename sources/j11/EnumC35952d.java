package j11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lj11/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j11.d */
/* loaded from: classes16.dex */
public final class EnumC35952d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC35952d f137785d = new EnumC35952d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC35952d f137786e = new EnumC35952d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC35952d f137787f = new EnumC35952d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC35952d f137788g = new EnumC35952d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC35952d f137789h = new EnumC35952d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC35952d f137790i = new EnumC35952d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC35952d f137791j = new EnumC35952d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC35952d f137792k = new EnumC35952d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC35952d f137793l = new EnumC35952d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC35952d[] f137794m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f137795n;

    static {
        EnumC35952d[] enumC35952dArrM107604a = m107604a();
        f137794m = enumC35952dArrM107604a;
        f137795n = EnumEntriesKt.m123683a(enumC35952dArrM107604a);
    }

    public EnumC35952d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35952d[] m107604a() {
        return new EnumC35952d[]{f137785d, f137786e, f137787f, f137788g, f137789h, f137790i, f137791j, f137792k, f137793l};
    }

    public static EnumC35952d valueOf(String str) {
        return (EnumC35952d) Enum.valueOf(EnumC35952d.class, str);
    }

    public static EnumC35952d[] values() {
        return (EnumC35952d[]) f137794m.clone();
    }
}
