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
/* compiled from: EGDSSheetType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lx03/a0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.a0 */
/* loaded from: classes3.dex */
public final class EnumC81265a0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335569f;

    /* renamed from: g */
    public static final EnumC81265a0 f335570g = new EnumC81265a0("BOTTOM", 0, "BOTTOM");

    /* renamed from: h */
    public static final EnumC81265a0 f335571h = new EnumC81265a0("CENTERED", 1, "CENTERED");

    /* renamed from: i */
    public static final EnumC81265a0 f335572i = new EnumC81265a0("FULLSCREEN", 2, "FULLSCREEN");

    /* renamed from: j */
    public static final EnumC81265a0 f335573j = new EnumC81265a0("POPOVER", 3, "POPOVER");

    /* renamed from: k */
    public static final EnumC81265a0 f335574k = new EnumC81265a0("SIDE", 4, "SIDE");

    /* renamed from: l */
    public static final EnumC81265a0 f335575l = new EnumC81265a0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ EnumC81265a0[] f335576m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f335577n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSSheetType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/a0$a;", "", "<init>", "()V", "", "rawValue", "Lx03/a0;", "b", "(Ljava/lang/String;)Lx03/a0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.a0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m256948a() {
            return EnumC81265a0.f335569f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81265a0 m256949b(@NotNull String rawValue) {
            EnumC81265a0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81265a0> it = EnumC81265a0.m256946i().iterator();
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
            EnumC81265a0 enumC81265a0 = next;
            return enumC81265a0 == null ? EnumC81265a0.f335575l : enumC81265a0;
        }

        public Companion() {
        }
    }

    static {
        EnumC81265a0[] enumC81265a0ArrM256944a = m256944a();
        f335576m = enumC81265a0ArrM256944a;
        f335577n = EnumEntriesKt.m123683a(enumC81265a0ArrM256944a);
        INSTANCE = new Companion(null);
        f335569f = new C46474g0("EGDSSheetType", C41063f.m123530q("BOTTOM", "CENTERED", "FULLSCREEN", "POPOVER", "SIDE"));
    }

    public EnumC81265a0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81265a0[] m256944a() {
        return new EnumC81265a0[]{f335570g, f335571h, f335572i, f335573j, f335574k, f335575l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81265a0> m256946i() {
        return f335577n;
    }

    public static EnumC81265a0 valueOf(String str) {
        return (EnumC81265a0) Enum.valueOf(EnumC81265a0.class, str);
    }

    public static EnumC81265a0[] values() {
        return (EnumC81265a0[]) f335576m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
