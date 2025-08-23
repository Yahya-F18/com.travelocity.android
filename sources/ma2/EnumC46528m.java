package ma2;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PostPurchaseConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lma2/m;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.m */
/* loaded from: classes19.dex */
public final class EnumC46528m {

    /* renamed from: d */
    public static final EnumC46528m f186620d = new EnumC46528m("RESIDENCY_CHANGE", 0);

    /* renamed from: e */
    public static final EnumC46528m f186621e = new EnumC46528m(OneKeyLoyaltyFragment.DEFAULT, 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC46528m[] f186622f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f186623g;

    static {
        EnumC46528m[] enumC46528mArrM146552a = m146552a();
        f186622f = enumC46528mArrM146552a;
        f186623g = EnumEntriesKt.m123683a(enumC46528mArrM146552a);
    }

    public EnumC46528m(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46528m[] m146552a() {
        return new EnumC46528m[]{f186620d, f186621e};
    }

    public static EnumC46528m valueOf(String str) {
        return (EnumC46528m) Enum.valueOf(EnumC46528m.class, str);
    }

    public static EnumC46528m[] values() {
        return (EnumC46528m[]) f186622f.clone();
    }
}
