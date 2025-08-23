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
/* compiled from: TripsSearchBookingView.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/a14;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class a14 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187571f;

    /* renamed from: g */
    public static final a14 f187572g = new a14("SEARCH_BY_ITINERARY_NUMBER", 0, "SEARCH_BY_ITINERARY_NUMBER");

    /* renamed from: h */
    public static final a14 f187573h = new a14("SEARCH_BY_ITINERARY_NUMBER_AND_EMAIL", 1, "SEARCH_BY_ITINERARY_NUMBER_AND_EMAIL");

    /* renamed from: i */
    public static final a14 f187574i = new a14("SEARCH_RESULT", 2, "SEARCH_RESULT");

    /* renamed from: j */
    public static final a14 f187575j = new a14("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ a14[] f187576k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f187577l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsSearchBookingView.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/a14$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/a14;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/a14;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.a14$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final a14 m147027a(@NotNull String rawValue) {
            a14 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<a14> it = a14.m147025b().iterator();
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
            a14 a14Var = next;
            return a14Var == null ? a14.f187575j : a14Var;
        }

        public Companion() {
        }
    }

    static {
        a14[] a14VarArrM147024a = m147024a();
        f187576k = a14VarArrM147024a;
        f187577l = EnumEntriesKt.m123683a(a14VarArrM147024a);
        INSTANCE = new Companion(null);
        f187571f = new C46474g0("TripsSearchBookingView", C41063f.m123530q("SEARCH_BY_ITINERARY_NUMBER", "SEARCH_BY_ITINERARY_NUMBER_AND_EMAIL", "SEARCH_RESULT"));
    }

    public a14(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ a14[] m147024a() {
        return new a14[]{f187572g, f187573h, f187574i, f187575j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<a14> m147025b() {
        return f187577l;
    }

    public static a14 valueOf(String str) {
        return (a14) Enum.valueOf(a14.class, str);
    }

    public static a14[] values() {
        return (a14[]) f187576k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
