package c42;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SeatDetailsModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lc42/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c42.j */
/* loaded from: classes19.dex */
public final class EnumC7510j {

    /* renamed from: d */
    public static final EnumC7510j f38775d = new EnumC7510j("SEAT_SELECTION_ERROR", 0);

    /* renamed from: e */
    public static final EnumC7510j f38776e = new EnumC7510j("SEAT_DESELECTION_ERROR", 1);

    /* renamed from: f */
    public static final EnumC7510j f38777f = new EnumC7510j("CABIN_MESSAGES", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC7510j[] f38778g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f38779h;

    static {
        EnumC7510j[] enumC7510jArrM31452a = m31452a();
        f38778g = enumC7510jArrM31452a;
        f38779h = EnumEntriesKt.m123683a(enumC7510jArrM31452a);
    }

    public EnumC7510j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7510j[] m31452a() {
        return new EnumC7510j[]{f38775d, f38776e, f38777f};
    }

    public static EnumC7510j valueOf(String str) {
        return (EnumC7510j) Enum.valueOf(EnumC7510j.class, str);
    }

    public static EnumC7510j[] values() {
        return (EnumC7510j[]) f38778g.clone();
    }
}
