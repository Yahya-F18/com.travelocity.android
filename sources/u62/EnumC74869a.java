package u62;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FinishBookingCardV2.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lu62/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u62.a */
/* loaded from: classes19.dex */
public final class EnumC74869a {

    /* renamed from: d */
    public static final EnumC74869a f302688d = new EnumC74869a("LIVE_PRICE", 0);

    /* renamed from: e */
    public static final EnumC74869a f302689e = new EnumC74869a("NON_PRICE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC74869a[] f302690f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f302691g;

    static {
        EnumC74869a[] enumC74869aArrM235147a = m235147a();
        f302690f = enumC74869aArrM235147a;
        f302691g = EnumEntriesKt.m123683a(enumC74869aArrM235147a);
    }

    public EnumC74869a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74869a[] m235147a() {
        return new EnumC74869a[]{f302688d, f302689e};
    }

    public static EnumC74869a valueOf(String str) {
        return (EnumC74869a) Enum.valueOf(EnumC74869a.class, str);
    }

    public static EnumC74869a[] values() {
        return (EnumC74869a[]) f302690f.clone();
    }
}
