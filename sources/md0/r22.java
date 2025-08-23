package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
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
/* compiled from: LodgingPriceTrackingMutationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/r22;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class r22 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198894f;

    /* renamed from: g */
    public static final r22 f198895g = new r22("CREATE_SUBSCRIPTION", 0, "CREATE_SUBSCRIPTION");

    /* renamed from: h */
    public static final r22 f198896h = new r22("DELETE_SUBSCRIPTION", 1, "DELETE_SUBSCRIPTION");

    /* renamed from: i */
    public static final r22 f198897i = new r22("UPDATE_PRICE", 2, "UPDATE_PRICE");

    /* renamed from: j */
    public static final r22 f198898j = new r22("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ r22[] f198899k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f198900l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LodgingPriceTrackingMutationType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/r22$a;", "", "<init>", "()V", "", "Lmd0/r22;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Lmd0/r22;", "", "rawValue", "d", "(Ljava/lang/String;)Lmd0/r22;", "Lma/g0;", "type", "Lma/g0;", "b", "()Lma/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "knownEntries", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.r22$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<r22> m156556a() {
            return C41063f.m123530q(r22.f198895g, r22.f198896h, r22.f198897i);
        }

        @NotNull
        /* renamed from: b */
        public final C46474g0 m156557b() {
            return r22.f198894f;
        }

        @Deprecated
        @NotNull
        /* renamed from: c */
        public final r22[] m156558c() {
            return (r22[]) m156556a().toArray(new r22[0]);
        }

        @NotNull
        /* renamed from: d */
        public final r22 m156559d(@NotNull String rawValue) {
            r22 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<r22> it = r22.m156554i().iterator();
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
            r22 r22Var = next;
            return r22Var == null ? r22.f198898j : r22Var;
        }

        public Companion() {
        }
    }

    static {
        r22[] r22VarArrM156552a = m156552a();
        f198899k = r22VarArrM156552a;
        f198900l = EnumEntriesKt.m123683a(r22VarArrM156552a);
        INSTANCE = new Companion(null);
        f198894f = new C46474g0("LodgingPriceTrackingMutationType", C41063f.m123530q("CREATE_SUBSCRIPTION", "DELETE_SUBSCRIPTION", "UPDATE_PRICE"));
    }

    public r22(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ r22[] m156552a() {
        return new r22[]{f198895g, f198896h, f198897i, f198898j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<r22> m156554i() {
        return f198900l;
    }

    public static r22 valueOf(String str) {
        return (r22) Enum.valueOf(r22.class, str);
    }

    public static r22[] values() {
        return (r22[]) f198899k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
