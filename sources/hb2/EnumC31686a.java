package hb2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsSlimCard.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lhb2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hb2.a */
/* loaded from: classes19.dex */
public final class EnumC31686a {

    /* renamed from: d */
    public static final EnumC31686a f119148d = new EnumC31686a("CARD", 0);

    /* renamed from: e */
    public static final EnumC31686a f119149e = new EnumC31686a("DELETE_ICON", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC31686a[] f119150f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f119151g;

    static {
        EnumC31686a[] enumC31686aArrM94091a = m94091a();
        f119150f = enumC31686aArrM94091a;
        f119151g = EnumEntriesKt.m123683a(enumC31686aArrM94091a);
    }

    public EnumC31686a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31686a[] m94091a() {
        return new EnumC31686a[]{f119148d, f119149e};
    }

    public static EnumC31686a valueOf(String str) {
        return (EnumC31686a) Enum.valueOf(EnumC31686a.class, str);
    }

    public static EnumC31686a[] values() {
        return (EnumC31686a[]) f119150f.clone();
    }
}
