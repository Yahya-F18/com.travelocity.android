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
/* compiled from: FlightSelectableAncillaryOptionValuesType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/bz0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class bz0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188884f;

    /* renamed from: g */
    public static final bz0 f188885g = new bz0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: h */
    public static final bz0 f188886h = new bz0("VALID", 1, "VALID");

    /* renamed from: i */
    public static final bz0 f188887i = new bz0("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ bz0[] f188888j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f188889k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightSelectableAncillaryOptionValuesType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/bz0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/bz0;", "b", "(Ljava/lang/String;)Lmd0/bz0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.bz0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148051a() {
            return bz0.f188884f;
        }

        @NotNull
        /* renamed from: b */
        public final bz0 m148052b(@NotNull String rawValue) {
            bz0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<bz0> it = bz0.m148049i().iterator();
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
            bz0 bz0Var = next;
            return bz0Var == null ? bz0.f188887i : bz0Var;
        }

        public Companion() {
        }
    }

    static {
        bz0[] bz0VarArrM148047a = m148047a();
        f188888j = bz0VarArrM148047a;
        f188889k = EnumEntriesKt.m123683a(bz0VarArrM148047a);
        INSTANCE = new Companion(null);
        f188884f = new C46474g0("FlightSelectableAncillaryOptionValuesType", C41063f.m123530q(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "VALID"));
    }

    public bz0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ bz0[] m148047a() {
        return new bz0[]{f188885g, f188886h, f188887i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<bz0> m148049i() {
        return f188889k;
    }

    public static bz0 valueOf(String str) {
        return (bz0) Enum.valueOf(bz0.class, str);
    }

    public static bz0[] values() {
        return (bz0[]) f188888j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
