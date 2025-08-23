package s72;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TrackingExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ls72/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.a */
/* loaded from: classes19.dex */
public final class EnumC68025a {

    /* renamed from: d */
    public static final EnumC68025a f272055d = new EnumC68025a("CAROUSEL", 0);

    /* renamed from: e */
    public static final EnumC68025a f272056e = new EnumC68025a("TRIPS", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC68025a[] f272057f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f272058g;

    static {
        EnumC68025a[] enumC68025aArrM213494a = m213494a();
        f272057f = enumC68025aArrM213494a;
        f272058g = EnumEntriesKt.m123683a(enumC68025aArrM213494a);
    }

    public EnumC68025a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68025a[] m213494a() {
        return new EnumC68025a[]{f272055d, f272056e};
    }

    public static EnumC68025a valueOf(String str) {
        return (EnumC68025a) Enum.valueOf(EnumC68025a.class, str);
    }

    public static EnumC68025a[] values() {
        return (EnumC68025a[]) f272057f.clone();
    }
}
