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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0013\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lkb2/a;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.a */
/* loaded from: classes19.dex */
public final class EnumC39042a {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC39042a f151397f = new EnumC39042a("UNSPECIFIED", 0, "UNSPECIFIED");

    /* renamed from: g */
    public static final EnumC39042a f151398g = new EnumC39042a("AIRPORT", 1, "AIRPORT");

    /* renamed from: h */
    public static final EnumC39042a f151399h = new EnumC39042a("METROCODE", 2, "METROCODE");

    /* renamed from: i */
    public static final EnumC39042a f151400i = new EnumC39042a("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC39042a[] f151401j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f151402k;

    /* renamed from: d, reason: from kotlin metadata */
    public final String rawValue;

    /* compiled from: FlightSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkb2/a$a;", "", "<init>", "()V", "", "rawValue", "Lkb2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lkb2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kb2.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC39042a m116582a(String rawValue) {
            for (EnumC39042a enumC39042a : EnumC39042a.values()) {
                if (Intrinsics.m123810e(enumC39042a.getRawValue(), rawValue)) {
                    return enumC39042a;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    static {
        EnumC39042a[] enumC39042aArrM116580a = m116580a();
        f151401j = enumC39042aArrM116580a;
        f151402k = EnumEntriesKt.m123683a(enumC39042aArrM116580a);
        INSTANCE = new Companion(null);
    }

    public EnumC39042a(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39042a[] m116580a() {
        return new EnumC39042a[]{f151397f, f151398g, f151399h, f151400i};
    }

    public static EnumC39042a valueOf(String str) {
        return (EnumC39042a) Enum.valueOf(EnumC39042a.class, str);
    }

    public static EnumC39042a[] values() {
        return (EnumC39042a[]) f151401j.clone();
    }

    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
