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
/* compiled from: LoyaltyExperienceStrategy.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Lmd0/t52;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class t52 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201330f;

    /* renamed from: g */
    public static final t52 f201331g = new t52("HIDE_TRAVELER_INFO_AND_REWARDS_LINK", 0, "HIDE_TRAVELER_INFO_AND_REWARDS_LINK");

    /* renamed from: h */
    public static final t52 f201332h = new t52("SHOW_TRAVELER_INFO_AND_REWARDS_LINK", 1, "SHOW_TRAVELER_INFO_AND_REWARDS_LINK");

    /* renamed from: i */
    public static final t52 f201333i = new t52("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ t52[] f201334j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f201335k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LoyaltyExperienceStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/t52$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/t52;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/t52;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.t52$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final t52 m158409a(@NotNull String rawValue) {
            t52 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<t52> it = t52.m158407b().iterator();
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
            t52 t52Var = next;
            return t52Var == null ? t52.f201333i : t52Var;
        }

        public Companion() {
        }
    }

    static {
        t52[] t52VarArrM158406a = m158406a();
        f201334j = t52VarArrM158406a;
        f201335k = EnumEntriesKt.m123683a(t52VarArrM158406a);
        INSTANCE = new Companion(null);
        f201330f = new C46474g0("LoyaltyExperienceStrategy", C41063f.m123530q("HIDE_TRAVELER_INFO_AND_REWARDS_LINK", "SHOW_TRAVELER_INFO_AND_REWARDS_LINK"));
    }

    public t52(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ t52[] m158406a() {
        return new t52[]{f201331g, f201332h, f201333i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<t52> m158407b() {
        return f201335k;
    }

    public static t52 valueOf(String str) {
        return (t52) Enum.valueOf(t52.class, str);
    }

    public static t52[] values() {
        return (t52[]) f201334j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
