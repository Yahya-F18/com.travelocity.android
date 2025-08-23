package uw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CollectionType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Luw0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw0.c */
/* loaded from: classes16.dex */
public final class EnumC76709c {

    /* renamed from: d */
    @InterfaceC55851c("lodging")
    public static final EnumC76709c f311185d = new EnumC76709c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c(Constants.PRODUCT_FLIGHT)
    public static final EnumC76709c f311186e = new EnumC76709c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("geography")
    public static final EnumC76709c f311187f = new EnumC76709c("Geography", 2);

    /* renamed from: g */
    @InterfaceC55851c("cruise")
    public static final EnumC76709c f311188g = new EnumC76709c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("package")
    public static final EnumC76709c f311189h = new EnumC76709c("Package", 4);

    /* renamed from: i */
    @InterfaceC55851c("activity")
    public static final EnumC76709c f311190i = new EnumC76709c("Activity", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC76709c[] f311191j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f311192k;

    static {
        EnumC76709c[] enumC76709cArrM240381a = m240381a();
        f311191j = enumC76709cArrM240381a;
        f311192k = EnumEntriesKt.m123683a(enumC76709cArrM240381a);
    }

    public EnumC76709c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC76709c[] m240381a() {
        return new EnumC76709c[]{f311185d, f311186e, f311187f, f311188g, f311189h, f311190i};
    }

    public static EnumC76709c valueOf(String str) {
        return (EnumC76709c) Enum.valueOf(EnumC76709c.class, str);
    }

    public static EnumC76709c[] values() {
        return (EnumC76709c[]) f311191j.clone();
    }
}
