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
/* compiled from: ModalSideSheetLayout.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/nc2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class nc2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196293f;

    /* renamed from: g */
    public static final nc2 f196294g = new nc2("EIGHT", 0, "EIGHT");

    /* renamed from: h */
    public static final nc2 f196295h = new nc2("FOUR", 1, "FOUR");

    /* renamed from: i */
    public static final nc2 f196296i = new nc2("ONE", 2, "ONE");

    /* renamed from: j */
    public static final nc2 f196297j = new nc2("SIX", 3, "SIX");

    /* renamed from: k */
    public static final nc2 f196298k = new nc2("THREE", 4, "THREE");

    /* renamed from: l */
    public static final nc2 f196299l = new nc2("TWELVE", 5, "TWELVE");

    /* renamed from: m */
    public static final nc2 f196300m = new nc2("TWO", 6, "TWO");

    /* renamed from: n */
    public static final nc2 f196301n = new nc2("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ nc2[] f196302o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f196303p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ModalSideSheetLayout.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/nc2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/nc2;", "b", "(Ljava/lang/String;)Lmd0/nc2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.nc2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154338a() {
            return nc2.f196293f;
        }

        @NotNull
        /* renamed from: b */
        public final nc2 m154339b(@NotNull String rawValue) {
            nc2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<nc2> it = nc2.m154336i().iterator();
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
            nc2 nc2Var = next;
            return nc2Var == null ? nc2.f196301n : nc2Var;
        }

        public Companion() {
        }
    }

    static {
        nc2[] nc2VarArrM154334a = m154334a();
        f196302o = nc2VarArrM154334a;
        f196303p = EnumEntriesKt.m123683a(nc2VarArrM154334a);
        INSTANCE = new Companion(null);
        f196293f = new C46474g0("ModalSideSheetLayout", C41063f.m123530q("EIGHT", "FOUR", "ONE", "SIX", "THREE", "TWELVE", "TWO"));
    }

    public nc2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ nc2[] m154334a() {
        return new nc2[]{f196294g, f196295h, f196296i, f196297j, f196298k, f196299l, f196300m, f196301n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<nc2> m154336i() {
        return f196303p;
    }

    public static nc2 valueOf(String str) {
        return (nc2) Enum.valueOf(nc2.class, str);
    }

    public static nc2[] values() {
        return (nc2[]) f196302o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
