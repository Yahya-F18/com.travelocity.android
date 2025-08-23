package t03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ULUserSession.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lt03/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.a */
/* loaded from: classes3.dex */
public final class EnumC71299a {

    /* renamed from: d */
    public static final EnumC71299a f285681d = new EnumC71299a("ACCOUNT_MERGE", 0);

    /* renamed from: e */
    public static final EnumC71299a f285682e = new EnumC71299a("CREATE_PASSWORD", 1);

    /* renamed from: f */
    public static final EnumC71299a f285683f = new EnumC71299a("ONE_KEY", 2);

    /* renamed from: g */
    public static final EnumC71299a f285684g = new EnumC71299a("ORIGIN", 3);

    /* renamed from: h */
    public static final EnumC71299a f285685h = new EnumC71299a("PROFILE_DETAILS", 4);

    /* renamed from: i */
    public static final EnumC71299a f285686i = new EnumC71299a("ADD_PHONE", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC71299a[] f285687j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f285688k;

    static {
        EnumC71299a[] enumC71299aArrM222987a = m222987a();
        f285687j = enumC71299aArrM222987a;
        f285688k = EnumEntriesKt.m123683a(enumC71299aArrM222987a);
    }

    public EnumC71299a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71299a[] m222987a() {
        return new EnumC71299a[]{f285681d, f285682e, f285683f, f285684g, f285685h, f285686i};
    }

    public static EnumC71299a valueOf(String str) {
        return (EnumC71299a) Enum.valueOf(EnumC71299a.class, str);
    }

    public static EnumC71299a[] values() {
        return (EnumC71299a[]) f285687j.clone();
    }
}
