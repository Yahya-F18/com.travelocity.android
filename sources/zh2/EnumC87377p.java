package zh2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingProductCardType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lzh2/p;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zh2.p */
/* loaded from: classes19.dex */
public final class EnumC87377p {

    /* renamed from: d */
    public static final EnumC87377p f361756d = new EnumC87377p("DISPLAY_LODGING", 0);

    /* renamed from: e */
    public static final EnumC87377p f361757e = new EnumC87377p("DISPLAY_GT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC87377p[] f361758f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f361759g;

    static {
        EnumC87377p[] enumC87377pArrM274442a = m274442a();
        f361758f = enumC87377pArrM274442a;
        f361759g = EnumEntriesKt.m123683a(enumC87377pArrM274442a);
    }

    public EnumC87377p(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87377p[] m274442a() {
        return new EnumC87377p[]{f361756d, f361757e};
    }

    public static EnumC87377p valueOf(String str) {
        return (EnumC87377p) Enum.valueOf(EnumC87377p.class, str);
    }

    public static EnumC87377p[] values() {
        return (EnumC87377p[]) f361758f.clone();
    }
}
