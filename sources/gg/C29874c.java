package gg;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import gg.MishopUIPriceDetailViewFragment;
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
import nd0.C54371ko;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: MishopUIPriceDetailViewFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgg/c;", "Lma/a;", "Lgg/a$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgg/a$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgg/a$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg.c */
/* loaded from: classes13.dex */
public final class C29874c implements InterfaceC46460a<MishopUIPriceDetailViewFragment.CheckoutButtonPrimer> {

    /* renamed from: a */
    @NotNull
    public static final C29874c f111488a = new C29874c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "clickAnalytics", "errorAnalytics", "products", "responseOptions", TextNodeElement.JSON_PROPERTY_TEXT, "totalPrice", "checkoutOptions");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MishopUIPriceDetailViewFragment.CheckoutButtonPrimer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        MishopUIPriceDetailViewFragment.ClickAnalytics clickAnalytics = null;
        MishopUIPriceDetailViewFragment.ErrorAnalytics errorAnalytics = null;
        MishopUIPriceDetailViewFragment.Products products = null;
        List listFromJson = null;
        String strFromJson2 = null;
        MishopUIPriceDetailViewFragment.TotalPrice totalPrice = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    clickAnalytics = (MishopUIPriceDetailViewFragment.ClickAnalytics) C46463b.m146339c(C29879e.f111498a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    errorAnalytics = (MishopUIPriceDetailViewFragment.ErrorAnalytics) C46463b.m146339c(C29885h.f111510a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    products = (MishopUIPriceDetailViewFragment.Products) C46463b.m146340d(C29907s.f111575a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C54371ko.f216768a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    totalPrice = (MishopUIPriceDetailViewFragment.TotalPrice) C46463b.m146338b(C46463b.m146339c(C29917x.f111595a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C29877d.f111494a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (clickAnalytics == null) {
                        C46471f.m146418a(reader, "clickAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (errorAnalytics == null) {
                        C46471f.m146418a(reader, "errorAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (products == null) {
                        C46471f.m146418a(reader, "products");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "responseOptions");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new MishopUIPriceDetailViewFragment.CheckoutButtonPrimer(strFromJson, clickAnalytics, errorAnalytics, products, listFromJson, strFromJson2, totalPrice, listFromJson2);
                    }
                    C46471f.m146418a(reader, "checkoutOptions");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MishopUIPriceDetailViewFragment.CheckoutButtonPrimer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146339c(C29879e.f111498a, true).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0("errorAnalytics");
        C46463b.m146339c(C29885h.f111510a, true).toJson(writer, customScalarAdapters, value.getErrorAnalytics());
        writer.mo193593r0("products");
        C46463b.m146340d(C29907s.f111575a, false, 1, null).toJson(writer, customScalarAdapters, value.getProducts());
        writer.mo193593r0("responseOptions");
        C46463b.m146337a(C54371ko.f216768a).toJson(writer, customScalarAdapters, value.m89066f());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("totalPrice");
        C46463b.m146338b(C46463b.m146339c(C29917x.f111595a, true)).toJson(writer, customScalarAdapters, value.getTotalPrice());
        writer.mo193593r0("checkoutOptions");
        C46463b.m146337a(C46463b.m146340d(C29877d.f111494a, false, 1, null)).toJson(writer, customScalarAdapters, value.m89062b());
    }
}
