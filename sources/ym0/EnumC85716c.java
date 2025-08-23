package ym0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lym0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ym0.c */
/* loaded from: classes16.dex */
public final class EnumC85716c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC85716c f353573d = new EnumC85716c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC85716c f353574e = new EnumC85716c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC85716c f353575f = new EnumC85716c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC85716c f353576g = new EnumC85716c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC85716c f353577h = new EnumC85716c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC85716c f353578i = new EnumC85716c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC85716c f353579j = new EnumC85716c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC85716c f353580k = new EnumC85716c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC85716c f353581l = new EnumC85716c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC85716c[] f353582m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f353583n;

    static {
        EnumC85716c[] enumC85716cArrM269182a = m269182a();
        f353582m = enumC85716cArrM269182a;
        f353583n = EnumEntriesKt.m123683a(enumC85716cArrM269182a);
    }

    public EnumC85716c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85716c[] m269182a() {
        return new EnumC85716c[]{f353573d, f353574e, f353575f, f353576g, f353577h, f353578i, f353579j, f353580k, f353581l};
    }

    public static EnumC85716c valueOf(String str) {
        return (EnumC85716c) Enum.valueOf(EnumC85716c.class, str);
    }

    public static EnumC85716c[] values() {
        return (EnumC85716c[]) f353582m.clone();
    }
}
