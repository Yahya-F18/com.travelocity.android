package jm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m122960d2 = {"Ljm1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.d */
/* loaded from: classes18.dex */
public final class EnumC37216d {

    /* renamed from: A */
    public static final /* synthetic */ EnumC37216d[] f143016A;

    /* renamed from: B */
    public static final /* synthetic */ EnumEntries f143017B;

    /* renamed from: d */
    public static final EnumC37216d f143018d = new EnumC37216d("BOOKING_SUCCESS", 0);

    /* renamed from: e */
    public static final EnumC37216d f143019e = new EnumC37216d("DUPLICATE_REQUEST", 1);

    /* renamed from: f */
    public static final EnumC37216d f143020f = new EnumC37216d("GENERIC_DOWNSTREAM_ERROR", 2);

    /* renamed from: g */
    public static final EnumC37216d f143021g = new EnumC37216d("INSURANCE_UNAVAILABLE", 3);

    /* renamed from: h */
    public static final EnumC37216d f143022h = new EnumC37216d("INVALID_EMAIL", 4);

    /* renamed from: i */
    public static final EnumC37216d f143023i = new EnumC37216d("OFFER_ADDED", 5);

    /* renamed from: j */
    public static final EnumC37216d f143024j = new EnumC37216d("OFFER_CHANGED", 6);

    /* renamed from: k */
    public static final EnumC37216d f143025k = new EnumC37216d("OFFER_REMOVED", 7);

    /* renamed from: l */
    public static final EnumC37216d f143026l = new EnumC37216d("OFFER_UNAVAILABLE", 8);

    /* renamed from: m */
    public static final EnumC37216d f143027m = new EnumC37216d("PAYMENT_ERROR", 9);

    /* renamed from: n */
    public static final EnumC37216d f143028n = new EnumC37216d("PRICE_ADJUSTED", 10);

    /* renamed from: o */
    public static final EnumC37216d f143029o = new EnumC37216d("PRICE_CHANGED", 11);

    /* renamed from: p */
    public static final EnumC37216d f143030p = new EnumC37216d("UNKNOWN", 12);

    /* renamed from: q */
    public static final EnumC37216d f143031q = new EnumC37216d("UNRECOVERABLE_FAILURE", 13);

    /* renamed from: r */
    public static final EnumC37216d f143032r = new EnumC37216d("USER_TIER_UPGRADED", 14);

    /* renamed from: s */
    public static final EnumC37216d f143033s = new EnumC37216d("OPERATION_FAILED", 15);

    /* renamed from: t */
    public static final EnumC37216d f143034t = new EnumC37216d("SESSION_TOKEN_UPDATED", 16);

    /* renamed from: u */
    public static final EnumC37216d f143035u = new EnumC37216d("SIGNAL_TYPE_INVALID", 17);

    /* renamed from: v */
    public static final EnumC37216d f143036v = new EnumC37216d("GENERIC_TECHNICAL_ERROR", 18);

    /* renamed from: w */
    public static final EnumC37216d f143037w = new EnumC37216d("USER_STATE_UPDATED", 19);

    /* renamed from: x */
    public static final EnumC37216d f143038x = new EnumC37216d("PROMOTION_CHANGED", 20);

    /* renamed from: y */
    public static final EnumC37216d f143039y = new EnumC37216d("BOOKING_SUSPENDED", 21);

    /* renamed from: z */
    public static final EnumC37216d f143040z = new EnumC37216d("PAYMENT_METHOD_UPDATED", 22);

    static {
        EnumC37216d[] enumC37216dArrM111367a = m111367a();
        f143016A = enumC37216dArrM111367a;
        f143017B = EnumEntriesKt.m123683a(enumC37216dArrM111367a);
    }

    public EnumC37216d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37216d[] m111367a() {
        return new EnumC37216d[]{f143018d, f143019e, f143020f, f143021g, f143022h, f143023i, f143024j, f143025k, f143026l, f143027m, f143028n, f143029o, f143030p, f143031q, f143032r, f143033s, f143034t, f143035u, f143036v, f143037w, f143038x, f143039y, f143040z};
    }

    public static EnumC37216d valueOf(String str) {
        return (EnumC37216d) Enum.valueOf(EnumC37216d.class, str);
    }

    public static EnumC37216d[] values() {
        return (EnumC37216d[]) f143016A.clone();
    }
}
