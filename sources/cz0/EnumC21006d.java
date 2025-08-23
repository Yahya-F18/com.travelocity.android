package cz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcz0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cz0.d */
/* loaded from: classes16.dex */
public final class EnumC21006d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC21006d f72469d = new EnumC21006d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC21006d f72470e = new EnumC21006d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC21006d f72471f = new EnumC21006d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC21006d f72472g = new EnumC21006d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC21006d f72473h = new EnumC21006d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC21006d f72474i = new EnumC21006d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC21006d f72475j = new EnumC21006d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC21006d f72476k = new EnumC21006d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC21006d f72477l = new EnumC21006d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC21006d[] f72478m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f72479n;

    static {
        EnumC21006d[] enumC21006dArrM61552a = m61552a();
        f72478m = enumC21006dArrM61552a;
        f72479n = EnumEntriesKt.m123683a(enumC21006dArrM61552a);
    }

    public EnumC21006d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21006d[] m61552a() {
        return new EnumC21006d[]{f72469d, f72470e, f72471f, f72472g, f72473h, f72474i, f72475j, f72476k, f72477l};
    }

    public static EnumC21006d valueOf(String str) {
        return (EnumC21006d) Enum.valueOf(EnumC21006d.class, str);
    }

    public static EnumC21006d[] values() {
        return (EnumC21006d[]) f72478m.clone();
    }
}
