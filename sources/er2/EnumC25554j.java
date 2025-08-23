package er2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AttachMarketingCoachMark.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Ler2/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er2.j */
/* loaded from: classes2.dex */
public final class EnumC25554j {

    /* renamed from: d */
    public static final EnumC25554j f92202d = new EnumC25554j("TOP_LEFT", 0);

    /* renamed from: e */
    public static final EnumC25554j f92203e = new EnumC25554j("TOP_RIGHT", 1);

    /* renamed from: f */
    public static final EnumC25554j f92204f = new EnumC25554j("BOTTOM_LEFT", 2);

    /* renamed from: g */
    public static final EnumC25554j f92205g = new EnumC25554j("BOTTOM_RIGHT", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC25554j[] f92206h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f92207i;

    static {
        EnumC25554j[] enumC25554jArrM75832a = m75832a();
        f92206h = enumC25554jArrM75832a;
        f92207i = EnumEntriesKt.m123683a(enumC25554jArrM75832a);
    }

    public EnumC25554j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC25554j[] m75832a() {
        return new EnumC25554j[]{f92202d, f92203e, f92204f, f92205g};
    }

    public static EnumC25554j valueOf(String str) {
        return (EnumC25554j) Enum.valueOf(EnumC25554j.class, str);
    }

    public static EnumC25554j[] values() {
        return (EnumC25554j[]) f92206h.clone();
    }
}
