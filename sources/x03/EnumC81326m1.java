package x03;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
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
/* compiled from: IdentityLoginType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lx03/m1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.m1 */
/* loaded from: classes3.dex */
public final class EnumC81326m1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335925f;

    /* renamed from: g */
    public static final EnumC81326m1 f335926g = new EnumC81326m1("MANAGE", 0, "MANAGE");

    /* renamed from: h */
    @Deprecated
    public static final EnumC81326m1 f335927h = new EnumC81326m1("PROFILE", 1, "PROFILE");

    /* renamed from: i */
    @Deprecated
    public static final EnumC81326m1 f335928i = new EnumC81326m1("SETTINGS", 2, "SETTINGS");

    /* renamed from: j */
    public static final EnumC81326m1 f335929j = new EnumC81326m1(OneKeyLoyaltyFragment.SIGN_IN, 3, OneKeyLoyaltyFragment.SIGN_IN);

    /* renamed from: k */
    public static final EnumC81326m1 f335930k = new EnumC81326m1("SIGN_UP", 4, "SIGN_UP");

    /* renamed from: l */
    @Deprecated
    public static final EnumC81326m1 f335931l = new EnumC81326m1("UPDATE", 5, "UPDATE");

    /* renamed from: m */
    public static final EnumC81326m1 f335932m = new EnumC81326m1("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ EnumC81326m1[] f335933n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f335934o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityLoginType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx03/m1$a;", "", "<init>", "()V", "", "rawValue", "Lx03/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lx03/m1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.m1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC81326m1 m257187a(@NotNull String rawValue) {
            EnumC81326m1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81326m1> it = EnumC81326m1.m257185b().iterator();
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
            EnumC81326m1 enumC81326m1 = next;
            return enumC81326m1 == null ? EnumC81326m1.f335932m : enumC81326m1;
        }

        public Companion() {
        }
    }

    static {
        EnumC81326m1[] enumC81326m1ArrM257184a = m257184a();
        f335933n = enumC81326m1ArrM257184a;
        f335934o = EnumEntriesKt.m123683a(enumC81326m1ArrM257184a);
        INSTANCE = new Companion(null);
        f335925f = new C46474g0("IdentityLoginType", C41063f.m123530q("MANAGE", "PROFILE", "SETTINGS", OneKeyLoyaltyFragment.SIGN_IN, "SIGN_UP", "UPDATE"));
    }

    public EnumC81326m1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81326m1[] m257184a() {
        return new EnumC81326m1[]{f335926g, f335927h, f335928i, f335929j, f335930k, f335931l, f335932m};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC81326m1> m257185b() {
        return f335934o;
    }

    public static EnumC81326m1 valueOf(String str) {
        return (EnumC81326m1) Enum.valueOf(EnumC81326m1.class, str);
    }

    public static EnumC81326m1[] values() {
        return (EnumC81326m1[]) f335933n.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
