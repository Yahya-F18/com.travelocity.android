package eb2;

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
/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Leb2/f0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.f0 */
/* loaded from: classes19.dex */
public final class EnumC24440f0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC24440f0 f86951f = new EnumC24440f0("EXTRA_SMALL", 0, "EXTRA_SMALL");

    /* renamed from: g */
    public static final EnumC24440f0 f86952g = new EnumC24440f0("LARGE", 1, "LARGE");

    /* renamed from: h */
    public static final EnumC24440f0 f86953h = new EnumC24440f0("MEDIUM", 2, "MEDIUM");

    /* renamed from: i */
    public static final EnumC24440f0 f86954i = new EnumC24440f0("SMALL", 3, "SMALL");

    /* renamed from: j */
    public static final EnumC24440f0 f86955j = new EnumC24440f0("XLARGE", 4, "XLARGE");

    /* renamed from: k */
    public static final EnumC24440f0 f86956k = new EnumC24440f0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC24440f0[] f86957l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f86958m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: OpenDialogAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/f0$a;", "", "<init>", "()V", "", "rawValue", "Leb2/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Leb2/f0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eb2.f0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC24440f0 m72195a(@NotNull String rawValue) {
            EnumC24440f0 enumC24440f0;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC24440f0[] enumC24440f0ArrValues = EnumC24440f0.values();
            int length = enumC24440f0ArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC24440f0 = null;
                    break;
                }
                enumC24440f0 = enumC24440f0ArrValues[i14];
                if (Intrinsics.m123810e(enumC24440f0.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC24440f0 == null ? EnumC24440f0.f86956k : enumC24440f0;
        }

        public Companion() {
        }
    }

    static {
        EnumC24440f0[] enumC24440f0ArrM72193a = m72193a();
        f86957l = enumC24440f0ArrM72193a;
        f86958m = EnumEntriesKt.m123683a(enumC24440f0ArrM72193a);
        INSTANCE = new Companion(null);
    }

    public EnumC24440f0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24440f0[] m72193a() {
        return new EnumC24440f0[]{f86951f, f86952g, f86953h, f86954i, f86955j, f86956k};
    }

    public static EnumC24440f0 valueOf(String str) {
        return (EnumC24440f0) Enum.valueOf(EnumC24440f0.class, str);
    }

    public static EnumC24440f0[] values() {
        return (EnumC24440f0[]) f86957l.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
