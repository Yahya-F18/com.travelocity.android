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
/* compiled from: UniversalProfileCommunicationPreferencesFormType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/zt4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class zt4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207874f;

    /* renamed from: g */
    public static final zt4 f207875g = new zt4("COMMUNICATION_PREFERENCE_CATEGORY_FORM", 0, "COMMUNICATION_PREFERENCE_CATEGORY_FORM");

    /* renamed from: h */
    public static final zt4 f207876h = new zt4("COMMUNICATION_PREFERENCE_COMPLETENESS_MODULE", 1, "COMMUNICATION_PREFERENCE_COMPLETENESS_MODULE");

    /* renamed from: i */
    public static final zt4 f207877i = new zt4("COMMUNICATION_PREFERENCE_MANAGE_EMAIL_FORM", 2, "COMMUNICATION_PREFERENCE_MANAGE_EMAIL_FORM");

    /* renamed from: j */
    public static final zt4 f207878j = new zt4("COMMUNICATION_PREFERENCE_UNSUBSCRIBE_CATEGORY_FORM", 3, "COMMUNICATION_PREFERENCE_UNSUBSCRIBE_CATEGORY_FORM");

    /* renamed from: k */
    public static final zt4 f207879k = new zt4("COMMUNICATION_PREFERENCE_UNSUBSCRIBE_STRICT_FORM", 4, "COMMUNICATION_PREFERENCE_UNSUBSCRIBE_STRICT_FORM");

    /* renamed from: l */
    public static final zt4 f207880l = new zt4("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ zt4[] f207881m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f207882n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileCommunicationPreferencesFormType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/zt4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zt4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/zt4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zt4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final zt4 m163594a(@NotNull String rawValue) {
            zt4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<zt4> it = zt4.m163592b().iterator();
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
            zt4 zt4Var = next;
            return zt4Var == null ? zt4.f207880l : zt4Var;
        }

        public Companion() {
        }
    }

    static {
        zt4[] zt4VarArrM163591a = m163591a();
        f207881m = zt4VarArrM163591a;
        f207882n = EnumEntriesKt.m123683a(zt4VarArrM163591a);
        INSTANCE = new Companion(null);
        f207874f = new C46474g0("UniversalProfileCommunicationPreferencesFormType", C41063f.m123530q("COMMUNICATION_PREFERENCE_CATEGORY_FORM", "COMMUNICATION_PREFERENCE_COMPLETENESS_MODULE", "COMMUNICATION_PREFERENCE_MANAGE_EMAIL_FORM", "COMMUNICATION_PREFERENCE_UNSUBSCRIBE_CATEGORY_FORM", "COMMUNICATION_PREFERENCE_UNSUBSCRIBE_STRICT_FORM"));
    }

    public zt4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ zt4[] m163591a() {
        return new zt4[]{f207875g, f207876h, f207877i, f207878j, f207879k, f207880l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<zt4> m163592b() {
        return f207882n;
    }

    public static zt4 valueOf(String str) {
        return (zt4) Enum.valueOf(zt4.class, str);
    }

    public static zt4[] values() {
        return (zt4[]) f207881m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
