package yd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: IconSpotLight.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lyd0/u;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.u */
/* loaded from: classes17.dex */
public final class EnumC85278u {

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351906f;

    /* renamed from: g */
    public static final EnumC85278u f351907g = new EnumC85278u("INFO", 0, "INFO");

    /* renamed from: h */
    public static final EnumC85278u f351908h = new EnumC85278u("POSITIVE", 1, "POSITIVE");

    /* renamed from: i */
    public static final EnumC85278u f351909i = new EnumC85278u("STANDARD", 2, "STANDARD");

    /* renamed from: j */
    public static final EnumC85278u f351910j = new EnumC85278u("WARNING", 3, "WARNING");

    /* renamed from: k */
    public static final EnumC85278u f351911k = new EnumC85278u("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC85278u[] f351912l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f351913m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC85278u[] enumC85278uArrM268048a = m268048a();
        f351912l = enumC85278uArrM268048a;
        f351913m = EnumEntriesKt.m123683a(enumC85278uArrM268048a);
        INSTANCE = new Companion(null);
        f351906f = new C46474g0("IconSpotLight", C41063f.m123530q("INFO", "POSITIVE", "STANDARD", "WARNING"));
    }

    public EnumC85278u(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85278u[] m268048a() {
        return new EnumC85278u[]{f351907g, f351908h, f351909i, f351910j, f351911k};
    }

    public static EnumC85278u valueOf(String str) {
        return (EnumC85278u) Enum.valueOf(EnumC85278u.class, str);
    }

    public static EnumC85278u[] values() {
        return (EnumC85278u[]) f351912l.clone();
    }
}
