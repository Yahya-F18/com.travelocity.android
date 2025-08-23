package dd3;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSSkeletonAttributes.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ldd3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: dd3.b */
/* loaded from: classes7.dex */
public final class EnumC21639b {

    /* renamed from: d */
    public static final EnumC21639b f74830d = new EnumC21639b("SQUARE", 0);

    /* renamed from: e */
    public static final EnumC21639b f74831e = new EnumC21639b("ROUNDED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC21639b[] f74832f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f74833g;

    static {
        EnumC21639b[] enumC21639bArrM63563a = m63563a();
        f74832f = enumC21639bArrM63563a;
        f74833g = EnumEntriesKt.m123683a(enumC21639bArrM63563a);
    }

    public EnumC21639b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21639b[] m63563a() {
        return new EnumC21639b[]{f74830d, f74831e};
    }

    public static EnumC21639b valueOf(String str) {
        return (EnumC21639b) Enum.valueOf(EnumC21639b.class, str);
    }

    public static EnumC21639b[] values() {
        return (EnumC21639b[]) f74832f.clone();
    }
}
