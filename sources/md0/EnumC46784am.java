package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: ArticleSearchType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/am;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.am */
/* loaded from: classes17.dex */
public final class EnumC46784am {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187904f;

    /* renamed from: g */
    public static final EnumC46784am f187905g = new EnumC46784am("CONTEXTUAL_FOLLOW_UP", 0, "CONTEXTUAL_FOLLOW_UP");

    /* renamed from: h */
    public static final EnumC46784am f187906h = new EnumC46784am("GENERIC", 1, "GENERIC");

    /* renamed from: i */
    @Deprecated
    public static final EnumC46784am f187907i = new EnumC46784am("LLM", 2, "LLM");

    /* renamed from: j */
    public static final EnumC46784am f187908j = new EnumC46784am("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC46784am[] f187909k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f187910l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ArticleSearchType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/am$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/am;", "b", "(Ljava/lang/String;)Lmd0/am;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.am$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147318a() {
            return EnumC46784am.f187904f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC46784am m147319b(@NotNull String rawValue) {
            EnumC46784am next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC46784am> it = EnumC46784am.m147316i().iterator();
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
            EnumC46784am enumC46784am = next;
            return enumC46784am == null ? EnumC46784am.f187908j : enumC46784am;
        }

        public Companion() {
        }
    }

    static {
        EnumC46784am[] enumC46784amArrM147314a = m147314a();
        f187909k = enumC46784amArrM147314a;
        f187910l = EnumEntriesKt.m123683a(enumC46784amArrM147314a);
        INSTANCE = new Companion(null);
        f187904f = new C46474g0("ArticleSearchType", C41063f.m123530q("CONTEXTUAL_FOLLOW_UP", "GENERIC", "LLM"));
    }

    public EnumC46784am(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46784am[] m147314a() {
        return new EnumC46784am[]{f187905g, f187906h, f187907i, f187908j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC46784am> m147316i() {
        return f187910l;
    }

    public static EnumC46784am valueOf(String str) {
        return (EnumC46784am) Enum.valueOf(EnumC46784am.class, str);
    }

    public static EnumC46784am[] values() {
        return (EnumC46784am[]) f187909k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
