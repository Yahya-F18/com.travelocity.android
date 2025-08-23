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
/* compiled from: IdentityAccountTakeOverType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lx03/q0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.q0 */
/* loaded from: classes3.dex */
public final class EnumC81345q0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335999f;

    /* renamed from: g */
    public static final EnumC81345q0 f336000g = new EnumC81345q0("CAPTCHA_ARKOSE_MOBILE_APP", 0, "CAPTCHA_ARKOSE_MOBILE_APP");

    /* renamed from: h */
    public static final EnumC81345q0 f336001h = new EnumC81345q0("CAPTCHA_SAFETYNET_ANDROID", 1, "CAPTCHA_SAFETYNET_ANDROID");

    /* renamed from: i */
    public static final EnumC81345q0 f336002i = new EnumC81345q0("CAPTCHA_WEB", 2, "CAPTCHA_WEB");

    /* renamed from: j */
    public static final EnumC81345q0 f336003j = new EnumC81345q0("CSRF", 3, "CSRF");

    /* renamed from: k */
    public static final EnumC81345q0 f336004k = new EnumC81345q0("DEVICE_CHECK", 4, "DEVICE_CHECK");

    /* renamed from: l */
    public static final EnumC81345q0 f336005l = new EnumC81345q0("TRUST_WIDGET", 5, "TRUST_WIDGET");

    /* renamed from: m */
    public static final EnumC81345q0 f336006m = new EnumC81345q0("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ EnumC81345q0[] f336007n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f336008o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityAccountTakeOverType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/q0$a;", "", "<init>", "()V", "", "rawValue", "Lx03/q0;", "b", "(Ljava/lang/String;)Lx03/q0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.q0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257240a() {
            return EnumC81345q0.f335999f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81345q0 m257241b(@NotNull String rawValue) {
            EnumC81345q0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81345q0> it = EnumC81345q0.m257238i().iterator();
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
            EnumC81345q0 enumC81345q0 = next;
            return enumC81345q0 == null ? EnumC81345q0.f336006m : enumC81345q0;
        }

        public Companion() {
        }
    }

    static {
        EnumC81345q0[] enumC81345q0ArrM257236a = m257236a();
        f336007n = enumC81345q0ArrM257236a;
        f336008o = EnumEntriesKt.m123683a(enumC81345q0ArrM257236a);
        INSTANCE = new Companion(null);
        f335999f = new C46474g0("IdentityAccountTakeOverType", C41063f.m123530q("CAPTCHA_ARKOSE_MOBILE_APP", "CAPTCHA_SAFETYNET_ANDROID", "CAPTCHA_WEB", "CSRF", "DEVICE_CHECK", "TRUST_WIDGET"));
    }

    public EnumC81345q0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81345q0[] m257236a() {
        return new EnumC81345q0[]{f336000g, f336001h, f336002i, f336003j, f336004k, f336005l, f336006m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81345q0> m257238i() {
        return f336008o;
    }

    public static EnumC81345q0 valueOf(String str) {
        return (EnumC81345q0) Enum.valueOf(EnumC81345q0.class, str);
    }

    public static EnumC81345q0[] values() {
        return (EnumC81345q0[]) f336007n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
