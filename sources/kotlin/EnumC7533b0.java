package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Signals.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lc53/b0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.b0 */
/* loaded from: classes3.dex */
public final class EnumC7533b0 {

    /* renamed from: d */
    public static final EnumC7533b0 f38841d = new EnumC7533b0("PRIMARY", 0);

    /* renamed from: e */
    public static final EnumC7533b0 f38842e = new EnumC7533b0("SECONDARY", 1);

    /* renamed from: f */
    public static final EnumC7533b0 f38843f = new EnumC7533b0("STATUS", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC7533b0[] f38844g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f38845h;

    static {
        EnumC7533b0[] enumC7533b0ArrM31511a = m31511a();
        f38844g = enumC7533b0ArrM31511a;
        f38845h = EnumEntriesKt.m123683a(enumC7533b0ArrM31511a);
    }

    public EnumC7533b0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7533b0[] m31511a() {
        return new EnumC7533b0[]{f38841d, f38842e, f38843f};
    }

    public static EnumC7533b0 valueOf(String str) {
        return (EnumC7533b0) Enum.valueOf(EnumC7533b0.class, str);
    }

    public static EnumC7533b0[] values() {
        return (EnumC7533b0[]) f38844g.clone();
    }
}
