package py2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lpy2/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py2.f */
/* loaded from: classes2.dex */
public final class EnumC61683f {

    /* renamed from: d */
    public static final EnumC61683f f245333d = new EnumC61683f("INTERNAL", 0);

    /* renamed from: e */
    public static final EnumC61683f f245334e = new EnumC61683f("EXTERNAL", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC61683f[] f245335f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f245336g;

    static {
        EnumC61683f[] enumC61683fArrM192458a = m192458a();
        f245335f = enumC61683fArrM192458a;
        f245336g = EnumEntriesKt.m123683a(enumC61683fArrM192458a);
    }

    public EnumC61683f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61683f[] m192458a() {
        return new EnumC61683f[]{f245333d, f245334e};
    }

    public static EnumC61683f valueOf(String str) {
        return (EnumC61683f) Enum.valueOf(EnumC61683f.class, str);
    }

    public static EnumC61683f[] values() {
        return (EnumC61683f[]) f245335f.clone();
    }
}
