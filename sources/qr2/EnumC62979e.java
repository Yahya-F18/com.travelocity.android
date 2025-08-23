package qr2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SponsoredContentRumAdType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lqr2/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qr2.e */
/* loaded from: classes2.dex */
public final class EnumC62979e {

    /* renamed from: d */
    public static final EnumC62979e f251230d = new EnumC62979e("BRL", 0);

    /* renamed from: e */
    public static final EnumC62979e f251231e = new EnumC62979e("DEG", 1);

    /* renamed from: f */
    public static final EnumC62979e f251232f = new EnumC62979e("FBC", 2);

    /* renamed from: g */
    public static final EnumC62979e f251233g = new EnumC62979e("PG", 3);

    /* renamed from: h */
    public static final EnumC62979e f251234h = new EnumC62979e("MARQUEE", 4);

    /* renamed from: i */
    public static final EnumC62979e f251235i = new EnumC62979e("VIDEO", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC62979e[] f251236j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f251237k;

    static {
        EnumC62979e[] enumC62979eArrM196015a = m196015a();
        f251236j = enumC62979eArrM196015a;
        f251237k = EnumEntriesKt.m123683a(enumC62979eArrM196015a);
    }

    public EnumC62979e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62979e[] m196015a() {
        return new EnumC62979e[]{f251230d, f251231e, f251232f, f251233g, f251234h, f251235i};
    }

    public static EnumC62979e valueOf(String str) {
        return (EnumC62979e) Enum.valueOf(EnumC62979e.class, str);
    }

    public static EnumC62979e[] values() {
        return (EnumC62979e[]) f251236j.clone();
    }
}
