package lt;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lt.MoreArticleLink;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: MoreArticleLinkImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llt/w2;", "Lma/a;", "Llt/u2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llt/u2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llt/u2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.w2 */
/* loaded from: classes14.dex */
public final class C45252w2 implements InterfaceC46460a<MoreArticleLink> {

    /* renamed from: a */
    @NotNull
    public static final C45252w2 f181895a = new C45252w2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, IconElement.JSON_PROPERTY_ICON, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "product", "productId", "viewIcon");

    /* renamed from: c */
    public static final int f181897c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MoreArticleLink fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        MoreArticleLink.Icon icon = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        MoreArticleLink.ViewIcon viewIcon = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                icon = (MoreArticleLink.Icon) C46463b.m146339c(C45248v2.f181884a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                viewIcon = (MoreArticleLink.ViewIcon) C46463b.m146339c(C45256x2.f181907a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
            throw new KotlinNothingValueException();
        }
        if (icon == null) {
            C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME);
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 == null) {
            C46471f.m146418a(reader, "product");
            throw new KotlinNothingValueException();
        }
        if (strFromJson4 == null) {
            C46471f.m146418a(reader, "productId");
            throw new KotlinNothingValueException();
        }
        if (viewIcon != null) {
            return new MoreArticleLink(strFromJson, icon, strFromJson2, strFromJson3, strFromJson4, viewIcon);
        }
        C46471f.m146418a(reader, "viewIcon");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MoreArticleLink value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C45248v2.f181884a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLinkName());
        writer.mo193593r0("product");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getProduct());
        writer.mo193593r0("productId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getProductId());
        writer.mo193593r0("viewIcon");
        C46463b.m146339c(C45256x2.f181907a, true).toJson(writer, customScalarAdapters, value.getViewIcon());
    }
}
