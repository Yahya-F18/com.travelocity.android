package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsButtonVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkb2/o0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.o0 */
/* loaded from: classes19.dex */
public final class EnumC39098o0 {

    /* renamed from: d */
    public static final EnumC39098o0 f151596d = new EnumC39098o0("MATCH_PARENT_CONTAINER", 0);

    /* renamed from: e */
    public static final EnumC39098o0 f151597e = new EnumC39098o0("WRAP_CONTENT", 1);

    /* renamed from: f */
    public static final EnumC39098o0 f151598f = new EnumC39098o0("UNKNOWN", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC39098o0[] f151599g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f151600h;

    static {
        EnumC39098o0[] enumC39098o0ArrM116782a = m116782a();
        f151599g = enumC39098o0ArrM116782a;
        f151600h = EnumEntriesKt.m123683a(enumC39098o0ArrM116782a);
    }

    public EnumC39098o0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39098o0[] m116782a() {
        return new EnumC39098o0[]{f151596d, f151597e, f151598f};
    }

    public static EnumC39098o0 valueOf(String str) {
        return (EnumC39098o0) Enum.valueOf(EnumC39098o0.class, str);
    }

    public static EnumC39098o0[] values() {
        return (EnumC39098o0[]) f151599g.clone();
    }
}
