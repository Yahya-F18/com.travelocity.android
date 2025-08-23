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
/* compiled from: CustomerNotificationPhrasePartStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ac0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ac0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187735f;

    /* renamed from: g */
    public static final ac0 f187736g = new ac0("EMPHASIS", 0, "EMPHASIS");

    /* renamed from: h */
    public static final ac0 f187737h = new ac0("IMPORTANT", 1, "IMPORTANT");

    /* renamed from: i */
    public static final ac0 f187738i = new ac0("STANDARD", 2, "STANDARD");

    /* renamed from: j */
    public static final ac0 f187739j = new ac0("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ ac0[] f187740k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f187741l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CustomerNotificationPhrasePartStyle.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ac0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ac0;", "b", "(Ljava/lang/String;)Lmd0/ac0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ac0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147175a() {
            return ac0.f187735f;
        }

        @NotNull
        /* renamed from: b */
        public final ac0 m147176b(@NotNull String rawValue) {
            ac0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ac0> it = ac0.m147173i().iterator();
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
            ac0 ac0Var = next;
            return ac0Var == null ? ac0.f187739j : ac0Var;
        }

        public Companion() {
        }
    }

    static {
        ac0[] ac0VarArrM147171a = m147171a();
        f187740k = ac0VarArrM147171a;
        f187741l = EnumEntriesKt.m123683a(ac0VarArrM147171a);
        INSTANCE = new Companion(null);
        f187735f = new C46474g0("CustomerNotificationPhrasePartStyle", C41063f.m123530q("EMPHASIS", "IMPORTANT", "STANDARD"));
    }

    public ac0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ac0[] m147171a() {
        return new ac0[]{f187736g, f187737h, f187738i, f187739j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ac0> m147173i() {
        return f187741l;
    }

    public static ac0 valueOf(String str) {
        return (ac0) Enum.valueOf(ac0.class, str);
    }

    public static ac0[] values() {
        return (ac0[]) f187740k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
