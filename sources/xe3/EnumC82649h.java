package xe3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lxe3/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.h */
/* loaded from: classes9.dex */
public final class EnumC82649h {

    /* renamed from: d */
    public static final EnumC82649h f341251d = new EnumC82649h("SOLID", 0);

    /* renamed from: e */
    public static final EnumC82649h f341252e = new EnumC82649h("DOTTED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC82649h[] f341253f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f341254g;

    static {
        EnumC82649h[] enumC82649hArrM261107a = m261107a();
        f341253f = enumC82649hArrM261107a;
        f341254g = EnumEntriesKt.m123683a(enumC82649hArrM261107a);
    }

    public EnumC82649h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC82649h[] m261107a() {
        return new EnumC82649h[]{f341251d, f341252e};
    }

    public static EnumC82649h valueOf(String str) {
        return (EnumC82649h) Enum.valueOf(EnumC82649h.class, str);
    }

    public static EnumC82649h[] values() {
        return (EnumC82649h[]) f341253f.clone();
    }
}
