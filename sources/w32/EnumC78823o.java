package w32;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BaggageSteppedAncillaryAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lw32/o;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.o */
/* loaded from: classes19.dex */
public final class EnumC78823o {

    /* renamed from: d */
    public static final EnumC78823o f323475d = new EnumC78823o(Constants.AMENITY_STATE_DISABLED, 0);

    /* renamed from: e */
    public static final EnumC78823o f323476e = new EnumC78823o("ENABLED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC78823o[] f323477f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f323478g;

    static {
        EnumC78823o[] enumC78823oArrM247537a = m247537a();
        f323477f = enumC78823oArrM247537a;
        f323478g = EnumEntriesKt.m123683a(enumC78823oArrM247537a);
    }

    public EnumC78823o(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78823o[] m247537a() {
        return new EnumC78823o[]{f323475d, f323476e};
    }

    public static EnumC78823o valueOf(String str) {
        return (EnumC78823o) Enum.valueOf(EnumC78823o.class, str);
    }

    public static EnumC78823o[] values() {
        return (EnumC78823o[]) f323477f.clone();
    }
}
