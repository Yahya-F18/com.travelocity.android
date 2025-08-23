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
/* compiled from: RecentActivityType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/p43;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class p43 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197494f;

    /* renamed from: g */
    public static final p43 f197495g = new p43("BROWSING_HISTORY", 0, "BROWSING_HISTORY");

    /* renamed from: h */
    public static final p43 f197496h = new p43("RECENT_SEARCHES", 1, "RECENT_SEARCHES");

    /* renamed from: i */
    public static final p43 f197497i = new p43("VIEWED_OFFERS", 2, "VIEWED_OFFERS");

    /* renamed from: j */
    public static final p43 f197498j = new p43("VIEWED_PRODUCTS", 3, "VIEWED_PRODUCTS");

    /* renamed from: k */
    public static final p43 f197499k = new p43("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ p43[] f197500l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f197501m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: RecentActivityType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/p43$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/p43;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/p43;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.p43$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final p43 m155410a(@NotNull String rawValue) {
            p43 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<p43> it = p43.m155408b().iterator();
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
            p43 p43Var = next;
            return p43Var == null ? p43.f197499k : p43Var;
        }

        public Companion() {
        }
    }

    static {
        p43[] p43VarArrM155407a = m155407a();
        f197500l = p43VarArrM155407a;
        f197501m = EnumEntriesKt.m123683a(p43VarArrM155407a);
        INSTANCE = new Companion(null);
        f197494f = new C46474g0("RecentActivityType", C41063f.m123530q("BROWSING_HISTORY", "RECENT_SEARCHES", "VIEWED_OFFERS", "VIEWED_PRODUCTS"));
    }

    public p43(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ p43[] m155407a() {
        return new p43[]{f197495g, f197496h, f197497i, f197498j, f197499k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<p43> m155408b() {
        return f197501m;
    }

    public static p43 valueOf(String str) {
        return (p43) Enum.valueOf(p43.class, str);
    }

    public static p43[] values() {
        return (p43[]) f197500l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
