package md0;

import com.expedia.bookings.utils.Constants;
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
/* compiled from: ActivityDetailViewOptions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/f1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.f1 */
/* loaded from: classes17.dex */
public final class EnumC47699f1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190763f;

    /* renamed from: g */
    public static final EnumC47699f1 f190764g = new EnumC47699f1("NON_CONSOLIDATED_OFFERS", 0, "NON_CONSOLIDATED_OFFERS");

    /* renamed from: h */
    public static final EnumC47699f1 f190765h = new EnumC47699f1(Constants.SHOP_WITH_POINTS, 1, Constants.SHOP_WITH_POINTS);

    /* renamed from: i */
    public static final EnumC47699f1 f190766i = new EnumC47699f1("THIRD_PARTY_REVIEWS", 2, "THIRD_PARTY_REVIEWS");

    /* renamed from: j */
    public static final EnumC47699f1 f190767j = new EnumC47699f1("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC47699f1[] f190768k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f190769l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActivityDetailViewOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/f1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/f1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.f1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC47699f1 m149715a(@NotNull String rawValue) {
            EnumC47699f1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC47699f1> it = EnumC47699f1.m149713b().iterator();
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
            EnumC47699f1 enumC47699f1 = next;
            return enumC47699f1 == null ? EnumC47699f1.f190767j : enumC47699f1;
        }

        public Companion() {
        }
    }

    static {
        EnumC47699f1[] enumC47699f1ArrM149712a = m149712a();
        f190768k = enumC47699f1ArrM149712a;
        f190769l = EnumEntriesKt.m123683a(enumC47699f1ArrM149712a);
        INSTANCE = new Companion(null);
        f190763f = new C46474g0("ActivityDetailViewOptions", C41063f.m123530q("NON_CONSOLIDATED_OFFERS", Constants.SHOP_WITH_POINTS, "THIRD_PARTY_REVIEWS"));
    }

    public EnumC47699f1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC47699f1[] m149712a() {
        return new EnumC47699f1[]{f190764g, f190765h, f190766i, f190767j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC47699f1> m149713b() {
        return f190769l;
    }

    public static EnumC47699f1 valueOf(String str) {
        return (EnumC47699f1) Enum.valueOf(EnumC47699f1.class, str);
    }

    public static EnumC47699f1[] values() {
        return (EnumC47699f1[]) f190768k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
