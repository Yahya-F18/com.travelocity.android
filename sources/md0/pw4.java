package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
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
/* compiled from: UniversalProfileInformationFormType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/pw4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class pw4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198002f;

    /* renamed from: g */
    public static final pw4 f198003g = new pw4("COMMUNICATION_PREFERENCE_UNSUB", 0, "COMMUNICATION_PREFERENCE_UNSUB");

    /* renamed from: h */
    public static final pw4 f198004h = new pw4("COMPLETENESS_MODULE", 1, "COMPLETENESS_MODULE");

    /* renamed from: i */
    public static final pw4 f198005i = new pw4("CONFIRM_AVATAR_UPLOAD", 2, "CONFIRM_AVATAR_UPLOAD");

    /* renamed from: j */
    public static final pw4 f198006j = new pw4("DELETE_SAVED_CARD", 3, "DELETE_SAVED_CARD");

    /* renamed from: k */
    public static final pw4 f198007k = new pw4("DELETE_VERIFIED_PHONE_NUMBER", 4, "DELETE_VERIFIED_PHONE_NUMBER");

    /* renamed from: l */
    public static final pw4 f198008l = new pw4("GENERATE_AVATAR_UPLOAD_URL", 5, "GENERATE_AVATAR_UPLOAD_URL");

    /* renamed from: m */
    public static final pw4 f198009m = new pw4("UPDATE_ADDITIONAL_TRAVELER_INFO", 6, "UPDATE_ADDITIONAL_TRAVELER_INFO");

    /* renamed from: n */
    public static final pw4 f198010n = new pw4("UPDATE_BASIC_INFORMATION", 7, "UPDATE_BASIC_INFORMATION");

    /* renamed from: o */
    public static final pw4 f198011o = new pw4("UPDATE_COMMUNICATION_PREFERENCE", 8, "UPDATE_COMMUNICATION_PREFERENCE");

    /* renamed from: p */
    public static final pw4 f198012p = new pw4("UPDATE_CONTACT_INFORMATION", 9, "UPDATE_CONTACT_INFORMATION");

    /* renamed from: q */
    public static final pw4 f198013q = new pw4("UPDATE_CONTACT_INFORMATION_EMAIL", 10, "UPDATE_CONTACT_INFORMATION_EMAIL");

    /* renamed from: r */
    public static final pw4 f198014r = new pw4("UPDATE_CONTACT_INFORMATION_PHONE_NUMBER", 11, "UPDATE_CONTACT_INFORMATION_PHONE_NUMBER");

    /* renamed from: s */
    public static final pw4 f198015s = new pw4("UPDATE_PASSPORT_INFO", 12, "UPDATE_PASSPORT_INFO");

    /* renamed from: t */
    public static final pw4 f198016t = new pw4("UPDATE_TRAVELER_DOCUMENT", 13, "UPDATE_TRAVELER_DOCUMENT");

    /* renamed from: u */
    public static final pw4 f198017u = new pw4("UPDATE_TSA_INFORMATION", 14, "UPDATE_TSA_INFORMATION");

    /* renamed from: v */
    public static final pw4 f198018v = new pw4("UNKNOWN__", 15, "UNKNOWN__");

    /* renamed from: w */
    public static final /* synthetic */ pw4[] f198019w;

    /* renamed from: x */
    public static final /* synthetic */ EnumEntries f198020x;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileInformationFormType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/pw4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/pw4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/pw4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.pw4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final pw4 m155866a(@NotNull String rawValue) {
            pw4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<pw4> it = pw4.m155864b().iterator();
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
            pw4 pw4Var = next;
            return pw4Var == null ? pw4.f198018v : pw4Var;
        }

        public Companion() {
        }
    }

    static {
        pw4[] pw4VarArrM155863a = m155863a();
        f198019w = pw4VarArrM155863a;
        f198020x = EnumEntriesKt.m123683a(pw4VarArrM155863a);
        INSTANCE = new Companion(null);
        f198002f = new C46474g0("UniversalProfileInformationFormType", C41063f.m123530q("COMMUNICATION_PREFERENCE_UNSUB", "COMPLETENESS_MODULE", "CONFIRM_AVATAR_UPLOAD", "DELETE_SAVED_CARD", "DELETE_VERIFIED_PHONE_NUMBER", "GENERATE_AVATAR_UPLOAD_URL", "UPDATE_ADDITIONAL_TRAVELER_INFO", "UPDATE_BASIC_INFORMATION", "UPDATE_COMMUNICATION_PREFERENCE", "UPDATE_CONTACT_INFORMATION", "UPDATE_CONTACT_INFORMATION_EMAIL", "UPDATE_CONTACT_INFORMATION_PHONE_NUMBER", "UPDATE_PASSPORT_INFO", "UPDATE_TRAVELER_DOCUMENT", "UPDATE_TSA_INFORMATION"));
    }

    public pw4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ pw4[] m155863a() {
        return new pw4[]{f198003g, f198004h, f198005i, f198006j, f198007k, f198008l, f198009m, f198010n, f198011o, f198012p, f198013q, f198014r, f198015s, f198016t, f198017u, f198018v};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<pw4> m155864b() {
        return f198020x;
    }

    public static pw4 valueOf(String str) {
        return (pw4) Enum.valueOf(pw4.class, str);
    }

    public static pw4[] values() {
        return (pw4[]) f198019w.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
