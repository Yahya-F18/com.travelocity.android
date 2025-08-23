package mc3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSDialogButtonOrientation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lmc3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: mc3.c */
/* loaded from: classes7.dex */
public final class EnumC46643c {

    /* renamed from: d */
    public static final EnumC46643c f187443d = new EnumC46643c("VERTICAL", 0);

    /* renamed from: e */
    public static final EnumC46643c f187444e = new EnumC46643c("HORIZONTAL", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC46643c[] f187445f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f187446g;

    static {
        EnumC46643c[] enumC46643cArrM146905a = m146905a();
        f187445f = enumC46643cArrM146905a;
        f187446g = EnumEntriesKt.m123683a(enumC46643cArrM146905a);
    }

    public EnumC46643c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46643c[] m146905a() {
        return new EnumC46643c[]{f187443d, f187444e};
    }

    public static EnumC46643c valueOf(String str) {
        return (EnumC46643c) Enum.valueOf(EnumC46643c.class, str);
    }

    public static EnumC46643c[] values() {
        return (EnumC46643c[]) f187445f.clone();
    }
}
