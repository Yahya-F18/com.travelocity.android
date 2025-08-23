package li2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BannerLayout.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lli2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "managed-banners_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li2.a */
/* loaded from: classes18.dex */
public final class EnumC44045a {

    /* renamed from: d */
    public static final EnumC44045a f176657d = new EnumC44045a("SIGNIN_BANNER", 0);

    /* renamed from: e */
    public static final EnumC44045a f176658e = new EnumC44045a("SIGNIN_BANNER_NATIVE", 1);

    /* renamed from: f */
    public static final EnumC44045a f176659f = new EnumC44045a("MANAGED_BANNER", 2);

    /* renamed from: g */
    public static final EnumC44045a f176660g = new EnumC44045a("ONEKEY_BANNER", 3);

    /* renamed from: h */
    public static final EnumC44045a f176661h = new EnumC44045a("INFORMATION_BANNER", 4);

    /* renamed from: i */
    public static final EnumC44045a f176662i = new EnumC44045a("UNKNOWN", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC44045a[] f176663j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f176664k;

    static {
        EnumC44045a[] enumC44045aArrM138459a = m138459a();
        f176663j = enumC44045aArrM138459a;
        f176664k = EnumEntriesKt.m123683a(enumC44045aArrM138459a);
    }

    public EnumC44045a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC44045a[] m138459a() {
        return new EnumC44045a[]{f176657d, f176658e, f176659f, f176660g, f176661h, f176662i};
    }

    public static EnumC44045a valueOf(String str) {
        return (EnumC44045a) Enum.valueOf(EnumC44045a.class, str);
    }

    public static EnumC44045a[] values() {
        return (EnumC44045a[]) f176663j.clone();
    }
}
