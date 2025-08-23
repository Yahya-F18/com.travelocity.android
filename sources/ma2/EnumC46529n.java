package ma2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PostPurchaseConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lma2/n;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.n */
/* loaded from: classes19.dex */
public final class EnumC46529n {

    /* renamed from: d */
    public static final EnumC46529n f186624d = new EnumC46529n("Success", 0);

    /* renamed from: e */
    public static final EnumC46529n f186625e = new EnumC46529n("Loading", 1);

    /* renamed from: f */
    public static final EnumC46529n f186626f = new EnumC46529n("Error", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC46529n[] f186627g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f186628h;

    static {
        EnumC46529n[] enumC46529nArrM146553a = m146553a();
        f186627g = enumC46529nArrM146553a;
        f186628h = EnumEntriesKt.m123683a(enumC46529nArrM146553a);
    }

    public EnumC46529n(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46529n[] m146553a() {
        return new EnumC46529n[]{f186624d, f186625e, f186626f};
    }

    public static EnumC46529n valueOf(String str) {
        return (EnumC46529n) Enum.valueOf(EnumC46529n.class, str);
    }

    public static EnumC46529n[] values() {
        return (EnumC46529n[]) f186627g.clone();
    }
}
