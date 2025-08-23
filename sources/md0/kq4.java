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
/* compiled from: UIActionName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/kq4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class kq4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194501f;

    /* renamed from: g */
    public static final kq4 f194502g = new kq4("MODULE_REFRESH", 0, "MODULE_REFRESH");

    /* renamed from: h */
    public static final kq4 f194503h = new kq4("REDIRECT_TO_UNRECOVERABLE_ERROR_PAGE", 1, "REDIRECT_TO_UNRECOVERABLE_ERROR_PAGE");

    /* renamed from: i */
    public static final kq4 f194504i = new kq4("TRIGGER_RENDER_QUERY", 2, "TRIGGER_RENDER_QUERY");

    /* renamed from: j */
    public static final kq4 f194505j = new kq4("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ kq4[] f194506k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f194507l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UIActionName.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/kq4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/kq4;", "b", "(Ljava/lang/String;)Lmd0/kq4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.kq4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152855a() {
            return kq4.f194501f;
        }

        @NotNull
        /* renamed from: b */
        public final kq4 m152856b(@NotNull String rawValue) {
            kq4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<kq4> it = kq4.m152853i().iterator();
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
            kq4 kq4Var = next;
            return kq4Var == null ? kq4.f194505j : kq4Var;
        }

        public Companion() {
        }
    }

    static {
        kq4[] kq4VarArrM152851a = m152851a();
        f194506k = kq4VarArrM152851a;
        f194507l = EnumEntriesKt.m123683a(kq4VarArrM152851a);
        INSTANCE = new Companion(null);
        f194501f = new C46474g0("UIActionName", C41063f.m123530q("MODULE_REFRESH", "REDIRECT_TO_UNRECOVERABLE_ERROR_PAGE", "TRIGGER_RENDER_QUERY"));
    }

    public kq4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ kq4[] m152851a() {
        return new kq4[]{f194502g, f194503h, f194504i, f194505j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<kq4> m152853i() {
        return f194507l;
    }

    public static kq4 valueOf(String str) {
        return (kq4) Enum.valueOf(kq4.class, str);
    }

    public static kq4[] values() {
        return (kq4[]) f194506k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
