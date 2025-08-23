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
/* compiled from: EGDSTextListType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/rq0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class rq0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f199326f;

    /* renamed from: g */
    public static final rq0 f199327g = new rq0("BULLET", 0, "BULLET");

    /* renamed from: h */
    public static final rq0 f199328h = new rq0("ICON", 1, "ICON");

    /* renamed from: i */
    public static final rq0 f199329i = new rq0("NO_BULLET", 2, "NO_BULLET");

    /* renamed from: j */
    public static final rq0 f199330j = new rq0("NUMBER", 3, "NUMBER");

    /* renamed from: k */
    public static final rq0 f199331k = new rq0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ rq0[] f199332l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f199333m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSTextListType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/rq0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/rq0;", "b", "(Ljava/lang/String;)Lmd0/rq0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.rq0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156911a() {
            return rq0.f199326f;
        }

        @NotNull
        /* renamed from: b */
        public final rq0 m156912b(@NotNull String rawValue) {
            rq0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<rq0> it = rq0.m156909i().iterator();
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
            rq0 rq0Var = next;
            return rq0Var == null ? rq0.f199331k : rq0Var;
        }

        public Companion() {
        }
    }

    static {
        rq0[] rq0VarArrM156907a = m156907a();
        f199332l = rq0VarArrM156907a;
        f199333m = EnumEntriesKt.m123683a(rq0VarArrM156907a);
        INSTANCE = new Companion(null);
        f199326f = new C46474g0("EGDSTextListType", C41063f.m123530q("BULLET", "ICON", "NO_BULLET", "NUMBER"));
    }

    public rq0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ rq0[] m156907a() {
        return new rq0[]{f199327g, f199328h, f199329i, f199330j, f199331k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<rq0> m156909i() {
        return f199333m;
    }

    public static rq0 valueOf(String str) {
        return (rq0) Enum.valueOf(rq0.class, str);
    }

    public static rq0[] values() {
        return (rq0[]) f199332l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
