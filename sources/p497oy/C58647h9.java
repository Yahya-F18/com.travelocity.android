package p497oy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPriceSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingPriceSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/h9;", "Lma/a;", "Loy/v8$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/v8$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/v8$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.h9 */
/* loaded from: classes15.dex */
public final class C58647h9 implements InterfaceC46460a<LodgingPriceSection.Option> {

    /* renamed from: a */
    @NotNull
    public static final C58647h9 f233235a = new C58647h9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayPrice", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "priceDisclaimer", "strikeOut");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingPriceSection.Option fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingPriceSection.DisplayPrice displayPrice = null;
        String strFromJson = null;
        LodgingPriceSection.PriceDisclaimer priceDisclaimer = null;
        LodgingPriceSection.StrikeOut strikeOut = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                displayPrice = (LodgingPriceSection.DisplayPrice) C46463b.m146338b(C46463b.m146340d(C58539b9.f232762a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                priceDisclaimer = (LodgingPriceSection.PriceDisclaimer) C46463b.m146338b(C46463b.m146340d(C58700k9.f233409a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new LodgingPriceSection.Option(displayPrice, strFromJson, priceDisclaimer, strikeOut);
                }
                strikeOut = (LodgingPriceSection.StrikeOut) C46463b.m146338b(C46463b.m146340d(C58861t9.f233954a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingPriceSection.Option value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayPrice");
        C46463b.m146338b(C46463b.m146340d(C58539b9.f232762a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDisplayPrice());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("priceDisclaimer");
        C46463b.m146338b(C46463b.m146340d(C58700k9.f233409a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceDisclaimer());
        writer.mo193593r0("strikeOut");
        C46463b.m146338b(C46463b.m146340d(C58861t9.f233954a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStrikeOut());
    }
}
