package p43;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StepScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lp43/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p43.f */
/* loaded from: classes3.dex */
public final class EnumC59477f {

    /* renamed from: d */
    public static final EnumC59477f f236302d = new EnumC59477f("HSR", 0);

    /* renamed from: e */
    public static final EnumC59477f f236303e = new EnumC59477f("FSR", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC59477f[] f236304f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f236305g;

    static {
        EnumC59477f[] enumC59477fArrM186026a = m186026a();
        f236304f = enumC59477fArrM186026a;
        f236305g = EnumEntriesKt.m123683a(enumC59477fArrM186026a);
    }

    public EnumC59477f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59477f[] m186026a() {
        return new EnumC59477f[]{f236302d, f236303e};
    }

    public static EnumC59477f valueOf(String str) {
        return (EnumC59477f) Enum.valueOf(EnumC59477f.class, str);
    }

    public static EnumC59477f[] values() {
        return (EnumC59477f[]) f236304f.clone();
    }
}
