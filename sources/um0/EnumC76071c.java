package um0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lum0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um0.c */
/* loaded from: classes16.dex */
public final class EnumC76071c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC76071c f308385d = new EnumC76071c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC76071c f308386e = new EnumC76071c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC76071c f308387f = new EnumC76071c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC76071c f308388g = new EnumC76071c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC76071c f308389h = new EnumC76071c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC76071c f308390i = new EnumC76071c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC76071c f308391j = new EnumC76071c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC76071c f308392k = new EnumC76071c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC76071c f308393l = new EnumC76071c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC76071c[] f308394m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f308395n;

    static {
        EnumC76071c[] enumC76071cArrM238142a = m238142a();
        f308394m = enumC76071cArrM238142a;
        f308395n = EnumEntriesKt.m123683a(enumC76071cArrM238142a);
    }

    public EnumC76071c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC76071c[] m238142a() {
        return new EnumC76071c[]{f308385d, f308386e, f308387f, f308388g, f308389h, f308390i, f308391j, f308392k, f308393l};
    }

    public static EnumC76071c valueOf(String str) {
        return (EnumC76071c) Enum.valueOf(EnumC76071c.class, str);
    }

    public static EnumC76071c[] values() {
        return (EnumC76071c[]) f308394m.clone();
    }
}
