package by1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DealsTriggerAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lby1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: by1.d */
/* loaded from: classes18.dex */
public final class EnumC7207d {

    /* renamed from: d */
    public static final EnumC7207d f37502d = new EnumC7207d("GET_DEALS_ALERT", 0);

    /* renamed from: e */
    public static final EnumC7207d f37503e = new EnumC7207d("DISABLE_DEAL_ALERT", 1);

    /* renamed from: f */
    public static final EnumC7207d f37504f = new EnumC7207d("ENABLE_DEAL_ALERT", 2);

    /* renamed from: g */
    public static final EnumC7207d f37505g = new EnumC7207d("UPDATE_DEAL_ALERT", 3);

    /* renamed from: h */
    public static final EnumC7207d f37506h = new EnumC7207d("UPDATE_EXISTING_DEAL", 4);

    /* renamed from: i */
    public static final EnumC7207d f37507i = new EnumC7207d("NAVIGATE_TO_LOGIN", 5);

    /* renamed from: j */
    public static final EnumC7207d f37508j = new EnumC7207d("NAVIGATE_TO_NOTIFICATION_PERMISSION", 6);

    /* renamed from: k */
    public static final EnumC7207d f37509k = new EnumC7207d("NOTIFICATION_PERMISSION", 7);

    /* renamed from: l */
    public static final EnumC7207d f37510l = new EnumC7207d("ALLOW_PUSH_NOTIFICATION", 8);

    /* renamed from: m */
    public static final EnumC7207d f37511m = new EnumC7207d("DEAL_OPT_IN_ERROR", 9);

    /* renamed from: n */
    public static final EnumC7207d f37512n = new EnumC7207d("DEAL_OPT_OUT_ERROR", 10);

    /* renamed from: o */
    public static final EnumC7207d f37513o = new EnumC7207d("CLOSE_OPT_IN_ERROR", 11);

    /* renamed from: p */
    public static final EnumC7207d f37514p = new EnumC7207d("CLOSE_OPT_OUT_ERROR", 12);

    /* renamed from: q */
    public static final EnumC7207d f37515q = new EnumC7207d("CLOSE_DEAL_UPDATE_SHEET", 13);

    /* renamed from: r */
    public static final EnumC7207d f37516r = new EnumC7207d("CLOSE_OVERLAY", 14);

    /* renamed from: s */
    public static final EnumC7207d f37517s = new EnumC7207d("DENY_PUSH_NOTIFICATION", 15);

    /* renamed from: t */
    public static final /* synthetic */ EnumC7207d[] f37518t;

    /* renamed from: u */
    public static final /* synthetic */ EnumEntries f37519u;

    static {
        EnumC7207d[] enumC7207dArrM30507a = m30507a();
        f37518t = enumC7207dArrM30507a;
        f37519u = EnumEntriesKt.m123683a(enumC7207dArrM30507a);
    }

    public EnumC7207d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7207d[] m30507a() {
        return new EnumC7207d[]{f37502d, f37503e, f37504f, f37505g, f37506h, f37507i, f37508j, f37509k, f37510l, f37511m, f37512n, f37513o, f37514p, f37515q, f37516r, f37517s};
    }

    public static EnumC7207d valueOf(String str) {
        return (EnumC7207d) Enum.valueOf(EnumC7207d.class, str);
    }

    public static EnumC7207d[] values() {
        return (EnumC7207d[]) f37518t.clone();
    }
}
