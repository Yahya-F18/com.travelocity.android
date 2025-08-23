package fo1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lfo1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fo1.c */
/* loaded from: classes18.dex */
public final class EnumC27675c {

    /* renamed from: d */
    public static final EnumC27675c f102225d = new EnumC27675c("PAYMENT_FORM_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC27675c f102226e = new EnumC27675c("PAYMENT_METHOD_SELECTED", 1);

    /* renamed from: f */
    public static final EnumC27675c f102227f = new EnumC27675c("PAYMENT_METHOD_PRESENTED", 2);

    /* renamed from: g */
    public static final EnumC27675c f102228g = new EnumC27675c("PAYMENT_FORM_OPERATION_SUCCEEDED", 3);

    /* renamed from: h */
    public static final EnumC27675c f102229h = new EnumC27675c("PAYMENT_MODULE_FAILED", 4);

    /* renamed from: i */
    public static final EnumC27675c f102230i = new EnumC27675c("PAYMENT_MODULE_FIELD_FOCUSED", 5);

    /* renamed from: j */
    public static final EnumC27675c f102231j = new EnumC27675c("PAYMENT_MODULE_FIELD_INPUTTED", 6);

    /* renamed from: k */
    public static final EnumC27675c f102232k = new EnumC27675c("PAYMENT_MODULE_FIELD_FAILED", 7);

    /* renamed from: l */
    public static final EnumC27675c f102233l = new EnumC27675c("PAYMENT_MODULE_FIELD_SUCCEEDED", 8);

    /* renamed from: m */
    public static final EnumC27675c f102234m = new EnumC27675c("PAYMENT_MODULE_INFORMATION_SUBMITTED", 9);

    /* renamed from: n */
    public static final EnumC27675c f102235n = new EnumC27675c("FORM_SELECTED", 10);

    /* renamed from: o */
    public static final EnumC27675c f102236o = new EnumC27675c("FORM_SUCCEEDED", 11);

    /* renamed from: p */
    public static final EnumC27675c f102237p = new EnumC27675c("FORM_PRESENTED", 12);

    /* renamed from: q */
    public static final EnumC27675c f102238q = new EnumC27675c("ERROR_MESSAGE_PRESENTED", 13);

    /* renamed from: r */
    public static final EnumC27675c f102239r = new EnumC27675c("PAYMENT_REDIRECT_SPINNER_PRESENTED", 14);

    /* renamed from: s */
    public static final EnumC27675c f102240s = new EnumC27675c("FORM_OF_PAYMENT_REDIRECT_INITIATED", 15);

    /* renamed from: t */
    public static final /* synthetic */ EnumC27675c[] f102241t;

    /* renamed from: u */
    public static final /* synthetic */ EnumEntries f102242u;

    static {
        EnumC27675c[] enumC27675cArrM82476a = m82476a();
        f102241t = enumC27675cArrM82476a;
        f102242u = EnumEntriesKt.m123683a(enumC27675cArrM82476a);
    }

    public EnumC27675c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27675c[] m82476a() {
        return new EnumC27675c[]{f102225d, f102226e, f102227f, f102228g, f102229h, f102230i, f102231j, f102232k, f102233l, f102234m, f102235n, f102236o, f102237p, f102238q, f102239r, f102240s};
    }

    public static EnumC27675c valueOf(String str) {
        return (EnumC27675c) Enum.valueOf(EnumC27675c.class, str);
    }

    public static EnumC27675c[] values() {
        return (EnumC27675c[]) f102241t.clone();
    }
}
