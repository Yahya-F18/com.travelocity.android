package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lkb2/g0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.g0 */
/* loaded from: classes19.dex */
public final class EnumC39067g0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC39067g0 f151480f = new EnumC39067g0("ADULT", 0, "ADULT");

    /* renamed from: g */
    public static final EnumC39067g0 f151481g = new EnumC39067g0("CHILD", 1, "CHILD");

    /* renamed from: h */
    public static final EnumC39067g0 f151482h = new EnumC39067g0("INFANT_IN_LAP", 2, "INFANT_IN_LAP");

    /* renamed from: i */
    public static final EnumC39067g0 f151483i = new EnumC39067g0("INFANT_IN_SEAT", 3, "INFANT_IN_SEAT");

    /* renamed from: j */
    public static final EnumC39067g0 f151484j = new EnumC39067g0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC39067g0[] f151485k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f151486l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkb2/g0$a;", "", "<init>", "()V", "", "rawValue", "Lkb2/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lkb2/g0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kb2.g0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC39067g0 m116657a(@NotNull String rawValue) {
            EnumC39067g0 enumC39067g0;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC39067g0[] enumC39067g0ArrValues = EnumC39067g0.values();
            int length = enumC39067g0ArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC39067g0 = null;
                    break;
                }
                enumC39067g0 = enumC39067g0ArrValues[i14];
                if (Intrinsics.m123810e(enumC39067g0.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC39067g0 == null ? EnumC39067g0.f151484j : enumC39067g0;
        }

        public Companion() {
        }
    }

    static {
        EnumC39067g0[] enumC39067g0ArrM116655a = m116655a();
        f151485k = enumC39067g0ArrM116655a;
        f151486l = EnumEntriesKt.m123683a(enumC39067g0ArrM116655a);
        INSTANCE = new Companion(null);
    }

    public EnumC39067g0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39067g0[] m116655a() {
        return new EnumC39067g0[]{f151480f, f151481g, f151482h, f151483i, f151484j};
    }

    public static EnumC39067g0 valueOf(String str) {
        return (EnumC39067g0) Enum.valueOf(EnumC39067g0.class, str);
    }

    public static EnumC39067g0[] values() {
        return (EnumC39067g0[]) f151485k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
