package yh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PropertyAvailabilityData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lyh2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.a */
/* loaded from: classes19.dex */
public final class EnumC85443a {

    /* renamed from: d */
    public static final EnumC85443a f352683d = new EnumC85443a("CHANGEOVER_EXCLUSION", 0);

    /* renamed from: e */
    public static final EnumC85443a f352684e = new EnumC85443a("CHECKOUT_BEFORE_CHECK_IN", 1);

    /* renamed from: f */
    public static final EnumC85443a f352685f = new EnumC85443a("MAX_STAY_WINDOW_EXCEEDED", 2);

    /* renamed from: g */
    public static final EnumC85443a f352686g = new EnumC85443a("MIN_STAY_NOT_MET", 3);

    /* renamed from: h */
    public static final EnumC85443a f352687h = new EnumC85443a("NON_CHANGEOVER_DAY_OF_WEEK", 4);

    /* renamed from: i */
    public static final EnumC85443a f352688i = new EnumC85443a("VALID", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC85443a[] f352689j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f352690k;

    static {
        EnumC85443a[] enumC85443aArrM268449a = m268449a();
        f352689j = enumC85443aArrM268449a;
        f352690k = EnumEntriesKt.m123683a(enumC85443aArrM268449a);
    }

    public EnumC85443a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85443a[] m268449a() {
        return new EnumC85443a[]{f352683d, f352684e, f352685f, f352686g, f352687h, f352688i};
    }

    public static EnumC85443a valueOf(String str) {
        return (EnumC85443a) Enum.valueOf(EnumC85443a.class, str);
    }

    public static EnumC85443a[] values() {
        return (EnumC85443a[]) f352689j.clone();
    }
}
