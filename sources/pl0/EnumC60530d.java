package pl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lpl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pl0.d */
/* loaded from: classes16.dex */
public final class EnumC60530d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC60530d f240664d = new EnumC60530d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC60530d f240665e = new EnumC60530d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC60530d f240666f = new EnumC60530d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC60530d f240667g = new EnumC60530d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC60530d f240668h = new EnumC60530d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC60530d f240669i = new EnumC60530d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC60530d f240670j = new EnumC60530d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC60530d f240671k = new EnumC60530d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC60530d f240672l = new EnumC60530d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC60530d[] f240673m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f240674n;

    static {
        EnumC60530d[] enumC60530dArrM189083a = m189083a();
        f240673m = enumC60530dArrM189083a;
        f240674n = EnumEntriesKt.m123683a(enumC60530dArrM189083a);
    }

    public EnumC60530d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC60530d[] m189083a() {
        return new EnumC60530d[]{f240664d, f240665e, f240666f, f240667g, f240668h, f240669i, f240670j, f240671k, f240672l};
    }

    public static EnumC60530d valueOf(String str) {
        return (EnumC60530d) Enum.valueOf(EnumC60530d.class, str);
    }

    public static EnumC60530d[] values() {
        return (EnumC60530d[]) f240673m.clone();
    }
}
