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
/* compiled from: EGDSSheetTypeViewSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lx03/c0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.c0 */
/* loaded from: classes3.dex */
public final class EnumC81275c0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335623f;

    /* renamed from: g */
    public static final EnumC81275c0 f335624g = new EnumC81275c0("LARGE", 0, "LARGE");

    /* renamed from: h */
    public static final EnumC81275c0 f335625h = new EnumC81275c0("MEDIUM", 1, "MEDIUM");

    /* renamed from: i */
    public static final EnumC81275c0 f335626i = new EnumC81275c0("SMALL", 2, "SMALL");

    /* renamed from: j */
    public static final EnumC81275c0 f335627j = new EnumC81275c0("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC81275c0[] f335628k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f335629l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSSheetTypeViewSize.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/c0$a;", "", "<init>", "()V", "", "rawValue", "Lx03/c0;", "b", "(Ljava/lang/String;)Lx03/c0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.c0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m256984a() {
            return EnumC81275c0.f335623f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81275c0 m256985b(@NotNull String rawValue) {
            EnumC81275c0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81275c0> it = EnumC81275c0.m256982i().iterator();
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
            EnumC81275c0 enumC81275c0 = next;
            return enumC81275c0 == null ? EnumC81275c0.f335627j : enumC81275c0;
        }

        public Companion() {
        }
    }

    static {
        EnumC81275c0[] enumC81275c0ArrM256980a = m256980a();
        f335628k = enumC81275c0ArrM256980a;
        f335629l = EnumEntriesKt.m123683a(enumC81275c0ArrM256980a);
        INSTANCE = new Companion(null);
        f335623f = new C46474g0("EGDSSheetTypeViewSize", C41063f.m123530q("LARGE", "MEDIUM", "SMALL"));
    }

    public EnumC81275c0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81275c0[] m256980a() {
        return new EnumC81275c0[]{f335624g, f335625h, f335626i, f335627j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81275c0> m256982i() {
        return f335629l;
    }

    public static EnumC81275c0 valueOf(String str) {
        return (EnumC81275c0) Enum.valueOf(EnumC81275c0.class, str);
    }

    public static EnumC81275c0[] values() {
        return (EnumC81275c0[]) f335628k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
