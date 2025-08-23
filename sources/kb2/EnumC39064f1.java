package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsValidatedInputVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkb2/f1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.f1 */
/* loaded from: classes19.dex */
public final class EnumC39064f1 {

    /* renamed from: d */
    public static final EnumC39064f1 f151469d = new EnumC39064f1("MULTIPLE", 0);

    /* renamed from: e */
    public static final EnumC39064f1 f151470e = new EnumC39064f1("SINGLE", 1);

    /* renamed from: f */
    public static final EnumC39064f1 f151471f = new EnumC39064f1("UNKNOWN", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC39064f1[] f151472g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f151473h;

    static {
        EnumC39064f1[] enumC39064f1ArrM116646a = m116646a();
        f151472g = enumC39064f1ArrM116646a;
        f151473h = EnumEntriesKt.m123683a(enumC39064f1ArrM116646a);
    }

    public EnumC39064f1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39064f1[] m116646a() {
        return new EnumC39064f1[]{f151469d, f151470e, f151471f};
    }

    public static EnumC39064f1 valueOf(String str) {
        return (EnumC39064f1) Enum.valueOf(EnumC39064f1.class, str);
    }

    public static EnumC39064f1[] values() {
        return (EnumC39064f1[]) f151472g.clone();
    }
}
