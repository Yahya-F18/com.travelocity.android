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
/* compiled from: ActivitySort.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/v4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.v4 */
/* loaded from: classes17.dex */
public final class EnumC51026v4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204534f;

    /* renamed from: g */
    public static final EnumC51026v4 f204535g = new EnumC51026v4("CAMPAIGN_DEALS", 0, "CAMPAIGN_DEALS");

    /* renamed from: h */
    public static final EnumC51026v4 f204536h = new EnumC51026v4("DISCOUNT", 1, "DISCOUNT");

    /* renamed from: i */
    public static final EnumC51026v4 f204537i = new EnumC51026v4("DISTANCE_FROM_HOTEL", 2, "DISTANCE_FROM_HOTEL");

    /* renamed from: j */
    public static final EnumC51026v4 f204538j = new EnumC51026v4("PRICE_HIGH_TO_LOW", 3, "PRICE_HIGH_TO_LOW");

    /* renamed from: k */
    public static final EnumC51026v4 f204539k = new EnumC51026v4("PRICE_LOW_TO_HIGH", 4, "PRICE_LOW_TO_HIGH");

    /* renamed from: l */
    public static final EnumC51026v4 f204540l = new EnumC51026v4("RECOMMENDED", 5, "RECOMMENDED");

    /* renamed from: m */
    public static final EnumC51026v4 f204541m = new EnumC51026v4("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ EnumC51026v4[] f204542n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f204543o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActivitySort.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/v4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/v4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/v4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.v4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC51026v4 m160990a(@NotNull String rawValue) {
            EnumC51026v4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51026v4> it = EnumC51026v4.m160988b().iterator();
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
            EnumC51026v4 enumC51026v4 = next;
            return enumC51026v4 == null ? EnumC51026v4.f204541m : enumC51026v4;
        }

        public Companion() {
        }
    }

    static {
        EnumC51026v4[] enumC51026v4ArrM160987a = m160987a();
        f204542n = enumC51026v4ArrM160987a;
        f204543o = EnumEntriesKt.m123683a(enumC51026v4ArrM160987a);
        INSTANCE = new Companion(null);
        f204534f = new C46474g0("ActivitySort", C41063f.m123530q("CAMPAIGN_DEALS", "DISCOUNT", "DISTANCE_FROM_HOTEL", "PRICE_HIGH_TO_LOW", "PRICE_LOW_TO_HIGH", "RECOMMENDED"));
    }

    public EnumC51026v4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51026v4[] m160987a() {
        return new EnumC51026v4[]{f204535g, f204536h, f204537i, f204538j, f204539k, f204540l, f204541m};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC51026v4> m160988b() {
        return f204543o;
    }

    public static EnumC51026v4 valueOf(String str) {
        return (EnumC51026v4) Enum.valueOf(EnumC51026v4.class, str);
    }

    public static EnumC51026v4[] values() {
        return (EnumC51026v4[]) f204542n.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
