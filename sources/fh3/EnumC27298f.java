package fh3;

import com.expedia.bookings.data.Codes;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MerchandisingExtras.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Lfh3/f;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh3.f */
/* loaded from: classes6.dex */
public final class EnumC27298f {

    /* renamed from: e */
    public static final EnumC27298f f100349e = new EnumC27298f("LAST_MINUTE_DEALS", 0, "/lastminutedeals");

    /* renamed from: f */
    public static final EnumC27298f f100350f = new EnumC27298f("NEARBY_HOLIDAYS", 1, "/lp/b/nearby-holidays");

    /* renamed from: g */
    public static final EnumC27298f f100351g = new EnumC27298f("GO_VIP", 2, "/lp/b/go-vip");

    /* renamed from: h */
    public static final EnumC27298f f100352h = new EnumC27298f("LP_B_DEALS", 3, "/lp/b/deals");

    /* renamed from: i */
    public static final EnumC27298f f100353i = new EnumC27298f(Codes.DEALS, 4, "/deals");

    /* renamed from: j */
    public static final /* synthetic */ EnumC27298f[] f100354j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f100355k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC27298f[] enumC27298fArrM81165a = m81165a();
        f100354j = enumC27298fArrM81165a;
        f100355k = EnumEntriesKt.m123683a(enumC27298fArrM81165a);
    }

    public EnumC27298f(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27298f[] m81165a() {
        return new EnumC27298f[]{f100349e, f100350f, f100351g, f100352h, f100353i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC27298f> m81166b() {
        return f100355k;
    }

    public static EnumC27298f valueOf(String str) {
        return (EnumC27298f) Enum.valueOf(EnumC27298f.class, str);
    }

    public static EnumC27298f[] values() {
        return (EnumC27298f[]) f100354j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
