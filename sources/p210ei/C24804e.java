package p210ei;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p181di.CreditCardApplicationPlacementQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardApplicationPlacementQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lei/e;", "Lma/a;", "Ldi/a$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldi/a$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldi/a$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ei.e */
/* loaded from: classes13.dex */
public final class C24804e implements InterfaceC46460a<CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement> {

    /* renamed from: a */
    @NotNull
    public static final C24804e f88932a = new C24804e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityHeading", "applicationPageUrl", "termsClaim", "cardFeeLink", "cardImage", "cta", "ctaIcon", "ctaAccessibility", "ctaMessage", "featuredHeading", "headingClaim", "subHeadingClaim", "bookingBreakdown");

    /* renamed from: c */
    public static final int f88934c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        CreditCardApplicationPlacementQuery.CardFeeLink cardFeeLink = null;
        CreditCardApplicationPlacementQuery.CardImage cardImage = null;
        CreditCardApplicationPlacementQuery.Cta cta = null;
        CreditCardApplicationPlacementQuery.CtaIcon ctaIcon = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        CreditCardApplicationPlacementQuery.HeadingClaim headingClaim = null;
        CreditCardApplicationPlacementQuery.SubHeadingClaim subHeadingClaim = null;
        CreditCardApplicationPlacementQuery.BookingBreakdown bookingBreakdown = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    cardFeeLink = (CreditCardApplicationPlacementQuery.CardFeeLink) C46463b.m146339c(C24802c.f88926a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    cardImage = (CreditCardApplicationPlacementQuery.CardImage) C46463b.m146339c(C24803d.f88929a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = strFromJson;
                    cta = (CreditCardApplicationPlacementQuery.Cta) C46463b.m146338b(C46463b.m146340d(C24805f.f88935a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    ctaIcon = (CreditCardApplicationPlacementQuery.CtaIcon) C46463b.m146338b(C46463b.m146339c(C24806g.f88938a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    headingClaim = (CreditCardApplicationPlacementQuery.HeadingClaim) C46463b.m146339c(C24808i.f88944a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    subHeadingClaim = (CreditCardApplicationPlacementQuery.SubHeadingClaim) C46463b.m146339c(C24814o.f88962a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    bookingBreakdown = (CreditCardApplicationPlacementQuery.BookingBreakdown) C46463b.m146338b(C46463b.m146339c(C24800a.f88920a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "applicationPageUrl");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "termsClaim");
                        throw new KotlinNothingValueException();
                    }
                    if (cardFeeLink == null) {
                        C46471f.m146418a(reader, "cardFeeLink");
                        throw new KotlinNothingValueException();
                    }
                    if (cardImage == null) {
                        C46471f.m146418a(reader, "cardImage");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "ctaAccessibility");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "ctaMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (headingClaim == null) {
                        C46471f.m146418a(reader, "headingClaim");
                        throw new KotlinNothingValueException();
                    }
                    if (subHeadingClaim != null) {
                        return new CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement(strFromJson, strFromJson2, strFromJson3, cardFeeLink, cardImage, cta, ctaIcon, strFromJson4, strFromJson5, strFromJson6, headingClaim, subHeadingClaim, bookingBreakdown);
                    }
                    C46471f.m146418a(reader, "subHeadingClaim");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityHeading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityHeading());
        writer.mo193593r0("applicationPageUrl");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getApplicationPageUrl());
        writer.mo193593r0("termsClaim");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTermsClaim());
        writer.mo193593r0("cardFeeLink");
        C46463b.m146339c(C24802c.f88926a, true).toJson(writer, customScalarAdapters, value.getCardFeeLink());
        writer.mo193593r0("cardImage");
        C46463b.m146339c(C24803d.f88929a, true).toJson(writer, customScalarAdapters, value.getCardImage());
        writer.mo193593r0("cta");
        C46463b.m146338b(C46463b.m146340d(C24805f.f88935a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCta());
        writer.mo193593r0("ctaIcon");
        C46463b.m146338b(C46463b.m146339c(C24806g.f88938a, true)).toJson(writer, customScalarAdapters, value.getCtaIcon());
        writer.mo193593r0("ctaAccessibility");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCtaAccessibility());
        writer.mo193593r0("ctaMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCtaMessage());
        writer.mo193593r0("featuredHeading");
        c46496r0.toJson(writer, customScalarAdapters, value.getFeaturedHeading());
        writer.mo193593r0("headingClaim");
        C46463b.m146339c(C24808i.f88944a, true).toJson(writer, customScalarAdapters, value.getHeadingClaim());
        writer.mo193593r0("subHeadingClaim");
        C46463b.m146339c(C24814o.f88962a, true).toJson(writer, customScalarAdapters, value.getSubHeadingClaim());
        writer.mo193593r0("bookingBreakdown");
        C46463b.m146338b(C46463b.m146339c(C24800a.f88920a, true)).toJson(writer, customScalarAdapters, value.getBookingBreakdown());
    }
}
