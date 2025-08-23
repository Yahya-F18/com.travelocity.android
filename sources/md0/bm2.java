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
/* compiled from: PageType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/bm2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class bm2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188620f;

    /* renamed from: g */
    public static final bm2 f188621g = new bm2("DISCOVER_TAB", 0, "DISCOVER_TAB");

    /* renamed from: h */
    public static final bm2 f188622h = new bm2("HOME_PAGE", 1, "HOME_PAGE");

    /* renamed from: i */
    public static final bm2 f188623i = new bm2("TRAVEL_GUIDE", 2, "TRAVEL_GUIDE");

    /* renamed from: j */
    public static final bm2 f188624j = new bm2("TRIP_OVERVIEW", 3, "TRIP_OVERVIEW");

    /* renamed from: k */
    public static final bm2 f188625k = new bm2("WISH_LIST", 4, "WISH_LIST");

    /* renamed from: l */
    public static final bm2 f188626l = new bm2("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ bm2[] f188627m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f188628n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PageType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/bm2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/bm2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/bm2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.bm2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final bm2 m147879a(@NotNull String rawValue) {
            bm2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<bm2> it = bm2.m147877b().iterator();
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
            bm2 bm2Var = next;
            return bm2Var == null ? bm2.f188626l : bm2Var;
        }

        public Companion() {
        }
    }

    static {
        bm2[] bm2VarArrM147876a = m147876a();
        f188627m = bm2VarArrM147876a;
        f188628n = EnumEntriesKt.m123683a(bm2VarArrM147876a);
        INSTANCE = new Companion(null);
        f188620f = new C46474g0("PageType", C41063f.m123530q("DISCOVER_TAB", "HOME_PAGE", "TRAVEL_GUIDE", "TRIP_OVERVIEW", "WISH_LIST"));
    }

    public bm2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ bm2[] m147876a() {
        return new bm2[]{f188621g, f188622h, f188623i, f188624j, f188625k, f188626l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<bm2> m147877b() {
        return f188628n;
    }

    public static bm2 valueOf(String str) {
        return (bm2) Enum.valueOf(bm2.class, str);
    }

    public static bm2[] values() {
        return (bm2[]) f188627m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
