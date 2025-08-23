package q22;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lq22/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.b */
/* loaded from: classes19.dex */
public final class EnumC61864b {

    /* renamed from: d */
    public static final EnumC61864b f246009d = new EnumC61864b("BUTTON", 0);

    /* renamed from: e */
    public static final EnumC61864b f246010e = new EnumC61864b("LINK", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC61864b[] f246011f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f246012g;

    static {
        EnumC61864b[] enumC61864bArrM193001a = m193001a();
        f246011f = enumC61864bArrM193001a;
        f246012g = EnumEntriesKt.m123683a(enumC61864bArrM193001a);
    }

    public EnumC61864b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61864b[] m193001a() {
        return new EnumC61864b[]{f246009d, f246010e};
    }

    public static EnumC61864b valueOf(String str) {
        return (EnumC61864b) Enum.valueOf(EnumC61864b.class, str);
    }

    public static EnumC61864b[] values() {
        return (EnumC61864b[]) f246011f.clone();
    }
}
