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
/* compiled from: Scenario.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lx03/l3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.l3 */
/* loaded from: classes3.dex */
public final class EnumC81323l3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335907f;

    /* renamed from: g */
    public static final EnumC81323l3 f335908g = new EnumC81323l3("AUTHENTICATED", 0, "AUTHENTICATED");

    /* renamed from: h */
    public static final EnumC81323l3 f335909h = new EnumC81323l3("CHANGE_EMAIL", 1, "CHANGE_EMAIL");

    /* renamed from: i */
    public static final EnumC81323l3 f335910i = new EnumC81323l3("CHANGE_PASSWORD", 2, "CHANGE_PASSWORD");

    /* renamed from: j */
    public static final EnumC81323l3 f335911j = new EnumC81323l3("CHECKOUT_SIGNIN", 3, "CHECKOUT_SIGNIN");

    /* renamed from: k */
    public static final EnumC81323l3 f335912k = new EnumC81323l3("CHECKOUT_SIGNUP", 4, "CHECKOUT_SIGNUP");

    /* renamed from: l */
    public static final EnumC81323l3 f335913l = new EnumC81323l3("PROFILE", 5, "PROFILE");

    /* renamed from: m */
    public static final EnumC81323l3 f335914m = new EnumC81323l3("SIGNIN", 6, "SIGNIN");

    /* renamed from: n */
    public static final EnumC81323l3 f335915n = new EnumC81323l3("SIGNUP", 7, "SIGNUP");

    /* renamed from: o */
    public static final EnumC81323l3 f335916o = new EnumC81323l3("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ EnumC81323l3[] f335917p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f335918q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: Scenario.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/l3$a;", "", "<init>", "()V", "", "rawValue", "Lx03/l3;", "b", "(Ljava/lang/String;)Lx03/l3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.l3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257178a() {
            return EnumC81323l3.f335907f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81323l3 m257179b(@NotNull String rawValue) {
            EnumC81323l3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81323l3> it = EnumC81323l3.m257176i().iterator();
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
            EnumC81323l3 enumC81323l3 = next;
            return enumC81323l3 == null ? EnumC81323l3.f335916o : enumC81323l3;
        }

        public Companion() {
        }
    }

    static {
        EnumC81323l3[] enumC81323l3ArrM257174a = m257174a();
        f335917p = enumC81323l3ArrM257174a;
        f335918q = EnumEntriesKt.m123683a(enumC81323l3ArrM257174a);
        INSTANCE = new Companion(null);
        f335907f = new C46474g0("Scenario", C41063f.m123530q("AUTHENTICATED", "CHANGE_EMAIL", "CHANGE_PASSWORD", "CHECKOUT_SIGNIN", "CHECKOUT_SIGNUP", "PROFILE", "SIGNIN", "SIGNUP"));
    }

    public EnumC81323l3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81323l3[] m257174a() {
        return new EnumC81323l3[]{f335908g, f335909h, f335910i, f335911j, f335912k, f335913l, f335914m, f335915n, f335916o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81323l3> m257176i() {
        return f335918q;
    }

    public static EnumC81323l3 valueOf(String str) {
        return (EnumC81323l3) Enum.valueOf(EnumC81323l3.class, str);
    }

    public static EnumC81323l3[] values() {
        return (EnumC81323l3[]) f335917p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
