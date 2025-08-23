package pr2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SponsoredContentConstant.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lpr2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pr2.a */
/* loaded from: classes2.dex */
public final class EnumC60905a {

    /* renamed from: d */
    public static final EnumC60905a f242447d = new EnumC60905a("HORIZONTAL", 0);

    /* renamed from: e */
    public static final EnumC60905a f242448e = new EnumC60905a("VERTICAL", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC60905a[] f242449f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f242450g;

    static {
        EnumC60905a[] enumC60905aArrM190278a = m190278a();
        f242449f = enumC60905aArrM190278a;
        f242450g = EnumEntriesKt.m123683a(enumC60905aArrM190278a);
    }

    public EnumC60905a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC60905a[] m190278a() {
        return new EnumC60905a[]{f242447d, f242448e};
    }

    public static EnumC60905a valueOf(String str) {
        return (EnumC60905a) Enum.valueOf(EnumC60905a.class, str);
    }

    public static EnumC60905a[] values() {
        return (EnumC60905a[]) f242449f.clone();
    }
}
