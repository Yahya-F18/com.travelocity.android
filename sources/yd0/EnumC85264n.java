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
/* compiled from: EGDSButtonStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lyd0/n;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.n */
/* loaded from: classes17.dex */
public final class EnumC85264n {

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351831f;

    /* renamed from: g */
    public static final EnumC85264n f351832g = new EnumC85264n("PRIMARY", 0, "PRIMARY");

    /* renamed from: h */
    public static final EnumC85264n f351833h = new EnumC85264n("SECONDARY", 1, "SECONDARY");

    /* renamed from: i */
    public static final EnumC85264n f351834i = new EnumC85264n("TERTIARY", 2, "TERTIARY");

    /* renamed from: j */
    public static final EnumC85264n f351835j = new EnumC85264n("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC85264n[] f351836k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f351837l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC85264n[] enumC85264nArrM268004a = m268004a();
        f351836k = enumC85264nArrM268004a;
        f351837l = EnumEntriesKt.m123683a(enumC85264nArrM268004a);
        INSTANCE = new Companion(null);
        f351831f = new C46474g0("EGDSButtonStyle", C41063f.m123530q("PRIMARY", "SECONDARY", "TERTIARY"));
    }

    public EnumC85264n(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85264n[] m268004a() {
        return new EnumC85264n[]{f351832g, f351833h, f351834i, f351835j};
    }

    public static EnumC85264n valueOf(String str) {
        return (EnumC85264n) Enum.valueOf(EnumC85264n.class, str);
    }

    public static EnumC85264n[] values() {
        return (EnumC85264n[]) f351836k.clone();
    }
}
