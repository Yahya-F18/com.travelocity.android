package lt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lt.BookingDetailFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BookingDetailFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llt/r0;", "Lma/a;", "Llt/o0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llt/o0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llt/o0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.r0 */
/* loaded from: classes14.dex */
public final class C45230r0 implements InterfaceC46460a<BookingDetailFragment> {

    /* renamed from: a */
    @NotNull
    public static final C45230r0 f181801a = new C45230r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("bookingActions", "bookingBadges", "helpCenterIntentButton", IconElement.JSON_PROPERTY_ICON, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "isDisable", "itineraryNumber", "itineraryNumberText", "orderItemUuid", "product", "timePeriod", "title", "viewMoreOptionsText");

    /* renamed from: c */
    public static final int f181803c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingDetailFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        List listFromJson = null;
        List list = null;
        BookingDetailFragment.HelpCenterIntentButton helpCenterIntentButton = null;
        BookingDetailFragment.Icon icon = null;
        BookingDetailFragment.Image image = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C45222p0.f181746a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45226q0.f181788a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    helpCenterIntentButton = (BookingDetailFragment.HelpCenterIntentButton) C46463b.m146339c(C45234s0.f181814a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    icon = (BookingDetailFragment.Icon) C46463b.m146339c(C45238t0.f181826a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    image = (BookingDetailFragment.Image) C46463b.m146338b(C46463b.m146339c(C45242u0.f181842a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "bookingActions");
                        throw new KotlinNothingValueException();
                    }
                    if (helpCenterIntentButton == null) {
                        C46471f.m146418a(reader, "helpCenterIntentButton");
                        throw new KotlinNothingValueException();
                    }
                    if (icon == null) {
                        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "isDisable");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "product");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "timePeriod");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 != null) {
                        return new BookingDetailFragment(listFromJson, list, helpCenterIntentButton, icon, image, zBooleanValue, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, strFromJson7);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingDetailFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("bookingActions");
        C46463b.m146337a(C46463b.m146339c(C45222p0.f181746a, true)).toJson(writer, customScalarAdapters, value.m142782a());
        writer.mo193593r0("bookingBadges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45226q0.f181788a, true))).toJson(writer, customScalarAdapters, value.m142783b());
        writer.mo193593r0("helpCenterIntentButton");
        C46463b.m146339c(C45234s0.f181814a, true).toJson(writer, customScalarAdapters, value.getHelpCenterIntentButton());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C45238t0.f181826a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C45242u0.f181842a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("isDisable");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsDisable()));
        writer.mo193593r0("itineraryNumber");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getItineraryNumber());
        writer.mo193593r0("itineraryNumberText");
        c46496r0.toJson(writer, customScalarAdapters, value.getItineraryNumberText());
        writer.mo193593r0("orderItemUuid");
        c46496r0.toJson(writer, customScalarAdapters, value.getOrderItemUuid());
        writer.mo193593r0("product");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getProduct());
        writer.mo193593r0("timePeriod");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTimePeriod());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("viewMoreOptionsText");
        c46496r0.toJson(writer, customScalarAdapters, value.getViewMoreOptionsText());
    }
}
