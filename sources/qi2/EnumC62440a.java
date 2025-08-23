package qi2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceLockup.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lqi2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "multi-item_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qi2.a */
/* loaded from: classes19.dex */
public final class EnumC62440a {

    /* renamed from: d */
    public static final EnumC62440a f248804d = new EnumC62440a("LEFT", 0);

    /* renamed from: e */
    public static final EnumC62440a f248805e = new EnumC62440a("RIGHT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC62440a[] f248806f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f248807g;

    static {
        EnumC62440a[] enumC62440aArrM194510a = m194510a();
        f248806f = enumC62440aArrM194510a;
        f248807g = EnumEntriesKt.m123683a(enumC62440aArrM194510a);
    }

    public EnumC62440a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62440a[] m194510a() {
        return new EnumC62440a[]{f248804d, f248805e};
    }

    public static EnumC62440a valueOf(String str) {
        return (EnumC62440a) Enum.valueOf(EnumC62440a.class, str);
    }

    public static EnumC62440a[] values() {
        return (EnumC62440a[]) f248806f.clone();
    }
}
