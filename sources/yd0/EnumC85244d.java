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
/* compiled from: AspectRatio.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lyd0/d;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "l", "m", "n", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.d */
/* loaded from: classes17.dex */
public final class EnumC85244d {

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351739f;

    /* renamed from: g */
    public static final EnumC85244d f351740g = new EnumC85244d("FOUR_ONE", 0, "FOUR_ONE");

    /* renamed from: h */
    public static final EnumC85244d f351741h = new EnumC85244d("FOUR_THREE", 1, "FOUR_THREE");

    /* renamed from: i */
    public static final EnumC85244d f351742i = new EnumC85244d("ONE_ONE", 2, "ONE_ONE");

    /* renamed from: j */
    public static final EnumC85244d f351743j = new EnumC85244d("SIXTEEN_NINE", 3, "SIXTEEN_NINE");

    /* renamed from: k */
    public static final EnumC85244d f351744k = new EnumC85244d("THREE_FOUR", 4, "THREE_FOUR");

    /* renamed from: l */
    public static final EnumC85244d f351745l = new EnumC85244d("THREE_TWO", 5, "THREE_TWO");

    /* renamed from: m */
    public static final EnumC85244d f351746m = new EnumC85244d("TWENTY_ONE_NINE", 6, "TWENTY_ONE_NINE");

    /* renamed from: n */
    public static final EnumC85244d f351747n = new EnumC85244d("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ EnumC85244d[] f351748o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f351749p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC85244d[] enumC85244dArrM267950a = m267950a();
        f351748o = enumC85244dArrM267950a;
        f351749p = EnumEntriesKt.m123683a(enumC85244dArrM267950a);
        INSTANCE = new Companion(null);
        f351739f = new C46474g0("AspectRatio", C41063f.m123530q("FOUR_ONE", "FOUR_THREE", "ONE_ONE", "SIXTEEN_NINE", "THREE_FOUR", "THREE_TWO", "TWENTY_ONE_NINE"));
    }

    public EnumC85244d(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85244d[] m267950a() {
        return new EnumC85244d[]{f351740g, f351741h, f351742i, f351743j, f351744k, f351745l, f351746m, f351747n};
    }

    public static EnumC85244d valueOf(String str) {
        return (EnumC85244d) Enum.valueOf(EnumC85244d.class, str);
    }

    public static EnumC85244d[] values() {
        return (EnumC85244d[]) f351748o.clone();
    }
}
