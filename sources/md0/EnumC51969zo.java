package md0;

import com.expedia.bookings.launch.referral.ShortJourneyConstants;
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
/* compiled from: BookingServicingCancelViews.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/zo;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.zo */
/* loaded from: classes17.dex */
public final class EnumC51969zo {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207758f;

    /* renamed from: g */
    public static final EnumC51969zo f207759g = new EnumC51969zo(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 0, ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION);

    /* renamed from: h */
    public static final EnumC51969zo f207760h = new EnumC51969zo("HEADS_UP", 1, "HEADS_UP");

    /* renamed from: i */
    public static final EnumC51969zo f207761i = new EnumC51969zo("REVIEW", 2, "REVIEW");

    /* renamed from: j */
    public static final EnumC51969zo f207762j = new EnumC51969zo("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC51969zo[] f207763k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f207764l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingCancelViews.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zo$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zo;", "b", "(Ljava/lang/String;)Lmd0/zo;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zo$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163497a() {
            return EnumC51969zo.f207758f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC51969zo m163498b(@NotNull String rawValue) {
            EnumC51969zo next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51969zo> it = EnumC51969zo.m163495i().iterator();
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
            EnumC51969zo enumC51969zo = next;
            return enumC51969zo == null ? EnumC51969zo.f207762j : enumC51969zo;
        }

        public Companion() {
        }
    }

    static {
        EnumC51969zo[] enumC51969zoArrM163493a = m163493a();
        f207763k = enumC51969zoArrM163493a;
        f207764l = EnumEntriesKt.m123683a(enumC51969zoArrM163493a);
        INSTANCE = new Companion(null);
        f207758f = new C46474g0("BookingServicingCancelViews", C41063f.m123530q(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, "HEADS_UP", "REVIEW"));
    }

    public EnumC51969zo(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51969zo[] m163493a() {
        return new EnumC51969zo[]{f207759g, f207760h, f207761i, f207762j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC51969zo> m163495i() {
        return f207764l;
    }

    public static EnumC51969zo valueOf(String str) {
        return (EnumC51969zo) Enum.valueOf(EnumC51969zo.class, str);
    }

    public static EnumC51969zo[] values() {
        return (EnumC51969zo[]) f207763k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
