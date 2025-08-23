package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentFopModuleDetail;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentFopModuleDetailImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/c3;", "Lma/a;", "Lpi/b3$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/b3$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/b3$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.c3 */
/* loaded from: classes13.dex */
public final class C60103c3 implements InterfaceC46460a<PaymentFopModuleDetail.FopSpecificDetail> {

    /* renamed from: a */
    @NotNull
    public static final C60103c3 f238954a = new C60103c3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f238956c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentFopModuleDetail.FopSpecificDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PaymentCreditCardDetails paymentCreditCardDetailsFromJson;
        PaymentAffirmDetails paymentAffirmDetailsFromJson;
        PaymentPaypalDetails paymentPaypalDetailsFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentBraintreeDetails paymentBraintreeDetailsFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCreditCardDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCreditCardDetailsFromJson = C60137h2.f239082a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCreditCardDetailsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentAffirmDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentAffirmDetailsFromJson = C60086a0.f238891a.fromJson(reader, customScalarAdapters);
        } else {
            paymentAffirmDetailsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentPayPalDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentPaypalDetailsFromJson = C60228u4.f239411a.fromJson(reader, customScalarAdapters);
        } else {
            paymentPaypalDetailsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentBraintreeDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentBraintreeDetailsFromJson = C60170m0.f239219a.fromJson(reader, customScalarAdapters);
        }
        return new PaymentFopModuleDetail.FopSpecificDetail(strFromJson, paymentCreditCardDetailsFromJson, paymentAffirmDetailsFromJson, paymentPaypalDetailsFromJson, paymentBraintreeDetailsFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentFopModuleDetail.FopSpecificDetail value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPaymentCreditCardDetails() != null) {
            C60137h2.f239082a.toJson(writer, customScalarAdapters, value.getPaymentCreditCardDetails());
        }
        if (value.getPaymentAffirmDetails() != null) {
            C60086a0.f238891a.toJson(writer, customScalarAdapters, value.getPaymentAffirmDetails());
        }
        if (value.getPaymentPaypalDetails() != null) {
            C60228u4.f239411a.toJson(writer, customScalarAdapters, value.getPaymentPaypalDetails());
        }
        if (value.getPaymentBraintreeDetails() != null) {
            C60170m0.f239219a.toJson(writer, customScalarAdapters, value.getPaymentBraintreeDetails());
        }
    }
}
