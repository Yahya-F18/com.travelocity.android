package p587rx;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIPriceInsightsCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/j2;", "Lma/a;", "Lrx/x0$p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/x0$p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/x0$p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.j2 */
/* loaded from: classes15.dex */
public final class C66458j2 implements InterfaceC46460a<APIPriceInsightsCard.Header> {

    /* renamed from: a */
    @NotNull
    public static final C66458j2 f266417a = new C66458j2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "titleText", "subTitleText", "disclaimerToolTip", "cardTitle", "cardSubTitle", "cardSubHeading", "cardTitleDescription", "cardSubTitleText", "cardSubTitleDescription", "cardSubTitleDescriptionText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIPriceInsightsCard.Header fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        APIPriceInsightsCard.Accessibility1 accessibility1 = null;
        APIPriceInsightsCard.TitleText titleText = null;
        APIPriceInsightsCard.SubTitleText subTitleText = null;
        APIPriceInsightsCard.DisclaimerToolTip disclaimerToolTip = null;
        APIPriceInsightsCard.CardTitle cardTitle = null;
        APIPriceInsightsCard.CardSubTitle cardSubTitle = null;
        APIPriceInsightsCard.CardSubHeading cardSubHeading = null;
        APIPriceInsightsCard.CardTitleDescription cardTitleDescription = null;
        APIPriceInsightsCard.CardSubTitleText cardSubTitleText = null;
        APIPriceInsightsCard.CardSubTitleDescription cardSubTitleDescription = null;
        APIPriceInsightsCard.CardSubTitleDescriptionText cardSubTitleDescriptionText = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    accessibility1 = (APIPriceInsightsCard.Accessibility1) C46463b.m146338b(C46463b.m146339c(C66626u1.f267006a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    titleText = (APIPriceInsightsCard.TitleText) C46463b.m146340d(C66522n2.f266584a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    subTitleText = (APIPriceInsightsCard.SubTitleText) C46463b.m146340d(C66506m2.f266532a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    disclaimerToolTip = (APIPriceInsightsCard.DisclaimerToolTip) C46463b.m146338b(C46463b.m146339c(C66378e2.f266118a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cardTitle = (APIPriceInsightsCard.CardTitle) C46463b.m146339c(C66330b2.f265931a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    cardSubTitle = (APIPriceInsightsCard.CardSubTitle) C46463b.m146339c(C66671x1.f267179a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    cardSubHeading = (APIPriceInsightsCard.CardSubHeading) C46463b.m146338b(C46463b.m146339c(C66656w1.f267086a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    cardTitleDescription = (APIPriceInsightsCard.CardTitleDescription) C46463b.m146338b(C46463b.m146339c(C66346c2.f265993a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    cardSubTitleText = (APIPriceInsightsCard.CardSubTitleText) C46463b.m146338b(C46463b.m146339c(C66314a2.f265879a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    cardSubTitleDescription = (APIPriceInsightsCard.CardSubTitleDescription) C46463b.m146339c(C66686y1.f267237a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    cardSubTitleDescriptionText = (APIPriceInsightsCard.CardSubTitleDescriptionText) C46463b.m146338b(C46463b.m146339c(C66701z1.f267282a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (titleText == null) {
                        C46471f.m146418a(reader, "titleText");
                        throw new KotlinNothingValueException();
                    }
                    if (subTitleText == null) {
                        C46471f.m146418a(reader, "subTitleText");
                        throw new KotlinNothingValueException();
                    }
                    if (cardTitle == null) {
                        C46471f.m146418a(reader, "cardTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (cardSubTitle == null) {
                        C46471f.m146418a(reader, "cardSubTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (cardSubTitleDescription != null) {
                        return new APIPriceInsightsCard.Header(accessibility1, titleText, subTitleText, disclaimerToolTip, cardTitle, cardSubTitle, cardSubHeading, cardTitleDescription, cardSubTitleText, cardSubTitleDescription, cardSubTitleDescriptionText);
                    }
                    C46471f.m146418a(reader, "cardSubTitleDescription");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIPriceInsightsCard.Header value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146339c(C66626u1.f267006a, true)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("titleText");
        C46463b.m146340d(C66522n2.f266584a, false, 1, null).toJson(writer, customScalarAdapters, value.getTitleText());
        writer.mo193593r0("subTitleText");
        C46463b.m146340d(C66506m2.f266532a, false, 1, null).toJson(writer, customScalarAdapters, value.getSubTitleText());
        writer.mo193593r0("disclaimerToolTip");
        C46463b.m146338b(C46463b.m146339c(C66378e2.f266118a, true)).toJson(writer, customScalarAdapters, value.getDisclaimerToolTip());
        writer.mo193593r0("cardTitle");
        C46463b.m146339c(C66330b2.f265931a, true).toJson(writer, customScalarAdapters, value.getCardTitle());
        writer.mo193593r0("cardSubTitle");
        C46463b.m146339c(C66671x1.f267179a, true).toJson(writer, customScalarAdapters, value.getCardSubTitle());
        writer.mo193593r0("cardSubHeading");
        C46463b.m146338b(C46463b.m146339c(C66656w1.f267086a, true)).toJson(writer, customScalarAdapters, value.getCardSubHeading());
        writer.mo193593r0("cardTitleDescription");
        C46463b.m146338b(C46463b.m146339c(C66346c2.f265993a, true)).toJson(writer, customScalarAdapters, value.getCardTitleDescription());
        writer.mo193593r0("cardSubTitleText");
        C46463b.m146338b(C46463b.m146339c(C66314a2.f265879a, true)).toJson(writer, customScalarAdapters, value.getCardSubTitleText());
        writer.mo193593r0("cardSubTitleDescription");
        C46463b.m146339c(C66686y1.f267237a, true).toJson(writer, customScalarAdapters, value.getCardSubTitleDescription());
        writer.mo193593r0("cardSubTitleDescriptionText");
        C46463b.m146338b(C46463b.m146339c(C66701z1.f267282a, true)).toJson(writer, customScalarAdapters, value.getCardSubTitleDescriptionText());
    }
}
