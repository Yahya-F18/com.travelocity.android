package q22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lq22/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.g */
/* loaded from: classes19.dex */
public final class EnumC61869g {

    /* renamed from: d */
    public static final EnumC61869g f246019d = new EnumC61869g("LOADING", 0);

    /* renamed from: e */
    public static final EnumC61869g f246020e = new EnumC61869g("DETAILS_AVAILABLE", 1);

    /* renamed from: f */
    public static final EnumC61869g f246021f = new EnumC61869g("ERROR", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC61869g[] f246022g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f246023h;

    static {
        EnumC61869g[] enumC61869gArrM193013a = m193013a();
        f246022g = enumC61869gArrM193013a;
        f246023h = EnumEntriesKt.m123683a(enumC61869gArrM193013a);
    }

    public EnumC61869g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61869g[] m193013a() {
        return new EnumC61869g[]{f246019d, f246020e, f246021f};
    }

    public static EnumC61869g valueOf(String str) {
        return (EnumC61869g) Enum.valueOf(EnumC61869g.class, str);
    }

    public static EnumC61869g[] values() {
        return (EnumC61869g[]) f246022g.clone();
    }
}
