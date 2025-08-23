package kotlin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SystemPermissionRequestor.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Laz2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: az2.a */
/* loaded from: classes2.dex */
public final class EnumC5792a {

    /* renamed from: d */
    public static final EnumC5792a f30682d = new EnumC5792a("PROCEED_AHEAD", 0);

    /* renamed from: e */
    public static final EnumC5792a f30683e = new EnumC5792a("CANCEL_REQUEST", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC5792a[] f30684f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f30685g;

    static {
        EnumC5792a[] enumC5792aArrM26224a = m26224a();
        f30684f = enumC5792aArrM26224a;
        f30685g = EnumEntriesKt.m123683a(enumC5792aArrM26224a);
    }

    public EnumC5792a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC5792a[] m26224a() {
        return new EnumC5792a[]{f30682d, f30683e};
    }

    public static EnumC5792a valueOf(String str) {
        return (EnumC5792a) Enum.valueOf(EnumC5792a.class, str);
    }

    public static EnumC5792a[] values() {
        return (EnumC5792a[]) f30684f.clone();
    }
}
