package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: PropertySectionRef.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/g33;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class g33 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191456f;

    /* renamed from: g */
    @Deprecated
    public static final g33 f191457g = new g33("AVAILABILITY_CALENDAR_START_DATE", 0, "AVAILABILITY_CALENDAR_START_DATE");

    /* renamed from: h */
    @Deprecated
    public static final g33 f191458h = new g33("PRICE_DISPLAY_SERVICE_RESPONSE", 1, "PRICE_DISPLAY_SERVICE_RESPONSE");

    /* renamed from: i */
    @Deprecated
    public static final g33 f191459i = new g33("RECOMMENDED_OFFER", 2, "RECOMMENDED_OFFER");

    /* renamed from: j */
    @Deprecated
    public static final g33 f191460j = new g33("ROOMS_AND_RATES", 3, "ROOMS_AND_RATES");

    /* renamed from: k */
    public static final g33 f191461k = new g33("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ g33[] f191462l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f191463m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PropertySectionRef.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/g33$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/g33;", "b", "(Ljava/lang/String;)Lmd0/g33;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.g33$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150313a() {
            return g33.f191456f;
        }

        @NotNull
        /* renamed from: b */
        public final g33 m150314b(@NotNull String rawValue) {
            g33 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<g33> it = g33.m150311i().iterator();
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
            g33 g33Var = next;
            return g33Var == null ? g33.f191461k : g33Var;
        }

        public Companion() {
        }
    }

    static {
        g33[] g33VarArrM150309a = m150309a();
        f191462l = g33VarArrM150309a;
        f191463m = EnumEntriesKt.m123683a(g33VarArrM150309a);
        INSTANCE = new Companion(null);
        f191456f = new C46474g0("PropertySectionRef", C41063f.m123530q("AVAILABILITY_CALENDAR_START_DATE", "PRICE_DISPLAY_SERVICE_RESPONSE", "RECOMMENDED_OFFER", "ROOMS_AND_RATES"));
    }

    public g33(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ g33[] m150309a() {
        return new g33[]{f191457g, f191458h, f191459i, f191460j, f191461k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<g33> m150311i() {
        return f191463m;
    }

    public static g33 valueOf(String str) {
        return (g33) Enum.valueOf(g33.class, str);
    }

    public static g33[] values() {
        return (g33[]) f191462l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
