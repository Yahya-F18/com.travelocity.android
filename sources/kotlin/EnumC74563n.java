package kotlin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FilePicker.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lty2/n;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty2.n */
/* loaded from: classes2.dex */
public final class EnumC74563n {

    /* renamed from: d */
    public static final EnumC74563n f301582d = new EnumC74563n("MEDIA", 0);

    /* renamed from: e */
    public static final EnumC74563n f301583e = new EnumC74563n("DOCUMENT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC74563n[] f301584f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f301585g;

    static {
        EnumC74563n[] enumC74563nArrM234637a = m234637a();
        f301584f = enumC74563nArrM234637a;
        f301585g = EnumEntriesKt.m123683a(enumC74563nArrM234637a);
    }

    public EnumC74563n(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74563n[] m234637a() {
        return new EnumC74563n[]{f301582d, f301583e};
    }

    public static EnumC74563n valueOf(String str) {
        return (EnumC74563n) Enum.valueOf(EnumC74563n.class, str);
    }

    public static EnumC74563n[] values() {
        return (EnumC74563n[]) f301584f.clone();
    }
}
