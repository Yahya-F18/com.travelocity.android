package jl2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceInsightCardCarouselContainer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljl2/o;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.o */
/* loaded from: classes2.dex */
public final class EnumC37099o {

    /* renamed from: d */
    public static final EnumC37099o f142523d = new EnumC37099o("PRICE_TRACKING", 0);

    /* renamed from: e */
    public static final EnumC37099o f142524e = new EnumC37099o("DESTINATION_TRACKING", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37099o[] f142525f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f142526g;

    static {
        EnumC37099o[] enumC37099oArrM111012a = m111012a();
        f142525f = enumC37099oArrM111012a;
        f142526g = EnumEntriesKt.m123683a(enumC37099oArrM111012a);
    }

    public EnumC37099o(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37099o[] m111012a() {
        return new EnumC37099o[]{f142523d, f142524e};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC37099o> m111013b() {
        return f142526g;
    }

    public static EnumC37099o valueOf(String str) {
        return (EnumC37099o) Enum.valueOf(EnumC37099o.class, str);
    }

    public static EnumC37099o[] values() {
        return (EnumC37099o[]) f142525f.clone();
    }
}
