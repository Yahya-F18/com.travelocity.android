package jx2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FireBehavior.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljx2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jx2.a */
/* loaded from: classes2.dex */
public final class EnumC38413a {

    /* renamed from: d */
    public static final EnumC38413a f148318d = new EnumC38413a("ALWAYS", 0);

    /* renamed from: e */
    public static final EnumC38413a f148319e = new EnumC38413a("ONCE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC38413a[] f148320f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f148321g;

    static {
        EnumC38413a[] enumC38413aArrM114914a = m114914a();
        f148320f = enumC38413aArrM114914a;
        f148321g = EnumEntriesKt.m123683a(enumC38413aArrM114914a);
    }

    public EnumC38413a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38413a[] m114914a() {
        return new EnumC38413a[]{f148318d, f148319e};
    }

    public static EnumC38413a valueOf(String str) {
        return (EnumC38413a) Enum.valueOf(EnumC38413a.class, str);
    }

    public static EnumC38413a[] values() {
        return (EnumC38413a[]) f148320f.clone();
    }
}
