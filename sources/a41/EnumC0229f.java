package a41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"La41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a41.f */
/* loaded from: classes16.dex */
public final class EnumC0229f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC0229f f1087d = new EnumC0229f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC0229f f1088e = new EnumC0229f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC0229f f1089f = new EnumC0229f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC0229f f1090g = new EnumC0229f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC0229f f1091h = new EnumC0229f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC0229f f1092i = new EnumC0229f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC0229f f1093j = new EnumC0229f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC0229f f1094k = new EnumC0229f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC0229f f1095l = new EnumC0229f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC0229f[] f1096m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f1097n;

    static {
        EnumC0229f[] enumC0229fArrM678a = m678a();
        f1096m = enumC0229fArrM678a;
        f1097n = EnumEntriesKt.m123683a(enumC0229fArrM678a);
    }

    public EnumC0229f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0229f[] m678a() {
        return new EnumC0229f[]{f1087d, f1088e, f1089f, f1090g, f1091h, f1092i, f1093j, f1094k, f1095l};
    }

    public static EnumC0229f valueOf(String str) {
        return (EnumC0229f) Enum.valueOf(EnumC0229f.class, str);
    }

    public static EnumC0229f[] values() {
        return (EnumC0229f[]) f1096m.clone();
    }
}
