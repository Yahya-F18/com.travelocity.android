package ww0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CollectionType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lww0/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ww0.b */
/* loaded from: classes16.dex */
public final class EnumC80992b {

    /* renamed from: d */
    @InterfaceC55851c("lodging")
    public static final EnumC80992b f334570d = new EnumC80992b("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c(Constants.PRODUCT_FLIGHT)
    public static final EnumC80992b f334571e = new EnumC80992b("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("geography")
    public static final EnumC80992b f334572f = new EnumC80992b("Geography", 2);

    /* renamed from: g */
    @InterfaceC55851c("cruise")
    public static final EnumC80992b f334573g = new EnumC80992b("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("package")
    public static final EnumC80992b f334574h = new EnumC80992b("Package", 4);

    /* renamed from: i */
    @InterfaceC55851c("activity")
    public static final EnumC80992b f334575i = new EnumC80992b("Activity", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC80992b[] f334576j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f334577k;

    static {
        EnumC80992b[] enumC80992bArrM256204a = m256204a();
        f334576j = enumC80992bArrM256204a;
        f334577k = EnumEntriesKt.m123683a(enumC80992bArrM256204a);
    }

    public EnumC80992b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC80992b[] m256204a() {
        return new EnumC80992b[]{f334570d, f334571e, f334572f, f334573g, f334574h, f334575i};
    }

    public static EnumC80992b valueOf(String str) {
        return (EnumC80992b) Enum.valueOf(EnumC80992b.class, str);
    }

    public static EnumC80992b[] values() {
        return (EnumC80992b[]) f334576j.clone();
    }
}
