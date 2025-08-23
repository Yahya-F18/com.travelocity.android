package cp1;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jm1.C37236i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import w71.Checkout;
import w71.Event;
import w71.Experience;
import w71.Identifiers;
import w71.ProductDetailsModulePresented;
import x71.AdditionalContext;
import x71.ProductDetailsModuleTooltipHidden;
import x71.UserInterface;
import y71.ProductDetailsModuleTooltipPresented;
import z71.ProductDetailsModuleTooltipSelected;

/* compiled from: ProductSummaryTracking.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcp1/a;", "", "<init>", "()V", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "actionLocation", "eventCategory", "Lw71/f;", "b", "(Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;)Lw71/f;", "", "Luz2/b;", "errors", "Lv71/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Lmd0/xx1;)Lv71/g;", "tooltipText", "Ly71/g;", "d", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Ly71/g;", "Lz71/g;", "e", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Lz71/g;", "Lx71/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Lx71/g;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cp1.a */
/* loaded from: classes18.dex */
public final class C20419a {

    /* renamed from: a */
    @NotNull
    public static final C20419a f70158a = new C20419a();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v71.ProductDetailsModuleFailed m59349a(java.lang.String r12, java.util.List<uz2.EGError> r13, @org.jetbrains.annotations.NotNull md0.xx1 r14) {
        /*
            r11 = this;
            java.lang.String r11 = "lineOfBusiness"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r11)
            v71.c r0 = new v71.c
            r9 = 239(0xef, float:3.35E-43)
            r10 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            java.lang.String r5 = "product_details_module.product_summary"
            r6 = 0
            r7 = 0
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r3 = jm1.C37236i.m111387a(r14)
            v71.d r1 = new v71.d
            r7 = 20
            java.lang.String r2 = "Booking Form"
            java.lang.String r5 = "one_checkout"
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            v71.e r2 = new v71.e
            r11 = 0
            r14 = 3
            r2.<init>(r11, r11, r14, r11)
            v71.a r5 = new v71.a
            r5.<init>(r12)
            r11 = 0
            if (r13 == 0) goto L71
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r12 = new java.util.ArrayList
            r14 = 10
            int r14 = kotlin.collections.C41064g.m123540y(r13, r14)
            r12.<init>(r14)
            java.util.Iterator r13 = r13.iterator()
        L45:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L62
            java.lang.Object r14 = r13.next()
            uz2.b r14 = (uz2.EGError) r14
            java.lang.String r14 = r14.getMessage()
            v71.b r3 = new v71.b
            java.lang.String r4 = "PRODUCT_SUMMARY_QUERY_FAILED"
            java.lang.String r6 = ""
            r3.<init>(r4, r14, r6)
            r12.add(r3)
            goto L45
        L62:
            v71.b[] r13 = new v71.ErrorListItem[r11]
            java.lang.Object[] r12 = r12.toArray(r13)
            v71.b[] r12 = (v71.ErrorListItem[]) r12
            if (r12 != 0) goto L6d
            goto L71
        L6d:
            r4 = r12
            r3 = r1
            r1 = r0
            goto L74
        L71:
            v71.b[] r12 = new v71.ErrorListItem[r11]
            goto L6d
        L74:
            v71.g r0 = new v71.g
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cp1.C20419a.m59349a(java.lang.String, java.util.List, md0.xx1):v71.g");
    }

    @NotNull
    /* renamed from: b */
    public final ProductDetailsModulePresented m59350b(String checkoutSessionId, @NotNull xx1 lineOfBusiness, @NotNull String actionLocation, String eventCategory) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        return new ProductDetailsModulePresented(new Event(null, eventCategory, null, null, actionLocation, null, null, null, 237, null), new Identifiers(null, null, 3, null), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new Checkout(checkoutSessionId));
    }

    @NotNull
    /* renamed from: c */
    public final ProductDetailsModuleTooltipHidden m59351c(String checkoutSessionId, @NotNull String tooltipText, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(tooltipText, "tooltipText");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        x71.Event event = new x71.Event(null, null, null, null, "product_details_module.product_summary", null, null, null, 239, null);
        x71.Experience experience = new x71.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null);
        return new ProductDetailsModuleTooltipHidden(event, new x71.Identifiers(null, null, 3, null), experience, new AdditionalContext(new UserInterface(tooltipText)), new x71.Checkout(checkoutSessionId));
    }

    @NotNull
    /* renamed from: d */
    public final ProductDetailsModuleTooltipPresented m59352d(String checkoutSessionId, @NotNull String tooltipText, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(tooltipText, "tooltipText");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        y71.Event event = new y71.Event(null, null, null, null, "product_details_module.product_summary", null, null, null, 239, null);
        y71.Experience experience = new y71.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null);
        return new ProductDetailsModuleTooltipPresented(event, new y71.Identifiers(null, null, 3, null), experience, new y71.AdditionalContext(new y71.UserInterface(tooltipText)), new y71.Checkout(checkoutSessionId));
    }

    @NotNull
    /* renamed from: e */
    public final ProductDetailsModuleTooltipSelected m59353e(String checkoutSessionId, @NotNull String tooltipText, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(tooltipText, "tooltipText");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        z71.Event event = new z71.Event(null, null, null, null, "product_details_module.product_summary", null, null, null, 239, null);
        z71.Experience experience = new z71.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null);
        return new ProductDetailsModuleTooltipSelected(event, new z71.Identifiers(null, null, 3, null), experience, new z71.AdditionalContext(new z71.UserInterface(tooltipText)), new z71.Checkout(checkoutSessionId));
    }
}
