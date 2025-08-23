package k00;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import k00.ProductTextInfoSectionFragment;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.wh1;
import nd0.C54290ig;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductTextInfoSectionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lk00/u;", "Lma/a;", "Lk00/q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lk00/q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lk00/q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k00.u */
/* loaded from: classes15.dex */
public final class C38557u implements InterfaceC46460a<ProductTextInfoSectionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C38557u f149071a = new C38557u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityText", IconElement.JSON_PROPERTY_ICON, "impressionAnalytics", GrowthMobileProviderImpl.MESSAGE, "theme", "title", "__typename");

    /* renamed from: c */
    public static final int f149073c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductTextInfoSectionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ProductTextInfoSectionFragment.Icon icon = null;
        ProductTextInfoSectionFragment.ImpressionAnalytics impressionAnalytics = null;
        ProductTextInfoSectionFragment.Message message = null;
        wh1 wh1VarFromJson = null;
        ProductTextInfoSectionFragment.Title title = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    icon = (ProductTextInfoSectionFragment.Icon) C46463b.m146338b(C46463b.m146339c(C38551r.f149053a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    impressionAnalytics = (ProductTextInfoSectionFragment.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C38553s.f149059a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    message = (ProductTextInfoSectionFragment.Message) C46463b.m146338b(C46463b.m146339c(C38555t.f149065a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    wh1VarFromJson = C54290ig.f216685a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    title = (ProductTextInfoSectionFragment.Title) C46463b.m146339c(C38558v.f149074a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (wh1VarFromJson == null) {
                        C46471f.m146418a(reader, "theme");
                        throw new KotlinNothingValueException();
                    }
                    if (title == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new ProductTextInfoSectionFragment(strFromJson, icon, impressionAnalytics, message, wh1VarFromJson, title, strFromJson2);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductTextInfoSectionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityText());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C38551r.f149053a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C38553s.f149059a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.m146338b(C46463b.m146339c(C38555t.f149065a, true)).toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("theme");
        C54290ig.f216685a.toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("title");
        C46463b.m146339c(C38558v.f149074a, true).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
