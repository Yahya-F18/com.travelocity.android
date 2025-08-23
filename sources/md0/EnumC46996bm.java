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
/* compiled from: AspectRatio.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/bm;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.bm */
/* loaded from: classes17.dex */
public final class EnumC46996bm {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188594f;

    /* renamed from: g */
    public static final EnumC46996bm f188595g = new EnumC46996bm("FOUR_ONE", 0, "FOUR_ONE");

    /* renamed from: h */
    public static final EnumC46996bm f188596h = new EnumC46996bm("FOUR_THREE", 1, "FOUR_THREE");

    /* renamed from: i */
    public static final EnumC46996bm f188597i = new EnumC46996bm("ONE_ONE", 2, "ONE_ONE");

    /* renamed from: j */
    public static final EnumC46996bm f188598j = new EnumC46996bm("SIXTEEN_NINE", 3, "SIXTEEN_NINE");

    /* renamed from: k */
    public static final EnumC46996bm f188599k = new EnumC46996bm("THREE_FOUR", 4, "THREE_FOUR");

    /* renamed from: l */
    public static final EnumC46996bm f188600l = new EnumC46996bm("THREE_TWO", 5, "THREE_TWO");

    /* renamed from: m */
    public static final EnumC46996bm f188601m = new EnumC46996bm("TWENTY_ONE_NINE", 6, "TWENTY_ONE_NINE");

    /* renamed from: n */
    public static final EnumC46996bm f188602n = new EnumC46996bm("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ EnumC46996bm[] f188603o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f188604p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AspectRatio.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/bm$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/bm;", "b", "(Ljava/lang/String;)Lmd0/bm;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.bm$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147866a() {
            return EnumC46996bm.f188594f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC46996bm m147867b(@NotNull String rawValue) {
            EnumC46996bm next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC46996bm> it = EnumC46996bm.m147864i().iterator();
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
            EnumC46996bm enumC46996bm = next;
            return enumC46996bm == null ? EnumC46996bm.f188602n : enumC46996bm;
        }

        public Companion() {
        }
    }

    static {
        EnumC46996bm[] enumC46996bmArrM147862a = m147862a();
        f188603o = enumC46996bmArrM147862a;
        f188604p = EnumEntriesKt.m123683a(enumC46996bmArrM147862a);
        INSTANCE = new Companion(null);
        f188594f = new C46474g0("AspectRatio", C41063f.m123530q("FOUR_ONE", "FOUR_THREE", "ONE_ONE", "SIXTEEN_NINE", "THREE_FOUR", "THREE_TWO", "TWENTY_ONE_NINE"));
    }

    public EnumC46996bm(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46996bm[] m147862a() {
        return new EnumC46996bm[]{f188595g, f188596h, f188597i, f188598j, f188599k, f188600l, f188601m, f188602n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC46996bm> m147864i() {
        return f188604p;
    }

    public static EnumC46996bm valueOf(String str) {
        return (EnumC46996bm) Enum.valueOf(EnumC46996bm.class, str);
    }

    public static EnumC46996bm[] values() {
        return (EnumC46996bm[]) f188603o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
