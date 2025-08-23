package ds1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageStateType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lds1/n;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ds1.n */
/* loaded from: classes18.dex */
public final class EnumC23086n {

    /* renamed from: d */
    public static final EnumC23086n f80135d = new EnumC23086n("Read", 0);

    /* renamed from: e */
    public static final EnumC23086n f80136e = new EnumC23086n("Unread", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC23086n[] f80137f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f80138g;

    static {
        EnumC23086n[] enumC23086nArrM67617a = m67617a();
        f80137f = enumC23086nArrM67617a;
        f80138g = EnumEntriesKt.m123683a(enumC23086nArrM67617a);
    }

    public EnumC23086n(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23086n[] m67617a() {
        return new EnumC23086n[]{f80135d, f80136e};
    }

    public static EnumC23086n valueOf(String str) {
        return (EnumC23086n) Enum.valueOf(EnumC23086n.class, str);
    }

    public static EnumC23086n[] values() {
        return (EnumC23086n[]) f80137f.clone();
    }
}
