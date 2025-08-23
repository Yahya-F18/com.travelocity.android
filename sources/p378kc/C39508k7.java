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
import p378kc.AffiliatesConfirmAccountLinkSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesConfirmAccountLinkSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/k7;", "Lma/a;", "Lkc/j7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/j7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/j7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.k7 */
/* loaded from: classes12.dex */
public final class C39508k7 implements InterfaceC46460a<AffiliatesConfirmAccountLinkSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39508k7 f153353a = new C39508k7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(DialogElement.JSON_PROPERTY_CLOSE_ACTION, "heading", GrowthMobileProviderImpl.MESSAGE, "toolboxPreviewImage", "toolboxInstruction", "goToAccountButton", "affiliatesState", "impressionAnalytics");

    /* renamed from: c */
    public static final int f153355c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesConfirmAccountLinkSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesConfirmAccountLinkSuccessResponse.CloseAction closeAction = null;
        String strFromJson = null;
        String strFromJson2 = null;
        AffiliatesConfirmAccountLinkSuccessResponse.ToolboxPreviewImage toolboxPreviewImage = null;
        String strFromJson3 = null;
        AffiliatesConfirmAccountLinkSuccessResponse.GoToAccountButton goToAccountButton = null;
        AffiliatesConfirmAccountLinkSuccessResponse.AffiliatesState affiliatesState = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    closeAction = (AffiliatesConfirmAccountLinkSuccessResponse.CloseAction) C46463b.m146339c(C39582m7.f153637a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    toolboxPreviewImage = (AffiliatesConfirmAccountLinkSuccessResponse.ToolboxPreviewImage) C46463b.m146339c(C39693p7.f154167a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    goToAccountButton = (AffiliatesConfirmAccountLinkSuccessResponse.GoToAccountButton) C46463b.m146339c(C39619n7.f153829a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    affiliatesState = (AffiliatesConfirmAccountLinkSuccessResponse.AffiliatesState) C46463b.m146339c(C39545l7.f153483a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39656o7.f153992a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (closeAction == null) {
                        C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                        throw new KotlinNothingValueException();
                    }
                    if (toolboxPreviewImage == null) {
                        C46471f.m146418a(reader, "toolboxPreviewImage");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "toolboxInstruction");
                        throw new KotlinNothingValueException();
                    }
                    if (goToAccountButton == null) {
                        C46471f.m146418a(reader, "goToAccountButton");
                        throw new KotlinNothingValueException();
                    }
                    if (affiliatesState == null) {
                        C46471f.m146418a(reader, "affiliatesState");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new AffiliatesConfirmAccountLinkSuccessResponse(closeAction, strFromJson, strFromJson2, toolboxPreviewImage, strFromJson3, goToAccountButton, affiliatesState, listFromJson);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesConfirmAccountLinkSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39582m7.f153637a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("heading");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("toolboxPreviewImage");
        C46463b.m146339c(C39693p7.f154167a, true).toJson(writer, customScalarAdapters, value.getToolboxPreviewImage());
        writer.mo193593r0("toolboxInstruction");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getToolboxInstruction());
        writer.mo193593r0("goToAccountButton");
        C46463b.m146339c(C39619n7.f153829a, true).toJson(writer, customScalarAdapters, value.getGoToAccountButton());
        writer.mo193593r0("affiliatesState");
        C46463b.m146339c(C39545l7.f153483a, true).toJson(writer, customScalarAdapters, value.getAffiliatesState());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39656o7.f153992a, true)).toJson(writer, customScalarAdapters, value.m118122e());
    }
}
