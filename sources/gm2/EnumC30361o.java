package gm2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lgm2/o;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.o */
/* loaded from: classes2.dex */
public final class EnumC30361o {

    /* renamed from: d */
    public static final EnumC30361o f113617d = new EnumC30361o("SINGLE_COLUMN", 0);

    /* renamed from: e */
    public static final EnumC30361o f113618e = new EnumC30361o("GRID", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC30361o[] f113619f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f113620g;

    static {
        EnumC30361o[] enumC30361oArrM90716a = m90716a();
        f113619f = enumC30361oArrM90716a;
        f113620g = EnumEntriesKt.m123683a(enumC30361oArrM90716a);
    }

    public EnumC30361o(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30361o[] m90716a() {
        return new EnumC30361o[]{f113617d, f113618e};
    }

    public static EnumC30361o valueOf(String str) {
        return (EnumC30361o) Enum.valueOf(EnumC30361o.class, str);
    }

    public static EnumC30361o[] values() {
        return (EnumC30361o[]) f113619f.clone();
    }
}
