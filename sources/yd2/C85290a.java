package yd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import md0.mt0;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LobHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/xx1;", "Lmd0/mt0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/xx1;)Lmd0/mt0;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yd2.a */
/* loaded from: classes19.dex */
public final class C85290a {

    /* compiled from: LobHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yd2.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f351960a;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206403g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206404h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xx1.f206405i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xx1.f206406j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[xx1.f206407k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[xx1.f206408l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[xx1.f206409m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[xx1.f206410n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[xx1.f206411o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[xx1.f206412p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f351960a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final mt0 m268073a(xx1 xx1Var) {
        switch (xx1Var == null ? -1 : a.f351960a[xx1Var.ordinal()]) {
            case -1:
            case 10:
                return mt0.f195974p;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return mt0.f195965g;
            case 2:
                return mt0.f195966h;
            case 3:
                return mt0.f195967i;
            case 4:
                return mt0.f195968j;
            case 5:
                return mt0.f195969k;
            case 6:
                return mt0.f195970l;
            case 7:
                return mt0.f195971m;
            case 8:
                return mt0.f195972n;
            case 9:
                return mt0.f195973o;
        }
    }
}
