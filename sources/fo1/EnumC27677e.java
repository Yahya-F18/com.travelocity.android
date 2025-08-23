package fo1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lfo1/e;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fo1.e */
/* loaded from: classes18.dex */
public final class EnumC27677e {

    /* renamed from: e */
    public static final EnumC27677e f102248e = new EnumC27677e("CREDIT_CARD", 0, "CREDIT_CARD");

    /* renamed from: f */
    public static final EnumC27677e f102249f = new EnumC27677e("AFFIRM", 1, "AFFIRM");

    /* renamed from: g */
    public static final EnumC27677e f102250g = new EnumC27677e("GIFT_CARD", 2, "GIFT_CARD");

    /* renamed from: h */
    public static final EnumC27677e f102251h = new EnumC27677e("LOYALTY", 3, "LOYALTY");

    /* renamed from: i */
    public static final /* synthetic */ EnumC27677e[] f102252i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f102253j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC27677e[] enumC27677eArrM82479a = m82479a();
        f102252i = enumC27677eArrM82479a;
        f102253j = EnumEntriesKt.m123683a(enumC27677eArrM82479a);
    }

    public EnumC27677e(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27677e[] m82479a() {
        return new EnumC27677e[]{f102248e, f102249f, f102250g, f102251h};
    }

    public static EnumC27677e valueOf(String str) {
        return (EnumC27677e) Enum.valueOf(EnumC27677e.class, str);
    }

    public static EnumC27677e[] values() {
        return (EnumC27677e[]) f102252i.clone();
    }
}
