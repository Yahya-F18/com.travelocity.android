package p378kc;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import p378kc.AffiliatesInitiateAccountLinkSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesInitiateAccountLinkSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/ag;", "Lma/a;", "Lkc/wf;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/wf;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/wf;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.ag */
/* loaded from: classes12.dex */
public final class C39151ag implements InterfaceC46460a<AffiliatesInitiateAccountLinkSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39151ag f151824a = new C39151ag();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("affiliatesConnectionInfo", "affiliatesLogo", "brandLogo", "cancelButton", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "connectButton", "heading", "impressionAnalytics", "linkingIcon", GrowthMobileProviderImpl.MESSAGE);

    /* renamed from: c */
    public static final int f151826c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesInitiateAccountLinkSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesConnectionInfo affiliatesConnectionInfo = null;
        AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesLogo affiliatesLogo = null;
        AffiliatesInitiateAccountLinkSuccessResponse.BrandLogo brandLogo = null;
        AffiliatesInitiateAccountLinkSuccessResponse.CancelButton cancelButton = null;
        AffiliatesInitiateAccountLinkSuccessResponse.CloseAction closeAction = null;
        AffiliatesInitiateAccountLinkSuccessResponse.ConnectButton connectButton = null;
        String strFromJson = null;
        List listFromJson = null;
        AffiliatesInitiateAccountLinkSuccessResponse.LinkingIcon linkingIcon = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    affiliatesConnectionInfo = (AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesConnectionInfo) C46463b.m146339c(C40071zf.f155879a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    affiliatesLogo = (AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesLogo) C46463b.m146339c(C39188bg.f151961a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    brandLogo = (AffiliatesInitiateAccountLinkSuccessResponse.BrandLogo) C46463b.m146339c(C39224cg.f152124a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    cancelButton = (AffiliatesInitiateAccountLinkSuccessResponse.CancelButton) C46463b.m146339c(C39334fg.f152556a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    closeAction = (AffiliatesInitiateAccountLinkSuccessResponse.CloseAction) C46463b.m146339c(C39371gg.f152727a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    connectButton = (AffiliatesInitiateAccountLinkSuccessResponse.ConnectButton) C46463b.m146339c(C39408hg.f152893a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39444ig.f153038a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    linkingIcon = (AffiliatesInitiateAccountLinkSuccessResponse.LinkingIcon) C46463b.m146339c(C39480jg.f153261a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (affiliatesConnectionInfo == null) {
                        C46471f.m146418a(reader, "affiliatesConnectionInfo");
                        throw new KotlinNothingValueException();
                    }
                    if (affiliatesLogo == null) {
                        C46471f.m146418a(reader, "affiliatesLogo");
                        throw new KotlinNothingValueException();
                    }
                    if (brandLogo == null) {
                        C46471f.m146418a(reader, "brandLogo");
                        throw new KotlinNothingValueException();
                    }
                    if (cancelButton == null) {
                        C46471f.m146418a(reader, "cancelButton");
                        throw new KotlinNothingValueException();
                    }
                    if (closeAction == null) {
                        C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
                        throw new KotlinNothingValueException();
                    }
                    if (connectButton == null) {
                        C46471f.m146418a(reader, "connectButton");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (linkingIcon == null) {
                        C46471f.m146418a(reader, "linkingIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new AffiliatesInitiateAccountLinkSuccessResponse(affiliatesConnectionInfo, affiliatesLogo, brandLogo, cancelButton, closeAction, connectButton, strFromJson, listFromJson, linkingIcon, strFromJson2);
                    }
                    C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesInitiateAccountLinkSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("affiliatesConnectionInfo");
        C46463b.m146339c(C40071zf.f155879a, true).toJson(writer, customScalarAdapters, value.getAffiliatesConnectionInfo());
        writer.mo193593r0("affiliatesLogo");
        C46463b.m146339c(C39188bg.f151961a, true).toJson(writer, customScalarAdapters, value.getAffiliatesLogo());
        writer.mo193593r0("brandLogo");
        C46463b.m146339c(C39224cg.f152124a, true).toJson(writer, customScalarAdapters, value.getBrandLogo());
        writer.mo193593r0("cancelButton");
        C46463b.m146339c(C39334fg.f152556a, true).toJson(writer, customScalarAdapters, value.getCancelButton());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39371gg.f152727a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("connectButton");
        C46463b.m146339c(C39408hg.f152893a, true).toJson(writer, customScalarAdapters, value.getConnectButton());
        writer.mo193593r0("heading");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39444ig.f153038a, true)).toJson(writer, customScalarAdapters, value.m119805h());
        writer.mo193593r0("linkingIcon");
        C46463b.m146339c(C39480jg.f153261a, true).toJson(writer, customScalarAdapters, value.getLinkingIcon());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
    }
}
