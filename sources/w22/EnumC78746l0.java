package w22;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lw22/l0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.l0 */
/* loaded from: classes19.dex */
public final class EnumC78746l0 {

    /* renamed from: d */
    public static final EnumC78746l0 f323186d = new EnumC78746l0("SELECTED", 0);

    /* renamed from: e */
    public static final EnumC78746l0 f323187e = new EnumC78746l0("UNSELECTED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC78746l0[] f323188f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f323189g;

    static {
        EnumC78746l0[] enumC78746l0ArrM247377a = m247377a();
        f323188f = enumC78746l0ArrM247377a;
        f323189g = EnumEntriesKt.m123683a(enumC78746l0ArrM247377a);
    }

    public EnumC78746l0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78746l0[] m247377a() {
        return new EnumC78746l0[]{f323186d, f323187e};
    }

    public static EnumC78746l0 valueOf(String str) {
        return (EnumC78746l0) Enum.valueOf(EnumC78746l0.class, str);
    }

    public static EnumC78746l0[] values() {
        return (EnumC78746l0[]) f323188f.clone();
    }
}
