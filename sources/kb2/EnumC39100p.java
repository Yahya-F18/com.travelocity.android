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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lkb2/p;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.p */
/* loaded from: classes19.dex */
public final class EnumC39100p {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC39100p f151618f = new EnumC39100p("NONSTOP", 0, "NONSTOP");

    /* renamed from: g */
    public static final EnumC39100p f151619g = new EnumC39100p("REFUNDABLE", 1, "REFUNDABLE");

    /* renamed from: h */
    public static final EnumC39100p f151620h = new EnumC39100p("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: i */
    public static final /* synthetic */ EnumC39100p[] f151621i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f151622j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkb2/p$a;", "", "<init>", "()V", "", "rawValue", "Lkb2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lkb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kb2.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC39100p m116801a(@NotNull String rawValue) {
            EnumC39100p enumC39100p;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC39100p[] enumC39100pArrValues = EnumC39100p.values();
            int length = enumC39100pArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC39100p = null;
                    break;
                }
                enumC39100p = enumC39100pArrValues[i14];
                if (Intrinsics.m123810e(enumC39100p.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC39100p == null ? EnumC39100p.f151620h : enumC39100p;
        }

        public Companion() {
        }
    }

    static {
        EnumC39100p[] enumC39100pArrM116799a = m116799a();
        f151621i = enumC39100pArrM116799a;
        f151622j = EnumEntriesKt.m123683a(enumC39100pArrM116799a);
        INSTANCE = new Companion(null);
    }

    public EnumC39100p(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39100p[] m116799a() {
        return new EnumC39100p[]{f151618f, f151619g, f151620h};
    }

    public static EnumC39100p valueOf(String str) {
        return (EnumC39100p) Enum.valueOf(EnumC39100p.class, str);
    }

    public static EnumC39100p[] values() {
        return (EnumC39100p[]) f151621i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
