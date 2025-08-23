package sw1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SettingsBottomSheetState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lsw1/s;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw1.s */
/* loaded from: classes18.dex */
public final class EnumC70063s {

    /* renamed from: d */
    public static final EnumC70063s f280534d = new EnumC70063s("HIDE", 0);

    /* renamed from: e */
    public static final EnumC70063s f280535e = new EnumC70063s("HIDE_AND_REFRESH", 1);

    /* renamed from: f */
    public static final EnumC70063s f280536f = new EnumC70063s("SHOW", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC70063s[] f280537g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f280538h;

    static {
        EnumC70063s[] enumC70063sArrM218639a = m218639a();
        f280537g = enumC70063sArrM218639a;
        f280538h = EnumEntriesKt.m123683a(enumC70063sArrM218639a);
    }

    public EnumC70063s(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC70063s[] m218639a() {
        return new EnumC70063s[]{f280534d, f280535e, f280536f};
    }

    public static EnumC70063s valueOf(String str) {
        return (EnumC70063s) Enum.valueOf(EnumC70063s.class, str);
    }

    public static EnumC70063s[] values() {
        return (EnumC70063s[]) f280537g.clone();
    }
}
