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
/* compiled from: FlightsSeatCellTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/pa1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class pa1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197610f;

    /* renamed from: g */
    public static final pa1 f197611g = new pa1("HIGHLIGHTED", 0, "HIGHLIGHTED");

    /* renamed from: h */
    public static final pa1 f197612h = new pa1("STANDARD", 1, "STANDARD");

    /* renamed from: i */
    public static final pa1 f197613i = new pa1(Constants.AMENITY_STATE_DISABLED, 2, Constants.AMENITY_STATE_DISABLED);

    /* renamed from: j */
    public static final pa1 f197614j = new pa1("SELECTED", 3, "SELECTED");

    /* renamed from: k */
    public static final pa1 f197615k = new pa1("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ pa1[] f197616l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f197617m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsSeatCellTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/pa1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/pa1;", "b", "(Ljava/lang/String;)Lmd0/pa1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.pa1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155497a() {
            return pa1.f197610f;
        }

        @NotNull
        /* renamed from: b */
        public final pa1 m155498b(@NotNull String rawValue) {
            pa1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<pa1> it = pa1.m155495i().iterator();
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
            pa1 pa1Var = next;
            return pa1Var == null ? pa1.f197615k : pa1Var;
        }

        public Companion() {
        }
    }

    static {
        pa1[] pa1VarArrM155493a = m155493a();
        f197616l = pa1VarArrM155493a;
        f197617m = EnumEntriesKt.m123683a(pa1VarArrM155493a);
        INSTANCE = new Companion(null);
        f197610f = new C46474g0("FlightsSeatCellTheme", C41063f.m123530q("HIGHLIGHTED", "STANDARD", Constants.AMENITY_STATE_DISABLED, "SELECTED"));
    }

    public pa1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ pa1[] m155493a() {
        return new pa1[]{f197611g, f197612h, f197613i, f197614j, f197615k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<pa1> m155495i() {
        return f197617m;
    }

    public static pa1 valueOf(String str) {
        return (pa1) Enum.valueOf(pa1.class, str);
    }

    public static pa1[] values() {
        return (pa1[]) f197616l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
