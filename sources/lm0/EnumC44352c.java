package lm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Llm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lm0.c */
/* loaded from: classes16.dex */
public final class EnumC44352c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC44352c f177924d = new EnumC44352c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC44352c f177925e = new EnumC44352c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC44352c f177926f = new EnumC44352c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC44352c f177927g = new EnumC44352c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC44352c f177928h = new EnumC44352c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC44352c f177929i = new EnumC44352c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC44352c f177930j = new EnumC44352c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC44352c f177931k = new EnumC44352c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC44352c f177932l = new EnumC44352c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC44352c[] f177933m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f177934n;

    static {
        EnumC44352c[] enumC44352cArrM139668a = m139668a();
        f177933m = enumC44352cArrM139668a;
        f177934n = EnumEntriesKt.m123683a(enumC44352cArrM139668a);
    }

    public EnumC44352c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC44352c[] m139668a() {
        return new EnumC44352c[]{f177924d, f177925e, f177926f, f177927g, f177928h, f177929i, f177930j, f177931k, f177932l};
    }

    public static EnumC44352c valueOf(String str) {
        return (EnumC44352c) Enum.valueOf(EnumC44352c.class, str);
    }

    public static EnumC44352c[] values() {
        return (EnumC44352c[]) f177933m.clone();
    }
}
