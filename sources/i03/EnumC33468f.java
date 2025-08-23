package i03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import t03.C71320v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StorageEvent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Li03/f;", "", "Li03/g;", "", "eventName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "", "error", "Lt03/v;", "b", "(Ljava/lang/Throwable;)Lt03/v;", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i03.f */
/* loaded from: classes2.dex */
public final class EnumC33468f implements InterfaceC33469g {

    /* renamed from: e */
    public static final EnumC33468f f126332e = new EnumC33468f("SaveSessionError", 0, "SaveSessionError");

    /* renamed from: f */
    public static final EnumC33468f f126333f = new EnumC33468f("DeleteSessionError", 1, "DeleteSessionError");

    /* renamed from: g */
    public static final EnumC33468f f126334g = new EnumC33468f("SharedPreferencesNullAccess", 2, "SharedPreferencesNullAccess ");

    /* renamed from: h */
    public static final EnumC33468f f126335h = new EnumC33468f("SharedPreferencesKeyStoreException", 3, "SharedPreferencesKeyStoreException");

    /* renamed from: i */
    public static final EnumC33468f f126336i = new EnumC33468f("SharedPreferencesGeneralSecurityException", 4, "SharedPreferencesGeneralSecurityException");

    /* renamed from: j */
    public static final EnumC33468f f126337j = new EnumC33468f("SharedPreferencesGeneralException", 5, "SharedPreferencesGeneralException");

    /* renamed from: k */
    public static final /* synthetic */ EnumC33468f[] f126338k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f126339l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String eventName;

    static {
        EnumC33468f[] enumC33468fArrM99207a = m99207a();
        f126338k = enumC33468fArrM99207a;
        f126339l = EnumEntriesKt.m123683a(enumC33468fArrM99207a);
    }

    public EnumC33468f(String str, int i14, String str2) {
        this.eventName = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33468f[] m99207a() {
        return new EnumC33468f[]{f126332e, f126333f, f126334g, f126335h, f126336i, f126337j};
    }

    /* renamed from: i */
    public static /* synthetic */ C71320v m99208i(EnumC33468f enumC33468f, Throwable th4, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getULTelemetryEvent");
        }
        if ((i14 & 1) != 0) {
            th4 = null;
        }
        return enumC33468f.m99209b(th4);
    }

    public static EnumC33468f valueOf(String str) {
        return (EnumC33468f) Enum.valueOf(EnumC33468f.class, str);
    }

    public static EnumC33468f[] values() {
        return (EnumC33468f[]) f126338k.clone();
    }

    @NotNull
    /* renamed from: b */
    public final C71320v m99209b(Throwable error) {
        return new C71320v(this.eventName, null, null, error, 6, null);
    }
}
