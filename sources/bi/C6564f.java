package bi;

import ai.EgLabsTripCollaborationOnboardingScreenQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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

/* compiled from: EgLabsTripCollaborationOnboardingScreenQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbi/f;", "Lma/a;", "Lai/a$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lai/a$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lai/a$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bi.f */
/* loaded from: classes13.dex */
public final class C6564f implements InterfaceC46460a<EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen> {

    /* renamed from: a */
    @NotNull
    public static final C6564f f34588a = new C6564f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "headerText", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "inspirationSection", "travelingWithGroupSection", "getStartedButton", "disclaimerSection", "closeButtonIcon", "closeButtonAnalytics");

    /* renamed from: c */
    public static final int f34590c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        EgLabsTripCollaborationOnboardingScreenQuery.Image image = null;
        EgLabsTripCollaborationOnboardingScreenQuery.InspirationSection inspirationSection = null;
        EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection travelingWithGroupSection = null;
        EgLabsTripCollaborationOnboardingScreenQuery.GetStartedButton getStartedButton = null;
        EgLabsTripCollaborationOnboardingScreenQuery.DisclaimerSection disclaimerSection = null;
        EgLabsTripCollaborationOnboardingScreenQuery.CloseButtonIcon closeButtonIcon = null;
        EgLabsTripCollaborationOnboardingScreenQuery.CloseButtonAnalytics closeButtonAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    image = (EgLabsTripCollaborationOnboardingScreenQuery.Image) C46463b.m146340d(C6572j.f34612a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    inspirationSection = (EgLabsTripCollaborationOnboardingScreenQuery.InspirationSection) C46463b.m146340d(C6574k.f34618a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    travelingWithGroupSection = (EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection) C46463b.m146340d(C6578m.f34630a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    getStartedButton = (EgLabsTripCollaborationOnboardingScreenQuery.GetStartedButton) C46463b.m146340d(C6566g.f34594a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    disclaimerSection = (EgLabsTripCollaborationOnboardingScreenQuery.DisclaimerSection) C46463b.m146340d(C6562e.f34582a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    closeButtonIcon = (EgLabsTripCollaborationOnboardingScreenQuery.CloseButtonIcon) C46463b.m146339c(C6558c.f34570a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    closeButtonAnalytics = (EgLabsTripCollaborationOnboardingScreenQuery.CloseButtonAnalytics) C46463b.m146340d(C6556b.f34566a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "headerText");
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                    }
                    if (inspirationSection == null) {
                        C46471f.m146418a(reader, "inspirationSection");
                        throw new KotlinNothingValueException();
                    }
                    if (travelingWithGroupSection == null) {
                        C46471f.m146418a(reader, "travelingWithGroupSection");
                        throw new KotlinNothingValueException();
                    }
                    if (getStartedButton == null) {
                        C46471f.m146418a(reader, "getStartedButton");
                        throw new KotlinNothingValueException();
                    }
                    if (disclaimerSection == null) {
                        C46471f.m146418a(reader, "disclaimerSection");
                        throw new KotlinNothingValueException();
                    }
                    if (closeButtonIcon == null) {
                        C46471f.m146418a(reader, "closeButtonIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (closeButtonAnalytics != null) {
                        return new EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen(strFromJson, strFromJson2, image, inspirationSection, travelingWithGroupSection, getStartedButton, disclaimerSection, closeButtonIcon, closeButtonAnalytics);
                    }
                    C46471f.m146418a(reader, "closeButtonAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("headerText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeaderText());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146340d(C6572j.f34612a, false, 1, null).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("inspirationSection");
        C46463b.m146340d(C6574k.f34618a, false, 1, null).toJson(writer, customScalarAdapters, value.getInspirationSection());
        writer.mo193593r0("travelingWithGroupSection");
        C46463b.m146340d(C6578m.f34630a, false, 1, null).toJson(writer, customScalarAdapters, value.getTravelingWithGroupSection());
        writer.mo193593r0("getStartedButton");
        C46463b.m146340d(C6566g.f34594a, false, 1, null).toJson(writer, customScalarAdapters, value.getGetStartedButton());
        writer.mo193593r0("disclaimerSection");
        C46463b.m146340d(C6562e.f34582a, false, 1, null).toJson(writer, customScalarAdapters, value.getDisclaimerSection());
        writer.mo193593r0("closeButtonIcon");
        C46463b.m146339c(C6558c.f34570a, true).toJson(writer, customScalarAdapters, value.getCloseButtonIcon());
        writer.mo193593r0("closeButtonAnalytics");
        C46463b.m146340d(C6556b.f34566a, false, 1, null).toJson(writer, customScalarAdapters, value.getCloseButtonAnalytics());
    }
}
