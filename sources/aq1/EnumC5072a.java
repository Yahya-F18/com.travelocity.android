package aq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AttachTelemetryConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Laq1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aq1.a */
/* loaded from: classes18.dex */
public final class EnumC5072a {

    /* renamed from: d */
    public static final EnumC5072a f27539d = new EnumC5072a("Coachmark", 0);

    /* renamed from: e */
    public static final EnumC5072a f27540e = new EnumC5072a("PML", 1);

    /* renamed from: f */
    public static final EnumC5072a f27541f = new EnumC5072a("DemandSurgeCard", 2);

    /* renamed from: g */
    public static final EnumC5072a f27542g = new EnumC5072a("ImageLinkCard", 3);

    /* renamed from: h */
    public static final EnumC5072a f27543h = new EnumC5072a("GenericDismissibleDiscoveryCard", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC5072a[] f27544i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f27545j;

    static {
        EnumC5072a[] enumC5072aArrM23992a = m23992a();
        f27544i = enumC5072aArrM23992a;
        f27545j = EnumEntriesKt.m123683a(enumC5072aArrM23992a);
    }

    public EnumC5072a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC5072a[] m23992a() {
        return new EnumC5072a[]{f27539d, f27540e, f27541f, f27542g, f27543h};
    }

    public static EnumC5072a valueOf(String str) {
        return (EnumC5072a) Enum.valueOf(EnumC5072a.class, str);
    }

    public static EnumC5072a[] values() {
        return (EnumC5072a[]) f27544i.clone();
    }
}
