package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import kb2.TripItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.cr3;
import md0.cx3;
import md0.vl2;
import md0.vp4;
import org.jetbrains.annotations.NotNull;
import s30.TripsNavigateToViewAction;
import s30.TripsUnsaveItemFromTripAction;

/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u0014*\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001c\u001a\u00020\u001b*\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lmd0/vp4;", "Leb2/n0;", PhoneLaunchActivity.TAG, "(Lmd0/vp4;)Leb2/n0;", "Ls30/zf$b;", "Leb2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/zf$b;)Leb2/d;", "Ls30/zf$c;", "Leb2/m0;", "e", "(Ls30/zf$c;)Leb2/m0;", "Lmd0/cx3;", "Leb2/j0;", "d", "(Lmd0/cx3;)Leb2/j0;", "Ls30/po$c;", "Lkb2/h0;", "g", "(Ls30/po$c;)Lkb2/h0;", "Lmd0/cr3;", "Leb2/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/cr3;)Leb2/o;", "h", "(Leb2/o;)Lmd0/cr3;", "Lmd0/vl2;", "Leb2/k;", "b", "(Lmd0/vl2;)Leb2/k;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.u */
/* loaded from: classes19.dex */
public final class C24463u {

    /* compiled from: TripsAction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.u$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f87086a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f87087b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f87088c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f87089d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f87090e;

        static {
            int[] iArr = new int[vp4.values().length];
            try {
                iArr[vp4.f204951g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vp4.f204958n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vp4.f204959o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[vp4.f204961q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[vp4.f204962r.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[vp4.f204963s.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[vp4.f204964t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[vp4.f204965u.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[vp4.f204966v.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[vp4.f204967w.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[vp4.f204968x.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[vp4.f204970z.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[vp4.f204932A.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[vp4.f204934C.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[vp4.f204935D.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[vp4.f204936E.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[vp4.f204937F.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[vp4.f204938G.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[vp4.f204939H.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[vp4.f204940I.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[vp4.f204941J.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[vp4.f204942K.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[vp4.f204943L.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[vp4.f204944M.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[vp4.f204933B.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            f87086a = iArr;
            int[] iArr2 = new int[cx3.values().length];
            try {
                iArr2[cx3.f189468g.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[cx3.f189469h.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[cx3.f189470i.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            f87087b = iArr2;
            int[] iArr3 = new int[cr3.values().length];
            try {
                iArr3[cr3.f189359j.ordinal()] = 1;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[cr3.f189356g.ordinal()] = 2;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[cr3.f189358i.ordinal()] = 3;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[cr3.f189357h.ordinal()] = 4;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[cr3.f189360k.ordinal()] = 5;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[cr3.f189361l.ordinal()] = 6;
            } catch (NoSuchFieldError unused34) {
            }
            f87088c = iArr3;
            int[] iArr4 = new int[EnumC24457o.values().length];
            try {
                iArr4[EnumC24457o.f87043f.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr4[EnumC24457o.f87041d.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr4[EnumC24457o.f87042e.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr4[EnumC24457o.f87045h.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr4[EnumC24457o.f87046i.ordinal()] = 5;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr4[EnumC24457o.f87044g.ordinal()] = 6;
            } catch (NoSuchFieldError unused40) {
            }
            f87089d = iArr4;
            int[] iArr5 = new int[vl2.values().length];
            try {
                iArr5[vl2.f204840u.ordinal()] = 1;
            } catch (NoSuchFieldError unused41) {
            }
            f87090e = iArr5;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EssentialInfoItemData m72271a(@NotNull TripsNavigateToViewAction.EssentialInfoItem essentialInfoItem) {
        Intrinsics.checkNotNullParameter(essentialInfoItem, "<this>");
        return new EssentialInfoItemData(essentialInfoItem.getItemId());
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC24449k m72272b(@NotNull vl2 vl2Var) {
        Intrinsics.checkNotNullParameter(vl2Var, "<this>");
        return a.f87090e[vl2Var.ordinal()] == 1 ? EnumC24449k.f86994d : EnumC24449k.f86995e;
    }

    @NotNull
    /* renamed from: c */
    public static final EnumC24457o m72273c(@NotNull cr3 cr3Var) {
        Intrinsics.checkNotNullParameter(cr3Var, "<this>");
        switch (a.f87088c[cr3Var.ordinal()]) {
        }
        return EnumC24457o.f87046i;
    }

    @NotNull
    /* renamed from: d */
    public static final EnumC24448j0 m72274d(@NotNull cx3 cx3Var) {
        Intrinsics.checkNotNullParameter(cx3Var, "<this>");
        int i14 = a.f87087b[cx3Var.ordinal()];
        if (i14 == 1) {
            return EnumC24448j0.f86989d;
        }
        if (i14 == 2) {
            return EnumC24448j0.f86990e;
        }
        if (i14 == 3) {
            return EnumC24448j0.f86991f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: e */
    public static final TripsViewFilterData m72275e(@NotNull TripsNavigateToViewAction.ViewFilter viewFilter) {
        Intrinsics.checkNotNullParameter(viewFilter, "<this>");
        return new TripsViewFilterData(viewFilter.getFilter());
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC24456n0 m72276f(@NotNull vp4 vp4Var) {
        Intrinsics.checkNotNullParameter(vp4Var, "<this>");
        switch (a.f87086a[vp4Var.ordinal()]) {
            case 1:
                return EnumC24456n0.f87018d;
            case 2:
                return EnumC24456n0.f87019e;
            case 3:
                return EnumC24456n0.f87020f;
            case 4:
                return EnumC24456n0.f87021g;
            case 5:
                return EnumC24456n0.f87022h;
            case 6:
                return EnumC24456n0.f87023i;
            case 7:
                return EnumC24456n0.f87024j;
            case 8:
                return EnumC24456n0.f87025k;
            case 9:
                return EnumC24456n0.f87026l;
            case 10:
                return EnumC24456n0.f87027m;
            case 11:
                return EnumC24456n0.f87028n;
            case 12:
                return EnumC24456n0.f87029o;
            case 13:
                return EnumC24456n0.f87030p;
            case 14:
                return EnumC24456n0.f87031q;
            case 15:
                return EnumC24456n0.f87032r;
            case 16:
                return EnumC24456n0.f87033s;
            case 17:
                return EnumC24456n0.f87034t;
            case 18:
                return EnumC24456n0.f87035u;
            case 19:
                return EnumC24456n0.f87036v;
            case 20:
                return EnumC24456n0.f87037w;
            case 21:
                return EnumC24456n0.f87038x;
            case 22:
                return EnumC24456n0.f87039y;
            case ConnectionResult.API_DISABLED /* 23 */:
                return EnumC24456n0.f87040z;
            case 24:
                return EnumC24456n0.f87013A;
            case 25:
                return EnumC24456n0.f87014B;
            default:
                return EnumC24456n0.f87015C;
        }
    }

    @NotNull
    /* renamed from: g */
    public static final TripItem m72277g(@NotNull TripsUnsaveItemFromTripAction.TripItem tripItem) {
        Intrinsics.checkNotNullParameter(tripItem, "<this>");
        return new TripItem(tripItem.getFilter(), tripItem.getTripItemId(), tripItem.getTripViewId());
    }

    @NotNull
    /* renamed from: h */
    public static final cr3 m72278h(@NotNull EnumC24457o enumC24457o) {
        Intrinsics.checkNotNullParameter(enumC24457o, "<this>");
        switch (a.f87089d[enumC24457o.ordinal()]) {
            case 1:
                return cr3.f189359j;
            case 2:
                return cr3.f189356g;
            case 3:
                return cr3.f189358i;
            case 4:
                return cr3.f189360k;
            case 5:
                return cr3.f189361l;
            case 6:
                return cr3.f189357h;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
