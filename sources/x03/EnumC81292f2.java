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
/* compiled from: IdentitySocialType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lx03/f2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.f2 */
/* loaded from: classes3.dex */
public final class EnumC81292f2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335717f;

    /* renamed from: g */
    public static final EnumC81292f2 f335718g = new EnumC81292f2("APPLE", 0, "APPLE");

    /* renamed from: h */
    public static final EnumC81292f2 f335719h = new EnumC81292f2("FACEBOOK", 1, "FACEBOOK");

    /* renamed from: i */
    public static final EnumC81292f2 f335720i = new EnumC81292f2("GOOGLE", 2, "GOOGLE");

    /* renamed from: j */
    public static final EnumC81292f2 f335721j = new EnumC81292f2("NAVER", 3, "NAVER");

    /* renamed from: k */
    public static final EnumC81292f2 f335722k = new EnumC81292f2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC81292f2[] f335723l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f335724m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentitySocialType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/f2$a;", "", "<init>", "()V", "", "rawValue", "Lx03/f2;", "b", "(Ljava/lang/String;)Lx03/f2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.f2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257056a() {
            return EnumC81292f2.f335717f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81292f2 m257057b(@NotNull String rawValue) {
            EnumC81292f2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81292f2> it = EnumC81292f2.m257054i().iterator();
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
            EnumC81292f2 enumC81292f2 = next;
            return enumC81292f2 == null ? EnumC81292f2.f335722k : enumC81292f2;
        }

        public Companion() {
        }
    }

    static {
        EnumC81292f2[] enumC81292f2ArrM257052a = m257052a();
        f335723l = enumC81292f2ArrM257052a;
        f335724m = EnumEntriesKt.m123683a(enumC81292f2ArrM257052a);
        INSTANCE = new Companion(null);
        f335717f = new C46474g0("IdentitySocialType", C41063f.m123530q("APPLE", "FACEBOOK", "GOOGLE", "NAVER"));
    }

    public EnumC81292f2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81292f2[] m257052a() {
        return new EnumC81292f2[]{f335718g, f335719h, f335720i, f335721j, f335722k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81292f2> m257054i() {
        return f335724m;
    }

    public static EnumC81292f2 valueOf(String str) {
        return (EnumC81292f2) Enum.valueOf(EnumC81292f2.class, str);
    }

    public static EnumC81292f2[] values() {
        return (EnumC81292f2[]) f335723l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
