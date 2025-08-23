package cz;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import cz.ReviewHeader;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ReviewHeaderImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcz/b0;", "Lma/a;", "Lcz/t;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lcz/t;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lcz/t;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cz.b0 */
/* loaded from: classes15.dex */
public final class C20975b0 implements InterfaceC46460a<ReviewHeader> {

    /* renamed from: a */
    @NotNull
    public static final C20975b0 f72327a = new C20975b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "overallScoreWithDescriptionA11y", "propertyReviewCountDetails", "reviewDisclaimer", "reviewDisclaimerLabel", "reviewDisclaimerAccessibilityLabel", "reviewDisclaimerUrl", "averageOverallRatingSection", "superlative");

    /* renamed from: c */
    public static final int f72329c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReviewHeader fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ReviewHeader.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y = null;
        ReviewHeader.PropertyReviewCountDetails propertyReviewCountDetails = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl = null;
        ReviewHeader.AverageOverallRatingSection averageOverallRatingSection = null;
        String strFromJson5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    overallScoreWithDescriptionA11y = (ReviewHeader.OverallScoreWithDescriptionA11y) C46463b.m146338b(C46463b.m146340d(C21001y.f72437a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    propertyReviewCountDetails = (ReviewHeader.PropertyReviewCountDetails) C46463b.m146338b(C46463b.m146340d(C21002z.f72440a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    reviewDisclaimerUrl = (ReviewHeader.ReviewDisclaimerUrl) C46463b.m146338b(C46463b.m146340d(C20973a0.f72322a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    averageOverallRatingSection = (ReviewHeader.AverageOverallRatingSection) C46463b.m146338b(C46463b.m146340d(C20997u.f72425a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new ReviewHeader(strFromJson, overallScoreWithDescriptionA11y, propertyReviewCountDetails, strFromJson2, strFromJson3, strFromJson4, reviewDisclaimerUrl, averageOverallRatingSection, strFromJson5);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ReviewHeader value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("overallScoreWithDescriptionA11y");
        C46463b.m146338b(C46463b.m146340d(C21001y.f72437a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOverallScoreWithDescriptionA11y());
        writer.mo193593r0("propertyReviewCountDetails");
        C46463b.m146338b(C46463b.m146340d(C21002z.f72440a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPropertyReviewCountDetails());
        writer.mo193593r0("reviewDisclaimer");
        c46496r0.toJson(writer, customScalarAdapters, value.getReviewDisclaimer());
        writer.mo193593r0("reviewDisclaimerLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getReviewDisclaimerLabel());
        writer.mo193593r0("reviewDisclaimerAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getReviewDisclaimerAccessibilityLabel());
        writer.mo193593r0("reviewDisclaimerUrl");
        C46463b.m146338b(C46463b.m146340d(C20973a0.f72322a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewDisclaimerUrl());
        writer.mo193593r0("averageOverallRatingSection");
        C46463b.m146338b(C46463b.m146340d(C20997u.f72425a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAverageOverallRatingSection());
        writer.mo193593r0("superlative");
        c46496r0.toJson(writer, customScalarAdapters, value.getSuperlative());
    }
}
