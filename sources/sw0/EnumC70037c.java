package sw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CollectionType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lsw0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw0.c */
/* loaded from: classes16.dex */
public final class EnumC70037c {

    /* renamed from: d */
    @InterfaceC55851c("lodging")
    public static final EnumC70037c f280401d = new EnumC70037c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c(Constants.PRODUCT_FLIGHT)
    public static final EnumC70037c f280402e = new EnumC70037c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("geography")
    public static final EnumC70037c f280403f = new EnumC70037c("Geography", 2);

    /* renamed from: g */
    @InterfaceC55851c("cruise")
    public static final EnumC70037c f280404g = new EnumC70037c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("package")
    public static final EnumC70037c f280405h = new EnumC70037c("Package", 4);

    /* renamed from: i */
    @InterfaceC55851c("activity")
    public static final EnumC70037c f280406i = new EnumC70037c("Activity", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC70037c[] f280407j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f280408k;

    static {
        EnumC70037c[] enumC70037cArrM218564a = m218564a();
        f280407j = enumC70037cArrM218564a;
        f280408k = EnumEntriesKt.m123683a(enumC70037cArrM218564a);
    }

    public EnumC70037c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC70037c[] m218564a() {
        return new EnumC70037c[]{f280401d, f280402e, f280403f, f280404g, f280405h, f280406i};
    }

    public static EnumC70037c valueOf(String str) {
        return (EnumC70037c) Enum.valueOf(EnumC70037c.class, str);
    }

    public static EnumC70037c[] values() {
        return (EnumC70037c[]) f280407j.clone();
    }
}
