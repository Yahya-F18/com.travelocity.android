package x03;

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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lx03/d;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.d */
/* loaded from: classes3.dex */
public final class EnumC81279d {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335652f;

    /* renamed from: g */
    public static final EnumC81279d f335653g = new EnumC81279d("FOUR_ONE", 0, "FOUR_ONE");

    /* renamed from: h */
    public static final EnumC81279d f335654h = new EnumC81279d("FOUR_THREE", 1, "FOUR_THREE");

    /* renamed from: i */
    public static final EnumC81279d f335655i = new EnumC81279d("ONE_ONE", 2, "ONE_ONE");

    /* renamed from: j */
    public static final EnumC81279d f335656j = new EnumC81279d("SIXTEEN_NINE", 3, "SIXTEEN_NINE");

    /* renamed from: k */
    public static final EnumC81279d f335657k = new EnumC81279d("THREE_FOUR", 4, "THREE_FOUR");

    /* renamed from: l */
    public static final EnumC81279d f335658l = new EnumC81279d("THREE_TWO", 5, "THREE_TWO");

    /* renamed from: m */
    public static final EnumC81279d f335659m = new EnumC81279d("TWENTY_ONE_NINE", 6, "TWENTY_ONE_NINE");

    /* renamed from: n */
    public static final EnumC81279d f335660n = new EnumC81279d("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ EnumC81279d[] f335661o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f335662p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AspectRatio.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/d$a;", "", "<init>", "()V", "", "rawValue", "Lx03/d;", "b", "(Ljava/lang/String;)Lx03/d;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257012a() {
            return EnumC81279d.f335652f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81279d m257013b(@NotNull String rawValue) {
            EnumC81279d next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81279d> it = EnumC81279d.m257010i().iterator();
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
            EnumC81279d enumC81279d = next;
            return enumC81279d == null ? EnumC81279d.f335660n : enumC81279d;
        }

        public Companion() {
        }
    }

    static {
        EnumC81279d[] enumC81279dArrM257008a = m257008a();
        f335661o = enumC81279dArrM257008a;
        f335662p = EnumEntriesKt.m123683a(enumC81279dArrM257008a);
        INSTANCE = new Companion(null);
        f335652f = new C46474g0("AspectRatio", C41063f.m123530q("FOUR_ONE", "FOUR_THREE", "ONE_ONE", "SIXTEEN_NINE", "THREE_FOUR", "THREE_TWO", "TWENTY_ONE_NINE"));
    }

    public EnumC81279d(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81279d[] m257008a() {
        return new EnumC81279d[]{f335653g, f335654h, f335655i, f335656j, f335657k, f335658l, f335659m, f335660n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81279d> m257010i() {
        return f335662p;
    }

    public static EnumC81279d valueOf(String str) {
        return (EnumC81279d) Enum.valueOf(EnumC81279d.class, str);
    }

    public static EnumC81279d[] values() {
        return (EnumC81279d[]) f335661o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
