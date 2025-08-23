package fu2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EventRecommendationCarousel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lfu2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fu2.d */
/* loaded from: classes2.dex */
public final class EnumC28026d {

    /* renamed from: d */
    public static final EnumC28026d f103903d = new EnumC28026d("RIGHT", 0);

    /* renamed from: e */
    public static final EnumC28026d f103904e = new EnumC28026d("LEFT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC28026d[] f103905f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f103906g;

    static {
        EnumC28026d[] enumC28026dArrM83453a = m83453a();
        f103905f = enumC28026dArrM83453a;
        f103906g = EnumEntriesKt.m123683a(enumC28026dArrM83453a);
    }

    public EnumC28026d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC28026d[] m83453a() {
        return new EnumC28026d[]{f103903d, f103904e};
    }

    public static EnumC28026d valueOf(String str) {
        return (EnumC28026d) Enum.valueOf(EnumC28026d.class, str);
    }

    public static EnumC28026d[] values() {
        return (EnumC28026d[]) f103905f.clone();
    }
}
