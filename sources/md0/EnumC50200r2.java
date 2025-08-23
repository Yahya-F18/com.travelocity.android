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
/* compiled from: ActivityMessageType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/r2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.r2 */
/* loaded from: classes17.dex */
public final class EnumC50200r2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198877f;

    /* renamed from: g */
    public static final EnumC50200r2 f198878g = new EnumC50200r2("ADDON", 0, "ADDON");

    /* renamed from: h */
    public static final EnumC50200r2 f198879h = new EnumC50200r2("EARN_2X_REWARD_POINTS", 1, "EARN_2X_REWARD_POINTS");

    /* renamed from: i */
    public static final EnumC50200r2 f198880i = new EnumC50200r2("GIFTING_LX_BANNER", 2, "GIFTING_LX_BANNER");

    /* renamed from: j */
    public static final EnumC50200r2 f198881j = new EnumC50200r2("LOGIN", 3, "LOGIN");

    /* renamed from: k */
    public static final EnumC50200r2 f198882k = new EnumC50200r2("SOURCED_CAMPAIGN", 4, "SOURCED_CAMPAIGN");

    /* renamed from: l */
    public static final EnumC50200r2 f198883l = new EnumC50200r2("SUMMER_CAMPAIGN_PRIMARY", 5, "SUMMER_CAMPAIGN_PRIMARY");

    /* renamed from: m */
    public static final EnumC50200r2 f198884m = new EnumC50200r2("SUMMER_CAMPAIGN_SECONDARY", 6, "SUMMER_CAMPAIGN_SECONDARY");

    /* renamed from: n */
    public static final EnumC50200r2 f198885n = new EnumC50200r2("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ EnumC50200r2[] f198886o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f198887p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActivityMessageType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/r2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/r2;", "b", "(Ljava/lang/String;)Lmd0/r2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.r2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156546a() {
            return EnumC50200r2.f198877f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50200r2 m156547b(@NotNull String rawValue) {
            EnumC50200r2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50200r2> it = EnumC50200r2.m156544i().iterator();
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
            EnumC50200r2 enumC50200r2 = next;
            return enumC50200r2 == null ? EnumC50200r2.f198885n : enumC50200r2;
        }

        public Companion() {
        }
    }

    static {
        EnumC50200r2[] enumC50200r2ArrM156542a = m156542a();
        f198886o = enumC50200r2ArrM156542a;
        f198887p = EnumEntriesKt.m123683a(enumC50200r2ArrM156542a);
        INSTANCE = new Companion(null);
        f198877f = new C46474g0("ActivityMessageType", C41063f.m123530q("ADDON", "EARN_2X_REWARD_POINTS", "GIFTING_LX_BANNER", "LOGIN", "SOURCED_CAMPAIGN", "SUMMER_CAMPAIGN_PRIMARY", "SUMMER_CAMPAIGN_SECONDARY"));
    }

    public EnumC50200r2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50200r2[] m156542a() {
        return new EnumC50200r2[]{f198878g, f198879h, f198880i, f198881j, f198882k, f198883l, f198884m, f198885n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50200r2> m156544i() {
        return f198887p;
    }

    public static EnumC50200r2 valueOf(String str) {
        return (EnumC50200r2) Enum.valueOf(EnumC50200r2.class, str);
    }

    public static EnumC50200r2[] values() {
        return (EnumC50200r2[]) f198886o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
