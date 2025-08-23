package ix2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VacTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lix2/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.j */
/* loaded from: classes2.dex */
public final class EnumC35727j {

    /* renamed from: d */
    public static final EnumC35727j f136782d = new EnumC35727j("HOME_PAGE_VIEW", 0);

    /* renamed from: e */
    public static final EnumC35727j f136783e = new EnumC35727j("HOME_PAGE_CLOSED", 1);

    /* renamed from: f */
    public static final EnumC35727j f136784f = new EnumC35727j("INPUT_TAPPED", 2);

    /* renamed from: g */
    public static final EnumC35727j f136785g = new EnumC35727j("INPUT_SEND", 3);

    /* renamed from: h */
    public static final EnumC35727j f136786h = new EnumC35727j("REPORT_PROBLEM_TAPPED", 4);

    /* renamed from: i */
    public static final EnumC35727j f136787i = new EnumC35727j("ERROR_SCREEN_VIEW", 5);

    /* renamed from: j */
    public static final EnumC35727j f136788j = new EnumC35727j("ERROR_SCREEN_CLOSED", 6);

    /* renamed from: k */
    public static final EnumC35727j f136789k = new EnumC35727j("QUICK_REPLY_SELECTED", 7);

    /* renamed from: l */
    public static final EnumC35727j f136790l = new EnumC35727j("COACHMARK_CANCEL", 8);

    /* renamed from: m */
    public static final EnumC35727j f136791m = new EnumC35727j("COACHMARK_TRIP", 9);

    /* renamed from: n */
    public static final EnumC35727j f136792n = new EnumC35727j("COACHMARK_NO_TRIP", 10);

    /* renamed from: o */
    public static final /* synthetic */ EnumC35727j[] f136793o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f136794p;

    static {
        EnumC35727j[] enumC35727jArrM106890a = m106890a();
        f136793o = enumC35727jArrM106890a;
        f136794p = EnumEntriesKt.m123683a(enumC35727jArrM106890a);
    }

    public EnumC35727j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35727j[] m106890a() {
        return new EnumC35727j[]{f136782d, f136783e, f136784f, f136785g, f136786h, f136787i, f136788j, f136789k, f136790l, f136791m, f136792n};
    }

    public static EnumC35727j valueOf(String str) {
        return (EnumC35727j) Enum.valueOf(EnumC35727j.class, str);
    }

    public static EnumC35727j[] values() {
        return (EnumC35727j[]) f136793o.clone();
    }
}
