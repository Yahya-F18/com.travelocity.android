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
/* compiled from: Scenario.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/d73;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class d73 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189678f;

    /* renamed from: g */
    public static final d73 f189679g = new d73("AUTHENTICATED", 0, "AUTHENTICATED");

    /* renamed from: h */
    public static final d73 f189680h = new d73("CHANGE_EMAIL", 1, "CHANGE_EMAIL");

    /* renamed from: i */
    public static final d73 f189681i = new d73("CHANGE_PASSWORD", 2, "CHANGE_PASSWORD");

    /* renamed from: j */
    public static final d73 f189682j = new d73("CHECKOUT_SIGNIN", 3, "CHECKOUT_SIGNIN");

    /* renamed from: k */
    public static final d73 f189683k = new d73("CHECKOUT_SIGNUP", 4, "CHECKOUT_SIGNUP");

    /* renamed from: l */
    public static final d73 f189684l = new d73("PROFILE", 5, "PROFILE");

    /* renamed from: m */
    public static final d73 f189685m = new d73("SIGNIN", 6, "SIGNIN");

    /* renamed from: n */
    public static final d73 f189686n = new d73("SIGNUP", 7, "SIGNUP");

    /* renamed from: o */
    public static final d73 f189687o = new d73("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ d73[] f189688p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f189689q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: Scenario.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/d73$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/d73;", "b", "(Ljava/lang/String;)Lmd0/d73;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.d73$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148728a() {
            return d73.f189678f;
        }

        @NotNull
        /* renamed from: b */
        public final d73 m148729b(@NotNull String rawValue) {
            d73 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<d73> it = d73.m148726i().iterator();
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
            d73 d73Var = next;
            return d73Var == null ? d73.f189687o : d73Var;
        }

        public Companion() {
        }
    }

    static {
        d73[] d73VarArrM148724a = m148724a();
        f189688p = d73VarArrM148724a;
        f189689q = EnumEntriesKt.m123683a(d73VarArrM148724a);
        INSTANCE = new Companion(null);
        f189678f = new C46474g0("Scenario", C41063f.m123530q("AUTHENTICATED", "CHANGE_EMAIL", "CHANGE_PASSWORD", "CHECKOUT_SIGNIN", "CHECKOUT_SIGNUP", "PROFILE", "SIGNIN", "SIGNUP"));
    }

    public d73(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ d73[] m148724a() {
        return new d73[]{f189679g, f189680h, f189681i, f189682j, f189683k, f189684l, f189685m, f189686n, f189687o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<d73> m148726i() {
        return f189689q;
    }

    public static d73 valueOf(String str) {
        return (d73) Enum.valueOf(d73.class, str);
    }

    public static d73[] values() {
        return (d73[]) f189688p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
