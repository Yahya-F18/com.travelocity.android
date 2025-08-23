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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lkb2/t;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.t */
/* loaded from: classes19.dex */
public final class EnumC39112t {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC39112t f151679f = new EnumC39112t("ONE_WAY", 0, "ONE_WAY");

    /* renamed from: g */
    public static final EnumC39112t f151680g = new EnumC39112t("ROUND_TRIP", 1, "ROUND_TRIP");

    /* renamed from: h */
    public static final EnumC39112t f151681h = new EnumC39112t("MULTI_DESTINATION", 2, "MULTI_DESTINATION");

    /* renamed from: i */
    public static final EnumC39112t f151682i = new EnumC39112t("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC39112t[] f151683j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f151684k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkb2/t$a;", "", "<init>", "()V", "", "rawValue", "Lkb2/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lkb2/t;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kb2.t$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC39112t m116863a(@NotNull String rawValue) {
            EnumC39112t enumC39112t;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC39112t[] enumC39112tArrValues = EnumC39112t.values();
            int length = enumC39112tArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC39112t = null;
                    break;
                }
                enumC39112t = enumC39112tArrValues[i14];
                if (Intrinsics.m123810e(enumC39112t.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC39112t == null ? EnumC39112t.f151682i : enumC39112t;
        }

        public Companion() {
        }
    }

    static {
        EnumC39112t[] enumC39112tArrM116861a = m116861a();
        f151683j = enumC39112tArrM116861a;
        f151684k = EnumEntriesKt.m123683a(enumC39112tArrM116861a);
        INSTANCE = new Companion(null);
    }

    public EnumC39112t(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39112t[] m116861a() {
        return new EnumC39112t[]{f151679f, f151680g, f151681h, f151682i};
    }

    public static EnumC39112t valueOf(String str) {
        return (EnumC39112t) Enum.valueOf(EnumC39112t.class, str);
    }

    public static EnumC39112t[] values() {
        return (EnumC39112t[]) f151683j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
