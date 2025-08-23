package fb1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfb1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb1.d */
/* loaded from: classes16.dex */
public final class EnumC26720d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC26720d f97718d = new EnumC26720d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC26720d f97719e = new EnumC26720d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC26720d f97720f = new EnumC26720d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC26720d f97721g = new EnumC26720d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC26720d f97722h = new EnumC26720d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC26720d f97723i = new EnumC26720d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC26720d f97724j = new EnumC26720d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC26720d f97725k = new EnumC26720d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC26720d f97726l = new EnumC26720d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC26720d[] f97727m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f97728n;

    static {
        EnumC26720d[] enumC26720dArrM79238a = m79238a();
        f97727m = enumC26720dArrM79238a;
        f97728n = EnumEntriesKt.m123683a(enumC26720dArrM79238a);
    }

    public EnumC26720d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC26720d[] m79238a() {
        return new EnumC26720d[]{f97718d, f97719e, f97720f, f97721g, f97722h, f97723i, f97724j, f97725k, f97726l};
    }

    public static EnumC26720d valueOf(String str) {
        return (EnumC26720d) Enum.valueOf(EnumC26720d.class, str);
    }

    public static EnumC26720d[] values() {
        return (EnumC26720d[]) f97727m.clone();
    }
}
