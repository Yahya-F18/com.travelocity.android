package fm2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductCarouselVideoItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lfm2/x1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fm2.x1 */
/* loaded from: classes2.dex */
public final class EnumC27619x1 {

    /* renamed from: d */
    public static final EnumC27619x1 f101784d = new EnumC27619x1("PLAYING", 0);

    /* renamed from: e */
    public static final EnumC27619x1 f101785e = new EnumC27619x1("PAUSED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC27619x1[] f101786f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f101787g;

    static {
        EnumC27619x1[] enumC27619x1ArrM82125a = m82125a();
        f101786f = enumC27619x1ArrM82125a;
        f101787g = EnumEntriesKt.m123683a(enumC27619x1ArrM82125a);
    }

    public EnumC27619x1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27619x1[] m82125a() {
        return new EnumC27619x1[]{f101784d, f101785e};
    }

    public static EnumC27619x1 valueOf(String str) {
        return (EnumC27619x1) Enum.valueOf(EnumC27619x1.class, str);
    }

    public static EnumC27619x1[] values() {
        return (EnumC27619x1[]) f101786f.clone();
    }
}
