package no2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ScreenMode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lno2/h0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: no2.h0 */
/* loaded from: classes2.dex */
public final class EnumC55768h0 {

    /* renamed from: d */
    public static final EnumC55768h0 f221048d = new EnumC55768h0("MAIN", 0);

    /* renamed from: e */
    public static final EnumC55768h0 f221049e = new EnumC55768h0("LOCATION_DESTINATION", 1);

    /* renamed from: f */
    public static final EnumC55768h0 f221050f = new EnumC55768h0("DATE_SELECTOR", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC55768h0[] f221051g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f221052h;

    static {
        EnumC55768h0[] enumC55768h0ArrM173978a = m173978a();
        f221051g = enumC55768h0ArrM173978a;
        f221052h = EnumEntriesKt.m123683a(enumC55768h0ArrM173978a);
    }

    public EnumC55768h0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55768h0[] m173978a() {
        return new EnumC55768h0[]{f221048d, f221049e, f221050f};
    }

    public static EnumC55768h0 valueOf(String str) {
        return (EnumC55768h0) Enum.valueOf(EnumC55768h0.class, str);
    }

    public static EnumC55768h0[] values() {
        return (EnumC55768h0[]) f221051g.clone();
    }
}
