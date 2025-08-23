package md0;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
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
/* compiled from: FlightsAncillaryType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/p01;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class p01 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197413f;

    /* renamed from: g */
    public static final p01 f197414g = new p01("BAGS", 0, "BAGS");

    /* renamed from: h */
    public static final p01 f197415h = new p01("BAGS_V2", 1, "BAGS_V2");

    /* renamed from: i */
    public static final p01 f197416i = new p01(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: j */
    public static final p01 f197417j = new p01("SEATS", 3, "SEATS");

    /* renamed from: k */
    public static final p01 f197418k = new p01("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ p01[] f197419l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f197420m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsAncillaryType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/p01$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/p01;", "b", "(Ljava/lang/String;)Lmd0/p01;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.p01$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155337a() {
            return p01.f197413f;
        }

        @NotNull
        /* renamed from: b */
        public final p01 m155338b(@NotNull String rawValue) {
            p01 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<p01> it = p01.m155335i().iterator();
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
            p01 p01Var = next;
            return p01Var == null ? p01.f197418k : p01Var;
        }

        public Companion() {
        }
    }

    static {
        p01[] p01VarArrM155333a = m155333a();
        f197419l = p01VarArrM155333a;
        f197420m = EnumEntriesKt.m123683a(p01VarArrM155333a);
        INSTANCE = new Companion(null);
        f197413f = new C46474g0("FlightsAncillaryType", C41063f.m123530q("BAGS", "BAGS_V2", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "SEATS"));
    }

    public p01(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ p01[] m155333a() {
        return new p01[]{f197414g, f197415h, f197416i, f197417j, f197418k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<p01> m155335i() {
        return f197420m;
    }

    public static p01 valueOf(String str) {
        return (p01) Enum.valueOf(p01.class, str);
    }

    public static p01[] values() {
        return (p01[]) f197419l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
