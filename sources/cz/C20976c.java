package cz;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import cz.PropertyReview;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyReviewImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcz/c;", "Lma/a;", "Lcz/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lcz/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lcz/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cz.c */
/* loaded from: classes15.dex */
public final class C20976c implements InterfaceC46460a<PropertyReview> {

    /* renamed from: a */
    @NotNull
    public static final C20976c f72330a = new C20976c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("submissionTimeLocalized", "reviewAuthorAttribution", "id", "translationInfo", "ratingOverallLabel", "reviewFooter", "title", TextNodeElement.JSON_PROPERTY_TEXT, "userLocation", "superlative");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyReview fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PropertyReview.ReviewAuthorAttribution reviewAuthorAttribution = null;
        String strFromJson2 = null;
        PropertyReview.TranslationInfo translationInfo = null;
        PropertyReview.RatingOverallLabel ratingOverallLabel = null;
        PropertyReview.ReviewFooter reviewFooter = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    reviewAuthorAttribution = (PropertyReview.ReviewAuthorAttribution) C46463b.m146338b(C46463b.m146340d(C20980e.f72340a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    translationInfo = (PropertyReview.TranslationInfo) C46463b.m146338b(C46463b.m146340d(C20984h.f72349a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    ratingOverallLabel = (PropertyReview.RatingOverallLabel) C46463b.m146340d(C20978d.f72335a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    reviewFooter = (PropertyReview.ReviewFooter) C46463b.m146338b(C46463b.m146340d(C20982f.f72345a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "submissionTimeLocalized");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (ratingOverallLabel == null) {
                        C46471f.m146418a(reader, "ratingOverallLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 != null) {
                        return new PropertyReview(strFromJson, reviewAuthorAttribution, strFromJson2, translationInfo, ratingOverallLabel, reviewFooter, strFromJson3, strFromJson4, strFromJson5, strFromJson6);
                    }
                    C46471f.m146418a(reader, "userLocation");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyReview value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("submissionTimeLocalized");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubmissionTimeLocalized());
        writer.mo193593r0("reviewAuthorAttribution");
        C46463b.m146338b(C46463b.m146340d(C20980e.f72340a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewAuthorAttribution());
        writer.mo193593r0("id");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("translationInfo");
        C46463b.m146338b(C46463b.m146340d(C20984h.f72349a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTranslationInfo());
        writer.mo193593r0("ratingOverallLabel");
        C46463b.m146340d(C20978d.f72335a, false, 1, null).toJson(writer, customScalarAdapters, value.getRatingOverallLabel());
        writer.mo193593r0("reviewFooter");
        C46463b.m146338b(C46463b.m146340d(C20982f.f72345a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewFooter());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("userLocation");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUserLocation());
        writer.mo193593r0("superlative");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSuperlative());
    }
}
