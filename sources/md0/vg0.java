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
/* compiled from: DirectFeedbackPageDisplayConditionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/vg0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class vg0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204731f;

    /* renamed from: g */
    public static final vg0 f204732g = new vg0("BOOL", 0, "BOOL");

    /* renamed from: h */
    public static final vg0 f204733h = new vg0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 1, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: i */
    public static final vg0 f204734i = new vg0("PATTERN", 2, "PATTERN");

    /* renamed from: j */
    public static final vg0 f204735j = new vg0("TEXT", 3, "TEXT");

    /* renamed from: k */
    public static final vg0 f204736k = new vg0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ vg0[] f204737l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f204738m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DirectFeedbackPageDisplayConditionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/vg0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vg0;", "b", "(Ljava/lang/String;)Lmd0/vg0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vg0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161164a() {
            return vg0.f204731f;
        }

        @NotNull
        /* renamed from: b */
        public final vg0 m161165b(@NotNull String rawValue) {
            vg0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<vg0> it = vg0.m161162i().iterator();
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
            vg0 vg0Var = next;
            return vg0Var == null ? vg0.f204736k : vg0Var;
        }

        public Companion() {
        }
    }

    static {
        vg0[] vg0VarArrM161160a = m161160a();
        f204737l = vg0VarArrM161160a;
        f204738m = EnumEntriesKt.m123683a(vg0VarArrM161160a);
        INSTANCE = new Companion(null);
        f204731f = new C46474g0("DirectFeedbackPageDisplayConditionType", C41063f.m123530q("BOOL", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PATTERN", "TEXT"));
    }

    public vg0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ vg0[] m161160a() {
        return new vg0[]{f204732g, f204733h, f204734i, f204735j, f204736k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<vg0> m161162i() {
        return f204738m;
    }

    public static vg0 valueOf(String str) {
        return (vg0) Enum.valueOf(vg0.class, str);
    }

    public static vg0[] values() {
        return (vg0[]) f204737l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
