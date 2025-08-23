package on1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoyaltyModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lon1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: on1.a */
/* loaded from: classes18.dex */
public final class EnumC57967a {

    /* renamed from: d */
    public static final EnumC57967a f230513d = new EnumC57967a("ONEKEY_SIGN_IN_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC57967a f230514e = new EnumC57967a("ONEKEY_SIGN_IN_SELECTED", 1);

    /* renamed from: f */
    public static final EnumC57967a f230515f = new EnumC57967a("ONEKEY_EARN_MESSAGE_PRESENTED", 2);

    /* renamed from: g */
    public static final EnumC57967a f230516g = new EnumC57967a("ONEKEY_CASH_BREAKDOWN_SELECTED", 3);

    /* renamed from: h */
    public static final EnumC57967a f230517h = new EnumC57967a("ONEKEY_CASH_BREAKDOWN_PRESENTED", 4);

    /* renamed from: i */
    public static final EnumC57967a f230518i = new EnumC57967a("ONEKEY_EARN_MESSAGE_FAILED", 5);

    /* renamed from: j */
    public static final EnumC57967a f230519j = new EnumC57967a("ONEKEY_SIGN_IN_FAILED", 6);

    /* renamed from: k */
    public static final EnumC57967a f230520k = new EnumC57967a("ONEKEY_BURN_MODULE_PRESENTED", 7);

    /* renamed from: l */
    public static final EnumC57967a f230521l = new EnumC57967a("ONEKEY_BURN_MODULE_FAILED", 8);

    /* renamed from: m */
    public static final EnumC57967a f230522m = new EnumC57967a("ONEKEY_BURN_CASH_SELECTED", 9);

    /* renamed from: n */
    public static final EnumC57967a f230523n = new EnumC57967a("ONEKEY_SAVE_CASH_SELECTED", 10);

    /* renamed from: o */
    public static final EnumC57967a f230524o = new EnumC57967a("SAVE_YOUR_WAY_MODULE_PRESENTED", 11);

    /* renamed from: p */
    public static final EnumC57967a f230525p = new EnumC57967a("SAVE_YOUR_WAY_BANK_CASH_SELECTED", 12);

    /* renamed from: q */
    public static final EnumC57967a f230526q = new EnumC57967a("SAVE_YOUR_WAY_SAVE_NOW_SELECTED", 13);

    /* renamed from: r */
    public static final EnumC57967a f230527r = new EnumC57967a("SAVE_YOUR_WAY_MESSAGE_PRESENTED", 14);

    /* renamed from: s */
    public static final /* synthetic */ EnumC57967a[] f230528s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f230529t;

    static {
        EnumC57967a[] enumC57967aArrM181275a = m181275a();
        f230528s = enumC57967aArrM181275a;
        f230529t = EnumEntriesKt.m123683a(enumC57967aArrM181275a);
    }

    public EnumC57967a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC57967a[] m181275a() {
        return new EnumC57967a[]{f230513d, f230514e, f230515f, f230516g, f230517h, f230518i, f230519j, f230520k, f230521l, f230522m, f230523n, f230524o, f230525p, f230526q, f230527r};
    }

    public static EnumC57967a valueOf(String str) {
        return (EnumC57967a) Enum.valueOf(EnumC57967a.class, str);
    }

    public static EnumC57967a[] values() {
        return (EnumC57967a[]) f230528s.clone();
    }
}
