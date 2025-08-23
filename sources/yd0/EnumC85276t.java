package yd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: IconSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lyd0/t;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "l", "m", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.t */
/* loaded from: classes17.dex */
public final class EnumC85276t {

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351886f;

    /* renamed from: g */
    public static final EnumC85276t f351887g = new EnumC85276t("EXTRA_SMALL", 0, "EXTRA_SMALL");

    /* renamed from: h */
    public static final EnumC85276t f351888h = new EnumC85276t("LARGE", 1, "LARGE");

    /* renamed from: i */
    public static final EnumC85276t f351889i = new EnumC85276t("MEDIUM", 2, "MEDIUM");

    /* renamed from: j */
    @Deprecated
    public static final EnumC85276t f351890j = new EnumC85276t("MEDIUM_LARGE", 3, "MEDIUM_LARGE");

    /* renamed from: k */
    public static final EnumC85276t f351891k = new EnumC85276t("SMALL", 4, "SMALL");

    /* renamed from: l */
    public static final EnumC85276t f351892l = new EnumC85276t("XLARGE", 5, "XLARGE");

    /* renamed from: m */
    public static final EnumC85276t f351893m = new EnumC85276t("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ EnumC85276t[] f351894n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f351895o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC85276t[] enumC85276tArrM268043a = m268043a();
        f351894n = enumC85276tArrM268043a;
        f351895o = EnumEntriesKt.m123683a(enumC85276tArrM268043a);
        INSTANCE = new Companion(null);
        f351886f = new C46474g0("IconSize", C41063f.m123530q("EXTRA_SMALL", "LARGE", "MEDIUM", "MEDIUM_LARGE", "SMALL", "XLARGE"));
    }

    public EnumC85276t(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85276t[] m268043a() {
        return new EnumC85276t[]{f351887g, f351888h, f351889i, f351890j, f351891k, f351892l, f351893m};
    }

    public static EnumC85276t valueOf(String str) {
        return (EnumC85276t) Enum.valueOf(EnumC85276t.class, str);
    }

    public static EnumC85276t[] values() {
        return (EnumC85276t[]) f351894n.clone();
    }
}
