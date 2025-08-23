package mo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActivityErrorType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lmo2/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.b */
/* loaded from: classes2.dex */
public final class EnumC52669b {

    /* renamed from: d */
    public static final EnumC52669b f210803d = new EnumC52669b("LOCATION_EMPTY", 0);

    /* renamed from: e */
    public static final EnumC52669b f210804e = new EnumC52669b("LOCATION_MIN_LENGTH", 1);

    /* renamed from: f */
    public static final EnumC52669b f210805f = new EnumC52669b("DATE_PICKER_EMPTY", 2);

    /* renamed from: g */
    public static final EnumC52669b f210806g = new EnumC52669b("DATE_PICKER_MAX_DAYS", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC52669b[] f210807h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f210808i;

    static {
        EnumC52669b[] enumC52669bArrM165447a = m165447a();
        f210807h = enumC52669bArrM165447a;
        f210808i = EnumEntriesKt.m123683a(enumC52669bArrM165447a);
    }

    public EnumC52669b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52669b[] m165447a() {
        return new EnumC52669b[]{f210803d, f210804e, f210805f, f210806g};
    }

    public static EnumC52669b valueOf(String str) {
        return (EnumC52669b) Enum.valueOf(EnumC52669b.class, str);
    }

    public static EnumC52669b[] values() {
        return (EnumC52669b[]) f210807h.clone();
    }
}
