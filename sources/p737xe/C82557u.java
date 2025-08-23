package p737xe;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p737xe.PaymentAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxe/u;", "Lma/a;", "Lxe/l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxe/l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxe/l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe.u */
/* loaded from: classes13.dex */
public final class C82557u implements InterfaceC46460a<PaymentAction> {

    /* renamed from: a */
    @NotNull
    public static final C82557u f340779a = new C82557u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics");

    /* renamed from: c */
    public static final int f340781c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        PaymentAction.OnPaymentShowToastMessageAction onPaymentShowToastMessageActionFromJson;
        PaymentAction.OnPaymentNavigateToExternalLink onPaymentNavigateToExternalLinkFromJson;
        PaymentAction.OnPaymentShowDialogAction onPaymentShowDialogActionFromJson;
        PaymentAction.OnPaymentShowErrorMessageAction onPaymentShowErrorMessageActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentAction.OnPaymentPublishSignalAction onPaymentPublishSignalActionFromJson = null;
        String strFromJson = null;
        PaymentAction.Analytics analytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                analytics = (PaymentAction.Analytics) C46463b.m146338b(C46463b.m146340d(C82525m.f340662a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentShowToastMessageAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPaymentShowToastMessageActionFromJson = C82553t.f340767a.fromJson(reader, customScalarAdapters);
        } else {
            onPaymentShowToastMessageActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentNavigateToExternalLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPaymentNavigateToExternalLinkFromJson = C82537p.f340715a.fromJson(reader, customScalarAdapters);
        } else {
            onPaymentNavigateToExternalLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentShowDialogAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPaymentShowDialogActionFromJson = C82545r.f340742a.fromJson(reader, customScalarAdapters);
        } else {
            onPaymentShowDialogActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentShowErrorMessageAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPaymentShowErrorMessageActionFromJson = C82549s.f340755a.fromJson(reader, customScalarAdapters);
        } else {
            onPaymentShowErrorMessageActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PaymentPublishSignalAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPaymentPublishSignalActionFromJson = C82541q.f340727a.fromJson(reader, customScalarAdapters);
        }
        return new PaymentAction(strFromJson, analytics, onPaymentShowToastMessageActionFromJson, onPaymentNavigateToExternalLinkFromJson, onPaymentShowDialogActionFromJson, onPaymentShowErrorMessageActionFromJson, onPaymentPublishSignalActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146340d(C82525m.f340662a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAnalytics());
        if (value.getOnPaymentShowToastMessageAction() != null) {
            C82553t.f340767a.toJson(writer, customScalarAdapters, value.getOnPaymentShowToastMessageAction());
        }
        if (value.getOnPaymentNavigateToExternalLink() != null) {
            C82537p.f340715a.toJson(writer, customScalarAdapters, value.getOnPaymentNavigateToExternalLink());
        }
        if (value.getOnPaymentShowDialogAction() != null) {
            C82545r.f340742a.toJson(writer, customScalarAdapters, value.getOnPaymentShowDialogAction());
        }
        if (value.getOnPaymentShowErrorMessageAction() != null) {
            C82549s.f340755a.toJson(writer, customScalarAdapters, value.getOnPaymentShowErrorMessageAction());
        }
        if (value.getOnPaymentPublishSignalAction() != null) {
            C82541q.f340727a.toJson(writer, customScalarAdapters, value.getOnPaymentPublishSignalAction());
        }
    }
}
