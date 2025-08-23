package tj0;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RumTrackable.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Ltj0/t;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.t */
/* loaded from: classes17.dex */
public final class EnumC72665t {

    /* renamed from: d */
    public static final EnumC72665t f293435d = new EnumC72665t("TAP", 0);

    /* renamed from: e */
    public static final EnumC72665t f293436e = new EnumC72665t("SCROLL", 1);

    /* renamed from: f */
    public static final EnumC72665t f293437f = new EnumC72665t("SWIPE", 2);

    /* renamed from: g */
    public static final EnumC72665t f293438g = new EnumC72665t(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, 3);

    /* renamed from: h */
    public static final EnumC72665t f293439h = new EnumC72665t("BACK", 4);

    /* renamed from: i */
    public static final EnumC72665t f293440i = new EnumC72665t("CUSTOM", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC72665t[] f293441j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f293442k;

    static {
        EnumC72665t[] enumC72665tArrM228912a = m228912a();
        f293441j = enumC72665tArrM228912a;
        f293442k = EnumEntriesKt.m123683a(enumC72665tArrM228912a);
    }

    public EnumC72665t(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72665t[] m228912a() {
        return new EnumC72665t[]{f293435d, f293436e, f293437f, f293438g, f293439h, f293440i};
    }

    public static EnumC72665t valueOf(String str) {
        return (EnumC72665t) Enum.valueOf(EnumC72665t.class, str);
    }

    public static EnumC72665t[] values() {
        return (EnumC72665t[]) f293441j.clone();
    }
}
