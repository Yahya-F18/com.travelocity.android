package w22;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lw22/f0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.f0 */
/* loaded from: classes19.dex */
public final class EnumC78728f0 {

    /* renamed from: d */
    public static final EnumC78728f0 f323017d = new EnumC78728f0("SEAT_SELECT", 0);

    /* renamed from: e */
    public static final EnumC78728f0 f323018e = new EnumC78728f0("SEAT_UNSELECT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC78728f0[] f323019f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f323020g;

    static {
        EnumC78728f0[] enumC78728f0ArrM247289a = m247289a();
        f323019f = enumC78728f0ArrM247289a;
        f323020g = EnumEntriesKt.m123683a(enumC78728f0ArrM247289a);
    }

    public EnumC78728f0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78728f0[] m247289a() {
        return new EnumC78728f0[]{f323017d, f323018e};
    }

    public static EnumC78728f0 valueOf(String str) {
        return (EnumC78728f0) Enum.valueOf(EnumC78728f0.class, str);
    }

    public static EnumC78728f0[] values() {
        return (EnumC78728f0[]) f323019f.clone();
    }
}
