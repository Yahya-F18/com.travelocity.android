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
/* compiled from: TripsResponseStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/xz3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xz3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206462f;

    /* renamed from: g */
    public static final xz3 f206463g = new xz3("FAIL", 0, "FAIL");

    /* renamed from: h */
    public static final xz3 f206464h = new xz3(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS);

    /* renamed from: i */
    public static final xz3 f206465i = new xz3("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ xz3[] f206466j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f206467k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsResponseStatus.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xz3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xz3;", "b", "(Ljava/lang/String;)Lmd0/xz3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xz3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162577a() {
            return xz3.f206462f;
        }

        @NotNull
        /* renamed from: b */
        public final xz3 m162578b(@NotNull String rawValue) {
            xz3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xz3> it = xz3.m162575i().iterator();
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
            xz3 xz3Var = next;
            return xz3Var == null ? xz3.f206465i : xz3Var;
        }

        public Companion() {
        }
    }

    static {
        xz3[] xz3VarArrM162573a = m162573a();
        f206466j = xz3VarArrM162573a;
        f206467k = EnumEntriesKt.m123683a(xz3VarArrM162573a);
        INSTANCE = new Companion(null);
        f206462f = new C46474g0("TripsResponseStatus", C41063f.m123530q("FAIL", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS));
    }

    public xz3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xz3[] m162573a() {
        return new xz3[]{f206463g, f206464h, f206465i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xz3> m162575i() {
        return f206467k;
    }

    public static xz3 valueOf(String str) {
        return (xz3) Enum.valueOf(xz3.class, str);
    }

    public static xz3[] values() {
        return (xz3[]) f206466j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
