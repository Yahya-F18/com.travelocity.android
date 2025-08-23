package w32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BaggageSteppedAncillaryAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lw32/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.k */
/* loaded from: classes19.dex */
public final class EnumC78819k {

    /* renamed from: d */
    public static final EnumC78819k f323453d = new EnumC78819k(Constants.AMENITY_STATE_DISABLED, 0);

    /* renamed from: e */
    public static final EnumC78819k f323454e = new EnumC78819k("ENABLED", 1);

    /* renamed from: f */
    public static final EnumC78819k f323455f = new EnumC78819k("CHECKED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC78819k[] f323456g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f323457h;

    static {
        EnumC78819k[] enumC78819kArrM247520a = m247520a();
        f323456g = enumC78819kArrM247520a;
        f323457h = EnumEntriesKt.m123683a(enumC78819kArrM247520a);
    }

    public EnumC78819k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78819k[] m247520a() {
        return new EnumC78819k[]{f323453d, f323454e, f323455f};
    }

    public static EnumC78819k valueOf(String str) {
        return (EnumC78819k) Enum.valueOf(EnumC78819k.class, str);
    }

    public static EnumC78819k[] values() {
        return (EnumC78819k[]) f323456g.clone();
    }
}
