package x52;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightListingsPath.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lx52/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x52.a */
/* loaded from: classes19.dex */
public final class EnumC81623a {

    /* renamed from: d */
    public static final EnumC81623a f337446d = new EnumC81623a("SHOPPING_PATH", 0);

    /* renamed from: e */
    public static final EnumC81623a f337447e = new EnumC81623a("RESHOP_PATH", 1);

    /* renamed from: f */
    public static final EnumC81623a f337448f = new EnumC81623a("PACKAGES_PATH", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC81623a[] f337449g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f337450h;

    static {
        EnumC81623a[] enumC81623aArrM258481a = m258481a();
        f337449g = enumC81623aArrM258481a;
        f337450h = EnumEntriesKt.m123683a(enumC81623aArrM258481a);
    }

    public EnumC81623a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81623a[] m258481a() {
        return new EnumC81623a[]{f337446d, f337447e, f337448f};
    }

    public static EnumC81623a valueOf(String str) {
        return (EnumC81623a) Enum.valueOf(EnumC81623a.class, str);
    }

    public static EnumC81623a[] values() {
        return (EnumC81623a[]) f337449g.clone();
    }
}
