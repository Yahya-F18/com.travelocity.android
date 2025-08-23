package c32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightsComponentsKey.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lc32/c;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c32.c */
/* loaded from: classes19.dex */
public final class EnumC7468c {

    /* renamed from: e */
    public static final EnumC7468c f38592e = new EnumC7468c("FLIGHTS_JOURNEY_SUMMARY", 0, "flight_journey_summary");

    /* renamed from: f */
    public static final EnumC7468c f38593f = new EnumC7468c("FLIGHTS_ONE_CLICK_FARE_UPGRADE", 1, "flight_one_click_fare_upgrade");

    /* renamed from: g */
    public static final EnumC7468c f38594g = new EnumC7468c("FLIGHTS_PRICE_SUMMARY", 2, "flight_price_summary");

    /* renamed from: h */
    public static final EnumC7468c f38595h = new EnumC7468c("FLIGHTS_FLEX_SEARCH", 3, "FlightFlexSearch");

    /* renamed from: i */
    public static final EnumC7468c f38596i = new EnumC7468c("FLIGHTS_INFOSITE", 4, "flights_infosite");

    /* renamed from: j */
    public static final EnumC7468c f38597j = new EnumC7468c("FLIGHTS_RATE_DETAILS_LOADED", 5, "flight_rate_details_loaded");

    /* renamed from: k */
    public static final /* synthetic */ EnumC7468c[] f38598k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f38599l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC7468c[] enumC7468cArrM31342a = m31342a();
        f38598k = enumC7468cArrM31342a;
        f38599l = EnumEntriesKt.m123683a(enumC7468cArrM31342a);
    }

    public EnumC7468c(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7468c[] m31342a() {
        return new EnumC7468c[]{f38592e, f38593f, f38594g, f38595h, f38596i, f38597j};
    }

    public static EnumC7468c valueOf(String str) {
        return (EnumC7468c) Enum.valueOf(EnumC7468c.class, str);
    }

    public static EnumC7468c[] values() {
        return (EnumC7468c[]) f38598k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
