package uc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Luc1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uc1.e */
/* loaded from: classes16.dex */
public final class EnumC75443e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC75443e f305496d = new EnumC75443e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC75443e f305497e = new EnumC75443e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC75443e f305498f = new EnumC75443e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC75443e f305499g = new EnumC75443e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC75443e f305500h = new EnumC75443e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC75443e f305501i = new EnumC75443e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC75443e f305502j = new EnumC75443e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC75443e f305503k = new EnumC75443e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC75443e f305504l = new EnumC75443e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC75443e[] f305505m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f305506n;

    static {
        EnumC75443e[] enumC75443eArrM236601a = m236601a();
        f305505m = enumC75443eArrM236601a;
        f305506n = EnumEntriesKt.m123683a(enumC75443eArrM236601a);
    }

    public EnumC75443e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC75443e[] m236601a() {
        return new EnumC75443e[]{f305496d, f305497e, f305498f, f305499g, f305500h, f305501i, f305502j, f305503k, f305504l};
    }

    public static EnumC75443e valueOf(String str) {
        return (EnumC75443e) Enum.valueOf(EnumC75443e.class, str);
    }

    public static EnumC75443e[] values() {
        return (EnumC75443e[]) f305505m.clone();
    }
}
