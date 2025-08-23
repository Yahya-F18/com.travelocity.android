package su1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.bm0;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;

/* compiled from: EGDSExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/bm0;", "Li2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/bm0;)Li2/k;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: su1.d1 */
/* loaded from: classes18.dex */
public final class C69741d1 {

    /* compiled from: EGDSExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: su1.d1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f279419a;

        static {
            int[] iArr = new int[bm0.values().length];
            try {
                iArr[bm0.f188609h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bm0.f188612k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f279419a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C33520k m217770a(bm0 bm0Var) {
        int i14 = bm0Var == null ? -1 : a.f279419a[bm0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? C33520k.INSTANCE.m99540c() : C33520k.INSTANCE.m99541d() : C33520k.INSTANCE.m99539b();
    }
}
