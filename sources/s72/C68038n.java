package s72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.FontWeight;
import kotlin.Metadata;
import md0.tn3;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextWeightExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lmd0/tn3;", "Lmd3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/tn3;)Lmd3/d;", "Lc2/d0;", "b", "(Lmd0/tn3;)Lc2/d0;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.n */
/* loaded from: classes19.dex */
public final class C68038n {

    /* compiled from: TextWeightExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.n$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272076a;

        static {
            int[] iArr = new int[tn3.values().length];
            try {
                iArr[tn3.f201666i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[tn3.f201665h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[tn3.f201664g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f272076a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC52076d m213519a(tn3 tn3Var) {
        int i14 = tn3Var == null ? -1 : a.f272076a[tn3Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC52076d.f208148e : EnumC52076d.f208150g : EnumC52076d.f208149f : EnumC52076d.f208148e;
    }

    @NotNull
    /* renamed from: b */
    public static final FontWeight m213520b(tn3 tn3Var) {
        int i14 = tn3Var == null ? -1 : a.f272076a[tn3Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? FontWeight.INSTANCE.m31078d() : FontWeight.INSTANCE.m31075a() : FontWeight.INSTANCE.m31077c() : FontWeight.INSTANCE.m31078d();
    }
}
