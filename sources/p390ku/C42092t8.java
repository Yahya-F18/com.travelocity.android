package p390ku;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import p390ku.InsurtechShoppingRadioButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechShoppingRadioButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/t8;", "Lma/a;", "Lku/p8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/p8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/p8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.t8 */
/* loaded from: classes15.dex */
public final class C42092t8 implements InterfaceC46460a<InsurtechShoppingRadioButton> {

    /* renamed from: a */
    @NotNull
    public static final C42092t8 f167064a = new C42092t8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "badge", "body", "item", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "testimonial");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechShoppingRadioButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechShoppingRadioButton.Action action = null;
        InsurtechShoppingRadioButton.Badge badge = null;
        InsurtechShoppingRadioButton.Body body = null;
        InsurtechShoppingRadioButton.Item item = null;
        InsurtechShoppingRadioButton.Label label = null;
        InsurtechShoppingRadioButton.Price price = null;
        InsurtechShoppingRadioButton.Testimonial testimonial = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action = (InsurtechShoppingRadioButton.Action) C46463b.m146338b(C46463b.m146339c(C42053q8.f166929a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    badge = (InsurtechShoppingRadioButton.Badge) C46463b.m146338b(C46463b.m146339c(C42066r8.f166970a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    body = (InsurtechShoppingRadioButton.Body) C46463b.m146338b(C46463b.m146339c(C42079s8.f167023a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    item = (InsurtechShoppingRadioButton.Item) C46463b.m146339c(C42105u8.f167104a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    label = (InsurtechShoppingRadioButton.Label) C46463b.m146338b(C46463b.m146339c(C42118v8.f167133a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    price = (InsurtechShoppingRadioButton.Price) C46463b.m146338b(C46463b.m146339c(C42131w8.f167168a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    testimonial = (InsurtechShoppingRadioButton.Testimonial) C46463b.m146338b(C46463b.m146339c(C42144x8.f167203a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (item != null) {
                        return new InsurtechShoppingRadioButton(action, badge, body, item, label, price, testimonial);
                    }
                    C46471f.m146418a(reader, "item");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechShoppingRadioButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C42053q8.f166929a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C42066r8.f166970a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146339c(C42079s8.f167023a, true)).toJson(writer, customScalarAdapters, value.getBody());
        writer.mo193593r0("item");
        C46463b.m146339c(C42105u8.f167104a, true).toJson(writer, customScalarAdapters, value.getItem());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.m146338b(C46463b.m146339c(C42118v8.f167133a, true)).toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146338b(C46463b.m146339c(C42131w8.f167168a, true)).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("testimonial");
        C46463b.m146338b(C46463b.m146339c(C42144x8.f167203a, true)).toJson(writer, customScalarAdapters, value.getTestimonial());
    }
}
