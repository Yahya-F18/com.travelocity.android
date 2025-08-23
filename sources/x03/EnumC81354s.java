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
/* compiled from: EGDSHeadingStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lx03/s;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.s */
/* loaded from: classes3.dex */
public final class EnumC81354s {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f336027f;

    /* renamed from: g */
    public static final EnumC81354s f336028g = new EnumC81354s("H1", 0, "H1");

    /* renamed from: h */
    public static final EnumC81354s f336029h = new EnumC81354s("H2", 1, "H2");

    /* renamed from: i */
    public static final EnumC81354s f336030i = new EnumC81354s("H3", 2, "H3");

    /* renamed from: j */
    public static final EnumC81354s f336031j = new EnumC81354s("H4", 3, "H4");

    /* renamed from: k */
    public static final EnumC81354s f336032k = new EnumC81354s("H5", 4, "H5");

    /* renamed from: l */
    public static final EnumC81354s f336033l = new EnumC81354s("H6", 5, "H6");

    /* renamed from: m */
    public static final EnumC81354s f336034m = new EnumC81354s("H7", 6, "H7");

    /* renamed from: n */
    public static final EnumC81354s f336035n = new EnumC81354s("H8", 7, "H8");

    /* renamed from: o */
    public static final EnumC81354s f336036o = new EnumC81354s("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ EnumC81354s[] f336037p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f336038q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSHeadingStyle.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/s$a;", "", "<init>", "()V", "", "rawValue", "Lx03/s;", "b", "(Ljava/lang/String;)Lx03/s;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.s$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257262a() {
            return EnumC81354s.f336027f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81354s m257263b(@NotNull String rawValue) {
            EnumC81354s next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81354s> it = EnumC81354s.m257260i().iterator();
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
            EnumC81354s enumC81354s = next;
            return enumC81354s == null ? EnumC81354s.f336036o : enumC81354s;
        }

        public Companion() {
        }
    }

    static {
        EnumC81354s[] enumC81354sArrM257258a = m257258a();
        f336037p = enumC81354sArrM257258a;
        f336038q = EnumEntriesKt.m123683a(enumC81354sArrM257258a);
        INSTANCE = new Companion(null);
        f336027f = new C46474g0("EGDSHeadingStyle", C41063f.m123530q("H1", "H2", "H3", "H4", "H5", "H6", "H7", "H8"));
    }

    public EnumC81354s(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81354s[] m257258a() {
        return new EnumC81354s[]{f336028g, f336029h, f336030i, f336031j, f336032k, f336033l, f336034m, f336035n, f336036o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81354s> m257260i() {
        return f336038q;
    }

    public static EnumC81354s valueOf(String str) {
        return (EnumC81354s) Enum.valueOf(EnumC81354s.class, str);
    }

    public static EnumC81354s[] values() {
        return (EnumC81354s[]) f336037p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
