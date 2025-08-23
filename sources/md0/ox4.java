package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.settings.SettingsBaseActionHandlerImpl;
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
/* compiled from: UniversalProfilePreferencesOptionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/ox4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ox4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197350f;

    /* renamed from: g */
    public static final ox4 f197351g = new ox4(SettingsBaseActionHandlerImpl.COUNTRY, 0, SettingsBaseActionHandlerImpl.COUNTRY);

    /* renamed from: h */
    public static final ox4 f197352h = new ox4(SettingsBaseActionHandlerImpl.CURRENCY, 1, SettingsBaseActionHandlerImpl.CURRENCY);

    /* renamed from: i */
    public static final ox4 f197353i = new ox4(SettingsBaseActionHandlerImpl.DISPLAY_APPEARANCE, 2, SettingsBaseActionHandlerImpl.DISPLAY_APPEARANCE);

    /* renamed from: j */
    public static final ox4 f197354j = new ox4(SettingsBaseActionHandlerImpl.LANGUAGE, 3, SettingsBaseActionHandlerImpl.LANGUAGE);

    /* renamed from: k */
    public static final ox4 f197355k = new ox4("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ ox4[] f197356l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f197357m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfilePreferencesOptionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ox4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ox4;", "b", "(Ljava/lang/String;)Lmd0/ox4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ox4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155288a() {
            return ox4.f197350f;
        }

        @NotNull
        /* renamed from: b */
        public final ox4 m155289b(@NotNull String rawValue) {
            ox4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ox4> it = ox4.m155286i().iterator();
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
            ox4 ox4Var = next;
            return ox4Var == null ? ox4.f197355k : ox4Var;
        }

        public Companion() {
        }
    }

    static {
        ox4[] ox4VarArrM155284a = m155284a();
        f197356l = ox4VarArrM155284a;
        f197357m = EnumEntriesKt.m123683a(ox4VarArrM155284a);
        INSTANCE = new Companion(null);
        f197350f = new C46474g0("UniversalProfilePreferencesOptionType", C41063f.m123530q(SettingsBaseActionHandlerImpl.COUNTRY, SettingsBaseActionHandlerImpl.CURRENCY, SettingsBaseActionHandlerImpl.DISPLAY_APPEARANCE, SettingsBaseActionHandlerImpl.LANGUAGE));
    }

    public ox4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ox4[] m155284a() {
        return new ox4[]{f197351g, f197352h, f197353i, f197354j, f197355k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ox4> m155286i() {
        return f197357m;
    }

    public static ox4 valueOf(String str) {
        return (ox4) Enum.valueOf(ox4.class, str);
    }

    public static ox4[] values() {
        return (ox4[]) f197356l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
