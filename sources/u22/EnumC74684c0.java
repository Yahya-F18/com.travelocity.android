package u22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BaggageSelectionState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lu22/c0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u22.c0 */
/* loaded from: classes19.dex */
public final class EnumC74684c0 {

    /* renamed from: d */
    public static final EnumC74684c0 f301979d = new EnumC74684c0("COMPLETED", 0);

    /* renamed from: e */
    public static final EnumC74684c0 f301980e = new EnumC74684c0("INCOMPLETE", 1);

    /* renamed from: f */
    public static final EnumC74684c0 f301981f = new EnumC74684c0("NOT_STARTED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC74684c0[] f301982g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f301983h;

    static {
        EnumC74684c0[] enumC74684c0ArrM234875a = m234875a();
        f301982g = enumC74684c0ArrM234875a;
        f301983h = EnumEntriesKt.m123683a(enumC74684c0ArrM234875a);
    }

    public EnumC74684c0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74684c0[] m234875a() {
        return new EnumC74684c0[]{f301979d, f301980e, f301981f};
    }

    public static EnumC74684c0 valueOf(String str) {
        return (EnumC74684c0) Enum.valueOf(EnumC74684c0.class, str);
    }

    public static EnumC74684c0[] values() {
        return (EnumC74684c0[]) f301982g.clone();
    }
}
