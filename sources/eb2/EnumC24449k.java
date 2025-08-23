package eb2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Leb2/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.k */
/* loaded from: classes19.dex */
public final class EnumC24449k {

    /* renamed from: d */
    public static final EnumC24449k f86994d = new EnumC24449k("TRIPS", 0);

    /* renamed from: e */
    public static final EnumC24449k f86995e = new EnumC24449k("UNKNOWN", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC24449k[] f86996f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f86997g;

    static {
        EnumC24449k[] enumC24449kArrM72220a = m72220a();
        f86996f = enumC24449kArrM72220a;
        f86997g = EnumEntriesKt.m123683a(enumC24449kArrM72220a);
    }

    public EnumC24449k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24449k[] m72220a() {
        return new EnumC24449k[]{f86994d, f86995e};
    }

    public static EnumC24449k valueOf(String str) {
        return (EnumC24449k) Enum.valueOf(EnumC24449k.class, str);
    }

    public static EnumC24449k[] values() {
        return (EnumC24449k[]) f86996f.clone();
    }
}
