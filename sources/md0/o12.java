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
/* compiled from: LodgingMessageTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/o12;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class o12 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196744f;

    /* renamed from: g */
    public static final o12 f196745g = new o12("AGGRESSIVE", 0, "AGGRESSIVE");

    /* renamed from: h */
    public static final o12 f196746h = new o12("EMPHASIS", 1, "EMPHASIS");

    /* renamed from: i */
    public static final o12 f196747i = new o12("HIGHLIGHT", 2, "HIGHLIGHT");

    /* renamed from: j */
    public static final o12 f196748j = new o12("STRONG", 3, "STRONG");

    /* renamed from: k */
    public static final o12 f196749k = new o12("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ o12[] f196750l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f196751m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LodgingMessageTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/o12$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/o12;", "b", "(Ljava/lang/String;)Lmd0/o12;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.o12$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154780a() {
            return o12.f196744f;
        }

        @NotNull
        /* renamed from: b */
        public final o12 m154781b(@NotNull String rawValue) {
            o12 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<o12> it = o12.m154778i().iterator();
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
            o12 o12Var = next;
            return o12Var == null ? o12.f196749k : o12Var;
        }

        public Companion() {
        }
    }

    static {
        o12[] o12VarArrM154776a = m154776a();
        f196750l = o12VarArrM154776a;
        f196751m = EnumEntriesKt.m123683a(o12VarArrM154776a);
        INSTANCE = new Companion(null);
        f196744f = new C46474g0("LodgingMessageTheme", C41063f.m123530q("AGGRESSIVE", "EMPHASIS", "HIGHLIGHT", "STRONG"));
    }

    public o12(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ o12[] m154776a() {
        return new o12[]{f196745g, f196746h, f196747i, f196748j, f196749k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<o12> m154778i() {
        return f196751m;
    }

    public static o12 valueOf(String str) {
        return (o12) Enum.valueOf(o12.class, str);
    }

    public static o12[] values() {
        return (o12[]) f196750l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
