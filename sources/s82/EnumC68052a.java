package s82;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ErrorSource.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ls82/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s82.a */
/* loaded from: classes19.dex */
public final class EnumC68052a {

    /* renamed from: d */
    public static final EnumC68052a f272141d = new EnumC68052a("VERIFY_OTP", 0);

    /* renamed from: e */
    public static final EnumC68052a f272142e = new EnumC68052a("RESEND_OTP", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC68052a[] f272143f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f272144g;

    static {
        EnumC68052a[] enumC68052aArrM213568a = m213568a();
        f272143f = enumC68052aArrM213568a;
        f272144g = EnumEntriesKt.m123683a(enumC68052aArrM213568a);
    }

    public EnumC68052a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68052a[] m213568a() {
        return new EnumC68052a[]{f272141d, f272142e};
    }

    public static EnumC68052a valueOf(String str) {
        return (EnumC68052a) Enum.valueOf(EnumC68052a.class, str);
    }

    public static EnumC68052a[] values() {
        return (EnumC68052a[]) f272143f.clone();
    }
}
