package bd3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSScrimAttributes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lbd3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: bd3.b */
/* loaded from: classes7.dex */
public final class EnumC6421b {

    /* renamed from: d */
    public static final EnumC6421b f33421d = new EnumC6421b("PRIMARY", 0);

    /* renamed from: e */
    public static final EnumC6421b f33422e = new EnumC6421b("SECONDARY", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC6421b[] f33423f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f33424g;

    static {
        EnumC6421b[] enumC6421bArrM27899a = m27899a();
        f33423f = enumC6421bArrM27899a;
        f33424g = EnumEntriesKt.m123683a(enumC6421bArrM27899a);
    }

    public EnumC6421b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6421b[] m27899a() {
        return new EnumC6421b[]{f33421d, f33422e};
    }

    public static EnumC6421b valueOf(String str) {
        return (EnumC6421b) Enum.valueOf(EnumC6421b.class, str);
    }

    public static EnumC6421b[] values() {
        return (EnumC6421b[]) f33423f.clone();
    }
}
