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
/* compiled from: FlightsPlacardTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/o81;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class o81 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196904f;

    /* renamed from: g */
    public static final o81 f196905g = new o81("HIGHLIGHT", 0, "HIGHLIGHT");

    /* renamed from: h */
    public static final o81 f196906h = new o81("LOYALTY", 1, "LOYALTY");

    /* renamed from: i */
    public static final o81 f196907i = new o81("PRIMARY", 2, "PRIMARY");

    /* renamed from: j */
    public static final o81 f196908j = new o81("SECONDARY", 3, "SECONDARY");

    /* renamed from: k */
    public static final o81 f196909k = new o81("STANDARD", 4, "STANDARD");

    /* renamed from: l */
    public static final o81 f196910l = new o81("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ o81[] f196911m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f196912n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsPlacardTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/o81$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/o81;", "b", "(Ljava/lang/String;)Lmd0/o81;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.o81$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154904a() {
            return o81.f196904f;
        }

        @NotNull
        /* renamed from: b */
        public final o81 m154905b(@NotNull String rawValue) {
            o81 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<o81> it = o81.m154902i().iterator();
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
            o81 o81Var = next;
            return o81Var == null ? o81.f196910l : o81Var;
        }

        public Companion() {
        }
    }

    static {
        o81[] o81VarArrM154900a = m154900a();
        f196911m = o81VarArrM154900a;
        f196912n = EnumEntriesKt.m123683a(o81VarArrM154900a);
        INSTANCE = new Companion(null);
        f196904f = new C46474g0("FlightsPlacardTheme", C41063f.m123530q("HIGHLIGHT", "LOYALTY", "PRIMARY", "SECONDARY", "STANDARD"));
    }

    public o81(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ o81[] m154900a() {
        return new o81[]{f196905g, f196906h, f196907i, f196908j, f196909k, f196910l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<o81> m154902i() {
        return f196912n;
    }

    public static o81 valueOf(String str) {
        return (o81) Enum.valueOf(o81.class, str);
    }

    public static o81[] values() {
        return (o81[]) f196911m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
