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
/* compiled from: TripsFindItineraryNumberView.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/lv3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class lv3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195308f;

    /* renamed from: g */
    public static final lv3 f195309g = new lv3("FIND_ITINERARY_OTHER_EMAIL", 0, "FIND_ITINERARY_OTHER_EMAIL");

    /* renamed from: h */
    public static final lv3 f195310h = new lv3("FIND_ITINERARY_USER_EMAIL", 1, "FIND_ITINERARY_USER_EMAIL");

    /* renamed from: i */
    public static final lv3 f195311i = new lv3("RESULT", 2, "RESULT");

    /* renamed from: j */
    public static final lv3 f195312j = new lv3("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ lv3[] f195313k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f195314l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsFindItineraryNumberView.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/lv3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lv3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/lv3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lv3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final lv3 m153504a(@NotNull String rawValue) {
            lv3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<lv3> it = lv3.m153502b().iterator();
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
            lv3 lv3Var = next;
            return lv3Var == null ? lv3.f195312j : lv3Var;
        }

        public Companion() {
        }
    }

    static {
        lv3[] lv3VarArrM153501a = m153501a();
        f195313k = lv3VarArrM153501a;
        f195314l = EnumEntriesKt.m123683a(lv3VarArrM153501a);
        INSTANCE = new Companion(null);
        f195308f = new C46474g0("TripsFindItineraryNumberView", C41063f.m123530q("FIND_ITINERARY_OTHER_EMAIL", "FIND_ITINERARY_USER_EMAIL", "RESULT"));
    }

    public lv3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ lv3[] m153501a() {
        return new lv3[]{f195309g, f195310h, f195311i, f195312j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<lv3> m153502b() {
        return f195314l;
    }

    public static lv3 valueOf(String str) {
        return (lv3) Enum.valueOf(lv3.class, str);
    }

    public static lv3[] values() {
        return (lv3[]) f195313k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
