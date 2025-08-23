package p643ui;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p587rx.C66500lc;
import p587rx.C66592rc;
import p587rx.C66663w8;
import p587rx.InlinePriceLineText;
import p587rx.PriceLineHeading;
import p587rx.PriceLineText;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CheckoutPricePresentationLineItemMessageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lui/x;", "Lma/a;", "Lui/w;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lui/w;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lui/w;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ui.x */
/* loaded from: classes13.dex */
public final class C75698x implements InterfaceC46460a<CheckoutPricePresentationLineItemMessage> {

    /* renamed from: a */
    @NotNull
    public static final C75698x f306627a = new C75698x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f306629c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CheckoutPricePresentationLineItemMessage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        PriceLineHeading priceLineHeadingFromJson;
        PriceLineText priceLineTextFromJson;
        CheckoutPriceLineBadge checkoutPriceLineBadgeFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InlinePriceLineText inlinePriceLineTextFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("PriceLineHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            priceLineHeadingFromJson = C66500lc.f266519a.fromJson(reader, customScalarAdapters);
        } else {
            priceLineHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PriceLineText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            priceLineTextFromJson = C66592rc.f266869a.fromJson(reader, customScalarAdapters);
        } else {
            priceLineTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PriceLineBadge"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            checkoutPriceLineBadgeFromJson = C75679g.f306558a.fromJson(reader, customScalarAdapters);
        } else {
            checkoutPriceLineBadgeFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InlinePriceLineText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            inlinePriceLineTextFromJson = C66663w8.f267103a.fromJson(reader, customScalarAdapters);
        }
        return new CheckoutPricePresentationLineItemMessage(strFromJson, priceLineHeadingFromJson, priceLineTextFromJson, checkoutPriceLineBadgeFromJson, inlinePriceLineTextFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CheckoutPricePresentationLineItemMessage value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPriceLineHeading() != null) {
            C66500lc.f266519a.toJson(writer, customScalarAdapters, value.getPriceLineHeading());
        }
        if (value.getPriceLineText() != null) {
            C66592rc.f266869a.toJson(writer, customScalarAdapters, value.getPriceLineText());
        }
        if (value.getCheckoutPriceLineBadge() != null) {
            C75679g.f306558a.toJson(writer, customScalarAdapters, value.getCheckoutPriceLineBadge());
        }
        if (value.getInlinePriceLineText() != null) {
            C66663w8.f267103a.toJson(writer, customScalarAdapters, value.getInlinePriceLineText());
        }
    }
}
