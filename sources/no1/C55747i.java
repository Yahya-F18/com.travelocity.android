package no1;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.affirm.android.Affirm;
import du3.C23268a;
import java.math.BigDecimal;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import no1.C55747i;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.InterfaceC45853e0;
import p513pi.AffirmCheckoutDetails;
import p724x1.C81400d;
import p724x1.TextLayoutResult;
import rp1.C65858a;
import xv3.InterfaceC84103o0;

/* compiled from: AffirmPricePromotion.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u0010\u0010\r\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lpi/a;", "affirmDetails", "Lno1/k;", "processedAffirmData", "", "j", "(Lpi/a;Lno1/k;Landroidx/compose/runtime/a;I)V", "affirmData", "Lkotlin/Function0;", "affirmClickCallBack", "e", "(Lno1/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lx1/o0;", "layoutResult", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: no1.i */
/* loaded from: classes18.dex */
public final class C55747i {

    /* compiled from: AffirmPricePromotion.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.affirm.AffirmPricePromotionKt$AffirmPricePromotion$1$3$1", m123675f = "AffirmPricePromotion.kt", m123676l = {97}, m123677m = "invokeSuspend")
    /* renamed from: no1.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220941d;

        /* renamed from: e */
        public /* synthetic */ Object f220942e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<TextLayoutResult> f220943f;

        /* renamed from: g */
        public final /* synthetic */ C81400d f220944g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f220945h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<TextLayoutResult> interfaceC53449i1, C81400d c81400d, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220943f = interfaceC53449i1;
            this.f220944g = c81400d;
            this.f220945h = function0;
        }

        /* renamed from: n */
        public static final Unit m173930n(InterfaceC53449i1 interfaceC53449i1, C81400d c81400d, Function0 function0, C21061g c21061g) {
            TextLayoutResult textLayoutResultM173921f = C55747i.m173921f(interfaceC53449i1);
            if (textLayoutResultM173921f != null) {
                int iM257712x = textLayoutResultM173921f.m257712x(c21061g.getPackedValue());
                if (((C81400d.Range) CollectionsKt.firstOrNull(c81400d.m257432j("CLICKABLE", iM257712x, iM257712x))) != null) {
                    function0.invoke();
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f220943f, this.f220944g, this.f220945h, continuation);
            aVar.f220942e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f220941d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f220942e;
                final InterfaceC53449i1<TextLayoutResult> interfaceC53449i1 = this.f220943f;
                final C81400d c81400d = this.f220944g;
                final Function0<Unit> function0 = this.f220945h;
                Function1 function1 = new Function1() { // from class: no1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C55747i.a.m173930n(interfaceC53449i1, c81400d, function0, (C21061g) obj2);
                    }
                };
                this.f220941d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, function1, this, 7, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffirmPricePromotion.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.affirm.AffirmPricePromotionKt$AffirmPricingSection$1$1", m123675f = "AffirmPricePromotion.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: no1.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220946d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Affirm.PromoRequestData> f220947e;

        /* renamed from: f */
        public final /* synthetic */ BigDecimal f220948f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Affirm.PromoRequestData> interfaceC53449i1, BigDecimal bigDecimal, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f220947e = interfaceC53449i1;
            this.f220948f = bigDecimal;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f220947e, this.f220948f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220946d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f220947e.setValue(new Affirm.PromoRequestData.Builder(this.f220948f, true).setPageType(null).build());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173920e(@org.jetbrains.annotations.NotNull final no1.AffirmPromotionalMessagingProcessedData r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: no1.C55747i.m173920e(no1.k, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: f */
    public static final TextLayoutResult m173921f(InterfaceC53449i1<TextLayoutResult> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final void m173922g(InterfaceC53449i1<TextLayoutResult> interfaceC53449i1, TextLayoutResult textLayoutResult) {
        interfaceC53449i1.setValue(textLayoutResult);
    }

    /* renamed from: h */
    public static final Unit m173923h(InterfaceC53449i1 interfaceC53449i1, TextLayoutResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m173922g(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m173924i(AffirmPromotionalMessagingProcessedData affirmPromotionalMessagingProcessedData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173920e(affirmPromotionalMessagingProcessedData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m173925j(@NotNull final AffirmCheckoutDetails affirmDetails, @NotNull final AffirmPromotionalMessagingProcessedData processedAffirmData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affirmDetails, "affirmDetails");
        Intrinsics.checkNotNullParameter(processedAffirmData, "processedAffirmData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-946049905);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affirmDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(processedAffirmData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-946049905, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.affirm.AffirmPricingSection (AffirmPricePromotion.kt:35)");
            }
            interfaceC3048aMo12172C.mo12271u(5403633);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(affirmDetails.getTotal());
            Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
            BigDecimal bigDecimalMovePointLeft = bigDecimalValueOf.movePointLeft(2);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(5407796);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(bigDecimalMovePointLeft);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(interfaceC53449i1, bigDecimalMovePointLeft, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            final Affirm.PromoRequestData promoRequestData = (Affirm.PromoRequestData) interfaceC53449i1.getValue();
            if (promoRequestData != null) {
                final Activity activityM206732a = C65858a.m206732a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                interfaceC3048aMo12172C.mo12271u(1386052749);
                boolean zMo12203Q2 = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(activityM206732a) | interfaceC3048aMo12172C.mo12203Q(promoRequestData);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: no1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55747i.m173926k(activityM206732a, promoRequestData, processedAffirmData);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m173920e(processedAffirmData, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55747i.m173927l(affirmDetails, processedAffirmData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m173926k(Activity activity, Affirm.PromoRequestData promoRequestData, AffirmPromotionalMessagingProcessedData affirmPromotionalMessagingProcessedData) {
        if (activity != null) {
            Affirm.onPromotionClick(activity, promoRequestData, affirmPromotionalMessagingProcessedData.getShowPrequal());
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m173927l(AffirmCheckoutDetails affirmCheckoutDetails, AffirmPromotionalMessagingProcessedData affirmPromotionalMessagingProcessedData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173925j(affirmCheckoutDetails, affirmPromotionalMessagingProcessedData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
