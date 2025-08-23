package zf1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lzf1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zf1.c */
/* loaded from: classes16.dex */
public final class EnumC87184c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC87184c f360902d = new EnumC87184c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC87184c f360903e = new EnumC87184c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC87184c f360904f = new EnumC87184c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC87184c f360905g = new EnumC87184c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC87184c f360906h = new EnumC87184c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC87184c f360907i = new EnumC87184c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC87184c f360908j = new EnumC87184c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC87184c f360909k = new EnumC87184c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC87184c f360910l = new EnumC87184c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC87184c[] f360911m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f360912n;

    static {
        EnumC87184c[] enumC87184cArrM273912a = m273912a();
        f360911m = enumC87184cArrM273912a;
        f360912n = EnumEntriesKt.m123683a(enumC87184cArrM273912a);
    }

    public EnumC87184c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87184c[] m273912a() {
        return new EnumC87184c[]{f360902d, f360903e, f360904f, f360905g, f360906h, f360907i, f360908j, f360909k, f360910l};
    }

    public static EnumC87184c valueOf(String str) {
        return (EnumC87184c) Enum.valueOf(EnumC87184c.class, str);
    }

    public static EnumC87184c[] values() {
        return (EnumC87184c[]) f360911m.clone();
    }
}
