package to1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.EnumC49272mm;
import md0.EnumC49889pk;
import md0.ExposureInput;
import md0.cl0;
import md0.mp2;
import md0.mw2;
import md0.uh1;
import md0.vh1;
import md0.wh1;
import md0.yf0;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentCardConfiguration;
import p513pi.PaymentCardDetailsCVVField;
import p513pi.PaymentCardDetailsNumberField;
import p513pi.PaymentCardFormatPatterns;
import p513pi.PaymentCardNumberLuhnValidation;
import p513pi.PaymentDialogElement;
import p513pi.PaymentEgdsMaxLengthInputValidation;
import p513pi.PaymentEgdsMinLengthInputValidation;
import p513pi.PaymentEgdsRegexInputValidation;
import p513pi.PaymentEgdsRequiredInputValidation;
import p513pi.PaymentIconDialog;
import p513pi.PaymentTitledImageDialogContent;
import p513pi.PaymentsTextInputField;
import vd0.EgdsMaxLengthInputValidation;
import vd0.EgdsMinLengthInputValidation;
import vd0.EgdsRegexInputValidation;
import vd0.EgdsRequiredInputValidation;
import vd0.EgdsTextInputField;
import vd0.Icon;
import vd0.Image;
import vd0.PaymentAllowedBrandValidation;
import vd0.PaymentCardConfiguration;
import vd0.PaymentCardDetailsCVVField;
import vd0.PaymentCardDetailsNumberField;
import vd0.PaymentCardFormatPatterns;
import vd0.PaymentCardTypePattern;
import vd0.PaymentDialogButton;
import vd0.PaymentDialogContent;
import vd0.PaymentDialogElement;
import vd0.PaymentIconDialog;
import yd0.ClientInfoInput;
import yd0.ContextInput;
import yd0.DebugContextInput;
import yd0.DeviceInput;
import yd0.EnumC85240b;
import yd0.EnumC85246e;
import yd0.EnumC85262m;
import yd0.EnumC85264n;
import yd0.EnumC85269p0;
import yd0.EnumC85276t;
import yd0.EnumC85277t0;
import yd0.EnumC85278u;
import yd0.EnumC85280v;
import yd0.IdentityInput;

/* compiled from: PaymentMapper.kt */
@Metadata(m122959d1 = {"\u0000ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0014\u001a#\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0014\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a#\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0010H\u0002¢\u0006\u0004\b%\u0010\u0014\u001a#\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0010H\u0002¢\u0006\u0004\b(\u0010\u0014\u001a#\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u0010H\u0002¢\u0006\u0004\b+\u0010\u0014\u001a\u0013\u0010.\u001a\u00020-*\u00020,H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0013\u00102\u001a\u000201*\u000200H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00106\u001a\u000205*\u000204H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u0010:\u001a\u000209*\u000208H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010>\u001a\u00020=*\u00020<H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0013\u0010B\u001a\u00020A*\u00020@H\u0002¢\u0006\u0004\bB\u0010C\u001a\u0013\u0010F\u001a\u00020E*\u00020DH\u0002¢\u0006\u0004\bF\u0010G\u001a\u001f\u0010K\u001a\b\u0012\u0004\u0012\u00020J0H*\b\u0012\u0004\u0012\u00020I0HH\u0002¢\u0006\u0004\bK\u0010L\u001a\u0013\u0010O\u001a\u00020N*\u00020MH\u0002¢\u0006\u0004\bO\u0010P\u001a\u0013\u0010S\u001a\u00020R*\u00020QH\u0002¢\u0006\u0004\bS\u0010T\u001a\u0013\u0010W\u001a\u00020V*\u00020UH\u0002¢\u0006\u0004\bW\u0010X\u001a\u0013\u0010[\u001a\u00020Z*\u00020YH\u0002¢\u0006\u0004\b[\u0010\\\u001a\u0013\u0010_\u001a\u00020^*\u00020]H\u0002¢\u0006\u0004\b_\u0010`\u001a\u001f\u0010c\u001a\b\u0012\u0004\u0012\u00020b0H*\b\u0012\u0004\u0012\u00020a0HH\u0002¢\u0006\u0004\bc\u0010L\u001a\u0013\u0010f\u001a\u00020e*\u00020dH\u0002¢\u0006\u0004\bf\u0010g\u001a\u0013\u0010j\u001a\u00020i*\u00020hH\u0002¢\u0006\u0004\bj\u0010k\u001a\u0013\u0010n\u001a\u00020m*\u00020lH\u0002¢\u0006\u0004\bn\u0010o\u001a\u0013\u0010r\u001a\u00020q*\u00020pH\u0002¢\u0006\u0004\br\u0010s\u001a\u0013\u0010v\u001a\u00020u*\u00020tH\u0002¢\u0006\u0004\bv\u0010w¨\u0006x"}, m122960d2 = {"Lpi/w0;", "Lvd0/v;", "p", "(Lpi/w0;)Lvd0/v;", "Lpi/d1;", "Lvd0/w;", "B", "(Lpi/d1;)Lvd0/w;", "Lmd0/mp2;", "Lyd0/p0;", "C", "(Lmd0/mp2;)Lyd0/p0;", "Lmd0/u40;", "Lyd0/h;", "w", "(Lmd0/u40;)Lyd0/h;", "Lma/w0;", "Lmd0/z00;", "Lyd0/g;", Defaults.ABLY_VERSION_PARAM, "(Lma/w0;)Lma/w0;", "Lmd0/xd0;", "Lyd0/k;", "x", "Lmd0/pk;", "Lyd0/b;", "t", "Lmd0/xf0;", "Lyd0/l;", "y", "(Lmd0/xf0;)Lyd0/l;", "Lmd0/yf0;", "Lyd0/m;", "z", "(Lmd0/yf0;)Lyd0/m;", "Lmd0/mw2;", "Lyd0/t0;", "D", "Lmd0/ck1;", "Lyd0/w;", "A", "Lmd0/mm;", "Lyd0/e;", "u", "Lpi/w0$a;", "Lvd0/v$a;", "d", "(Lpi/w0$a;)Lvd0/v$a;", "Lpi/d1$b;", "Lvd0/w$b;", "e", "(Lpi/d1$b;)Lvd0/w$b;", "Lpi/d1$a;", "Lvd0/w$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpi/d1$a;)Lvd0/w$a;", "Lpi/j2$a;", "Lvd0/c0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpi/j2$a;)Lvd0/c0$a;", "Lpi/p0;", "Lvd0/u;", "o", "(Lpi/p0;)Lvd0/u;", "Lpi/p0$a;", "Lvd0/u$a;", "b", "(Lpi/p0$a;)Lvd0/u$a;", "Lpi/j1;", "Lvd0/x;", "q", "(Lpi/j1;)Lvd0/x;", "", "Lpi/j1$a;", "Lvd0/x$a;", "n", "(Ljava/util/List;)Ljava/util/List;", "Lpi/o1;", "Lvd0/z;", "r", "(Lpi/o1;)Lvd0/z;", "Lmd0/cl0;", "Lyd0/n;", "g", "(Lmd0/cl0;)Lyd0/n;", "Lpi/j2$b;", "Lvd0/c0$b;", PhoneLaunchActivity.TAG, "(Lpi/j2$b;)Lvd0/c0$b;", "Lpi/w0$b;", "Lvd0/v$b;", "l", "(Lpi/w0$b;)Lvd0/v$b;", "Lpi/k5;", "Lvd0/m;", "h", "(Lpi/k5;)Lvd0/m;", "Lpi/k5$c;", "Lvd0/m$c;", "E", "Lpi/k5$a;", "Lvd0/m$a;", "m", "(Lpi/k5$a;)Lvd0/m$a;", "Lpi/k5$b;", "Lvd0/m$b;", "s", "(Lpi/k5$b;)Lvd0/m$b;", "Lmd0/vh1;", "Lyd0/u;", "j", "(Lmd0/vh1;)Lyd0/u;", "Lmd0/uh1;", "Lyd0/t;", "i", "(Lmd0/uh1;)Lyd0/t;", "Lmd0/wh1;", "Lyd0/v;", "k", "(Lmd0/wh1;)Lyd0/v;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: to1.d */
/* loaded from: classes18.dex */
public final class C73802d {

    /* compiled from: PaymentMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: to1.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f298184a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f298185b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f298186c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f298187d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f298188e;

        static {
            int[] iArr = new int[yf0.values().length];
            try {
                iArr[yf0.f206728g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yf0.f206729h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yf0.f206730i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[yf0.f206731j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[yf0.f206732k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[yf0.f206733l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[yf0.f206734m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f298184a = iArr;
            int[] iArr2 = new int[cl0.values().length];
            try {
                iArr2[cl0.f189242g.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[cl0.f189243h.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[cl0.f189244i.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[cl0.f189245j.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f298185b = iArr2;
            int[] iArr3 = new int[vh1.values().length];
            try {
                iArr3[vh1.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[vh1.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[vh1.STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[vh1.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[vh1.UNKNOWN__.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            f298186c = iArr3;
            int[] iArr4 = new int[uh1.values().length];
            try {
                iArr4[uh1.EXTRA_SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[uh1.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[uh1.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[uh1.MEDIUM_LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[uh1.SMALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[uh1.XLARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[uh1.UNKNOWN__.ordinal()] = 7;
            } catch (NoSuchFieldError unused23) {
            }
            f298187d = iArr4;
            int[] iArr5 = new int[wh1.values().length];
            try {
                iArr5[wh1.f368260default.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[wh1.emphasis.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[wh1.negative.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[wh1.positive.ordinal()] = 4;
            } catch (NoSuchFieldError unused27) {
            }
            f298188e = iArr5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public static final AbstractC46506w0<IdentityInput> m232779A(AbstractC46506w0<md0.IdentityInput> abstractC46506w0) {
        AbstractC46506w0.Present presentM146518b;
        if (!(abstractC46506w0 instanceof AbstractC46506w0.Present)) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        md0.IdentityInput identityInput = (md0.IdentityInput) ((AbstractC46506w0.Present) abstractC46506w0).m146515a();
        return (identityInput == null || (presentM146518b = AbstractC46506w0.INSTANCE.m146518b(new IdentityInput(m232804u(identityInput.m148362a()), identityInput.getDuaid(), identityInput.m148364c(), identityInput.m148365d()))) == null) ? AbstractC46506w0.INSTANCE.m146518b(null) : presentM146518b;
    }

    @NotNull
    /* renamed from: B */
    public static final PaymentCardDetailsNumberField m232780B(@NotNull p513pi.PaymentCardDetailsNumberField paymentCardDetailsNumberField) {
        Intrinsics.checkNotNullParameter(paymentCardDetailsNumberField, "<this>");
        return new PaymentCardDetailsNumberField(m232788e(paymentCardDetailsNumberField.getContent()), m232786c(paymentCardDetailsNumberField.getCardConfig()));
    }

    @NotNull
    /* renamed from: C */
    public static final EnumC85269p0 m232781C(@NotNull mp2 mp2Var) {
        Intrinsics.checkNotNullParameter(mp2Var, "<this>");
        String rawValue = mp2Var.getRawValue();
        return Intrinsics.m123810e(rawValue, mp2.f195867h.getRawValue()) ? EnumC85269p0.f351859g : Intrinsics.m123810e(rawValue, mp2.f195869j.getRawValue()) ? EnumC85269p0.f351861i : Intrinsics.m123810e(rawValue, mp2.f195871l.getRawValue()) ? EnumC85269p0.f351863k : Intrinsics.m123810e(rawValue, mp2.f195875p.getRawValue()) ? EnumC85269p0.f351866n : EnumC85269p0.f351867o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public static final AbstractC46506w0<EnumC85277t0> m232782D(AbstractC46506w0<? extends mw2> abstractC46506w0) {
        String rawValue;
        if (!(abstractC46506w0 instanceof AbstractC46506w0.Present)) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        mw2 mw2Var = (mw2) ((AbstractC46506w0.Present) abstractC46506w0).m146515a();
        if (mw2Var != null && (rawValue = mw2Var.getRawValue()) != null) {
            AbstractC46506w0.Present presentM146518b = Intrinsics.m123810e(rawValue, mw2.f196037h.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85277t0.f351900h) : Intrinsics.m123810e(rawValue, mw2.f196036g.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85277t0.f351899g) : AbstractC46506w0.INSTANCE.m146518b(EnumC85277t0.f351901i);
            if (presentM146518b != null) {
                return presentM146518b;
            }
        }
        return AbstractC46506w0.INSTANCE.m146518b(null);
    }

    /* renamed from: E */
    public static final List<EgdsTextInputField.Validation> m232783E(List<PaymentsTextInputField.Validation> list) {
        List<PaymentsTextInputField.Validation> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (PaymentsTextInputField.Validation validation : list2) {
            String str = validation.get__typename();
            PaymentEgdsRegexInputValidation paymentEgdsRegexInputValidation = validation.getPaymentEgdsRegexInputValidation();
            PaymentAllowedBrandValidation paymentAllowedBrandValidation = null;
            EgdsRegexInputValidation egdsRegexInputValidation = paymentEgdsRegexInputValidation != null ? new EgdsRegexInputValidation(paymentEgdsRegexInputValidation.getErrorMessage(), paymentEgdsRegexInputValidation.getPattern()) : null;
            PaymentEgdsMaxLengthInputValidation paymentEgdsMaxLengthInputValidation = validation.getPaymentEgdsMaxLengthInputValidation();
            EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = paymentEgdsMaxLengthInputValidation != null ? new EgdsMaxLengthInputValidation(paymentEgdsMaxLengthInputValidation.getErrorMessage(), paymentEgdsMaxLengthInputValidation.getMaxLength()) : null;
            PaymentEgdsMinLengthInputValidation paymentEgdsMinLengthInputValidation = validation.getPaymentEgdsMinLengthInputValidation();
            EgdsMinLengthInputValidation egdsMinLengthInputValidation = paymentEgdsMinLengthInputValidation != null ? new EgdsMinLengthInputValidation(paymentEgdsMinLengthInputValidation.getErrorMessage(), paymentEgdsMinLengthInputValidation.getMinLength()) : null;
            PaymentEgdsRequiredInputValidation paymentEgdsRequiredInputValidation = validation.getPaymentEgdsRequiredInputValidation();
            EgdsRequiredInputValidation egdsRequiredInputValidation = paymentEgdsRequiredInputValidation != null ? new EgdsRequiredInputValidation(paymentEgdsRequiredInputValidation.getErrorMessage()) : null;
            PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation = validation.getPaymentCardNumberLuhnValidation();
            vd0.PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation2 = paymentCardNumberLuhnValidation != null ? new vd0.PaymentCardNumberLuhnValidation(paymentCardNumberLuhnValidation.getErrorMessage()) : null;
            p513pi.PaymentAllowedBrandValidation paymentAllowedBrandValidation2 = validation.getPaymentAllowedBrandValidation();
            if (paymentAllowedBrandValidation2 != null) {
                paymentAllowedBrandValidation = new PaymentAllowedBrandValidation(paymentAllowedBrandValidation2.m187744a(), paymentAllowedBrandValidation2.getErrorMessage());
            }
            arrayList.add(new EgdsTextInputField.Validation(str, egdsRegexInputValidation, egdsRequiredInputValidation, egdsMaxLengthInputValidation, egdsMinLengthInputValidation, paymentCardNumberLuhnValidation2, paymentAllowedBrandValidation));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final PaymentDialogElement.Button m232784a(PaymentDialogElement.Button button) {
        return new PaymentDialogElement.Button("PaymentDialogButton", new PaymentDialogButton(button.getText(), m232790g(button.getType())));
    }

    /* renamed from: b */
    public static final PaymentCardConfiguration.CardPatterns m232785b(PaymentCardConfiguration.CardPatterns cardPatterns) {
        return new PaymentCardConfiguration.CardPatterns(cardPatterns.get__typename(), m232800q(cardPatterns.getPaymentCardFormatPatterns()));
    }

    /* renamed from: c */
    public static final PaymentCardDetailsNumberField.CardConfig m232786c(PaymentCardDetailsNumberField.CardConfig cardConfig) {
        return new PaymentCardDetailsNumberField.CardConfig(cardConfig.get__typename(), m232798o(cardConfig.getPaymentCardConfiguration()));
    }

    /* renamed from: d */
    public static final PaymentCardDetailsCVVField.Content m232787d(PaymentCardDetailsCVVField.Content content) {
        return new PaymentCardDetailsCVVField.Content(content.get__typename(), m232791h(content.getPaymentsTextInputField()));
    }

    /* renamed from: e */
    public static final PaymentCardDetailsNumberField.Content m232788e(PaymentCardDetailsNumberField.Content content) {
        return new PaymentCardDetailsNumberField.Content(content.get__typename(), m232791h(content.getPaymentsTextInputField()));
    }

    /* renamed from: f */
    public static final PaymentDialogElement.Content m232789f(PaymentDialogElement.Content content) {
        String str = content.get__typename();
        PaymentTitledImageDialogContent paymentTitledImageDialogContent = content.getPaymentTitledImageDialogContent();
        return new PaymentDialogElement.Content(str, paymentTitledImageDialogContent != null ? new PaymentDialogContent(paymentTitledImageDialogContent.getIdentifier(), paymentTitledImageDialogContent.getTextContent(), new PaymentDialogContent.ImageContent("ImageContent", new Image(null, paymentTitledImageDialogContent.getImageContent().getDescription(), paymentTitledImageDialogContent.getImageContent().getUrl()))) : null);
    }

    /* renamed from: g */
    public static final EnumC85264n m232790g(cl0 cl0Var) {
        int i14 = a.f298185b[cl0Var.ordinal()];
        if (i14 == 1) {
            return EnumC85264n.f351832g;
        }
        if (i14 == 2) {
            return EnumC85264n.f351833h;
        }
        if (i14 == 3) {
            return EnumC85264n.f351834i;
        }
        if (i14 == 4) {
            return EnumC85264n.f351835j;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: h */
    public static final EgdsTextInputField m232791h(PaymentsTextInputField paymentsTextInputField) {
        String autofill = paymentsTextInputField.getAutofill();
        String egdsElementId = paymentsTextInputField.getEgdsElementId();
        String errorMessage = paymentsTextInputField.getErrorMessage();
        String instructions = paymentsTextInputField.getInstructions();
        String label = paymentsTextInputField.getLabel();
        PaymentsTextInputField.LeftIcon leftIcon = paymentsTextInputField.getLeftIcon();
        EgdsTextInputField.LeftIcon leftIconM232796m = leftIcon != null ? m232796m(leftIcon) : null;
        String placeholder = paymentsTextInputField.getPlaceholder();
        String value = paymentsTextInputField.getValue();
        List<PaymentsTextInputField.Validation> listM187873k = paymentsTextInputField.m187873k();
        List<EgdsTextInputField.Validation> listM232783E = listM187873k != null ? m232783E(listM187873k) : null;
        boolean readOnly = paymentsTextInputField.getReadOnly();
        PaymentsTextInputField.RightIcon rightIcon = paymentsTextInputField.getRightIcon();
        return new EgdsTextInputField(autofill, egdsElementId, errorMessage, instructions, label, leftIconM232796m, placeholder, readOnly, paymentsTextInputField.getRequired(), rightIcon != null ? m232802s(rightIcon) : null, value, listM232783E);
    }

    /* renamed from: i */
    public static final EnumC85276t m232792i(uh1 uh1Var) {
        switch (a.f298187d[uh1Var.ordinal()]) {
            case 1:
                return EnumC85276t.f351887g;
            case 2:
                return EnumC85276t.f351888h;
            case 3:
                return EnumC85276t.f351889i;
            case 4:
                return EnumC85276t.f351890j;
            case 5:
                return EnumC85276t.f351891k;
            case 6:
                return EnumC85276t.f351892l;
            case 7:
                return EnumC85276t.f351893m;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: j */
    public static final EnumC85278u m232793j(vh1 vh1Var) {
        int i14 = a.f298186c[vh1Var.ordinal()];
        if (i14 == 1) {
            return EnumC85278u.f351907g;
        }
        if (i14 == 2) {
            return EnumC85278u.f351908h;
        }
        if (i14 == 3) {
            return EnumC85278u.f351909i;
        }
        if (i14 == 4) {
            return EnumC85278u.f351910j;
        }
        if (i14 == 5) {
            return EnumC85278u.f351911k;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: k */
    public static final EnumC85280v m232794k(wh1 wh1Var) {
        int i14 = a.f298188e[wh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? EnumC85280v.f351924l : EnumC85280v.f351923k : EnumC85280v.f351922j : EnumC85280v.f351920h : EnumC85280v.f351919g;
    }

    /* renamed from: l */
    public static final PaymentCardDetailsCVVField.InteractiveIcon m232795l(PaymentCardDetailsCVVField.InteractiveIcon interactiveIcon) {
        String str = interactiveIcon.get__typename();
        PaymentIconDialog paymentIconDialog = interactiveIcon.getPaymentIconDialog();
        vd0.PaymentIconDialog paymentIconDialog2 = null;
        if (paymentIconDialog != null) {
            String str2 = paymentIconDialog.getIcon().get__typename();
            String description = paymentIconDialog.getIcon().getIcon().getDescription();
            String id4 = paymentIconDialog.getIcon().getIcon().getId();
            String title = paymentIconDialog.getIcon().getIcon().getTitle();
            String token = paymentIconDialog.getIcon().getIcon().getToken();
            wh1 theme = paymentIconDialog.getIcon().getIcon().getTheme();
            EnumC85280v enumC85280vM232794k = theme != null ? m232794k(theme) : null;
            uh1 size = paymentIconDialog.getIcon().getIcon().getSize();
            EnumC85276t enumC85276tM232792i = size != null ? m232792i(size) : null;
            vh1 spotLight = paymentIconDialog.getIcon().getIcon().getSpotLight();
            PaymentIconDialog.Icon icon = new PaymentIconDialog.Icon(str2, new Icon(id4, description, enumC85276tM232792i, token, enumC85280vM232794k, title, spotLight != null ? m232793j(spotLight) : null));
            String str3 = paymentIconDialog.getDialog().get__typename();
            String identifier = paymentIconDialog.getDialog().getPaymentDialogElement().getIdentifier();
            List<PaymentDialogElement.Button> listM187835a = paymentIconDialog.getDialog().getPaymentDialogElement().m187835a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM187835a, 10));
            Iterator<T> it = listM187835a.iterator();
            while (it.hasNext()) {
                arrayList.add(m232784a((PaymentDialogElement.Button) it.next()));
            }
            List<PaymentDialogElement.Content> listM187836b = paymentIconDialog.getDialog().getPaymentDialogElement().m187836b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM187836b, 10));
            Iterator<T> it4 = listM187836b.iterator();
            while (it4.hasNext()) {
                arrayList2.add(m232789f((PaymentDialogElement.Content) it4.next()));
            }
            paymentIconDialog2 = new vd0.PaymentIconDialog(icon, null, new PaymentIconDialog.Dialog(str3, new vd0.PaymentDialogElement(identifier, arrayList, arrayList2)));
        }
        return new PaymentCardDetailsCVVField.InteractiveIcon(str, paymentIconDialog2);
    }

    /* renamed from: m */
    public static final EgdsTextInputField.LeftIcon m232796m(PaymentsTextInputField.LeftIcon leftIcon) {
        String str = leftIcon.get__typename();
        String description = leftIcon.getIcon().getDescription();
        String id4 = leftIcon.getIcon().getId();
        String title = leftIcon.getIcon().getTitle();
        String token = leftIcon.getIcon().getToken();
        wh1 theme = leftIcon.getIcon().getTheme();
        EnumC85280v enumC85280vM232794k = theme != null ? m232794k(theme) : null;
        uh1 size = leftIcon.getIcon().getSize();
        EnumC85276t enumC85276tM232792i = size != null ? m232792i(size) : null;
        vh1 spotLight = leftIcon.getIcon().getSpotLight();
        return new EgdsTextInputField.LeftIcon(str, new Icon(id4, description, enumC85276tM232792i, token, enumC85280vM232794k, title, spotLight != null ? m232793j(spotLight) : null));
    }

    /* renamed from: n */
    public static final List<PaymentCardFormatPatterns.Pattern> m232797n(List<PaymentCardFormatPatterns.Pattern> list) {
        List<PaymentCardFormatPatterns.Pattern> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (PaymentCardFormatPatterns.Pattern pattern : list2) {
            arrayList.add(new PaymentCardFormatPatterns.Pattern(pattern.get__typename(), m232801r(pattern.getPaymentCardTypePattern())));
        }
        return arrayList;
    }

    /* renamed from: o */
    public static final vd0.PaymentCardConfiguration m232798o(p513pi.PaymentCardConfiguration paymentCardConfiguration) {
        PaymentCardConfiguration.CardPatterns cardPatterns = paymentCardConfiguration.getCardPatterns();
        return new vd0.PaymentCardConfiguration(paymentCardConfiguration.getMaxLength(), paymentCardConfiguration.getPattern(), cardPatterns != null ? m232785b(cardPatterns) : null);
    }

    @NotNull
    /* renamed from: p */
    public static final vd0.PaymentCardDetailsCVVField m232799p(@NotNull p513pi.PaymentCardDetailsCVVField paymentCardDetailsCVVField) {
        Intrinsics.checkNotNullParameter(paymentCardDetailsCVVField, "<this>");
        return new vd0.PaymentCardDetailsCVVField(m232787d(paymentCardDetailsCVVField.getContent()), m232795l(paymentCardDetailsCVVField.getInteractiveIcon()));
    }

    /* renamed from: q */
    public static final vd0.PaymentCardFormatPatterns m232800q(p513pi.PaymentCardFormatPatterns paymentCardFormatPatterns) {
        return new vd0.PaymentCardFormatPatterns(m232797n(paymentCardFormatPatterns.m187832b()), paymentCardFormatPatterns.getDefault());
    }

    /* renamed from: r */
    public static final PaymentCardTypePattern m232801r(p513pi.PaymentCardTypePattern paymentCardTypePattern) {
        return new PaymentCardTypePattern("", paymentCardTypePattern.getRegex(), paymentCardTypePattern.getPattern());
    }

    /* renamed from: s */
    public static final EgdsTextInputField.RightIcon m232802s(PaymentsTextInputField.RightIcon rightIcon) {
        String str = rightIcon.get__typename();
        String description = rightIcon.getIcon().getDescription();
        String id4 = rightIcon.getIcon().getId();
        String title = rightIcon.getIcon().getTitle();
        String token = rightIcon.getIcon().getToken();
        wh1 theme = rightIcon.getIcon().getTheme();
        EnumC85280v enumC85280vM232794k = theme != null ? m232794k(theme) : null;
        uh1 size = rightIcon.getIcon().getSize();
        EnumC85276t enumC85276tM232792i = size != null ? m232792i(size) : null;
        vh1 spotLight = rightIcon.getIcon().getSpotLight();
        return new EgdsTextInputField.RightIcon(str, new Icon(id4, description, enumC85276tM232792i, token, enumC85280vM232794k, title, spotLight != null ? m232793j(spotLight) : null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public static final AbstractC46506w0<EnumC85240b> m232803t(AbstractC46506w0<? extends EnumC49889pk> abstractC46506w0) {
        String rawValue;
        if (!(abstractC46506w0 instanceof AbstractC46506w0.Present)) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        EnumC49889pk enumC49889pk = (EnumC49889pk) ((AbstractC46506w0.Present) abstractC46506w0).m146515a();
        if (enumC49889pk != null && (rawValue = enumC49889pk.getRawValue()) != null) {
            AbstractC46506w0.Present presentM146518b = Intrinsics.m123810e(rawValue, EnumC49889pk.f197799g.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85240b.f351725g) : Intrinsics.m123810e(rawValue, EnumC49889pk.f197800h.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85240b.f351726h) : Intrinsics.m123810e(rawValue, EnumC49889pk.f197801i.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85240b.f351727i) : Intrinsics.m123810e(rawValue, EnumC49889pk.f197802j.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85240b.f351728j) : AbstractC46506w0.INSTANCE.m146518b(EnumC85240b.f351729k);
            if (presentM146518b != null) {
                return presentM146518b;
            }
        }
        return AbstractC46506w0.INSTANCE.m146518b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public static final AbstractC46506w0<EnumC85246e> m232804u(AbstractC46506w0<? extends EnumC49272mm> abstractC46506w0) {
        String rawValue;
        if (!(abstractC46506w0 instanceof AbstractC46506w0.Present)) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        EnumC49272mm enumC49272mm = (EnumC49272mm) ((AbstractC46506w0.Present) abstractC46506w0).m146515a();
        if (enumC49272mm != null && (rawValue = enumC49272mm.getRawValue()) != null) {
            AbstractC46506w0.Present presentM146518b = Intrinsics.m123810e(rawValue, EnumC49272mm.f195809g.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85246e.f351755g) : Intrinsics.m123810e(rawValue, EnumC49272mm.f195810h.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85246e.f351756h) : Intrinsics.m123810e(rawValue, EnumC49272mm.f195811i.getRawValue()) ? AbstractC46506w0.INSTANCE.m146518b(EnumC85246e.f351757i) : AbstractC46506w0.INSTANCE.m146518b(EnumC85246e.f351758j);
            if (presentM146518b != null) {
                return presentM146518b;
            }
        }
        return AbstractC46506w0.INSTANCE.m146518b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public static final AbstractC46506w0<ClientInfoInput> m232805v(AbstractC46506w0<md0.ClientInfoInput> abstractC46506w0) {
        AbstractC46506w0.Present presentM146518b;
        if (!(abstractC46506w0 instanceof AbstractC46506w0.Present)) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        md0.ClientInfoInput clientInfoInput = (md0.ClientInfoInput) ((AbstractC46506w0.Present) abstractC46506w0).m146515a();
        return (clientInfoInput == null || (presentM146518b = AbstractC46506w0.INSTANCE.m146518b(new ClientInfoInput(clientInfoInput.getName(), clientInfoInput.m163145b()))) == null) ? AbstractC46506w0.INSTANCE.m146518b(null) : presentM146518b;
    }

    @NotNull
    /* renamed from: w */
    public static final ContextInput m232806w(@NotNull md0.ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "<this>");
        return new ContextInput(m232805v(contextInput.m158959c()), contextInput.m158960d(), m232807x(contextInput.m158961e()), m232808y(contextInput.getDevice()), contextInput.m158963g(), m232779A(contextInput.m158964h()), contextInput.getLocale(), m232782D(contextInput.m158966j()), contextInput.getSiteId(), contextInput.m158968l());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static final AbstractC46506w0<DebugContextInput> m232807x(AbstractC46506w0<md0.DebugContextInput> abstractC46506w0) {
        if (!(abstractC46506w0 instanceof AbstractC46506w0.Present)) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        md0.DebugContextInput debugContextInput = (md0.DebugContextInput) ((AbstractC46506w0.Present) abstractC46506w0).m146515a();
        if (debugContextInput != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            List<ExposureInput> listM162245c = debugContextInput.m162245c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM162245c, 10));
            for (ExposureInput exposureInput : listM162245c) {
                arrayList.add(new yd0.ExposureInput(exposureInput.getBucket(), exposureInput.getId()));
            }
            AbstractC46506w0.Present presentM146518b = companion.m146518b(new DebugContextInput(arrayList, m232803t(debugContextInput.m162246d())));
            if (presentM146518b != null) {
                return presentM146518b;
            }
        }
        return AbstractC46506w0.INSTANCE.m146518b(null);
    }

    /* renamed from: y */
    public static final DeviceInput m232808y(md0.DeviceInput deviceInput) {
        return new DeviceInput(m232809z(deviceInput.getType()));
    }

    /* renamed from: z */
    public static final EnumC85262m m232809z(yf0 yf0Var) {
        switch (a.f298184a[yf0Var.ordinal()]) {
            case 1:
                return EnumC85262m.f351817g;
            case 2:
                return EnumC85262m.f351818h;
            case 3:
                return EnumC85262m.f351819i;
            case 4:
                return EnumC85262m.f351820j;
            case 5:
                return EnumC85262m.f351821k;
            case 6:
                return EnumC85262m.f351822l;
            case 7:
                return EnumC85262m.f351823m;
            default:
                return EnumC85262m.f351824n;
        }
    }
}
