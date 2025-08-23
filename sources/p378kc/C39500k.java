package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import p378kc.AffiliateCollectionEmptyResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliateCollectionEmptyResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/k;", "Lma/a;", "Lkc/j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.k */
/* loaded from: classes12.dex */
public final class C39500k implements InterfaceC46460a<AffiliateCollectionEmptyResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39500k f153323a = new C39500k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "createCollectionForm", ImageElement.JSON_PROPERTY_PLACEHOLDER_IMAGE, "title", "exploreButton", "dismissButton", "createCollectionButton", "impressionAnalytics");

    /* renamed from: c */
    public static final int f153325c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliateCollectionEmptyResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliateCollectionEmptyResponse.Description description = null;
        AffiliateCollectionEmptyResponse.CreateCollectionForm createCollectionForm = null;
        AffiliateCollectionEmptyResponse.PlaceholderImage placeholderImage = null;
        String strFromJson = null;
        AffiliateCollectionEmptyResponse.ExploreButton exploreButton = null;
        AffiliateCollectionEmptyResponse.DismissButton dismissButton = null;
        AffiliateCollectionEmptyResponse.CreateCollectionButton createCollectionButton = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    description = (AffiliateCollectionEmptyResponse.Description) C46463b.m146340d(C39611n.f153787a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    createCollectionForm = (AffiliateCollectionEmptyResponse.CreateCollectionForm) C46463b.m146339c(C39574m.f153610a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    placeholderImage = (AffiliateCollectionEmptyResponse.PlaceholderImage) C46463b.m146339c(C39796s.f154584a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    exploreButton = (AffiliateCollectionEmptyResponse.ExploreButton) C46463b.m146339c(C39685p.f154140a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    dismissButton = (AffiliateCollectionEmptyResponse.DismissButton) C46463b.m146339c(C39648o.f153951a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    createCollectionButton = (AffiliateCollectionEmptyResponse.CreateCollectionButton) C46463b.m146339c(C39537l.f153456a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39722q.f154254a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (description == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (createCollectionForm == null) {
                        C46471f.m146418a(reader, "createCollectionForm");
                        throw new KotlinNothingValueException();
                    }
                    if (placeholderImage == null) {
                        C46471f.m146418a(reader, ImageElement.JSON_PROPERTY_PLACEHOLDER_IMAGE);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (exploreButton == null) {
                        C46471f.m146418a(reader, "exploreButton");
                        throw new KotlinNothingValueException();
                    }
                    if (dismissButton == null) {
                        C46471f.m146418a(reader, "dismissButton");
                        throw new KotlinNothingValueException();
                    }
                    if (createCollectionButton == null) {
                        C46471f.m146418a(reader, "createCollectionButton");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new AffiliateCollectionEmptyResponse(description, createCollectionForm, placeholderImage, strFromJson, exploreButton, dismissButton, createCollectionButton, listFromJson);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliateCollectionEmptyResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.m146340d(C39611n.f153787a, false, 1, null).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("createCollectionForm");
        C46463b.m146339c(C39574m.f153610a, true).toJson(writer, customScalarAdapters, value.getCreateCollectionForm());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_PLACEHOLDER_IMAGE);
        C46463b.m146339c(C39796s.f154584a, true).toJson(writer, customScalarAdapters, value.getPlaceholderImage());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("exploreButton");
        C46463b.m146339c(C39685p.f154140a, true).toJson(writer, customScalarAdapters, value.getExploreButton());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C39648o.f153951a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("createCollectionButton");
        C46463b.m146339c(C39537l.f153456a, true).toJson(writer, customScalarAdapters, value.getCreateCollectionButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39722q.f154254a, true)).toJson(writer, customScalarAdapters, value.m118069f());
    }
}
