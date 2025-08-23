package c60;

import c60.TripsUIThirdPartyConsentSheet;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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

/* compiled from: TripsUIThirdPartyConsentSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lc60/h;", "Lma/a;", "Lc60/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lc60/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lc60/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c60.h */
/* loaded from: classes16.dex */
public final class C7571h implements InterfaceC46460a<TripsUIThirdPartyConsentSheet> {

    /* renamed from: a */
    @NotNull
    public static final C7571h f38947a = new C7571h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("toolbar", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "primary", "secondaries", "redirectInstructions", "footerText", "footer", "consentButton", "analytics");

    /* renamed from: c */
    public static final int f38949c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIThirdPartyConsentSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIThirdPartyConsentSheet.Toolbar toolbar = null;
        TripsUIThirdPartyConsentSheet.Image image = null;
        String strFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        String strFromJson2 = null;
        TripsUIThirdPartyConsentSheet.Footer footer = null;
        TripsUIThirdPartyConsentSheet.ConsentButton consentButton = null;
        TripsUIThirdPartyConsentSheet.Analytics analytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    toolbar = (TripsUIThirdPartyConsentSheet.Toolbar) C46463b.m146339c(C7570g.f38944a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    image = (TripsUIThirdPartyConsentSheet.Image) C46463b.m146340d(C7568e.f38938a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C7569f.f38941a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    footer = (TripsUIThirdPartyConsentSheet.Footer) C46463b.m146339c(C7567d.f38935a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    consentButton = (TripsUIThirdPartyConsentSheet.ConsentButton) C46463b.m146339c(C7566c.f38932a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    analytics = (TripsUIThirdPartyConsentSheet.Analytics) C46463b.m146339c(C7565b.f38929a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (toolbar == null) {
                        C46471f.m146418a(reader, "toolbar");
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "redirectInstructions");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "footerText");
                        throw new KotlinNothingValueException();
                    }
                    if (footer == null) {
                        C46471f.m146418a(reader, "footer");
                        throw new KotlinNothingValueException();
                    }
                    if (consentButton == null) {
                        C46471f.m146418a(reader, "consentButton");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics != null) {
                        return new TripsUIThirdPartyConsentSheet(toolbar, image, strFromJson, listFromJson, listFromJson2, strFromJson2, footer, consentButton, analytics);
                    }
                    C46471f.m146418a(reader, "analytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIThirdPartyConsentSheet value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C7570g.f38944a, true).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146340d(C7568e.f38938a, false, 1, null).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m31564h());
        writer.mo193593r0("redirectInstructions");
        C46463b.m146337a(C46463b.m146339c(C7569f.f38941a, true)).toJson(writer, customScalarAdapters, value.m31563g());
        writer.mo193593r0("footerText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0("footer");
        C46463b.m146339c(C7567d.f38935a, true).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("consentButton");
        C46463b.m146339c(C7566c.f38932a, true).toJson(writer, customScalarAdapters, value.getConsentButton());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C7565b.f38929a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
    }
}
