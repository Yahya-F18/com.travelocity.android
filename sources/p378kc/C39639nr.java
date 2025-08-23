package p378kc;

import com.expedia.cars.utils.CarsTestingTags;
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
import p378kc.AffiliatesSubmitVideoSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesSubmitVideoSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/nr;", "Lma/a;", "Lkc/mr;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/mr;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/mr;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.nr */
/* loaded from: classes12.dex */
public final class C39639nr implements InterfaceC46460a<AffiliatesSubmitVideoSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39639nr f153913a = new C39639nr();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CarsTestingTags.CONTINUE_BUTTON, "heading", "impressionAnalytics", "navigationBar", "socialMediaThumbnail", "videoIdentifier", "videoStatus", "viewVideosLink");

    /* renamed from: c */
    public static final int f153915c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesSubmitVideoSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesSubmitVideoSuccessResponse.ContinueButton continueButton = null;
        AffiliatesSubmitVideoSuccessResponse.Heading heading = null;
        List listFromJson = null;
        AffiliatesSubmitVideoSuccessResponse.NavigationBar navigationBar = null;
        AffiliatesSubmitVideoSuccessResponse.SocialMediaThumbnail socialMediaThumbnail = null;
        AffiliatesSubmitVideoSuccessResponse.VideoIdentifier videoIdentifier = null;
        AffiliatesSubmitVideoSuccessResponse.VideoStatus videoStatus = null;
        AffiliatesSubmitVideoSuccessResponse.ViewVideosLink viewVideosLink = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    continueButton = (AffiliatesSubmitVideoSuccessResponse.ContinueButton) C46463b.m146339c(C39676or.f154081a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (AffiliatesSubmitVideoSuccessResponse.Heading) C46463b.m146339c(C39713pr.f154227a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39750qr.f154389a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    navigationBar = (AffiliatesSubmitVideoSuccessResponse.NavigationBar) C46463b.m146339c(C39787rr.f154552a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    socialMediaThumbnail = (AffiliatesSubmitVideoSuccessResponse.SocialMediaThumbnail) C46463b.m146338b(C46463b.m146339c(C39824sr.f154713a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    videoIdentifier = (AffiliatesSubmitVideoSuccessResponse.VideoIdentifier) C46463b.m146339c(C39861tr.f154860a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    videoStatus = (AffiliatesSubmitVideoSuccessResponse.VideoStatus) C46463b.m146339c(C39898ur.f154998a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    viewVideosLink = (AffiliatesSubmitVideoSuccessResponse.ViewVideosLink) C46463b.m146339c(C39935vr.f155175a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (continueButton == null) {
                        C46471f.m146418a(reader, CarsTestingTags.CONTINUE_BUTTON);
                        throw new KotlinNothingValueException();
                    }
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (navigationBar == null) {
                        C46471f.m146418a(reader, "navigationBar");
                        throw new KotlinNothingValueException();
                    }
                    if (videoIdentifier == null) {
                        C46471f.m146418a(reader, "videoIdentifier");
                        throw new KotlinNothingValueException();
                    }
                    if (videoStatus == null) {
                        C46471f.m146418a(reader, "videoStatus");
                        throw new KotlinNothingValueException();
                    }
                    if (viewVideosLink != null) {
                        return new AffiliatesSubmitVideoSuccessResponse(continueButton, heading, listFromJson, navigationBar, socialMediaThumbnail, videoIdentifier, videoStatus, viewVideosLink);
                    }
                    C46471f.m146418a(reader, "viewVideosLink");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesSubmitVideoSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CarsTestingTags.CONTINUE_BUTTON);
        C46463b.m146339c(C39676or.f154081a, true).toJson(writer, customScalarAdapters, value.getContinueButton());
        writer.mo193593r0("heading");
        C46463b.m146339c(C39713pr.f154227a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39750qr.f154389a, true)).toJson(writer, customScalarAdapters, value.m118517c());
        writer.mo193593r0("navigationBar");
        C46463b.m146339c(C39787rr.f154552a, true).toJson(writer, customScalarAdapters, value.getNavigationBar());
        writer.mo193593r0("socialMediaThumbnail");
        C46463b.m146338b(C46463b.m146339c(C39824sr.f154713a, true)).toJson(writer, customScalarAdapters, value.getSocialMediaThumbnail());
        writer.mo193593r0("videoIdentifier");
        C46463b.m146339c(C39861tr.f154860a, true).toJson(writer, customScalarAdapters, value.getVideoIdentifier());
        writer.mo193593r0("videoStatus");
        C46463b.m146339c(C39898ur.f154998a, true).toJson(writer, customScalarAdapters, value.getVideoStatus());
        writer.mo193593r0("viewVideosLink");
        C46463b.m146339c(C39935vr.f155175a, true).toJson(writer, customScalarAdapters, value.getViewVideosLink());
    }
}
