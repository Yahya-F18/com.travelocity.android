package xe2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import md0.cm3;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SponsoredContentLazyFetch.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lxe2/o;", "", "Lmd0/cm3;", "type", "", "prefetchItemFactor", "<init>", "(Ljava/lang/String;ILmd0/cm3;I)V", "d", "Lmd0/cm3;", "getType", "()Lmd0/cm3;", "e", "I", "b", "()I", PhoneLaunchActivity.TAG, "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe2.o */
/* loaded from: classes19.dex */
public final class EnumC82620o {

    /* renamed from: f */
    public static final EnumC82620o f341110f;

    /* renamed from: g */
    public static final EnumC82620o f341111g;

    /* renamed from: h */
    public static final /* synthetic */ EnumC82620o[] f341112h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f341113i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final cm3 type;

    /* renamed from: e, reason: from kotlin metadata */
    public final int prefetchItemFactor;

    static {
        cm3 cm3Var = cm3.f189269i;
        f341110f = new EnumC82620o("BRAND_RESULT_LISTING_CARS_FOR_VARIANT_ONE", 0, cm3Var, 3);
        f341111g = new EnumC82620o("BRAND_RESULT_LISTING_CARS_FOR_VARIANT_TWO", 1, cm3Var, 2);
        EnumC82620o[] enumC82620oArrM260968a = m260968a();
        f341112h = enumC82620oArrM260968a;
        f341113i = EnumEntriesKt.m123683a(enumC82620oArrM260968a);
    }

    public EnumC82620o(String str, int i14, cm3 cm3Var, int i15) {
        this.type = cm3Var;
        this.prefetchItemFactor = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC82620o[] m260968a() {
        return new EnumC82620o[]{f341110f, f341111g};
    }

    public static EnumC82620o valueOf(String str) {
        return (EnumC82620o) Enum.valueOf(EnumC82620o.class, str);
    }

    public static EnumC82620o[] values() {
        return (EnumC82620o[]) f341112h.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getPrefetchItemFactor() {
        return this.prefetchItemFactor;
    }
}
