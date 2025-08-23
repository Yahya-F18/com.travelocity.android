package dt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OKCCPrefillTrackingEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Ldt1/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dt1.b */
/* loaded from: classes18.dex */
public final class EnumC23119b {

    /* renamed from: d */
    public static final EnumC23119b f80530d = new EnumC23119b("MOBILE_NUMBER_SELECTED", 0);

    /* renamed from: e */
    public static final EnumC23119b f80531e = new EnumC23119b("AGREE_AND_SEND_TEXT_SELECTED", 1);

    /* renamed from: f */
    public static final EnumC23119b f80532f = new EnumC23119b("APPLICATION_PREFILL_PRESENTED", 2);

    /* renamed from: g */
    public static final EnumC23119b f80533g = new EnumC23119b("SHOW_MORE_SELECTED", 3);

    /* renamed from: h */
    public static final EnumC23119b f80534h = new EnumC23119b("CANCEL_SELECTED", 4);

    /* renamed from: i */
    public static final EnumC23119b f80535i = new EnumC23119b("SSN_NUMBER_SELECTED", 5);

    /* renamed from: j */
    public static final EnumC23119b f80536j = new EnumC23119b("EXIT_APPLICATION_SELECTED", 6);

    /* renamed from: k */
    public static final EnumC23119b f80537k = new EnumC23119b("REQUEST_NEW_CODE_SELECTED", 7);

    /* renamed from: l */
    public static final EnumC23119b f80538l = new EnumC23119b("RETURN_TO_APPLICATION_SELECTED", 8);

    /* renamed from: m */
    public static final EnumC23119b f80539m = new EnumC23119b("SKIP_PREFILL_SELECTED", 9);

    /* renamed from: n */
    public static final EnumC23119b f80540n = new EnumC23119b("SUBMIT_CODE_SELECTED", 10);

    /* renamed from: o */
    public static final EnumC23119b f80541o = new EnumC23119b("APPLICATION_ERROR_PRESENTED", 11);

    /* renamed from: p */
    public static final /* synthetic */ EnumC23119b[] f80542p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f80543q;

    static {
        EnumC23119b[] enumC23119bArrM67704a = m67704a();
        f80542p = enumC23119bArrM67704a;
        f80543q = EnumEntriesKt.m123683a(enumC23119bArrM67704a);
    }

    public EnumC23119b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23119b[] m67704a() {
        return new EnumC23119b[]{f80530d, f80531e, f80532f, f80533g, f80534h, f80535i, f80536j, f80537k, f80538l, f80539m, f80540n, f80541o};
    }

    public static EnumC23119b valueOf(String str) {
        return (EnumC23119b) Enum.valueOf(EnumC23119b.class, str);
    }

    public static EnumC23119b[] values() {
        return (EnumC23119b[]) f80542p.clone();
    }
}
