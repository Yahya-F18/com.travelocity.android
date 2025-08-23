package e92;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Le92/c;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e92.c */
/* loaded from: classes19.dex */
public final class EnumC24347c {

    /* renamed from: e */
    public static final EnumC24347c f86501e = new EnumC24347c("INSURANCE_MODULE_PRESENTED", 0, "insurance_module.presented");

    /* renamed from: f */
    public static final EnumC24347c f86502f = new EnumC24347c("INSURANCE_MODULE_FAILED", 1, "insurance_module.failed");

    /* renamed from: g */
    public static final EnumC24347c f86503g = new EnumC24347c("INSURANCE_RESIDENCY_SELECTED", 2, "insurance_residency.selected");

    /* renamed from: h */
    public static final EnumC24347c f86504h = new EnumC24347c("INSURANCE_LINK_SELECTED", 3, "insurance_link.selected");

    /* renamed from: i */
    public static final EnumC24347c f86505i = new EnumC24347c("INSURANCE_OPTION_SELECTED", 4, "insurance_option.selected");

    /* renamed from: j */
    public static final EnumC24347c f86506j = new EnumC24347c("INSURANCE_OPTION_SELECTION_FAILED", 5, "insurance_option_selection.failed");

    /* renamed from: k */
    public static final EnumC24347c f86507k = new EnumC24347c("INSURANCE_RESIDENCY_SELECTION_FAILED", 6, "insurance_residency_selection.failed");

    /* renamed from: l */
    public static final EnumC24347c f86508l = new EnumC24347c("INSURANCE_VALIDATION_FAILED", 7, "insurance_validation.failed");

    /* renamed from: m */
    public static final EnumC24347c f86509m = new EnumC24347c("INSURANCE_BOOKING_FAILED", 8, "insurance_booking.failed");

    /* renamed from: n */
    public static final /* synthetic */ EnumC24347c[] f86510n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f86511o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC24347c[] enumC24347cArrM71952a = m71952a();
        f86510n = enumC24347cArrM71952a;
        f86511o = EnumEntriesKt.m123683a(enumC24347cArrM71952a);
    }

    public EnumC24347c(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24347c[] m71952a() {
        return new EnumC24347c[]{f86501e, f86502f, f86503g, f86504h, f86505i, f86506j, f86507k, f86508l, f86509m};
    }

    public static EnumC24347c valueOf(String str) {
        return (EnumC24347c) Enum.valueOf(EnumC24347c.class, str);
    }

    public static EnumC24347c[] values() {
        return (EnumC24347c[]) f86510n.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
