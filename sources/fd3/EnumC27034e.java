package fd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSSpacingTheme.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lfd3/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fd3.e */
/* loaded from: classes7.dex */
public final class EnumC27034e {

    /* renamed from: d */
    public static final EnumC27034e f99118d = new EnumC27034e("COMPACT", 0);

    /* renamed from: e */
    public static final EnumC27034e f99119e = new EnumC27034e("REGULAR", 1);

    /* renamed from: f */
    public static final EnumC27034e f99120f = new EnumC27034e("SPACIOUS", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC27034e[] f99121g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f99122h;

    static {
        EnumC27034e[] enumC27034eArrM80228a = m80228a();
        f99121g = enumC27034eArrM80228a;
        f99122h = EnumEntriesKt.m123683a(enumC27034eArrM80228a);
    }

    public EnumC27034e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27034e[] m80228a() {
        return new EnumC27034e[]{f99118d, f99119e, f99120f};
    }

    public static EnumC27034e valueOf(String str) {
        return (EnumC27034e) Enum.valueOf(EnumC27034e.class, str);
    }

    public static EnumC27034e[] values() {
        return (EnumC27034e[]) f99121g.clone();
    }
}
