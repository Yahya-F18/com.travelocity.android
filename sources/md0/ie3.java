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
/* compiled from: ShoppingSelectableCardState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ie3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ie3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192913f;

    /* renamed from: g */
    public static final ie3 f192914g = new ie3(Constants.AMENITY_STATE_DISABLED, 0, Constants.AMENITY_STATE_DISABLED);

    /* renamed from: h */
    public static final ie3 f192915h = new ie3("SELECTED", 1, "SELECTED");

    /* renamed from: i */
    public static final ie3 f192916i = new ie3("UNSELECTED", 2, "UNSELECTED");

    /* renamed from: j */
    public static final ie3 f192917j = new ie3("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ ie3[] f192918k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f192919l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ShoppingSelectableCardState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ie3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ie3;", "b", "(Ljava/lang/String;)Lmd0/ie3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ie3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151583a() {
            return ie3.f192913f;
        }

        @NotNull
        /* renamed from: b */
        public final ie3 m151584b(@NotNull String rawValue) {
            ie3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ie3> it = ie3.m151581i().iterator();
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
            ie3 ie3Var = next;
            return ie3Var == null ? ie3.f192917j : ie3Var;
        }

        public Companion() {
        }
    }

    static {
        ie3[] ie3VarArrM151579a = m151579a();
        f192918k = ie3VarArrM151579a;
        f192919l = EnumEntriesKt.m123683a(ie3VarArrM151579a);
        INSTANCE = new Companion(null);
        f192913f = new C46474g0("ShoppingSelectableCardState", C41063f.m123530q(Constants.AMENITY_STATE_DISABLED, "SELECTED", "UNSELECTED"));
    }

    public ie3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ie3[] m151579a() {
        return new ie3[]{f192914g, f192915h, f192916i, f192917j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ie3> m151581i() {
        return f192919l;
    }

    public static ie3 valueOf(String str) {
        return (ie3) Enum.valueOf(ie3.class, str);
    }

    public static ie3[] values() {
        return (ie3[]) f192918k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
