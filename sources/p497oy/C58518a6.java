package p497oy;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p497oy.LodgingCardProductSummarySection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingCardProductSummarySectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/a6;", "Lma/a;", "Loy/m5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/m5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/m5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.a6 */
/* loaded from: classes15.dex */
public final class C58518a6 implements InterfaceC46460a<LodgingCardProductSummarySection> {

    /* renamed from: a */
    @NotNull
    public static final C58518a6 f232708a = new C58518a6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "guestRatingSectionV2", Constants.HOTEL_FILTER_AMENITIES_KEY, "changeActionDialog", "changeActionSheet", "detailsAction", "detailsLink", "footerMessages", "vendorLogo", "highlightMessages", "topRatedSentimentV2");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCardProductSummarySection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingCardProductSummarySection.Heading heading = null;
        LodgingCardProductSummarySection.GuestRatingSectionV2 guestRatingSectionV2 = null;
        List listFromJson = null;
        LodgingCardProductSummarySection.ChangeActionDialog changeActionDialog = null;
        LodgingCardProductSummarySection.ChangeActionSheet changeActionSheet = null;
        LodgingCardProductSummarySection.DetailsAction detailsAction = null;
        LodgingCardProductSummarySection.DetailsLink detailsLink = null;
        LodgingCardProductSummarySection.FooterMessages footerMessages = null;
        LodgingCardProductSummarySection.VendorLogo vendorLogo = null;
        LodgingCardProductSummarySection.HighlightMessages highlightMessages = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heading = (LodgingCardProductSummarySection.Heading) C46463b.m146338b(C46463b.m146339c(C58891v5.f234040a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    guestRatingSectionV2 = (LodgingCardProductSummarySection.GuestRatingSectionV2) C46463b.m146338b(C46463b.m146339c(C58874u5.f233981a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C58750n5.f233609a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    changeActionDialog = (LodgingCardProductSummarySection.ChangeActionDialog) C46463b.m146338b(C46463b.m146339c(C58768o5.f233679a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    changeActionSheet = (LodgingCardProductSummarySection.ChangeActionSheet) C46463b.m146338b(C46463b.m146339c(C58786p5.f233748a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    detailsAction = (LodgingCardProductSummarySection.DetailsAction) C46463b.m146338b(C46463b.m146339c(C58804q5.f233798a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    detailsLink = (LodgingCardProductSummarySection.DetailsLink) C46463b.m146338b(C46463b.m146339c(C58822r5.f233849a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    footerMessages = (LodgingCardProductSummarySection.FooterMessages) C46463b.m146338b(C46463b.m146340d(C58840s5.f233902a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    vendorLogo = (LodgingCardProductSummarySection.VendorLogo) C46463b.m146338b(C46463b.m146339c(C58679j6.f233342a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    highlightMessages = (LodgingCardProductSummarySection.HighlightMessages) C46463b.m146338b(C46463b.m146339c(C58908w5.f234153a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C58644h6.f233229a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_AMENITIES_KEY);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new LodgingCardProductSummarySection(heading, guestRatingSectionV2, listFromJson, changeActionDialog, changeActionSheet, detailsAction, detailsLink, footerMessages, vendorLogo, highlightMessages, listFromJson2);
                    }
                    C46471f.m146418a(reader, "topRatedSentimentV2");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCardProductSummarySection value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C58891v5.f234040a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("guestRatingSectionV2");
        C46463b.m146338b(C46463b.m146339c(C58874u5.f233981a, true)).toJson(writer, customScalarAdapters, value.getGuestRatingSectionV2());
        writer.mo193593r0(Constants.HOTEL_FILTER_AMENITIES_KEY);
        C46463b.m146337a(C46463b.m146340d(C58750n5.f233609a, false, 1, null)).toJson(writer, customScalarAdapters, value.m183703a());
        writer.mo193593r0("changeActionDialog");
        C46463b.m146338b(C46463b.m146339c(C58768o5.f233679a, true)).toJson(writer, customScalarAdapters, value.getChangeActionDialog());
        writer.mo193593r0("changeActionSheet");
        C46463b.m146338b(C46463b.m146339c(C58786p5.f233748a, true)).toJson(writer, customScalarAdapters, value.getChangeActionSheet());
        writer.mo193593r0("detailsAction");
        C46463b.m146338b(C46463b.m146339c(C58804q5.f233798a, true)).toJson(writer, customScalarAdapters, value.getDetailsAction());
        writer.mo193593r0("detailsLink");
        C46463b.m146338b(C46463b.m146339c(C58822r5.f233849a, true)).toJson(writer, customScalarAdapters, value.getDetailsLink());
        writer.mo193593r0("footerMessages");
        C46463b.m146338b(C46463b.m146340d(C58840s5.f233902a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooterMessages());
        writer.mo193593r0("vendorLogo");
        C46463b.m146338b(C46463b.m146339c(C58679j6.f233342a, true)).toJson(writer, customScalarAdapters, value.getVendorLogo());
        writer.mo193593r0("highlightMessages");
        C46463b.m146338b(C46463b.m146339c(C58908w5.f234153a, true)).toJson(writer, customScalarAdapters, value.getHighlightMessages());
        writer.mo193593r0("topRatedSentimentV2");
        C46463b.m146337a(C46463b.m146339c(C58644h6.f233229a, true)).toJson(writer, customScalarAdapters, value.m183712j());
    }
}
