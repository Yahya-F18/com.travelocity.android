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
import p378kc.AffiliatesInitiateAccountLinkSignInResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesInitiateAccountLinkSignInResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/kf;", "Lma/a;", "Lkc/gf;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/gf;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/gf;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.kf */
/* loaded from: classes12.dex */
public final class C39516kf implements InterfaceC46460a<AffiliatesInitiateAccountLinkSignInResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39516kf f153381a = new C39516kf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(GrowthMobileProviderImpl.MESSAGE, "heading", "affiliatesLogo", "brandLogo", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "cancelButton", "impressionAnalytics", "linkingIcon", "signInButton");

    /* renamed from: c */
    public static final int f153383c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesInitiateAccountLinkSignInResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        AffiliatesInitiateAccountLinkSignInResponse.AffiliatesLogo affiliatesLogo = null;
        AffiliatesInitiateAccountLinkSignInResponse.BrandLogo brandLogo = null;
        AffiliatesInitiateAccountLinkSignInResponse.CloseAction closeAction = null;
        AffiliatesInitiateAccountLinkSignInResponse.CancelButton cancelButton = null;
        List listFromJson = null;
        AffiliatesInitiateAccountLinkSignInResponse.LinkingIcon linkingIcon = null;
        AffiliatesInitiateAccountLinkSignInResponse.SignInButton signInButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    affiliatesLogo = (AffiliatesInitiateAccountLinkSignInResponse.AffiliatesLogo) C46463b.m146339c(C39553lf.f153522a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    brandLogo = (AffiliatesInitiateAccountLinkSignInResponse.BrandLogo) C46463b.m146339c(C39590mf.f153678a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    closeAction = (AffiliatesInitiateAccountLinkSignInResponse.CloseAction) C46463b.m146339c(C39738qf.f154349a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    cancelButton = (AffiliatesInitiateAccountLinkSignInResponse.CancelButton) C46463b.m146339c(C39701pf.f154191a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39775rf.f154503a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    linkingIcon = (AffiliatesInitiateAccountLinkSignInResponse.LinkingIcon) C46463b.m146339c(C39812sf.f154663a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    signInButton = (AffiliatesInitiateAccountLinkSignInResponse.SignInButton) C46463b.m146339c(C39923vf.f155096a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "heading");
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
                    if (closeAction == null) {
                        C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
                        throw new KotlinNothingValueException();
                    }
                    if (cancelButton == null) {
                        C46471f.m146418a(reader, "cancelButton");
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
                    if (signInButton != null) {
                        return new AffiliatesInitiateAccountLinkSignInResponse(strFromJson, strFromJson2, affiliatesLogo, brandLogo, closeAction, cancelButton, listFromJson, linkingIcon, signInButton);
                    }
                    C46471f.m146418a(reader, "signInButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesInitiateAccountLinkSignInResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("heading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("affiliatesLogo");
        C46463b.m146339c(C39553lf.f153522a, true).toJson(writer, customScalarAdapters, value.getAffiliatesLogo());
        writer.mo193593r0("brandLogo");
        C46463b.m146339c(C39590mf.f153678a, true).toJson(writer, customScalarAdapters, value.getBrandLogo());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39738qf.f154349a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("cancelButton");
        C46463b.m146339c(C39701pf.f154191a, true).toJson(writer, customScalarAdapters, value.getCancelButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39775rf.f154503a, true)).toJson(writer, customScalarAdapters, value.m117676f());
        writer.mo193593r0("linkingIcon");
        C46463b.m146339c(C39812sf.f154663a, true).toJson(writer, customScalarAdapters, value.getLinkingIcon());
        writer.mo193593r0("signInButton");
        C46463b.m146339c(C39923vf.f155096a, true).toJson(writer, customScalarAdapters, value.getSignInButton());
    }
}
