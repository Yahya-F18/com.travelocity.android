package ao1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OKCCModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lao1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ao1.a */
/* loaded from: classes18.dex */
public final class EnumC4965a {

    /* renamed from: d */
    public static final EnumC4965a f27089d = new EnumC4965a("OKCC_NO_FEES_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC4965a f27090e = new EnumC4965a("OKCC_NO_FESS_SELECTED", 1);

    /* renamed from: f */
    public static final EnumC4965a f27091f = new EnumC4965a("OKCC_NO_FEES_DISCLOSURE_SELECTED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC4965a[] f27092g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f27093h;

    static {
        EnumC4965a[] enumC4965aArrM23618a = m23618a();
        f27092g = enumC4965aArrM23618a;
        f27093h = EnumEntriesKt.m123683a(enumC4965aArrM23618a);
    }

    public EnumC4965a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC4965a[] m23618a() {
        return new EnumC4965a[]{f27089d, f27090e, f27091f};
    }

    public static EnumC4965a valueOf(String str) {
        return (EnumC4965a) Enum.valueOf(EnumC4965a.class, str);
    }

    public static EnumC4965a[] values() {
        return (EnumC4965a[]) f27092g.clone();
    }
}
