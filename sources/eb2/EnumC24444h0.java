package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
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
/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Leb2/h0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.h0 */
/* loaded from: classes19.dex */
public final class EnumC24444h0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC24444h0 f86972f = new EnumC24444h0(OneKeyLoyaltyFragment.DEFAULT, 0, "default");

    /* renamed from: g */
    public static final EnumC24444h0 f86973g = new EnumC24444h0("EMPHASIS", 1, "emphasis");

    /* renamed from: h */
    public static final EnumC24444h0 f86974h = new EnumC24444h0("NEGATIVE", 2, "negative");

    /* renamed from: i */
    public static final EnumC24444h0 f86975i = new EnumC24444h0("POSITIVE", 3, "positive");

    /* renamed from: j */
    public static final EnumC24444h0 f86976j = new EnumC24444h0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC24444h0[] f86977k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f86978l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: OpenDialogAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/h0$a;", "", "<init>", "()V", "", "rawValue", "Leb2/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Leb2/h0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eb2.h0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC24444h0 m72208a(@NotNull String rawValue) {
            EnumC24444h0 enumC24444h0;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC24444h0[] enumC24444h0ArrValues = EnumC24444h0.values();
            int length = enumC24444h0ArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC24444h0 = null;
                    break;
                }
                enumC24444h0 = enumC24444h0ArrValues[i14];
                if (Intrinsics.m123810e(enumC24444h0.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC24444h0 == null ? EnumC24444h0.f86976j : enumC24444h0;
        }

        public Companion() {
        }
    }

    static {
        EnumC24444h0[] enumC24444h0ArrM72206a = m72206a();
        f86977k = enumC24444h0ArrM72206a;
        f86978l = EnumEntriesKt.m123683a(enumC24444h0ArrM72206a);
        INSTANCE = new Companion(null);
    }

    public EnumC24444h0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24444h0[] m72206a() {
        return new EnumC24444h0[]{f86972f, f86973g, f86974h, f86975i, f86976j};
    }

    public static EnumC24444h0 valueOf(String str) {
        return (EnumC24444h0) Enum.valueOf(EnumC24444h0.class, str);
    }

    public static EnumC24444h0[] values() {
        return (EnumC24444h0[]) f86977k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
