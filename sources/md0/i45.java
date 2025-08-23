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
/* compiled from: WidgetCardType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/i45;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class i45 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192763f;

    /* renamed from: g */
    public static final i45 f192764g = new i45("GET_THERE", 0, "GET_THERE");

    /* renamed from: h */
    public static final i45 f192765h = new i45("THINGS_TO_DO", 1, "THINGS_TO_DO");

    /* renamed from: i */
    public static final i45 f192766i = new i45("VIBES", 2, "VIBES");

    /* renamed from: j */
    public static final i45 f192767j = new i45("WEATHER", 3, "WEATHER");

    /* renamed from: k */
    public static final i45 f192768k = new i45("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ i45[] f192769l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f192770m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: WidgetCardType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/i45$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/i45;", "b", "(Ljava/lang/String;)Lmd0/i45;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.i45$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151444a() {
            return i45.f192763f;
        }

        @NotNull
        /* renamed from: b */
        public final i45 m151445b(@NotNull String rawValue) {
            i45 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<i45> it = i45.m151442i().iterator();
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
            i45 i45Var = next;
            return i45Var == null ? i45.f192768k : i45Var;
        }

        public Companion() {
        }
    }

    static {
        i45[] i45VarArrM151440a = m151440a();
        f192769l = i45VarArrM151440a;
        f192770m = EnumEntriesKt.m123683a(i45VarArrM151440a);
        INSTANCE = new Companion(null);
        f192763f = new C46474g0("WidgetCardType", C41063f.m123530q("GET_THERE", "THINGS_TO_DO", "VIBES", "WEATHER"));
    }

    public i45(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ i45[] m151440a() {
        return new i45[]{f192764g, f192765h, f192766i, f192767j, f192768k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<i45> m151442i() {
        return f192770m;
    }

    public static i45 valueOf(String str) {
        return (i45) Enum.valueOf(i45.class, str);
    }

    public static i45[] values() {
        return (i45[]) f192769l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
