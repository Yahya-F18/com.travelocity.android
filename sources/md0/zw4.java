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
/* compiled from: UniversalProfileLoginInformationSettingsOptionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/zw4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class zw4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207935f;

    /* renamed from: g */
    public static final zw4 f207936g = new zw4("CHANGE_PASSWORD", 0, "CHANGE_PASSWORD");

    /* renamed from: h */
    public static final zw4 f207937h = new zw4("CONNECTED_DEVICES", 1, "CONNECTED_DEVICES");

    /* renamed from: i */
    public static final zw4 f207938i = new zw4("DELETE_PHONE_NUMBER", 2, "DELETE_PHONE_NUMBER");

    /* renamed from: j */
    public static final zw4 f207939j = new zw4(MFADialogViewModel.EMAIL, 3, MFADialogViewModel.EMAIL);

    /* renamed from: k */
    public static final zw4 f207940k = new zw4("PHONE_NUMBER", 4, "PHONE_NUMBER");

    /* renamed from: l */
    public static final zw4 f207941l = new zw4("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ zw4[] f207942m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f207943n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileLoginInformationSettingsOptionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zw4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zw4;", "b", "(Ljava/lang/String;)Lmd0/zw4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zw4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163645a() {
            return zw4.f207935f;
        }

        @NotNull
        /* renamed from: b */
        public final zw4 m163646b(@NotNull String rawValue) {
            zw4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<zw4> it = zw4.m163643i().iterator();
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
            zw4 zw4Var = next;
            return zw4Var == null ? zw4.f207941l : zw4Var;
        }

        public Companion() {
        }
    }

    static {
        zw4[] zw4VarArrM163641a = m163641a();
        f207942m = zw4VarArrM163641a;
        f207943n = EnumEntriesKt.m123683a(zw4VarArrM163641a);
        INSTANCE = new Companion(null);
        f207935f = new C46474g0("UniversalProfileLoginInformationSettingsOptionType", C41063f.m123530q("CHANGE_PASSWORD", "CONNECTED_DEVICES", "DELETE_PHONE_NUMBER", MFADialogViewModel.EMAIL, "PHONE_NUMBER"));
    }

    public zw4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ zw4[] m163641a() {
        return new zw4[]{f207936g, f207937h, f207938i, f207939j, f207940k, f207941l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<zw4> m163643i() {
        return f207943n;
    }

    public static zw4 valueOf(String str) {
        return (zw4) Enum.valueOf(zw4.class, str);
    }

    public static zw4[] values() {
        return (zw4[]) f207942m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
