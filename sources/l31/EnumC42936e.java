package l31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ll31/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l31.e */
/* loaded from: classes16.dex */
public final class EnumC42936e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC42936e f171155d = new EnumC42936e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC42936e f171156e = new EnumC42936e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC42936e f171157f = new EnumC42936e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC42936e f171158g = new EnumC42936e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC42936e f171159h = new EnumC42936e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC42936e f171160i = new EnumC42936e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC42936e f171161j = new EnumC42936e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC42936e f171162k = new EnumC42936e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC42936e f171163l = new EnumC42936e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC42936e[] f171164m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f171165n;

    static {
        EnumC42936e[] enumC42936eArrM135445a = m135445a();
        f171164m = enumC42936eArrM135445a;
        f171165n = EnumEntriesKt.m123683a(enumC42936eArrM135445a);
    }

    public EnumC42936e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42936e[] m135445a() {
        return new EnumC42936e[]{f171155d, f171156e, f171157f, f171158g, f171159h, f171160i, f171161j, f171162k, f171163l};
    }

    public static EnumC42936e valueOf(String str) {
        return (EnumC42936e) Enum.valueOf(EnumC42936e.class, str);
    }

    public static EnumC42936e[] values() {
        return (EnumC42936e[]) f171164m.clone();
    }
}
