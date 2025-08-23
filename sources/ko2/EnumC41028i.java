package ko2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WindowSizes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lko2/i;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko2.i */
/* loaded from: classes2.dex */
public final class EnumC41028i {

    /* renamed from: d */
    public static final EnumC41028i f159832d = new EnumC41028i("COMPACT", 0);

    /* renamed from: e */
    public static final EnumC41028i f159833e = new EnumC41028i("MEDIUM", 1);

    /* renamed from: f */
    public static final EnumC41028i f159834f = new EnumC41028i("EXPANDED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC41028i[] f159835g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f159836h;

    static {
        EnumC41028i[] enumC41028iArrM122899a = m122899a();
        f159835g = enumC41028iArrM122899a;
        f159836h = EnumEntriesKt.m123683a(enumC41028iArrM122899a);
    }

    public EnumC41028i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC41028i[] m122899a() {
        return new EnumC41028i[]{f159832d, f159833e, f159834f};
    }

    public static EnumC41028i valueOf(String str) {
        return (EnumC41028i) Enum.valueOf(EnumC41028i.class, str);
    }

    public static EnumC41028i[] values() {
        return (EnumC41028i[]) f159835g.clone();
    }
}
