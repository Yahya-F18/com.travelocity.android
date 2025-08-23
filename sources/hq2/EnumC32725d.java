package hq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingErrorType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lhq2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.d */
/* loaded from: classes2.dex */
public final class EnumC32725d {

    /* renamed from: d */
    public static final EnumC32725d f123074d = new EnumC32725d("LOCATION_EMPTY", 0);

    /* renamed from: e */
    public static final EnumC32725d f123075e = new EnumC32725d("LOCATION_MIN_LENGTH", 1);

    /* renamed from: f */
    public static final EnumC32725d f123076f = new EnumC32725d("DATE_PICKER_EMPTY", 2);

    /* renamed from: g */
    public static final EnumC32725d f123077g = new EnumC32725d("DATE_PICKER_MAX_DAYS", 3);

    /* renamed from: h */
    public static final EnumC32725d f123078h = new EnumC32725d("SAME_DATE", 4);

    /* renamed from: i */
    public static final EnumC32725d f123079i = new EnumC32725d("ORIGIN_EMPTY", 5);

    /* renamed from: j */
    public static final EnumC32725d f123080j = new EnumC32725d("SAME_LOCATION", 6);

    /* renamed from: k */
    public static final EnumC32725d f123081k = new EnumC32725d("SOFT_PACKAGE_VALID_DAYS_UPPER_BOUND_INCLUSIVE", 7);

    /* renamed from: l */
    public static final EnumC32725d f123082l = new EnumC32725d("SOFT_PACKAGES_MAX_BOOKABLE_TRAVELERS", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC32725d[] f123083m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f123084n;

    static {
        EnumC32725d[] enumC32725dArrM96957a = m96957a();
        f123083m = enumC32725dArrM96957a;
        f123084n = EnumEntriesKt.m123683a(enumC32725dArrM96957a);
    }

    public EnumC32725d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32725d[] m96957a() {
        return new EnumC32725d[]{f123074d, f123075e, f123076f, f123077g, f123078h, f123079i, f123080j, f123081k, f123082l};
    }

    public static EnumC32725d valueOf(String str) {
        return (EnumC32725d) Enum.valueOf(EnumC32725d.class, str);
    }

    public static EnumC32725d[] values() {
        return (EnumC32725d[]) f123083m.clone();
    }
}
