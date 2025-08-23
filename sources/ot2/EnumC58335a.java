package ot2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsSemanticsProperties.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lot2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ot2.a */
/* loaded from: classes2.dex */
public final class EnumC58335a {

    /* renamed from: d */
    public static final EnumC58335a f232159d = new EnumC58335a("Primary", 0);

    /* renamed from: e */
    public static final EnumC58335a f232160e = new EnumC58335a("Secondary", 1);

    /* renamed from: f */
    public static final EnumC58335a f232161f = new EnumC58335a("Tertiary", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC58335a[] f232162g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f232163h;

    static {
        EnumC58335a[] enumC58335aArrM182571a = m182571a();
        f232162g = enumC58335aArrM182571a;
        f232163h = EnumEntriesKt.m123683a(enumC58335aArrM182571a);
    }

    public EnumC58335a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC58335a[] m182571a() {
        return new EnumC58335a[]{f232159d, f232160e, f232161f};
    }

    public static EnumC58335a valueOf(String str) {
        return (EnumC58335a) Enum.valueOf(EnumC58335a.class, str);
    }

    public static EnumC58335a[] values() {
        return (EnumC58335a[]) f232162g.clone();
    }
}
