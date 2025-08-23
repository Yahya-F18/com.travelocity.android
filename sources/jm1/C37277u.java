package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.if3;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/if3;", "Ljm1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/if3;)Ljm1/d;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.u */
/* loaded from: classes18.dex */
public final class C37277u {

    /* compiled from: CheckoutSignal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm1.u$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f143185a;

        static {
            int[] iArr = new int[if3.values().length];
            try {
                iArr[if3.f192949t.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[if3.f192940k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[if3.f192948s.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[if3.f192936g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[if3.f192938i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[if3.f192939j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[if3.f192942m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[if3.f192943n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[if3.f192945p.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[if3.f192955z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[if3.f192944o.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[if3.f192947r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f143185a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC37216d m111458a(@NotNull if3 if3Var) {
        Intrinsics.checkNotNullParameter(if3Var, "<this>");
        switch (a.f143185a[if3Var.ordinal()]) {
            case 1:
                return EnumC37216d.f143029o;
            case 2:
                return EnumC37216d.f143023i;
            case 3:
                return EnumC37216d.f143028n;
            case 4:
                return EnumC37216d.f143018d;
            case 5:
                return EnumC37216d.f143019e;
            case 6:
                return EnumC37216d.f143022h;
            case 7:
                return EnumC37216d.f143025k;
            case 8:
                return EnumC37216d.f143026l;
            case 9:
                return EnumC37216d.f143027m;
            case 10:
                return EnumC37216d.f143031q;
            case 11:
                return EnumC37216d.f143033s;
            case 12:
                return EnumC37216d.f143040z;
            default:
                return EnumC37216d.f143030p;
        }
    }
}
