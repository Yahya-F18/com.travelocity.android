package kc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lr1.AbstractC45098a;
import lr1.InterfaceC45099b;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import sy.LodgingForm;
import sy.Offer;
import sy.RatePlan;

/* compiled from: RatePlanExtensions.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001at\u0010\u0014\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\f0\u000eH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsy/qt;", "", "payLaterEtpSelected", "shopWithPointsEnabled", "", "", "groundTransportationToken", "Llr1/b;", "prepareCheckoutViewmodel", "Lmd0/u40;", "contextInput", "Lkotlin/Function0;", "", "onNoSupportedPrepareCheckoutOffer", "Lkotlin/Function1;", "Llr1/a;", "Lkotlin/ParameterName;", "name", "state", "onLodgingPrepareCheckoutState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/qt;ZZLjava/util/List;Llr1/b;Lmd0/u40;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "payLaterSelected", "Lsy/ca;", "b", "(Lsy/qt;Z)Lsy/ca;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "(Lsy/qt;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kc2.c */
/* loaded from: classes19.dex */
public final class C40108c {
    /* renamed from: a */
    public static final Offer m120432a(@NotNull RatePlan ratePlan, boolean z14) {
        Intrinsics.checkNotNullParameter(ratePlan, "<this>");
        Offer offerM120433b = m120433b(ratePlan, z14);
        if (offerM120433b == null || !C40106a.m120426a(offerM120433b)) {
            return null;
        }
        return offerM120433b;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060 A[EDGE_INSN: B:31:0x0060->B:22:0x0060 BREAK  A[LOOP:1: B:7:0x0032->B:35:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[LOOP:1: B:7:0x0032->B:35:?, LOOP_END, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final sy.Offer m120433b(@org.jetbrains.annotations.NotNull sy.RatePlan r6, boolean r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List r0 = r6.m221648q()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.C41064g.m123540y(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r0.next()
            sy.qt$o r2 = (sy.RatePlan.PriceDetail) r2
            sy.ca r2 = r2.getOffer()
            r1.add(r2)
            goto L1a
        L2e:
            java.util.Iterator r0 = r1.iterator()
        L32:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L5f
            java.lang.Object r1 = r0.next()
            r3 = r1
            sy.ca r3 = (sy.Offer) r3
            sy.ca$c r4 = r3.getAvailability()
            if (r4 == 0) goto L5b
            boolean r4 = r4.getAvailable()
            r5 = 1
            if (r4 != r5) goto L5b
            if (r7 == 0) goto L54
            boolean r3 = kc2.C40106a.m120427b(r3)
            goto L58
        L54:
            boolean r3 = kc2.C40106a.m120428c(r3)
        L58:
            if (r3 == 0) goto L5b
            goto L5c
        L5b:
            r5 = 0
        L5c:
            if (r5 == 0) goto L32
            goto L60
        L5f:
            r1 = r2
        L60:
            sy.ca r1 = (sy.Offer) r1
            if (r1 != 0) goto L76
            java.util.List r6 = r6.m221648q()
            java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
            sy.qt$o r6 = (sy.RatePlan.PriceDetail) r6
            if (r6 == 0) goto L75
            sy.ca r6 = r6.getOffer()
            return r6
        L75:
            return r2
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kc2.C40108c.m120433b(sy.qt, boolean):sy.ca");
    }

    /* renamed from: c */
    public static final void m120434c(@NotNull RatePlan ratePlan, boolean z14, boolean z15, @NotNull List<String> groundTransportationToken, @NotNull InterfaceC45099b prepareCheckoutViewmodel, @NotNull ContextInput contextInput, @NotNull Function0<Unit> onNoSupportedPrepareCheckoutOffer, @NotNull Function1<? super AbstractC45098a, Unit> onLodgingPrepareCheckoutState) {
        Intrinsics.checkNotNullParameter(ratePlan, "<this>");
        Intrinsics.checkNotNullParameter(groundTransportationToken, "groundTransportationToken");
        Intrinsics.checkNotNullParameter(prepareCheckoutViewmodel, "prepareCheckoutViewmodel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(onNoSupportedPrepareCheckoutOffer, "onNoSupportedPrepareCheckoutOffer");
        Intrinsics.checkNotNullParameter(onLodgingPrepareCheckoutState, "onLodgingPrepareCheckoutState");
        Offer offerM120432a = m120432a(ratePlan, z14);
        if (offerM120432a == null) {
            onNoSupportedPrepareCheckoutOffer.invoke();
        } else {
            prepareCheckoutViewmodel.mo142362W0(contextInput, offerM120432a, z15, groundTransportationToken, onLodgingPrepareCheckoutState);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m120435d(RatePlan ratePlan, boolean z14, boolean z15, List list, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function0 function0, Function1 function1, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            list = C41063f.m123527n();
        }
        m120434c(ratePlan, z14, z15, list, interfaceC45099b, contextInput, function0, function1);
    }

    /* renamed from: e */
    public static final boolean m120436e(@NotNull RatePlan ratePlan) {
        Offer offer;
        Offer.OfferBookButton offerBookButton;
        LodgingForm lodgingForm;
        Intrinsics.checkNotNullParameter(ratePlan, "<this>");
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.m123365x0(ratePlan.m221648q(), 0);
        return ((priceDetail == null || (offer = priceDetail.getOffer()) == null || (offerBookButton = offer.getOfferBookButton()) == null || (lodgingForm = offerBookButton.getLodgingForm()) == null) ? null : lodgingForm.m221275a()) != null;
    }
}
