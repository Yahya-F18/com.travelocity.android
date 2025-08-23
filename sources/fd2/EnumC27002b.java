package fd2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CardClickDestination.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lfd2/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fd2.b */
/* loaded from: classes19.dex */
public final class EnumC27002b {

    /* renamed from: d */
    public static final EnumC27002b f98993d = new EnumC27002b("SRP", 0);

    /* renamed from: e */
    public static final EnumC27002b f98994e = new EnumC27002b("LODGING_DETAILS", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC27002b[] f98995f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f98996g;

    static {
        EnumC27002b[] enumC27002bArrM80186a = m80186a();
        f98995f = enumC27002bArrM80186a;
        f98996g = EnumEntriesKt.m123683a(enumC27002bArrM80186a);
    }

    public EnumC27002b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27002b[] m80186a() {
        return new EnumC27002b[]{f98993d, f98994e};
    }

    public static EnumC27002b valueOf(String str) {
        return (EnumC27002b) Enum.valueOf(EnumC27002b.class, str);
    }

    public static EnumC27002b[] values() {
        return (EnumC27002b[]) f98995f.clone();
    }
}
