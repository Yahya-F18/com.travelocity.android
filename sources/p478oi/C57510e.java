package p478oi;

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
import ni.PaymentModuleQuery;
import org.jetbrains.annotations.NotNull;
import p513pi.C60102c2;
import p513pi.C60126f5;
import p513pi.C60138h3;
import p513pi.C60160k4;
import p513pi.C60216s4;
import p513pi.C60231v1;
import p513pi.C60258z4;
import p513pi.PaymentCheckoutElement;
import p513pi.PaymentConfidenceNotes;
import p513pi.PaymentHeaderContainerFragment;
import p513pi.PaymentNoCPMView;
import p513pi.PaymentOptionsLogoList;
import p513pi.PaymentTitle;
import p513pi.PaymentTravelerNotification;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentModuleQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loi/e;", "Lma/a;", "Lni/b$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lni/b$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lni/b$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oi.e */
/* loaded from: classes13.dex */
public final class C57510e implements InterfaceC46460a<PaymentModuleQuery.Component> {

    /* renamed from: a */
    @NotNull
    public static final C57510e f228574a = new C57510e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f228576c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentModuleQuery.Component fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PaymentTitle paymentTitleFromJson;
        PaymentConfidenceNotes paymentConfidenceNotesFromJson;
        PaymentOptionsLogoList paymentOptionsLogoListFromJson;
        PaymentCheckoutElement paymentCheckoutElementFromJson;
        PaymentNoCPMView paymentNoCPMViewFromJson;
        PaymentTravelerNotification paymentTravelerNotificationFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentHeaderContainerFragment paymentHeaderContainerFragmentM187797a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentTitle"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentTitleFromJson = C60258z4.f239516a.fromJson(reader, customScalarAdapters);
        } else {
            paymentTitleFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentConfidenceNotes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentConfidenceNotesFromJson = C60102c2.f238951a.fromJson(reader, customScalarAdapters);
        } else {
            paymentConfidenceNotesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentOptionsLogoList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentOptionsLogoListFromJson = C60216s4.f239358a.fromJson(reader, customScalarAdapters);
        } else {
            paymentOptionsLogoListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentCheckoutElement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentCheckoutElementFromJson = C60231v1.f239420a.fromJson(reader, customScalarAdapters);
        } else {
            paymentCheckoutElementFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentNoCPMView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentNoCPMViewFromJson = C60160k4.f239166a.fromJson(reader, customScalarAdapters);
        } else {
            paymentNoCPMViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentTravelerNotification"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentTravelerNotificationFromJson = C60126f5.f239041a.fromJson(reader, customScalarAdapters);
        } else {
            paymentTravelerNotificationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentHeaderContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentHeaderContainerFragmentM187797a = C60138h3.f239085a.fromJson(reader, customScalarAdapters);
        }
        return new PaymentModuleQuery.Component(strFromJson, paymentTitleFromJson, paymentConfidenceNotesFromJson, paymentOptionsLogoListFromJson, paymentCheckoutElementFromJson, paymentNoCPMViewFromJson, paymentTravelerNotificationFromJson, paymentHeaderContainerFragmentM187797a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentModuleQuery.Component value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPaymentTitle() != null) {
            C60258z4.f239516a.toJson(writer, customScalarAdapters, value.getPaymentTitle());
        }
        if (value.getPaymentConfidenceNotes() != null) {
            C60102c2.f238951a.toJson(writer, customScalarAdapters, value.getPaymentConfidenceNotes());
        }
        if (value.getPaymentOptionsLogoList() != null) {
            C60216s4.f239358a.toJson(writer, customScalarAdapters, value.getPaymentOptionsLogoList());
        }
        if (value.getPaymentCheckoutElement() != null) {
            C60231v1.f239420a.toJson(writer, customScalarAdapters, value.getPaymentCheckoutElement());
        }
        if (value.getPaymentNoCPMView() != null) {
            C60160k4.f239166a.toJson(writer, customScalarAdapters, value.getPaymentNoCPMView());
        }
        if (value.getPaymentTravelerNotification() != null) {
            C60126f5.f239041a.toJson(writer, customScalarAdapters, value.getPaymentTravelerNotification());
        }
        if (value.getPaymentHeaderContainerFragment() != null) {
            C60138h3.f239085a.toJson(writer, customScalarAdapters, value.getPaymentHeaderContainerFragment());
        }
    }
}
