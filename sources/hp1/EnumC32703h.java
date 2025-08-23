package hp1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lhp1/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp1.h */
/* loaded from: classes18.dex */
public final class EnumC32703h {

    /* renamed from: d */
    public static final EnumC32703h f122973d = new EnumC32703h("FORM_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC32703h f122974e = new EnumC32703h("FORM_INITIATED", 1);

    /* renamed from: f */
    public static final EnumC32703h f122975f = new EnumC32703h("FORM_FAILED", 2);

    /* renamed from: g */
    public static final EnumC32703h f122976g = new EnumC32703h("SIDE_SHEET_OPENED", 3);

    /* renamed from: h */
    public static final EnumC32703h f122977h = new EnumC32703h("SIDE_SHEET_CLOSED", 4);

    /* renamed from: i */
    public static final EnumC32703h f122978i = new EnumC32703h("FORM_FIELD_INPUTTED", 5);

    /* renamed from: j */
    public static final EnumC32703h f122979j = new EnumC32703h("FORM_FIELD_VALIDATION_FAILED", 6);

    /* renamed from: k */
    public static final EnumC32703h f122980k = new EnumC32703h("FORM_FIELD_DROPDOWN_SELECTED", 7);

    /* renamed from: l */
    public static final EnumC32703h f122981l = new EnumC32703h("SIDE_SHEET_OPTION_SELECTED", 8);

    /* renamed from: m */
    public static final EnumC32703h f122982m = new EnumC32703h("SIDE_SHEET_OPTION_INPUTTED", 9);

    /* renamed from: n */
    public static final EnumC32703h f122983n = new EnumC32703h("FORM_SELECTED", 10);

    /* renamed from: o */
    public static final EnumC32703h f122984o = new EnumC32703h("FORM_SUCCEEDED", 11);

    /* renamed from: p */
    public static final /* synthetic */ EnumC32703h[] f122985p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f122986q;

    static {
        EnumC32703h[] enumC32703hArrM96875a = m96875a();
        f122985p = enumC32703hArrM96875a;
        f122986q = EnumEntriesKt.m123683a(enumC32703hArrM96875a);
    }

    public EnumC32703h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32703h[] m96875a() {
        return new EnumC32703h[]{f122973d, f122974e, f122975f, f122976g, f122977h, f122978i, f122979j, f122980k, f122981l, f122982m, f122983n, f122984o};
    }

    public static EnumC32703h valueOf(String str) {
        return (EnumC32703h) Enum.valueOf(EnumC32703h.class, str);
    }

    public static EnumC32703h[] values() {
        return (EnumC32703h[]) f122985p.clone();
    }
}
