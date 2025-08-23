package md0;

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
/* compiled from: BookingServicingDetailsStrategy.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/eq;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.eq */
/* loaded from: classes17.dex */
public final class EnumC47638eq {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190582f;

    /* renamed from: g */
    public static final EnumC47638eq f190583g = new EnumC47638eq("BOOKING_COLLAPSED_DETAILS", 0, "BOOKING_COLLAPSED_DETAILS");

    /* renamed from: h */
    public static final EnumC47638eq f190584h = new EnumC47638eq("BOOKING_DETAILS", 1, "BOOKING_DETAILS");

    /* renamed from: i */
    public static final EnumC47638eq f190585i = new EnumC47638eq("BOOKING_PRICE_DETAILS", 2, "BOOKING_PRICE_DETAILS");

    /* renamed from: j */
    public static final EnumC47638eq f190586j = new EnumC47638eq("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC47638eq[] f190587k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f190588l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingDetailsStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/eq$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/eq;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/eq;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.eq$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC47638eq m149544a(@NotNull String rawValue) {
            EnumC47638eq next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC47638eq> it = EnumC47638eq.m149542b().iterator();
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
            EnumC47638eq enumC47638eq = next;
            return enumC47638eq == null ? EnumC47638eq.f190586j : enumC47638eq;
        }

        public Companion() {
        }
    }

    static {
        EnumC47638eq[] enumC47638eqArrM149541a = m149541a();
        f190587k = enumC47638eqArrM149541a;
        f190588l = EnumEntriesKt.m123683a(enumC47638eqArrM149541a);
        INSTANCE = new Companion(null);
        f190582f = new C46474g0("BookingServicingDetailsStrategy", C41063f.m123530q("BOOKING_COLLAPSED_DETAILS", "BOOKING_DETAILS", "BOOKING_PRICE_DETAILS"));
    }

    public EnumC47638eq(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC47638eq[] m149541a() {
        return new EnumC47638eq[]{f190583g, f190584h, f190585i, f190586j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC47638eq> m149542b() {
        return f190588l;
    }

    public static EnumC47638eq valueOf(String str) {
        return (EnumC47638eq) Enum.valueOf(EnumC47638eq.class, str);
    }

    public static EnumC47638eq[] values() {
        return (EnumC47638eq[]) f190587k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
