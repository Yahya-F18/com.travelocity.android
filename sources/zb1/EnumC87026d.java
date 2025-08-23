package zb1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lzb1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zb1.d */
/* loaded from: classes16.dex */
public final class EnumC87026d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC87026d f359791d = new EnumC87026d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC87026d f359792e = new EnumC87026d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC87026d f359793f = new EnumC87026d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC87026d f359794g = new EnumC87026d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC87026d f359795h = new EnumC87026d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC87026d f359796i = new EnumC87026d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC87026d f359797j = new EnumC87026d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC87026d f359798k = new EnumC87026d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC87026d f359799l = new EnumC87026d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC87026d[] f359800m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f359801n;

    static {
        EnumC87026d[] enumC87026dArrM273116a = m273116a();
        f359800m = enumC87026dArrM273116a;
        f359801n = EnumEntriesKt.m123683a(enumC87026dArrM273116a);
    }

    public EnumC87026d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87026d[] m273116a() {
        return new EnumC87026d[]{f359791d, f359792e, f359793f, f359794g, f359795h, f359796i, f359797j, f359798k, f359799l};
    }

    public static EnumC87026d valueOf(String str) {
        return (EnumC87026d) Enum.valueOf(EnumC87026d.class, str);
    }

    public static EnumC87026d[] values() {
        return (EnumC87026d[]) f359800m.clone();
    }
}
