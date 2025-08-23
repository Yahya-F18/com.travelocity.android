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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Leb2/g0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.g0 */
/* loaded from: classes19.dex */
public final class EnumC24442g0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC24442g0 f86963f = new EnumC24442g0("INFO", 0, "INFO");

    /* renamed from: g */
    public static final EnumC24442g0 f86964g = new EnumC24442g0("POSITIVE", 1, "POSITIVE");

    /* renamed from: h */
    public static final EnumC24442g0 f86965h = new EnumC24442g0("STANDARD", 2, "STANDARD");

    /* renamed from: i */
    public static final EnumC24442g0 f86966i = new EnumC24442g0("WARNING", 3, "WARNING");

    /* renamed from: j */
    public static final EnumC24442g0 f86967j = new EnumC24442g0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC24442g0[] f86968k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f86969l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: OpenDialogAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/g0$a;", "", "<init>", "()V", "", "rawValue", "Leb2/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Leb2/g0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eb2.g0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC24442g0 m72198a(@NotNull String rawValue) {
            EnumC24442g0 enumC24442g0;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            EnumC24442g0[] enumC24442g0ArrValues = EnumC24442g0.values();
            int length = enumC24442g0ArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC24442g0 = null;
                    break;
                }
                enumC24442g0 = enumC24442g0ArrValues[i14];
                if (Intrinsics.m123810e(enumC24442g0.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return enumC24442g0 == null ? EnumC24442g0.f86967j : enumC24442g0;
        }

        public Companion() {
        }
    }

    static {
        EnumC24442g0[] enumC24442g0ArrM72196a = m72196a();
        f86968k = enumC24442g0ArrM72196a;
        f86969l = EnumEntriesKt.m123683a(enumC24442g0ArrM72196a);
        INSTANCE = new Companion(null);
    }

    public EnumC24442g0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24442g0[] m72196a() {
        return new EnumC24442g0[]{f86963f, f86964g, f86965h, f86966i, f86967j};
    }

    public static EnumC24442g0 valueOf(String str) {
        return (EnumC24442g0) Enum.valueOf(EnumC24442g0.class, str);
    }

    public static EnumC24442g0[] values() {
        return (EnumC24442g0[]) f86968k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
