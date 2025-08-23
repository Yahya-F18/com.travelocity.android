package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AffiliatesCuratedTripItineraryItemType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/ka;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ka */
/* loaded from: classes17.dex */
public final class EnumC48792ka {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194210f;

    /* renamed from: g */
    public static final EnumC48792ka f194211g = new EnumC48792ka("ACTIVITY", 0, "ACTIVITY");

    /* renamed from: h */
    public static final EnumC48792ka f194212h = new EnumC48792ka(Constants.LODGING_LOB_SURVEY, 1, Constants.LODGING_LOB_SURVEY);

    /* renamed from: i */
    public static final EnumC48792ka f194213i = new EnumC48792ka("POI", 2, "POI");

    /* renamed from: j */
    public static final EnumC48792ka f194214j = new EnumC48792ka("RESTAURANT", 3, "RESTAURANT");

    /* renamed from: k */
    public static final EnumC48792ka f194215k = new EnumC48792ka("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC48792ka[] f194216l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f194217m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AffiliatesCuratedTripItineraryItemType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ka$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ka;", "b", "(Ljava/lang/String;)Lmd0/ka;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ka$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152612a() {
            return EnumC48792ka.f194210f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC48792ka m152613b(@NotNull String rawValue) {
            EnumC48792ka next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC48792ka> it = EnumC48792ka.m152610i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            EnumC48792ka enumC48792ka = next;
            return enumC48792ka == null ? EnumC48792ka.f194215k : enumC48792ka;
        }

        public Companion() {
        }
    }

    static {
        EnumC48792ka[] enumC48792kaArrM152608a = m152608a();
        f194216l = enumC48792kaArrM152608a;
        f194217m = EnumEntriesKt.m123683a(enumC48792kaArrM152608a);
        INSTANCE = new Companion(null);
        f194210f = new C46474g0("AffiliatesCuratedTripItineraryItemType", C41063f.m123530q("ACTIVITY", Constants.LODGING_LOB_SURVEY, "POI", "RESTAURANT"));
    }

    public EnumC48792ka(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC48792ka[] m152608a() {
        return new EnumC48792ka[]{f194211g, f194212h, f194213i, f194214j, f194215k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC48792ka> m152610i() {
        return f194217m;
    }

    public static EnumC48792ka valueOf(String str) {
        return (EnumC48792ka) Enum.valueOf(EnumC48792ka.class, str);
    }

    public static EnumC48792ka[] values() {
        return (EnumC48792ka[]) f194216l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
