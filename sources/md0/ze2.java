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
/* compiled from: NotificationLocation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/ze2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ze2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207566f;

    /* renamed from: g */
    public static final ze2 f207567g = new ze2("AFTER_HEADER", 0, "AFTER_HEADER");

    /* renamed from: h */
    public static final ze2 f207568h = new ze2("AFTER_WIZARD", 1, "AFTER_WIZARD");

    /* renamed from: i */
    public static final ze2 f207569i = new ze2("FOOTER", 2, "FOOTER");

    /* renamed from: j */
    public static final ze2 f207570j = new ze2("IN_PAGE", 3, "IN_PAGE");

    /* renamed from: k */
    public static final ze2 f207571k = new ze2("IN_PAGE_AD", 4, "IN_PAGE_AD");

    /* renamed from: l */
    public static final ze2 f207572l = new ze2("LEGAL", 5, "LEGAL");

    /* renamed from: m */
    public static final ze2 f207573m = new ze2("POPUP", 6, "POPUP");

    /* renamed from: n */
    public static final ze2 f207574n = new ze2("PRE_HEADER", 7, "PRE_HEADER");

    /* renamed from: o */
    public static final ze2 f207575o = new ze2("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ ze2[] f207576p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f207577q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: NotificationLocation.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ze2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ze2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ze2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ze2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ze2 m163350a(@NotNull String rawValue) {
            ze2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ze2> it = ze2.m163348b().iterator();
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
            ze2 ze2Var = next;
            return ze2Var == null ? ze2.f207575o : ze2Var;
        }

        public Companion() {
        }
    }

    static {
        ze2[] ze2VarArrM163347a = m163347a();
        f207576p = ze2VarArrM163347a;
        f207577q = EnumEntriesKt.m123683a(ze2VarArrM163347a);
        INSTANCE = new Companion(null);
        f207566f = new C46474g0("NotificationLocation", C41063f.m123530q("AFTER_HEADER", "AFTER_WIZARD", "FOOTER", "IN_PAGE", "IN_PAGE_AD", "LEGAL", "POPUP", "PRE_HEADER"));
    }

    public ze2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ze2[] m163347a() {
        return new ze2[]{f207567g, f207568h, f207569i, f207570j, f207571k, f207572l, f207573m, f207574n, f207575o};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ze2> m163348b() {
        return f207577q;
    }

    public static ze2 valueOf(String str) {
        return (ze2) Enum.valueOf(ze2.class, str);
    }

    public static ze2[] values() {
        return (ze2[]) f207576p.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
