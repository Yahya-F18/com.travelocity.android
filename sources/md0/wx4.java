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
/* compiled from: UniversalProfileSettingsFormType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/wx4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class wx4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205746f;

    /* renamed from: g */
    public static final wx4 f205747g = new wx4("DELETE_ACCOUNT", 0, "DELETE_ACCOUNT");

    /* renamed from: h */
    public static final wx4 f205748h = new wx4("UPDATE_COUNTRY", 1, "UPDATE_COUNTRY");

    /* renamed from: i */
    public static final wx4 f205749i = new wx4("UPDATE_EMAIL", 2, "UPDATE_EMAIL");

    /* renamed from: j */
    public static final wx4 f205750j = new wx4("UPDATE_LANGUAGE", 3, "UPDATE_LANGUAGE");

    /* renamed from: k */
    public static final wx4 f205751k = new wx4("UPDATE_PASSWORD", 4, "UPDATE_PASSWORD");

    /* renamed from: l */
    public static final wx4 f205752l = new wx4("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ wx4[] f205753m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f205754n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileSettingsFormType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/wx4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/wx4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/wx4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.wx4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final wx4 m161977a(@NotNull String rawValue) {
            wx4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<wx4> it = wx4.m161975b().iterator();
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
            wx4 wx4Var = next;
            return wx4Var == null ? wx4.f205752l : wx4Var;
        }

        public Companion() {
        }
    }

    static {
        wx4[] wx4VarArrM161974a = m161974a();
        f205753m = wx4VarArrM161974a;
        f205754n = EnumEntriesKt.m123683a(wx4VarArrM161974a);
        INSTANCE = new Companion(null);
        f205746f = new C46474g0("UniversalProfileSettingsFormType", C41063f.m123530q("DELETE_ACCOUNT", "UPDATE_COUNTRY", "UPDATE_EMAIL", "UPDATE_LANGUAGE", "UPDATE_PASSWORD"));
    }

    public wx4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ wx4[] m161974a() {
        return new wx4[]{f205747g, f205748h, f205749i, f205750j, f205751k, f205752l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<wx4> m161975b() {
        return f205754n;
    }

    public static wx4 valueOf(String str) {
        return (wx4) Enum.valueOf(wx4.class, str);
    }

    public static wx4[] values() {
        return (wx4[]) f205753m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
