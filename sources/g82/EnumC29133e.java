package g82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SMSOTPNavigationActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lg82/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g82.e */
/* loaded from: classes19.dex */
public final class EnumC29133e {

    /* renamed from: d */
    public static final EnumC29133e f108132d = new EnumC29133e("INPUT_PHONE_NUMBER", 0);

    /* renamed from: e */
    public static final EnumC29133e f108133e = new EnumC29133e("VERIFY_OTP", 1);

    /* renamed from: f */
    public static final EnumC29133e f108134f = new EnumC29133e("CONFIRM_NUMBER", 2);

    /* renamed from: g */
    public static final EnumC29133e f108135g = new EnumC29133e("CONFIRM_EMAIL", 3);

    /* renamed from: h */
    public static final EnumC29133e f108136h = new EnumC29133e("SEND_CODE", 4);

    /* renamed from: i */
    public static final EnumC29133e f108137i = new EnumC29133e("ENTER_PASSWORD", 5);

    /* renamed from: j */
    public static final EnumC29133e f108138j = new EnumC29133e("MERGE_SCREEN", 6);

    /* renamed from: k */
    public static final EnumC29133e f108139k = new EnumC29133e("ORIGIN", 7);

    /* renamed from: l */
    public static final EnumC29133e f108140l = new EnumC29133e(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC29133e[] f108141m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f108142n;

    static {
        EnumC29133e[] enumC29133eArrM86712a = m86712a();
        f108141m = enumC29133eArrM86712a;
        f108142n = EnumEntriesKt.m123683a(enumC29133eArrM86712a);
    }

    public EnumC29133e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29133e[] m86712a() {
        return new EnumC29133e[]{f108132d, f108133e, f108134f, f108135g, f108136h, f108137i, f108138j, f108139k, f108140l};
    }

    public static EnumC29133e valueOf(String str) {
        return (EnumC29133e) Enum.valueOf(EnumC29133e.class, str);
    }

    public static EnumC29133e[] values() {
        return (EnumC29133e[]) f108141m.clone();
    }
}
