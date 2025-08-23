package ja3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSCalendarNavigationType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lja3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ja3.b */
/* loaded from: classes7.dex */
public final class EnumC36354b {

    /* renamed from: d */
    public static final EnumC36354b f139613d = new EnumC36354b("PAGING_INSET", 0);

    /* renamed from: e */
    public static final EnumC36354b f139614e = new EnumC36354b("PAGING_OUTSET", 1);

    /* renamed from: f */
    public static final EnumC36354b f139615f = new EnumC36354b("SCROLLING", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC36354b[] f139616g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f139617h;

    static {
        EnumC36354b[] enumC36354bArrM108743a = m108743a();
        f139616g = enumC36354bArrM108743a;
        f139617h = EnumEntriesKt.m123683a(enumC36354bArrM108743a);
    }

    public EnumC36354b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36354b[] m108743a() {
        return new EnumC36354b[]{f139613d, f139614e, f139615f};
    }

    public static EnumC36354b valueOf(String str) {
        return (EnumC36354b) Enum.valueOf(EnumC36354b.class, str);
    }

    public static EnumC36354b[] values() {
        return (EnumC36354b[]) f139616g.clone();
    }
}
