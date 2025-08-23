package lc3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSDateSelectorPlaybackSection.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Llc3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: lc3.c */
/* loaded from: classes7.dex */
public final class EnumC43619c {

    /* renamed from: d */
    public static final EnumC43619c f174683d = new EnumC43619c("START", 0);

    /* renamed from: e */
    public static final EnumC43619c f174684e = new EnumC43619c("END", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC43619c[] f174685f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f174686g;

    static {
        EnumC43619c[] enumC43619cArrM137043a = m137043a();
        f174685f = enumC43619cArrM137043a;
        f174686g = EnumEntriesKt.m123683a(enumC43619cArrM137043a);
    }

    public EnumC43619c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43619c[] m137043a() {
        return new EnumC43619c[]{f174683d, f174684e};
    }

    public static EnumC43619c valueOf(String str) {
        return (EnumC43619c) Enum.valueOf(EnumC43619c.class, str);
    }

    public static EnumC43619c[] values() {
        return (EnumC43619c[]) f174685f.clone();
    }
}
