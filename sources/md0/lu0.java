package md0;

import com.expedia.cars.utils.FareFinderTestTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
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
/* compiled from: ExperimentalElements.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/lu0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class lu0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195253f;

    /* renamed from: g */
    public static final lu0 f195254g = new lu0("Card", 0, "Card");

    /* renamed from: h */
    public static final lu0 f195255h = new lu0("Carousel", 1, "Carousel");

    /* renamed from: i */
    @Deprecated
    public static final lu0 f195256i = new lu0("Clickable", 2, "Clickable");

    /* renamed from: j */
    public static final lu0 f195257j = new lu0(FareFinderTestTags.Container, 3, FareFinderTestTags.Container);

    /* renamed from: k */
    public static final lu0 f195258k = new lu0("Expando", 4, "Expando");

    /* renamed from: l */
    public static final lu0 f195259l = new lu0("Grid", 5, "Grid");

    /* renamed from: m */
    public static final lu0 f195260m = new lu0("InfoSection", 6, "InfoSection");

    /* renamed from: n */
    @Deprecated
    public static final lu0 f195261n = new lu0("IntersectionTracker", 7, "IntersectionTracker");

    /* renamed from: o */
    public static final lu0 f195262o = new lu0("Media", 8, "Media");

    /* renamed from: p */
    public static final lu0 f195263p = new lu0("Modal", 9, "Modal");

    /* renamed from: q */
    public static final lu0 f195264q = new lu0("Rating", 10, "Rating");

    /* renamed from: r */
    public static final lu0 f195265r = new lu0("Script", 11, "Script");

    /* renamed from: s */
    public static final lu0 f195266s = new lu0("Spacing", 12, "Spacing");

    /* renamed from: t */
    public static final lu0 f195267t = new lu0("Tabs", 13, "Tabs");

    /* renamed from: u */
    public static final lu0 f195268u = new lu0("TextIconTooltip", 14, "TextIconTooltip");

    /* renamed from: v */
    public static final lu0 f195269v = new lu0("UNKNOWN__", 15, "UNKNOWN__");

    /* renamed from: w */
    public static final /* synthetic */ lu0[] f195270w;

    /* renamed from: x */
    public static final /* synthetic */ EnumEntries f195271x;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ExperimentalElements.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/lu0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lu0;", "b", "(Ljava/lang/String;)Lmd0/lu0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lu0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153475a() {
            return lu0.f195253f;
        }

        @NotNull
        /* renamed from: b */
        public final lu0 m153476b(@NotNull String rawValue) {
            lu0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<lu0> it = lu0.m153473i().iterator();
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
            lu0 lu0Var = next;
            return lu0Var == null ? lu0.f195269v : lu0Var;
        }

        public Companion() {
        }
    }

    static {
        lu0[] lu0VarArrM153471a = m153471a();
        f195270w = lu0VarArrM153471a;
        f195271x = EnumEntriesKt.m123683a(lu0VarArrM153471a);
        INSTANCE = new Companion(null);
        f195253f = new C46474g0("ExperimentalElements", C41063f.m123530q("Card", "Carousel", "Clickable", FareFinderTestTags.Container, "Expando", "Grid", "InfoSection", "IntersectionTracker", "Media", "Modal", "Rating", "Script", "Spacing", "Tabs", "TextIconTooltip"));
    }

    public lu0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ lu0[] m153471a() {
        return new lu0[]{f195254g, f195255h, f195256i, f195257j, f195258k, f195259l, f195260m, f195261n, f195262o, f195263p, f195264q, f195265r, f195266s, f195267t, f195268u, f195269v};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<lu0> m153473i() {
        return f195271x;
    }

    public static lu0 valueOf(String str) {
        return (lu0) Enum.valueOf(lu0.class, str);
    }

    public static lu0[] values() {
        return (lu0[]) f195270w.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
