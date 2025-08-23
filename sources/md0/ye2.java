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
/* compiled from: NotificationLinkType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/ye2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ye2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206708f;

    /* renamed from: g */
    public static final ye2 f206709g = new ye2("ANCHOR", 0, "ANCHOR");

    /* renamed from: h */
    public static final ye2 f206710h = new ye2("APP_DOWNLOAD_LINK", 1, "APP_DOWNLOAD_LINK");

    /* renamed from: i */
    public static final ye2 f206711i = new ye2("BUTTON", 2, "BUTTON");

    /* renamed from: j */
    public static final ye2 f206712j = new ye2("FLOATING_ACTION_BUTTON", 3, "FLOATING_ACTION_BUTTON");

    /* renamed from: k */
    public static final ye2 f206713k = new ye2("PRIMARY_BUTTON", 4, "PRIMARY_BUTTON");

    /* renamed from: l */
    public static final ye2 f206714l = new ye2("SECONDARY_BUTTON", 5, "SECONDARY_BUTTON");

    /* renamed from: m */
    public static final ye2 f206715m = new ye2("TERTIARY_BUTTON", 6, "TERTIARY_BUTTON");

    /* renamed from: n */
    public static final ye2 f206716n = new ye2("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ ye2[] f206717o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f206718p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: NotificationLinkType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ye2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ye2;", "b", "(Ljava/lang/String;)Lmd0/ye2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ye2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162795a() {
            return ye2.f206708f;
        }

        @NotNull
        /* renamed from: b */
        public final ye2 m162796b(@NotNull String rawValue) {
            ye2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ye2> it = ye2.m162793i().iterator();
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
            ye2 ye2Var = next;
            return ye2Var == null ? ye2.f206716n : ye2Var;
        }

        public Companion() {
        }
    }

    static {
        ye2[] ye2VarArrM162791a = m162791a();
        f206717o = ye2VarArrM162791a;
        f206718p = EnumEntriesKt.m123683a(ye2VarArrM162791a);
        INSTANCE = new Companion(null);
        f206708f = new C46474g0("NotificationLinkType", C41063f.m123530q("ANCHOR", "APP_DOWNLOAD_LINK", "BUTTON", "FLOATING_ACTION_BUTTON", "PRIMARY_BUTTON", "SECONDARY_BUTTON", "TERTIARY_BUTTON"));
    }

    public ye2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ye2[] m162791a() {
        return new ye2[]{f206709g, f206710h, f206711i, f206712j, f206713k, f206714l, f206715m, f206716n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ye2> m162793i() {
        return f206718p;
    }

    public static ye2 valueOf(String str) {
        return (ye2) Enum.valueOf(ye2.class, str);
    }

    public static ye2[] values() {
        return (ye2[]) f206717o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
