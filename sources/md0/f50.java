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
/* compiled from: ConversationParticipantType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/f50;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class f50 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190869f;

    /* renamed from: g */
    public static final f50 f190870g = new f50("HumanAgent", 0, "HumanAgent");

    /* renamed from: h */
    public static final f50 f190871h = new f50("HumanAgentVA", 1, "HumanAgentVA");

    /* renamed from: i */
    public static final f50 f190872i = new f50("Supplier", 2, "Supplier");

    /* renamed from: j */
    public static final f50 f190873j = new f50("SupplierVA", 3, "SupplierVA");

    /* renamed from: k */
    public static final f50 f190874k = new f50("Traveler", 4, "Traveler");

    /* renamed from: l */
    public static final f50 f190875l = new f50("TravelerVA", 5, "TravelerVA");

    /* renamed from: m */
    public static final f50 f190876m = new f50("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ f50[] f190877n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f190878o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ConversationParticipantType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/f50$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/f50;", "b", "(Ljava/lang/String;)Lmd0/f50;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.f50$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m149792a() {
            return f50.f190869f;
        }

        @NotNull
        /* renamed from: b */
        public final f50 m149793b(@NotNull String rawValue) {
            f50 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<f50> it = f50.m149790i().iterator();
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
            f50 f50Var = next;
            return f50Var == null ? f50.f190876m : f50Var;
        }

        public Companion() {
        }
    }

    static {
        f50[] f50VarArrM149788a = m149788a();
        f190877n = f50VarArrM149788a;
        f190878o = EnumEntriesKt.m123683a(f50VarArrM149788a);
        INSTANCE = new Companion(null);
        f190869f = new C46474g0("ConversationParticipantType", C41063f.m123530q("HumanAgent", "HumanAgentVA", "Supplier", "SupplierVA", "Traveler", "TravelerVA"));
    }

    public f50(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ f50[] m149788a() {
        return new f50[]{f190870g, f190871h, f190872i, f190873j, f190874k, f190875l, f190876m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<f50> m149790i() {
        return f190878o;
    }

    public static f50 valueOf(String str) {
        return (f50) Enum.valueOf(f50.class, str);
    }

    public static f50[] values() {
        return (f50[]) f190877n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
