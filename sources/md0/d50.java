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
/* compiled from: ConversationMode.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/d50;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class d50 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189634f;

    /* renamed from: g */
    public static final d50 f189635g = new d50("CREATE_CONVERSATION", 0, "CREATE_CONVERSATION");

    /* renamed from: h */
    public static final d50 f189636h = new d50("JOIN_CONVERSATION", 1, "JOIN_CONVERSATION");

    /* renamed from: i */
    public static final d50 f189637i = new d50("RESUME_CONVERSATION", 2, "RESUME_CONVERSATION");

    /* renamed from: j */
    public static final d50 f189638j = new d50("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ d50[] f189639k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f189640l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ConversationMode.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/d50$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/d50;", "b", "(Ljava/lang/String;)Lmd0/d50;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.d50$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148691a() {
            return d50.f189634f;
        }

        @NotNull
        /* renamed from: b */
        public final d50 m148692b(@NotNull String rawValue) {
            d50 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<d50> it = d50.m148689i().iterator();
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
            d50 d50Var = next;
            return d50Var == null ? d50.f189638j : d50Var;
        }

        public Companion() {
        }
    }

    static {
        d50[] d50VarArrM148687a = m148687a();
        f189639k = d50VarArrM148687a;
        f189640l = EnumEntriesKt.m123683a(d50VarArrM148687a);
        INSTANCE = new Companion(null);
        f189634f = new C46474g0("ConversationMode", C41063f.m123530q("CREATE_CONVERSATION", "JOIN_CONVERSATION", "RESUME_CONVERSATION"));
    }

    public d50(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ d50[] m148687a() {
        return new d50[]{f189635g, f189636h, f189637i, f189638j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<d50> m148689i() {
        return f189640l;
    }

    public static d50 valueOf(String str) {
        return (d50) Enum.valueOf(d50.class, str);
    }

    public static d50[] values() {
        return (d50[]) f189639k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
