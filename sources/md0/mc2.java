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
/* compiled from: ModalNavType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/mc2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class mc2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195665f;

    /* renamed from: g */
    public static final mc2 f195666g = new mc2("BACK", 0, "BACK");

    /* renamed from: h */
    public static final mc2 f195667h = new mc2("CLOSE", 1, "CLOSE");

    /* renamed from: i */
    public static final mc2 f195668i = new mc2("EXPAND_DOWN", 2, "EXPAND_DOWN");

    /* renamed from: j */
    public static final mc2 f195669j = new mc2("EXPAND_UP", 3, "EXPAND_UP");

    /* renamed from: k */
    public static final mc2 f195670k = new mc2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ mc2[] f195671l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f195672m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ModalNavType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/mc2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/mc2;", "b", "(Ljava/lang/String;)Lmd0/mc2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.mc2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153792a() {
            return mc2.f195665f;
        }

        @NotNull
        /* renamed from: b */
        public final mc2 m153793b(@NotNull String rawValue) {
            mc2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<mc2> it = mc2.m153790i().iterator();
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
            mc2 mc2Var = next;
            return mc2Var == null ? mc2.f195670k : mc2Var;
        }

        public Companion() {
        }
    }

    static {
        mc2[] mc2VarArrM153788a = m153788a();
        f195671l = mc2VarArrM153788a;
        f195672m = EnumEntriesKt.m123683a(mc2VarArrM153788a);
        INSTANCE = new Companion(null);
        f195665f = new C46474g0("ModalNavType", C41063f.m123530q("BACK", "CLOSE", "EXPAND_DOWN", "EXPAND_UP"));
    }

    public mc2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ mc2[] m153788a() {
        return new mc2[]{f195666g, f195667h, f195668i, f195669j, f195670k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<mc2> m153790i() {
        return f195672m;
    }

    public static mc2 valueOf(String str) {
        return (mc2) Enum.valueOf(mc2.class, str);
    }

    public static mc2[] values() {
        return (mc2[]) f195671l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
