package af2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingHighlightMessageSection.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Laf2/o;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.o */
/* loaded from: classes19.dex */
public final class EnumC0788o {

    /* renamed from: d */
    public static final EnumC0788o f3959d = new EnumC0788o("PLAIN", 0);

    /* renamed from: e */
    public static final EnumC0788o f3960e = new EnumC0788o("LINE_THROUGH", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC0788o[] f3961f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f3962g;

    static {
        EnumC0788o[] enumC0788oArrM2546a = m2546a();
        f3961f = enumC0788oArrM2546a;
        f3962g = EnumEntriesKt.m123683a(enumC0788oArrM2546a);
    }

    public EnumC0788o(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0788o[] m2546a() {
        return new EnumC0788o[]{f3959d, f3960e};
    }

    public static EnumC0788o valueOf(String str) {
        return (EnumC0788o) Enum.valueOf(EnumC0788o.class, str);
    }

    public static EnumC0788o[] values() {
        return (EnumC0788o[]) f3961f.clone();
    }
}
