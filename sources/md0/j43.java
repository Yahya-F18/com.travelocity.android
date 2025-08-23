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
/* compiled from: RateDiscountType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/j43;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class j43 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193434f;

    /* renamed from: g */
    public static final j43 f193435g = new j43("MEMBER_DEAL", 0, "MEMBER_DEAL");

    /* renamed from: h */
    public static final j43 f193436h = new j43("MOBILE_EXCLUSIVE", 1, "MOBILE_EXCLUSIVE");

    /* renamed from: i */
    public static final j43 f193437i = new j43("REGULAR", 2, "REGULAR");

    /* renamed from: j */
    public static final j43 f193438j = new j43("TONIGHT_ONLY", 3, "TONIGHT_ONLY");

    /* renamed from: k */
    public static final j43 f193439k = new j43("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ j43[] f193440l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f193441m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: RateDiscountType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/j43$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/j43;", "b", "(Ljava/lang/String;)Lmd0/j43;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.j43$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151970a() {
            return j43.f193434f;
        }

        @NotNull
        /* renamed from: b */
        public final j43 m151971b(@NotNull String rawValue) {
            j43 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<j43> it = j43.m151968i().iterator();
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
            j43 j43Var = next;
            return j43Var == null ? j43.f193439k : j43Var;
        }

        public Companion() {
        }
    }

    static {
        j43[] j43VarArrM151966a = m151966a();
        f193440l = j43VarArrM151966a;
        f193441m = EnumEntriesKt.m123683a(j43VarArrM151966a);
        INSTANCE = new Companion(null);
        f193434f = new C46474g0("RateDiscountType", C41063f.m123530q("MEMBER_DEAL", "MOBILE_EXCLUSIVE", "REGULAR", "TONIGHT_ONLY"));
    }

    public j43(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ j43[] m151966a() {
        return new j43[]{f193435g, f193436h, f193437i, f193438j, f193439k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<j43> m151968i() {
        return f193441m;
    }

    public static j43 valueOf(String str) {
        return (j43) Enum.valueOf(j43.class, str);
    }

    public static j43[] values() {
        return (j43[]) f193440l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
