package jn1;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.schema_v5.Event;
import e31.LegalModuleLinkSelected;
import f31.Checkout;
import f31.LegalModulePresented;
import java.util.Locale;
import jm1.C37236i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import rw0.CheckInInstructionsSelected;
import rw0.Experience;
import rw0.Identifiers;
import wc1.TaxesAndFeesSelected;

/* compiled from: LegalTracking.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ljn1/a;", "", "<init>", "()V", "", "messageId", "checkoutSessionId", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/clickstream/schema_v5/Event;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", "type", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "", "Luz2/b;", "errors", "Ld31/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/xx1;)Ld31/f;", "Lf31/e;", "d", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Lf31/e;", "eventName", "b", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jn1.a */
/* loaded from: classes18.dex */
public final class C37328a {

    /* renamed from: a */
    @NotNull
    public static final C37328a f143360a = new C37328a();

    @NotNull
    /* renamed from: a */
    public final String m111566a(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return "legal_module." + type;
    }

    /* renamed from: b */
    public final Event m111567b(@NotNull String eventName, String messageId, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        if (Intrinsics.m123810e(eventName, "COLLAPSIBLE_CHECK_IN_INSTRUCTIONS")) {
            return new CheckInInstructionsSelected(new rw0.Event(null, null, null, null, messageId != null ? f143360a.m111566a(messageId) : null, null, null, null, 239, null), new Identifiers(null, null, 3, null), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null));
        }
        if (Intrinsics.m123810e(eventName, "COLLAPSIBLE_TAXES_AND_FEES")) {
            return new TaxesAndFeesSelected(new wc1.Event(null, null, null, null, messageId != null ? f143360a.m111566a(messageId) : null, null, null, null, 239, null), new wc1.Identifiers(null, null, 3, null), new wc1.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final d31.LegalModuleFailed m111568c(java.lang.String r13, java.lang.String r14, java.util.List<uz2.EGError> r15, @org.jetbrains.annotations.NotNull md0.xx1 r16) {
        /*
            r12 = this;
            java.lang.String r12 = "lineOfBusiness"
            r0 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r12)
            r12 = 0
            if (r13 == 0) goto L12
            jn1.a r1 = jn1.C37328a.f143360a
            java.lang.String r13 = r1.m111566a(r13)
            r6 = r13
            goto L13
        L12:
            r6 = r12
        L13:
            d31.c r1 = new d31.c
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 239(0xef, float:3.35E-43)
            r11 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r4 = jm1.C37236i.m111387a(r0)
            d31.d r2 = new d31.d
            r8 = 20
            java.lang.String r3 = "Booking Form"
            java.lang.String r6 = "one_checkout"
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            d31.e r13 = new d31.e
            r0 = 3
            r13.<init>(r12, r12, r0, r12)
            d31.a r5 = new d31.a
            r5.<init>(r14)
            r12 = 0
            if (r15 == 0) goto L7b
            r0 = r15
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.C41064g.m123540y(r0, r4)
            r3.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L51:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L6e
            java.lang.Object r4 = r0.next()
            uz2.b r4 = (uz2.EGError) r4
            java.lang.String r4 = r4.getMessage()
            d31.b r6 = new d31.b
            java.lang.String r7 = "LEGAL_QUERY_ERROR"
            java.lang.String r8 = ""
            r6.<init>(r7, r8, r4)
            r3.add(r6)
            goto L51
        L6e:
            d31.b[] r0 = new d31.ErrorListItem[r12]
            java.lang.Object[] r0 = r3.toArray(r0)
            d31.b[] r0 = (d31.ErrorListItem[]) r0
            if (r0 != 0) goto L79
            goto L7b
        L79:
            r4 = r0
            goto L7e
        L7b:
            d31.b[] r0 = new d31.ErrorListItem[r12]
            goto L79
        L7e:
            d31.f r0 = new d31.f
            r3 = r2
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jn1.C37328a.m111568c(java.lang.String, java.lang.String, java.util.List, md0.xx1):d31.f");
    }

    @NotNull
    /* renamed from: d */
    public final LegalModulePresented m111569d(String messageId, String checkoutSessionId, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new LegalModulePresented(new f31.Event(null, null, null, null, messageId != null ? f143360a.m111566a(messageId) : null, null, null, null, 239, null), new f31.Identifiers(null, null, 3, null), new f31.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new Checkout(checkoutSessionId));
    }

    @NotNull
    /* renamed from: e */
    public final Event m111570e(String messageId, String checkoutSessionId, String linkName, @NotNull xx1 lineOfBusiness) {
        String str;
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        String strM111566a = messageId != null ? f143360a.m111566a(messageId) : null;
        if (linkName != null) {
            String lowerCase = linkName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = lowerCase;
        } else {
            str = null;
        }
        return new LegalModuleLinkSelected(new e31.Event(null, null, null, null, strM111566a, str, null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, null), new e31.Identifiers(null, null, 3, null), new e31.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new e31.Checkout(checkoutSessionId));
    }
}
