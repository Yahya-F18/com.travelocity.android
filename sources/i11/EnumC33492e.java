package i11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Li11/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i11.e */
/* loaded from: classes16.dex */
public final class EnumC33492e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC33492e f126515d = new EnumC33492e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC33492e f126516e = new EnumC33492e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC33492e f126517f = new EnumC33492e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC33492e f126518g = new EnumC33492e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC33492e f126519h = new EnumC33492e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC33492e f126520i = new EnumC33492e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC33492e f126521j = new EnumC33492e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC33492e f126522k = new EnumC33492e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC33492e f126523l = new EnumC33492e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC33492e[] f126524m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f126525n;

    static {
        EnumC33492e[] enumC33492eArrM99372a = m99372a();
        f126524m = enumC33492eArrM99372a;
        f126525n = EnumEntriesKt.m123683a(enumC33492eArrM99372a);
    }

    public EnumC33492e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33492e[] m99372a() {
        return new EnumC33492e[]{f126515d, f126516e, f126517f, f126518g, f126519h, f126520i, f126521j, f126522k, f126523l};
    }

    public static EnumC33492e valueOf(String str) {
        return (EnumC33492e) Enum.valueOf(EnumC33492e.class, str);
    }

    public static EnumC33492e[] values() {
        return (EnumC33492e[]) f126524m.clone();
    }
}
