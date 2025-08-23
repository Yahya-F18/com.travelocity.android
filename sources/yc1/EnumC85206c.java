package yc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lyc1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yc1.c */
/* loaded from: classes16.dex */
public final class EnumC85206c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC85206c f350764d = new EnumC85206c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC85206c f350765e = new EnumC85206c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC85206c f350766f = new EnumC85206c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC85206c f350767g = new EnumC85206c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC85206c f350768h = new EnumC85206c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC85206c f350769i = new EnumC85206c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC85206c f350770j = new EnumC85206c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC85206c f350771k = new EnumC85206c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC85206c f350772l = new EnumC85206c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC85206c[] f350773m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f350774n;

    static {
        EnumC85206c[] enumC85206cArrM267835a = m267835a();
        f350773m = enumC85206cArrM267835a;
        f350774n = EnumEntriesKt.m123683a(enumC85206cArrM267835a);
    }

    public EnumC85206c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85206c[] m267835a() {
        return new EnumC85206c[]{f350764d, f350765e, f350766f, f350767g, f350768h, f350769i, f350770j, f350771k, f350772l};
    }

    public static EnumC85206c valueOf(String str) {
        return (EnumC85206c) Enum.valueOf(EnumC85206c.class, str);
    }

    public static EnumC85206c[] values() {
        return (EnumC85206c[]) f350773m.clone();
    }
}
