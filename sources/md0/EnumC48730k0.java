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
/* compiled from: ActivityBannerType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/k0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.k0 */
/* loaded from: classes17.dex */
public final class EnumC48730k0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194036f;

    /* renamed from: g */
    public static final EnumC48730k0 f194037g = new EnumC48730k0("ALERT", 0, "ALERT");

    /* renamed from: h */
    public static final EnumC48730k0 f194038h = new EnumC48730k0("INFO", 1, "INFO");

    /* renamed from: i */
    public static final EnumC48730k0 f194039i = new EnumC48730k0(Constants.SHOP_WITH_POINTS, 2, Constants.SHOP_WITH_POINTS);

    /* renamed from: j */
    public static final EnumC48730k0 f194040j = new EnumC48730k0("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC48730k0[] f194041k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f194042l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActivityBannerType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/k0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/k0;", "b", "(Ljava/lang/String;)Lmd0/k0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.k0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152455a() {
            return EnumC48730k0.f194036f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC48730k0 m152456b(@NotNull String rawValue) {
            EnumC48730k0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC48730k0> it = EnumC48730k0.m152453i().iterator();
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
            EnumC48730k0 enumC48730k0 = next;
            return enumC48730k0 == null ? EnumC48730k0.f194040j : enumC48730k0;
        }

        public Companion() {
        }
    }

    static {
        EnumC48730k0[] enumC48730k0ArrM152451a = m152451a();
        f194041k = enumC48730k0ArrM152451a;
        f194042l = EnumEntriesKt.m123683a(enumC48730k0ArrM152451a);
        INSTANCE = new Companion(null);
        f194036f = new C46474g0("ActivityBannerType", C41063f.m123530q("ALERT", "INFO", Constants.SHOP_WITH_POINTS));
    }

    public EnumC48730k0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC48730k0[] m152451a() {
        return new EnumC48730k0[]{f194037g, f194038h, f194039i, f194040j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC48730k0> m152453i() {
        return f194042l;
    }

    public static EnumC48730k0 valueOf(String str) {
        return (EnumC48730k0) Enum.valueOf(EnumC48730k0.class, str);
    }

    public static EnumC48730k0[] values() {
        return (EnumC48730k0[]) f194041k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
