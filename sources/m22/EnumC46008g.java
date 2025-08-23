package m22;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSAncillaryTextWrapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lm22/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m22.g */
/* loaded from: classes19.dex */
public final class EnumC46008g {

    /* renamed from: d */
    public static final EnumC46008g f184917d = new EnumC46008g("START", 0);

    /* renamed from: e */
    public static final EnumC46008g f184918e = new EnumC46008g("END", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC46008g[] f184919f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f184920g;

    static {
        EnumC46008g[] enumC46008gArrM144905a = m144905a();
        f184919f = enumC46008gArrM144905a;
        f184920g = EnumEntriesKt.m123683a(enumC46008gArrM144905a);
    }

    public EnumC46008g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46008g[] m144905a() {
        return new EnumC46008g[]{f184917d, f184918e};
    }

    public static EnumC46008g valueOf(String str) {
        return (EnumC46008g) Enum.valueOf(EnumC46008g.class, str);
    }

    public static EnumC46008g[] values() {
        return (EnumC46008g[]) f184919f.clone();
    }
}
