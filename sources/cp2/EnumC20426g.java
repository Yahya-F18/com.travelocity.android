package cp2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlexibleDatesMode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcp2/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp2.g */
/* loaded from: classes2.dex */
public final class EnumC20426g {

    /* renamed from: d */
    public static final EnumC20426g f70186d = new EnumC20426g("CALENDAR_FLEXIBLE_DATE", 0);

    /* renamed from: e */
    public static final EnumC20426g f70187e = new EnumC20426g("FLEXIBLE_DATES", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC20426g[] f70188f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f70189g;

    static {
        EnumC20426g[] enumC20426gArrM59384a = m59384a();
        f70188f = enumC20426gArrM59384a;
        f70189g = EnumEntriesKt.m123683a(enumC20426gArrM59384a);
    }

    public EnumC20426g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC20426g[] m59384a() {
        return new EnumC20426g[]{f70186d, f70187e};
    }

    public static EnumC20426g valueOf(String str) {
        return (EnumC20426g) Enum.valueOf(EnumC20426g.class, str);
    }

    public static EnumC20426g[] values() {
        return (EnumC20426g[]) f70188f.clone();
    }
}
