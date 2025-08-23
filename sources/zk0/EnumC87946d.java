package zk0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lzk0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zk0.d */
/* loaded from: classes16.dex */
public final class EnumC87946d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC87946d f363997d = new EnumC87946d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC87946d f363998e = new EnumC87946d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC87946d f363999f = new EnumC87946d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC87946d f364000g = new EnumC87946d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC87946d f364001h = new EnumC87946d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC87946d f364002i = new EnumC87946d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC87946d f364003j = new EnumC87946d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC87946d f364004k = new EnumC87946d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC87946d f364005l = new EnumC87946d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC87946d[] f364006m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f364007n;

    static {
        EnumC87946d[] enumC87946dArrM276654a = m276654a();
        f364006m = enumC87946dArrM276654a;
        f364007n = EnumEntriesKt.m123683a(enumC87946dArrM276654a);
    }

    public EnumC87946d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87946d[] m276654a() {
        return new EnumC87946d[]{f363997d, f363998e, f363999f, f364000g, f364001h, f364002i, f364003j, f364004k, f364005l};
    }

    public static EnumC87946d valueOf(String str) {
        return (EnumC87946d) Enum.valueOf(EnumC87946d.class, str);
    }

    public static EnumC87946d[] values() {
        return (EnumC87946d[]) f364006m.clone();
    }
}
