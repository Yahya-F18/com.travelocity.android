package r52;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightsDialogData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lr52/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r52.a */
/* loaded from: classes19.dex */
public final class EnumC63684a {

    /* renamed from: d */
    public static final EnumC63684a f254091d = new EnumC63684a("STACKED", 0);

    /* renamed from: e */
    public static final EnumC63684a f254092e = new EnumC63684a("INLINE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC63684a[] f254093f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f254094g;

    static {
        EnumC63684a[] enumC63684aArrM198258a = m198258a();
        f254093f = enumC63684aArrM198258a;
        f254094g = EnumEntriesKt.m123683a(enumC63684aArrM198258a);
    }

    public EnumC63684a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63684a[] m198258a() {
        return new EnumC63684a[]{f254091d, f254092e};
    }

    public static EnumC63684a valueOf(String str) {
        return (EnumC63684a) Enum.valueOf(EnumC63684a.class, str);
    }

    public static EnumC63684a[] values() {
        return (EnumC63684a[]) f254093f.clone();
    }
}
