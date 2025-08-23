package zb2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PricingCoachMarkConfig.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lzb2/h0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zb2.h0 */
/* loaded from: classes19.dex */
public final class EnumC87044h0 {

    /* renamed from: d */
    public static final EnumC87044h0 f359897d = new EnumC87044h0("LEAD", 0);

    /* renamed from: e */
    public static final EnumC87044h0 f359898e = new EnumC87044h0("SECONDARY", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC87044h0[] f359899f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f359900g;

    static {
        EnumC87044h0[] enumC87044h0ArrM273257a = m273257a();
        f359899f = enumC87044h0ArrM273257a;
        f359900g = EnumEntriesKt.m123683a(enumC87044h0ArrM273257a);
    }

    public EnumC87044h0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87044h0[] m273257a() {
        return new EnumC87044h0[]{f359897d, f359898e};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC87044h0> m273258b() {
        return f359900g;
    }

    public static EnumC87044h0 valueOf(String str) {
        return (EnumC87044h0) Enum.valueOf(EnumC87044h0.class, str);
    }

    public static EnumC87044h0[] values() {
        return (EnumC87044h0[]) f359899f.clone();
    }
}
