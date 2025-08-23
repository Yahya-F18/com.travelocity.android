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
/* compiled from: ShoppingSortAndFilterActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/oe3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class oe3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197019f;

    /* renamed from: g */
    public static final oe3 f197020g = new oe3("CLEAR_DATA", 0, "CLEAR_DATA");

    /* renamed from: h */
    public static final oe3 f197021h = new oe3("CLOSE_AND_APPLY", 1, "CLOSE_AND_APPLY");

    /* renamed from: i */
    public static final oe3 f197022i = new oe3("CLOSE_AND_DO_NOT_APPLY", 2, "CLOSE_AND_DO_NOT_APPLY");

    /* renamed from: j */
    public static final oe3 f197023j = new oe3("OPEN_MODAL", 3, "OPEN_MODAL");

    /* renamed from: k */
    public static final oe3 f197024k = new oe3("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ oe3[] f197025l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f197026m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ShoppingSortAndFilterActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/oe3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/oe3;", "b", "(Ljava/lang/String;)Lmd0/oe3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.oe3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155002a() {
            return oe3.f197019f;
        }

        @NotNull
        /* renamed from: b */
        public final oe3 m155003b(@NotNull String rawValue) {
            oe3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<oe3> it = oe3.m155000i().iterator();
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
            oe3 oe3Var = next;
            return oe3Var == null ? oe3.f197024k : oe3Var;
        }

        public Companion() {
        }
    }

    static {
        oe3[] oe3VarArrM154998a = m154998a();
        f197025l = oe3VarArrM154998a;
        f197026m = EnumEntriesKt.m123683a(oe3VarArrM154998a);
        INSTANCE = new Companion(null);
        f197019f = new C46474g0("ShoppingSortAndFilterActionType", C41063f.m123530q("CLEAR_DATA", "CLOSE_AND_APPLY", "CLOSE_AND_DO_NOT_APPLY", "OPEN_MODAL"));
    }

    public oe3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ oe3[] m154998a() {
        return new oe3[]{f197020g, f197021h, f197022i, f197023j, f197024k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<oe3> m155000i() {
        return f197026m;
    }

    public static oe3 valueOf(String str) {
        return (oe3) Enum.valueOf(oe3.class, str);
    }

    public static oe3[] values() {
        return (oe3[]) f197025l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
