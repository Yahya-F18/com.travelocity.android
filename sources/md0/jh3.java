package md0;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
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
/* compiled from: SmartFormTextInputVariant.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/jh3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class jh3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193669f;

    /* renamed from: g */
    public static final jh3 f193670g = new jh3(MFADialogViewModel.EMAIL, 0, MFADialogViewModel.EMAIL);

    /* renamed from: h */
    public static final jh3 f193671h = new jh3("NUMERIC", 1, "NUMERIC");

    /* renamed from: i */
    public static final jh3 f193672i = new jh3("TEL", 2, "TEL");

    /* renamed from: j */
    public static final jh3 f193673j = new jh3("TEXT", 3, "TEXT");

    /* renamed from: k */
    public static final jh3 f193674k = new jh3("TEXTAREA", 4, "TEXTAREA");

    /* renamed from: l */
    public static final jh3 f193675l = new jh3("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ jh3[] f193676m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f193677n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SmartFormTextInputVariant.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/jh3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/jh3;", "b", "(Ljava/lang/String;)Lmd0/jh3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.jh3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152168a() {
            return jh3.f193669f;
        }

        @NotNull
        /* renamed from: b */
        public final jh3 m152169b(@NotNull String rawValue) {
            jh3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<jh3> it = jh3.m152166i().iterator();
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
            jh3 jh3Var = next;
            return jh3Var == null ? jh3.f193675l : jh3Var;
        }

        public Companion() {
        }
    }

    static {
        jh3[] jh3VarArrM152164a = m152164a();
        f193676m = jh3VarArrM152164a;
        f193677n = EnumEntriesKt.m123683a(jh3VarArrM152164a);
        INSTANCE = new Companion(null);
        f193669f = new C46474g0("SmartFormTextInputVariant", C41063f.m123530q(MFADialogViewModel.EMAIL, "NUMERIC", "TEL", "TEXT", "TEXTAREA"));
    }

    public jh3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ jh3[] m152164a() {
        return new jh3[]{f193670g, f193671h, f193672i, f193673j, f193674k, f193675l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<jh3> m152166i() {
        return f193677n;
    }

    public static jh3 valueOf(String str) {
        return (jh3) Enum.valueOf(jh3.class, str);
    }

    public static jh3[] values() {
        return (jh3[]) f193676m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
