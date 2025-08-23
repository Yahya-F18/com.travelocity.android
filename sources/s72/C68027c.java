package s72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.io0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSParagraphExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/io0;", "Lmd3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/io0;)Lmd3/e;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.c */
/* loaded from: classes19.dex */
public final class C68027c {

    /* compiled from: EGDSParagraphExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272060a;

        static {
            int[] iArr = new int[io0.values().length];
            try {
                iArr[io0.f193081g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[io0.f193082h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[io0.f193083i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f272060a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC52077e m213496a(io0 io0Var) {
        int i14 = io0Var == null ? -1 : a.f272060a[io0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? AbstractC52077e.o.f208290b : AbstractC52077e.q.f208310b : AbstractC52077e.p.f208300b : AbstractC52077e.o.f208290b;
    }
}
