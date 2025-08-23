package rw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lrw0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw0.e */
/* loaded from: classes16.dex */
public final class EnumC66094e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC66094e f265435d = new EnumC66094e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC66094e f265436e = new EnumC66094e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC66094e f265437f = new EnumC66094e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC66094e f265438g = new EnumC66094e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC66094e f265439h = new EnumC66094e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC66094e f265440i = new EnumC66094e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC66094e f265441j = new EnumC66094e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC66094e f265442k = new EnumC66094e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC66094e f265443l = new EnumC66094e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC66094e[] f265444m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f265445n;

    static {
        EnumC66094e[] enumC66094eArrM207312a = m207312a();
        f265444m = enumC66094eArrM207312a;
        f265445n = EnumEntriesKt.m123683a(enumC66094eArrM207312a);
    }

    public EnumC66094e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC66094e[] m207312a() {
        return new EnumC66094e[]{f265435d, f265436e, f265437f, f265438g, f265439h, f265440i, f265441j, f265442k, f265443l};
    }

    public static EnumC66094e valueOf(String str) {
        return (EnumC66094e) Enum.valueOf(EnumC66094e.class, str);
    }

    public static EnumC66094e[] values() {
        return (EnumC66094e[]) f265444m.clone();
    }
}
