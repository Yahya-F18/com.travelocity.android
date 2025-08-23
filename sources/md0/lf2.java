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
/* compiled from: NotificationPhrasePartStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/lf2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class lf2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194987f;

    /* renamed from: g */
    public static final lf2 f194988g = new lf2("EMPHASIS", 0, "EMPHASIS");

    /* renamed from: h */
    public static final lf2 f194989h = new lf2("IMPORTANT", 1, "IMPORTANT");

    /* renamed from: i */
    public static final lf2 f194990i = new lf2("MEDIUM", 2, "MEDIUM");

    /* renamed from: j */
    public static final lf2 f194991j = new lf2("STANDARD", 3, "STANDARD");

    /* renamed from: k */
    public static final lf2 f194992k = new lf2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ lf2[] f194993l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f194994m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: NotificationPhrasePartStyle.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/lf2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lf2;", "b", "(Ljava/lang/String;)Lmd0/lf2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lf2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153246a() {
            return lf2.f194987f;
        }

        @NotNull
        /* renamed from: b */
        public final lf2 m153247b(@NotNull String rawValue) {
            lf2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<lf2> it = lf2.m153244i().iterator();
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
            lf2 lf2Var = next;
            return lf2Var == null ? lf2.f194992k : lf2Var;
        }

        public Companion() {
        }
    }

    static {
        lf2[] lf2VarArrM153242a = m153242a();
        f194993l = lf2VarArrM153242a;
        f194994m = EnumEntriesKt.m123683a(lf2VarArrM153242a);
        INSTANCE = new Companion(null);
        f194987f = new C46474g0("NotificationPhrasePartStyle", C41063f.m123530q("EMPHASIS", "IMPORTANT", "MEDIUM", "STANDARD"));
    }

    public lf2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ lf2[] m153242a() {
        return new lf2[]{f194988g, f194989h, f194990i, f194991j, f194992k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<lf2> m153244i() {
        return f194994m;
    }

    public static lf2 valueOf(String str) {
        return (lf2) Enum.valueOf(lf2.class, str);
    }

    public static lf2[] values() {
        return (lf2[]) f194993l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
