package sc2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MosaicImageData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lsc2/n;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sc2.n */
/* loaded from: classes19.dex */
public final class EnumC68230n {

    /* renamed from: d */
    public static final EnumC68230n f273038d = new EnumC68230n("FIXED", 0);

    /* renamed from: e */
    public static final EnumC68230n f273039e = new EnumC68230n("ROOMS", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC68230n[] f273040f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f273041g;

    static {
        EnumC68230n[] enumC68230nArrM214122a = m214122a();
        f273040f = enumC68230nArrM214122a;
        f273041g = EnumEntriesKt.m123683a(enumC68230nArrM214122a);
    }

    public EnumC68230n(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68230n[] m214122a() {
        return new EnumC68230n[]{f273038d, f273039e};
    }

    public static EnumC68230n valueOf(String str) {
        return (EnumC68230n) Enum.valueOf(EnumC68230n.class, str);
    }

    public static EnumC68230n[] values() {
        return (EnumC68230n[]) f273040f.clone();
    }
}
