package ld3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSWindowSize.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lld3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ld3.c */
/* loaded from: classes7.dex */
public final class EnumC43634c {

    /* renamed from: d */
    public static final EnumC43634c f174738d = new EnumC43634c("EXTRA_SMALL", 0);

    /* renamed from: e */
    public static final EnumC43634c f174739e = new EnumC43634c("SMALL", 1);

    /* renamed from: f */
    public static final EnumC43634c f174740f = new EnumC43634c("MEDIUM", 2);

    /* renamed from: g */
    public static final EnumC43634c f174741g = new EnumC43634c("LARGE", 3);

    /* renamed from: h */
    public static final EnumC43634c f174742h = new EnumC43634c("EXTRA_LARGE", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC43634c[] f174743i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f174744j;

    static {
        EnumC43634c[] enumC43634cArrM137067a = m137067a();
        f174743i = enumC43634cArrM137067a;
        f174744j = EnumEntriesKt.m123683a(enumC43634cArrM137067a);
    }

    public EnumC43634c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43634c[] m137067a() {
        return new EnumC43634c[]{f174738d, f174739e, f174740f, f174741g, f174742h};
    }

    public static EnumC43634c valueOf(String str) {
        return (EnumC43634c) Enum.valueOf(EnumC43634c.class, str);
    }

    public static EnumC43634c[] values() {
        return (EnumC43634c[]) f174743i.clone();
    }
}
