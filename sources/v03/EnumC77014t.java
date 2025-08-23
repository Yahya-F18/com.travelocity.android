package v03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ULExperimentProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m122960d2 = {"Lv03/t;", "", "", "experimentId", "", "testName", "<init>", "(Ljava/lang/String;IJLjava/lang/String;)V", "d", "J", "b", "()J", "e", "Ljava/lang/String;", "getTestName", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.t */
/* loaded from: classes3.dex */
public final class EnumC77014t {

    /* renamed from: f */
    public static final EnumC77014t f312783f = new EnumC77014t("ALWAYS_REQUEST_CSRF_TOKEN", 0, 52178, "52178 - Always request csrf token");

    /* renamed from: g */
    public static final EnumC77014t f312784g = new EnumC77014t("SHOW_SMS_OTP", 1, 53781, "53781 - Show SMS OTP");

    /* renamed from: h */
    public static final EnumC77014t f312785h = new EnumC77014t("SHOW_SMS_OTP_PART_3", 2, 54761, "54761 - Show SMS OTP part 3");

    /* renamed from: i */
    public static final EnumC77014t f312786i = new EnumC77014t("HYBRID_UL_FULL_SCREEN_EXPERIENCE", 3, 57610, "57610  - Show Hybrid Login");

    /* renamed from: j */
    public static final EnumC77014t f312787j = new EnumC77014t("UL_MIGRATION_TO_SHARED_UI_ANDROID", 4, 58714, "58714  - UL Migration To Shared UI");

    /* renamed from: k */
    public static final EnumC77014t f312788k = new EnumC77014t("IDENTITY_APPSHELL_SOCIAL_LOGIN", 5, 59981, "59981 - Identity AppShell Social Login");

    /* renamed from: l */
    public static final EnumC77014t f312789l = new EnumC77014t("UL_BRAND_LOGO_ACCESSIBILITY", 6, 60458, "60458 - Accessibility for Brand Logo");

    /* renamed from: m */
    public static final EnumC77014t f312790m = new EnumC77014t("SKIP_ADD_PHONE_FOR_PASSWORD", 7, 60515, "60515 - Skip add phone for password login");

    /* renamed from: n */
    public static final /* synthetic */ EnumC77014t[] f312791n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f312792o;

    /* renamed from: d, reason: from kotlin metadata */
    public final long experimentId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String testName;

    static {
        EnumC77014t[] enumC77014tArrM241399a = m241399a();
        f312791n = enumC77014tArrM241399a;
        f312792o = EnumEntriesKt.m123683a(enumC77014tArrM241399a);
    }

    public EnumC77014t(String str, int i14, long j14, String str2) {
        this.experimentId = j14;
        this.testName = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77014t[] m241399a() {
        return new EnumC77014t[]{f312783f, f312784g, f312785h, f312786i, f312787j, f312788k, f312789l, f312790m};
    }

    public static EnumC77014t valueOf(String str) {
        return (EnumC77014t) Enum.valueOf(EnumC77014t.class, str);
    }

    public static EnumC77014t[] values() {
        return (EnumC77014t[]) f312791n.clone();
    }

    /* renamed from: b, reason: from getter */
    public final long getExperimentId() {
        return this.experimentId;
    }
}
