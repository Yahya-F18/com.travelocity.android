package fl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fl0.d */
/* loaded from: classes16.dex */
public final class EnumC27446d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC27446d f100985d = new EnumC27446d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC27446d f100986e = new EnumC27446d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC27446d f100987f = new EnumC27446d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC27446d f100988g = new EnumC27446d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC27446d f100989h = new EnumC27446d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC27446d f100990i = new EnumC27446d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC27446d f100991j = new EnumC27446d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC27446d f100992k = new EnumC27446d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC27446d f100993l = new EnumC27446d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC27446d[] f100994m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f100995n;

    static {
        EnumC27446d[] enumC27446dArrM81696a = m81696a();
        f100994m = enumC27446dArrM81696a;
        f100995n = EnumEntriesKt.m123683a(enumC27446dArrM81696a);
    }

    public EnumC27446d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27446d[] m81696a() {
        return new EnumC27446d[]{f100985d, f100986e, f100987f, f100988g, f100989h, f100990i, f100991j, f100992k, f100993l};
    }

    public static EnumC27446d valueOf(String str) {
        return (EnumC27446d) Enum.valueOf(EnumC27446d.class, str);
    }

    public static EnumC27446d[] values() {
        return (EnumC27446d[]) f100994m.clone();
    }
}
