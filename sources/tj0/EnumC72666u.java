package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RumTrackable.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ltj0/u;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.u */
/* loaded from: classes17.dex */
public final class EnumC72666u {

    /* renamed from: d */
    public static final EnumC72666u f293443d = new EnumC72666u("SCROLL", 0);

    /* renamed from: e */
    public static final EnumC72666u f293444e = new EnumC72666u("SWIPE", 1);

    /* renamed from: f */
    public static final EnumC72666u f293445f = new EnumC72666u("CUSTOM", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC72666u[] f293446g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f293447h;

    static {
        EnumC72666u[] enumC72666uArrM228913a = m228913a();
        f293446g = enumC72666uArrM228913a;
        f293447h = EnumEntriesKt.m123683a(enumC72666uArrM228913a);
    }

    public EnumC72666u(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72666u[] m228913a() {
        return new EnumC72666u[]{f293443d, f293444e, f293445f};
    }

    public static EnumC72666u valueOf(String str) {
        return (EnumC72666u) Enum.valueOf(EnumC72666u.class, str);
    }

    public static EnumC72666u[] values() {
        return (EnumC72666u[]) f293446g.clone();
    }
}
