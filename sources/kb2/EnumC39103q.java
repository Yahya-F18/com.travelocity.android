package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lkb2/q;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.q */
/* loaded from: classes19.dex */
public final class EnumC39103q {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC39103q f151630f = new EnumC39103q(Constants.DEFAULT_CABIN_CLASS, 0, Constants.DEFAULT_CABIN_CLASS);

    /* renamed from: g */
    public static final EnumC39103q f151631g = new EnumC39103q("PREMIUM_ECONOMY", 1, "PREMIUM_ECONOMY");

    /* renamed from: h */
    public static final EnumC39103q f151632h = new EnumC39103q("BUSINESS", 2, "BUSINESS");

    /* renamed from: i */
    public static final EnumC39103q f151633i = new EnumC39103q("FIRST", 3, "FIRST");

    /* renamed from: j */
    public static final EnumC39103q f151634j = new EnumC39103q("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC39103q[] f151635k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f151636l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkb2/q$a;", "", "<init>", "()V", "", "rawValue", "Lkb2/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lkb2/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kb2.q$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC39103q m116806a(@NotNull String rawValue) {
            EnumC39103q enumC39103q;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC39103q[] enumC39103qArrValues = EnumC39103q.values();
            int length = enumC39103qArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC39103q = null;
                    break;
                }
                enumC39103q = enumC39103qArrValues[i14];
                if (Intrinsics.m123810e(enumC39103q.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC39103q == null ? EnumC39103q.f151634j : enumC39103q;
        }

        public Companion() {
        }
    }

    static {
        EnumC39103q[] enumC39103qArrM116804a = m116804a();
        f151635k = enumC39103qArrM116804a;
        f151636l = EnumEntriesKt.m123683a(enumC39103qArrM116804a);
        INSTANCE = new Companion(null);
    }

    public EnumC39103q(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39103q[] m116804a() {
        return new EnumC39103q[]{f151630f, f151631g, f151632h, f151633i, f151634j};
    }

    public static EnumC39103q valueOf(String str) {
        return (EnumC39103q) Enum.valueOf(EnumC39103q.class, str);
    }

    public static EnumC39103q[] values() {
        return (EnumC39103q[]) f151635k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
