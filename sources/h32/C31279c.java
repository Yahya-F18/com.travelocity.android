package h32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.r92;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68177b;

/* compiled from: CrossSellCardExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/r92;", "Lsb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/r92;)Lsb3/b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h32.c */
/* loaded from: classes19.dex */
public final class C31279c {

    /* compiled from: CrossSellCardExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h32.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f117168a;

        static {
            int[] iArr = new int[r92.values().length];
            try {
                iArr[r92.f199020g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r92.f199021h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r92.f199022i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f117168a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC68177b m93217a(r92 r92Var) {
        int i14 = r92Var == null ? -1 : a.f117168a[r92Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC68177b.f272713e : EnumC68177b.f272714f : EnumC68177b.f272713e : EnumC68177b.f272722n;
    }
}
