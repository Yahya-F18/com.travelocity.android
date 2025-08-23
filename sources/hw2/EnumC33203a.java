package hw2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsUIImageGallery.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lhw2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw2.a */
/* loaded from: classes2.dex */
public final class EnumC33203a {

    /* renamed from: d */
    public static final EnumC33203a f125110d = new EnumC33203a("BOTTOM_END", 0);

    /* renamed from: e */
    public static final EnumC33203a f125111e = new EnumC33203a("BOTTOM_START", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC33203a[] f125112f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f125113g;

    static {
        EnumC33203a[] enumC33203aArrM98355a = m98355a();
        f125112f = enumC33203aArrM98355a;
        f125113g = EnumEntriesKt.m123683a(enumC33203aArrM98355a);
    }

    public EnumC33203a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33203a[] m98355a() {
        return new EnumC33203a[]{f125110d, f125111e};
    }

    public static EnumC33203a valueOf(String str) {
        return (EnumC33203a) Enum.valueOf(EnumC33203a.class, str);
    }

    public static EnumC33203a[] values() {
        return (EnumC33203a[]) f125112f.clone();
    }
}
