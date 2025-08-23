package vw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CollectionType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lvw0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vw0.c */
/* loaded from: classes16.dex */
public final class EnumC78465c {

    /* renamed from: d */
    @InterfaceC55851c("lodging")
    public static final EnumC78465c f321457d = new EnumC78465c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c(Constants.PRODUCT_FLIGHT)
    public static final EnumC78465c f321458e = new EnumC78465c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("geography")
    public static final EnumC78465c f321459f = new EnumC78465c("Geography", 2);

    /* renamed from: g */
    @InterfaceC55851c("cruise")
    public static final EnumC78465c f321460g = new EnumC78465c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("package")
    public static final EnumC78465c f321461h = new EnumC78465c("Package", 4);

    /* renamed from: i */
    @InterfaceC55851c("activity")
    public static final EnumC78465c f321462i = new EnumC78465c("Activity", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC78465c[] f321463j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f321464k;

    static {
        EnumC78465c[] enumC78465cArrM246348a = m246348a();
        f321463j = enumC78465cArrM246348a;
        f321464k = EnumEntriesKt.m123683a(enumC78465cArrM246348a);
    }

    public EnumC78465c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78465c[] m246348a() {
        return new EnumC78465c[]{f321457d, f321458e, f321459f, f321460g, f321461h, f321462i};
    }

    public static EnumC78465c valueOf(String str) {
        return (EnumC78465c) Enum.valueOf(EnumC78465c.class, str);
    }

    public static EnumC78465c[] values() {
        return (EnumC78465c[]) f321463j.clone();
    }
}
