package c02;

import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DiscoveryConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lc02/t;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.t */
/* loaded from: classes19.dex */
public final class EnumC7319t {

    /* renamed from: e */
    public static final EnumC7319t f37994e = new EnumC7319t("SEARCH_RESULT", 0, "SR");

    /* renamed from: f */
    public static final EnumC7319t f37995f = new EnumC7319t("LODGING_PDP", 1, "HIS");

    /* renamed from: g */
    public static final EnumC7319t f37996g = new EnumC7319t("CRUISE_PDP", 2, "CIS");

    /* renamed from: h */
    public static final EnumC7319t f37997h = new EnumC7319t("CAR_PDP", 3, "CIS");

    /* renamed from: i */
    public static final EnumC7319t f37998i = new EnumC7319t("FLIGHT_PDP", 4, "FIS");

    /* renamed from: j */
    public static final EnumC7319t f37999j = new EnumC7319t("TRIP_DETAILS", 5, GrowthConstants.TID_TRIP_SHARE_PREFIX);

    /* renamed from: k */
    public static final EnumC7319t f38000k = new EnumC7319t("TRIP_ITEM_DETAILS", 6, Constants.PAGE_NAME_TRIP_ITEM_DETAILS);

    /* renamed from: l */
    public static final EnumC7319t f38001l = new EnumC7319t("CHECKOUT", 7, "CKO");

    /* renamed from: m */
    public static final EnumC7319t f38002m = new EnumC7319t("INSURANCE_INTERACTIONS", 8, "INS");

    /* renamed from: n */
    public static final EnumC7319t f38003n = new EnumC7319t("STOREFRONT", 9, "SF");

    /* renamed from: o */
    public static final EnumC7319t f38004o = new EnumC7319t("HOMEPAGE", 10, "HP");

    /* renamed from: p */
    public static final EnumC7319t f38005p = new EnumC7319t("NATIVE_APP_IN_EDW", 11, "App");

    /* renamed from: q */
    public static final /* synthetic */ EnumC7319t[] f38006q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f38007r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC7319t[] enumC7319tArrM30871a = m30871a();
        f38006q = enumC7319tArrM30871a;
        f38007r = EnumEntriesKt.m123683a(enumC7319tArrM30871a);
    }

    public EnumC7319t(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7319t[] m30871a() {
        return new EnumC7319t[]{f37994e, f37995f, f37996g, f37997h, f37998i, f37999j, f38000k, f38001l, f38002m, f38003n, f38004o, f38005p};
    }

    public static EnumC7319t valueOf(String str) {
        return (EnumC7319t) Enum.valueOf(EnumC7319t.class, str);
    }

    public static EnumC7319t[] values() {
        return (EnumC7319t[]) f38006q.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
