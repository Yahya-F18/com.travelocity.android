package j82;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MutationType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lj82/z;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j82.z */
/* loaded from: classes19.dex */
public final class EnumC36266z {

    /* renamed from: d */
    public static final EnumC36266z f139194d = new EnumC36266z("AUTHENTICATE_NUMBER", 0);

    /* renamed from: e */
    public static final EnumC36266z f139195e = new EnumC36266z("AUTHENTICATE_EMAIL", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC36266z[] f139196f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f139197g;

    static {
        EnumC36266z[] enumC36266zArrM108465a = m108465a();
        f139196f = enumC36266zArrM108465a;
        f139197g = EnumEntriesKt.m123683a(enumC36266zArrM108465a);
    }

    public EnumC36266z(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36266z[] m108465a() {
        return new EnumC36266z[]{f139194d, f139195e};
    }

    public static EnumC36266z valueOf(String str) {
        return (EnumC36266z) Enum.valueOf(EnumC36266z.class, str);
    }

    public static EnumC36266z[] values() {
        return (EnumC36266z[]) f139196f.clone();
    }
}
