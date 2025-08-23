package p737xe;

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
import p737xe.PaymentSheet;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxe/p1;", "Lma/a;", "Lxe/o1$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxe/o1$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxe/o1$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe.p1 */
/* loaded from: classes13.dex */
public final class C82539p1 implements InterfaceC46460a<PaymentSheet.Content> {

    /* renamed from: a */
    @NotNull
    public static final C82539p1 f340721a = new C82539p1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f340723c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentSheet.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PaymentLink paymentLinkFromJson;
        PaymentHeading paymentHeadingFromJson;
        PaymentText paymentTextFromJson;
        PaymentList paymentListFromJson;
        PaymentHorizontalLine paymentHorizontalLineFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentForm paymentFormFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentLinkFromJson = C82491d1.f340514a.fromJson(reader, customScalarAdapters);
        } else {
            paymentLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentHeadingFromJson = C82530n0.f340677a.fromJson(reader, customScalarAdapters);
        } else {
            paymentHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentTextFromJson = C82573y1.f340844a.fromJson(reader, customScalarAdapters);
        } else {
            paymentTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentListFromJson = C82503g1.f340559a.fromJson(reader, customScalarAdapters);
        } else {
            paymentListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentHorizontalLine"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentHorizontalLineFromJson = C82538p0.f340718a.fromJson(reader, customScalarAdapters);
        } else {
            paymentHorizontalLineFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentForm"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            paymentFormFromJson = C82518k0.f340615a.fromJson(reader, customScalarAdapters);
        }
        return new PaymentSheet.Content(strFromJson, paymentLinkFromJson, paymentHeadingFromJson, paymentTextFromJson, paymentListFromJson, paymentHorizontalLineFromJson, paymentFormFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentSheet.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPaymentLink() != null) {
            C82491d1.f340514a.toJson(writer, customScalarAdapters, value.getPaymentLink());
        }
        if (value.getPaymentHeading() != null) {
            C82530n0.f340677a.toJson(writer, customScalarAdapters, value.getPaymentHeading());
        }
        if (value.getPaymentText() != null) {
            C82573y1.f340844a.toJson(writer, customScalarAdapters, value.getPaymentText());
        }
        if (value.getPaymentList() != null) {
            C82503g1.f340559a.toJson(writer, customScalarAdapters, value.getPaymentList());
        }
        if (value.getPaymentHorizontalLine() != null) {
            C82538p0.f340718a.toJson(writer, customScalarAdapters, value.getPaymentHorizontalLine());
        }
        if (value.getPaymentForm() != null) {
            C82518k0.f340615a.toJson(writer, customScalarAdapters, value.getPaymentForm());
        }
    }
}
