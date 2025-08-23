package ji2;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RewardsHubSignals.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lji2/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "loyalty-signals_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ji2.e */
/* loaded from: classes18.dex */
public final class EnumC36677e {

    /* renamed from: d */
    public static final EnumC36677e f140860d = new EnumC36677e("ACTIVITY_LEDGER", 0);

    /* renamed from: e */
    public static final EnumC36677e f140861e = new EnumC36677e("ACCOUNT_SUMMARY", 1);

    /* renamed from: f */
    public static final EnumC36677e f140862f = new EnumC36677e("TIER_PROGRESSION", 2);

    /* renamed from: g */
    public static final EnumC36677e f140863g = new EnumC36677e("TRIP_ATTACH", 3);

    /* renamed from: h */
    public static final EnumC36677e f140864h = new EnumC36677e("CREDIT_CARD_ACCOUNT_PLACEMENT", 4);

    /* renamed from: i */
    public static final EnumC36677e f140865i = new EnumC36677e("INLINE_NOTIFICATION", 5);

    /* renamed from: j */
    public static final EnumC36677e f140866j = new EnumC36677e("FLIGHT_DELAY_BENEFIT", 6);

    /* renamed from: k */
    public static final EnumC36677e f140867k = new EnumC36677e("CREDIT_CARD_REWARDS_BENEFITS", 7);

    /* renamed from: l */
    public static final EnumC36677e f140868l = new EnumC36677e("CREDIT_CARD_REWARDS_ACTIVITY", 8);

    /* renamed from: m */
    public static final EnumC36677e f140869m = new EnumC36677e("INFO_CARDS", 9);

    /* renamed from: n */
    public static final EnumC36677e f140870n = new EnumC36677e("TOOLBAR", 10);

    /* renamed from: o */
    public static final EnumC36677e f140871o = new EnumC36677e("VIEW_HEADING", 11);

    /* renamed from: p */
    public static final /* synthetic */ EnumC36677e[] f140872p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f140873q;

    static {
        EnumC36677e[] enumC36677eArrM109598a = m109598a();
        f140872p = enumC36677eArrM109598a;
        f140873q = EnumEntriesKt.m123683a(enumC36677eArrM109598a);
    }

    public EnumC36677e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36677e[] m109598a() {
        return new EnumC36677e[]{f140860d, f140861e, f140862f, f140863g, f140864h, f140865i, f140866j, f140867k, f140868l, f140869m, f140870n, f140871o};
    }

    public static EnumC36677e valueOf(String str) {
        return (EnumC36677e) Enum.valueOf(EnumC36677e.class, str);
    }

    public static EnumC36677e[] values() {
        return (EnumC36677e[]) f140872p.clone();
    }
}
