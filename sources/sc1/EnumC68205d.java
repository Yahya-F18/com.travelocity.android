package sc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lsc1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sc1.d */
/* loaded from: classes16.dex */
public final class EnumC68205d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC68205d f272907d = new EnumC68205d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC68205d f272908e = new EnumC68205d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC68205d f272909f = new EnumC68205d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC68205d f272910g = new EnumC68205d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC68205d f272911h = new EnumC68205d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC68205d f272912i = new EnumC68205d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC68205d f272913j = new EnumC68205d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC68205d f272914k = new EnumC68205d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC68205d f272915l = new EnumC68205d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC68205d[] f272916m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f272917n;

    static {
        EnumC68205d[] enumC68205dArrM214013a = m214013a();
        f272916m = enumC68205dArrM214013a;
        f272917n = EnumEntriesKt.m123683a(enumC68205dArrM214013a);
    }

    public EnumC68205d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68205d[] m214013a() {
        return new EnumC68205d[]{f272907d, f272908e, f272909f, f272910g, f272911h, f272912i, f272913j, f272914k, f272915l};
    }

    public static EnumC68205d valueOf(String str) {
        return (EnumC68205d) Enum.valueOf(EnumC68205d.class, str);
    }

    public static EnumC68205d[] values() {
        return (EnumC68205d[]) f272916m.clone();
    }
}
