package zc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lzc1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zc1.c */
/* loaded from: classes16.dex */
public final class EnumC87101c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC87101c f360127d = new EnumC87101c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC87101c f360128e = new EnumC87101c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC87101c f360129f = new EnumC87101c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC87101c f360130g = new EnumC87101c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC87101c f360131h = new EnumC87101c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC87101c f360132i = new EnumC87101c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC87101c f360133j = new EnumC87101c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC87101c f360134k = new EnumC87101c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC87101c f360135l = new EnumC87101c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC87101c[] f360136m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f360137n;

    static {
        EnumC87101c[] enumC87101cArrM273386a = m273386a();
        f360136m = enumC87101cArrM273386a;
        f360137n = EnumEntriesKt.m123683a(enumC87101cArrM273386a);
    }

    public EnumC87101c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87101c[] m273386a() {
        return new EnumC87101c[]{f360127d, f360128e, f360129f, f360130g, f360131h, f360132i, f360133j, f360134k, f360135l};
    }

    public static EnumC87101c valueOf(String str) {
        return (EnumC87101c) Enum.valueOf(EnumC87101c.class, str);
    }

    public static EnumC87101c[] values() {
        return (EnumC87101c[]) f360136m.clone();
    }
}
