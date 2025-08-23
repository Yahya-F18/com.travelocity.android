package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.ReviewItem;

/* compiled from: ReviewItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/ew;", "Lma/a;", "Lsy/jv;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/jv;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/jv;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.ew */
/* loaded from: classes15.dex */
public final class C70414ew implements InterfaceC46460a<ReviewItem> {

    /* renamed from: a */
    @NotNull
    public static final C70414ew f282048a = new C70414ew();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "brandType", "disclaimer", "reviewScoreWithDescription", "reviewAnalytics", "reviewAuthorAttribution", "travelers", "submissionTimeLocalized", "themes", "title", TextNodeElement.JSON_PROPERTY_TEXT, "photoSection", "photos", "reviewFooter", "reviewInteractionSections", "managementResponses", "translationInfo", "highlightedText", "impressionAnalytics");

    /* renamed from: c */
    public static final int f282050c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002f. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReviewItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        ReviewItem.ReviewScoreWithDescription reviewScoreWithDescription = null;
        String str3 = null;
        ReviewItem.ReviewAuthorAttribution reviewAuthorAttribution = null;
        List listFromJson = null;
        String strFromJson4 = null;
        List list = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        ReviewItem.PhotoSection photoSection = null;
        List listFromJson2 = null;
        ReviewItem.ReviewFooter reviewFooter = null;
        List list2 = null;
        List listFromJson3 = null;
        ReviewItem.TranslationInfo translationInfo = null;
        ReviewItem.HighlightedText highlightedText = null;
        ReviewItem.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = strFromJson2;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case 2:
                    str = strFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 3:
                    str2 = strFromJson;
                    str = strFromJson2;
                    reviewScoreWithDescription = (ReviewItem.ReviewScoreWithDescription) C46463b.m146338b(C46463b.m146340d(C70451fw.f282181a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 4:
                    str = strFromJson2;
                    str3 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 5:
                    str2 = strFromJson;
                    str = strFromJson2;
                    reviewAuthorAttribution = (ReviewItem.ReviewAuthorAttribution) C46463b.m146338b(C46463b.m146340d(C70304bw.f281621a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 8:
                    str2 = strFromJson;
                    str = strFromJson2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70530hw.f282516a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 9:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 10:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 11:
                    str2 = strFromJson;
                    str = strFromJson2;
                    photoSection = (ReviewItem.PhotoSection) C46463b.m146338b(C46463b.m146340d(C70266aw.f281476a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 12:
                    str2 = strFromJson;
                    str = strFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C71193zv.f285288a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 13:
                    str2 = strFromJson;
                    str = strFromJson2;
                    reviewFooter = (ReviewItem.ReviewFooter) C46463b.m146338b(C46463b.m146340d(C70340cw.f281797a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 14:
                    str2 = strFromJson;
                    str = strFromJson2;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70376dw.f281940a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 15:
                    str2 = strFromJson;
                    str = strFromJson2;
                    listFromJson3 = C46463b.m146337a(C46463b.m146340d(C71008uv.f284646a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 16:
                    str2 = strFromJson;
                    str = strFromJson2;
                    translationInfo = (ReviewItem.TranslationInfo) C46463b.m146338b(C46463b.m146340d(C70639kw.f283055a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 17:
                    str2 = strFromJson;
                    str = strFromJson2;
                    highlightedText = (ReviewItem.HighlightedText) C46463b.m146338b(C46463b.m146340d(C70749nv.f283630a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 18:
                    impressionAnalytics = (ReviewItem.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C70897rv.f284284a, true)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "travelers");
                throw new KotlinNothingValueException();
            }
            if (strFromJson4 == null) {
                C46471f.m146418a(reader, "submissionTimeLocalized");
                throw new KotlinNothingValueException();
            }
            if (strFromJson5 == null) {
                C46471f.m146418a(reader, "title");
                throw new KotlinNothingValueException();
            }
            if (strFromJson6 == null) {
                C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "photos");
                throw new KotlinNothingValueException();
            }
            if (listFromJson3 != null) {
                return new ReviewItem(strFromJson, strFromJson2, strFromJson3, reviewScoreWithDescription, str3, reviewAuthorAttribution, listFromJson, strFromJson4, list, strFromJson5, strFromJson6, photoSection, listFromJson2, reviewFooter, list2, listFromJson3, translationInfo, highlightedText, impressionAnalytics);
            }
            C46471f.m146418a(reader, "managementResponses");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ReviewItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("brandType");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getBrandType());
        writer.mo193593r0("disclaimer");
        c46496r0.toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("reviewScoreWithDescription");
        C46463b.m146338b(C46463b.m146340d(C70451fw.f282181a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewScoreWithDescription());
        writer.mo193593r0("reviewAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getReviewAnalytics());
        writer.mo193593r0("reviewAuthorAttribution");
        C46463b.m146338b(C46463b.m146340d(C70304bw.f281621a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewAuthorAttribution());
        writer.mo193593r0("travelers");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m220478u());
        writer.mo193593r0("submissionTimeLocalized");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubmissionTimeLocalized());
        writer.mo193593r0("themes");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70530hw.f282516a, false, 1, null))).toJson(writer, customScalarAdapters, value.m220475r());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("photoSection");
        C46463b.m146338b(C46463b.m146340d(C70266aw.f281476a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPhotoSection());
        writer.mo193593r0("photos");
        C46463b.m146337a(C46463b.m146340d(C71193zv.f285288a, false, 1, null)).toJson(writer, customScalarAdapters, value.m220467j());
        writer.mo193593r0("reviewFooter");
        C46463b.m146338b(C46463b.m146340d(C70340cw.f281797a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewFooter());
        writer.mo193593r0("reviewInteractionSections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70376dw.f281940a, false, 1, null))).toJson(writer, customScalarAdapters, value.m220471n());
        writer.mo193593r0("managementResponses");
        C46463b.m146337a(C46463b.m146340d(C71008uv.f284646a, false, 1, null)).toJson(writer, customScalarAdapters, value.m220465h());
        writer.mo193593r0("translationInfo");
        C46463b.m146338b(C46463b.m146340d(C70639kw.f283055a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTranslationInfo());
        writer.mo193593r0("highlightedText");
        C46463b.m146338b(C46463b.m146340d(C70749nv.f283630a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHighlightedText());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C70897rv.f284284a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
