package hp1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lhp1/b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp1.b */
/* loaded from: classes18.dex */
public final class EnumC32697b {

    /* renamed from: e */
    public static final EnumC32697b f122940e = new EnumC32697b("BUTTON_CLOSE", 0, "button-close");

    /* renamed from: f */
    public static final EnumC32697b f122941f = new EnumC32697b("BUTTON_SAVE", 1, "button-save");

    /* renamed from: g */
    public static final EnumC32697b f122942g = new EnumC32697b("OUTSIDE_CLICK", 2, "outside-click");

    /* renamed from: h */
    public static final EnumC32697b f122943h = new EnumC32697b("UNKNOWN", 3, "unknown");

    /* renamed from: i */
    public static final /* synthetic */ EnumC32697b[] f122944i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f122945j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC32697b[] enumC32697bArrM96855a = m96855a();
        f122944i = enumC32697bArrM96855a;
        f122945j = EnumEntriesKt.m123683a(enumC32697bArrM96855a);
    }

    public EnumC32697b(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32697b[] m96855a() {
        return new EnumC32697b[]{f122940e, f122941f, f122942g, f122943h};
    }

    public static EnumC32697b valueOf(String str) {
        return (EnumC32697b) Enum.valueOf(EnumC32697b.class, str);
    }

    public static EnumC32697b[] values() {
        return (EnumC32697b[]) f122944i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
