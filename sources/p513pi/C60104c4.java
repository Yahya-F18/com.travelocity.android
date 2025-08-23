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
import p513pi.PaymentInstrumentView;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentInstrumentViewImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/c4;", "Lma/a;", "Lpi/b4$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/b4$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/b4$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.c4 */
/* loaded from: classes13.dex */
public final class C60104c4 implements InterfaceC46460a<PaymentInstrumentView.Component> {

    /* renamed from: a */
    @NotNull
    public static final C60104c4 f238957a = new C60104c4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f238959c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentInstrumentView.Component fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PaymentEvenColumnsField paymentEvenColumnsFieldM188105a;
        PaymentCardDetailsTokenizationField paymentCardDetailsTokenizationFieldFromJson;
        PaymentAffirmDetailsMessageCard paymentAffirmDetailsMessageCardFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentInstrumentMessagingCard paymentInstrumentMessagingCardFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        reader.rewind();
        PaymentCommonField paymentCommonFieldM188142a = C60255z1.f239507a.fromJson(reader, customScalarAdapters);
        if (C46487n.m146445c(C46487n.m146453k("PaymentEvenColumnsField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentEvenColumnsFieldM188105a = C60244x2.f239464a.fromJson(reader, customScalarAdapters);
        } else {
            paymentEvenColumnsFieldM188105a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCardDetailsTokenizationField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCardDetailsTokenizationFieldFromJson = C60143i1.f239109a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCardDetailsTokenizationFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentAffirmDetailsMessageCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentAffirmDetailsMessageCardFromJson = C60114e0.f238990a.fromJson(reader, customScalarAdapters);
        } else {
            paymentAffirmDetailsMessageCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentInstrumentMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentInstrumentMessagingCardFromJson = C60090a4.f238902a.fromJson(reader, customScalarAdapters);
        }
        return new PaymentInstrumentView.Component(strFromJson, paymentCommonFieldM188142a, paymentEvenColumnsFieldM188105a, paymentCardDetailsTokenizationFieldFromJson, paymentAffirmDetailsMessageCardFromJson, paymentInstrumentMessagingCardFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentInstrumentView.Component value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        C60255z1.f239507a.toJson(writer, customScalarAdapters, value.getPaymentCommonField());
        if (value.getPaymentEvenColumnsField() != null) {
            C60244x2.f239464a.toJson(writer, customScalarAdapters, value.getPaymentEvenColumnsField());
        }
        if (value.getPaymentCardDetailsTokenizationField() != null) {
            C60143i1.f239109a.toJson(writer, customScalarAdapters, value.getPaymentCardDetailsTokenizationField());
        }
        if (value.getPaymentAffirmDetailsMessageCard() != null) {
            C60114e0.f238990a.toJson(writer, customScalarAdapters, value.getPaymentAffirmDetailsMessageCard());
        }
        if (value.getPaymentInstrumentMessagingCard() != null) {
            C60090a4.f238902a.toJson(writer, customScalarAdapters, value.getPaymentInstrumentMessagingCard());
        }
    }
}
