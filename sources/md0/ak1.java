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
/* compiled from: IdentityFlowType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/ak1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ak1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187867f;

    /* renamed from: g */
    public static final ak1 f187868g = new ak1("ADD", 0, "ADD");

    /* renamed from: h */
    public static final ak1 f187869h = new ak1("RE_AUTHENTICATE", 1, "RE_AUTHENTICATE");

    /* renamed from: i */
    public static final ak1 f187870i = new ak1("UPDATE", 2, "UPDATE");

    /* renamed from: j */
    public static final ak1 f187871j = new ak1("VERIFY", 3, "VERIFY");

    /* renamed from: k */
    public static final ak1 f187872k = new ak1("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ ak1[] f187873l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f187874m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityFlowType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ak1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ak1;", "b", "(Ljava/lang/String;)Lmd0/ak1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ak1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147288a() {
            return ak1.f187867f;
        }

        @NotNull
        /* renamed from: b */
        public final ak1 m147289b(@NotNull String rawValue) {
            ak1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ak1> it = ak1.m147286i().iterator();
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
            ak1 ak1Var = next;
            return ak1Var == null ? ak1.f187872k : ak1Var;
        }

        public Companion() {
        }
    }

    static {
        ak1[] ak1VarArrM147284a = m147284a();
        f187873l = ak1VarArrM147284a;
        f187874m = EnumEntriesKt.m123683a(ak1VarArrM147284a);
        INSTANCE = new Companion(null);
        f187867f = new C46474g0("IdentityFlowType", C41063f.m123530q("ADD", "RE_AUTHENTICATE", "UPDATE", "VERIFY"));
    }

    public ak1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ak1[] m147284a() {
        return new ak1[]{f187868g, f187869h, f187870i, f187871j, f187872k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ak1> m147286i() {
        return f187874m;
    }

    public static ak1 valueOf(String str) {
        return (ak1) Enum.valueOf(ak1.class, str);
    }

    public static ak1[] values() {
        return (ak1[]) f187873l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
