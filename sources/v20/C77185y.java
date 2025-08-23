package v20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import v20.ShoppingBannerFragment;

/* compiled from: ShoppingBannerFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lv20/y;", "Lma/a;", "Lv20/s;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lv20/s;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lv20/s;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v20.y */
/* loaded from: classes15.dex */
public final class C77185y implements InterfaceC46460a<ShoppingBannerFragment> {

    /* renamed from: a */
    @NotNull
    public static final C77185y f313634a = new C77185y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("container", "shoppingBannerContent", "shoppingBannerImpressionAnalytics", "overlayContents", "shoppingJoinListContainer", "theme");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingBannerFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingBannerFragment.Container container = null;
        ShoppingBannerFragment.ShoppingBannerContent shoppingBannerContent = null;
        String str = null;
        List list = null;
        ShoppingBannerFragment.ShoppingJoinListContainer shoppingJoinListContainer = null;
        ShoppingBannerFragment.Theme theme = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                container = (ShoppingBannerFragment.Container) C46463b.m146339c(C77178t.f313620a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                shoppingBannerContent = (ShoppingBannerFragment.ShoppingBannerContent) C46463b.m146339c(C77184x.f313632a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C77183w.f313630a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                shoppingJoinListContainer = (ShoppingBannerFragment.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C77186z.f313636a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                theme = (ShoppingBannerFragment.Theme) C46463b.m146338b(C46463b.m146339c(C77141a0.f313484a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (container == null) {
            C46471f.m146418a(reader, "container");
            throw new KotlinNothingValueException();
        }
        if (shoppingBannerContent != null) {
            return new ShoppingBannerFragment(container, shoppingBannerContent, str, list, shoppingJoinListContainer, theme);
        }
        C46471f.m146418a(reader, "shoppingBannerContent");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingBannerFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("container");
        C46463b.m146339c(C77178t.f313620a, true).toJson(writer, customScalarAdapters, value.getContainer());
        writer.mo193593r0("shoppingBannerContent");
        C46463b.m146339c(C77184x.f313632a, true).toJson(writer, customScalarAdapters, value.getShoppingBannerContent());
        writer.mo193593r0("shoppingBannerImpressionAnalytics");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getShoppingBannerImpressionAnalytics());
        writer.mo193593r0("overlayContents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C77183w.f313630a, true))).toJson(writer, customScalarAdapters, value.m242309b());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C77186z.f313636a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("theme");
        C46463b.m146338b(C46463b.m146339c(C77141a0.f313484a, true)).toJson(writer, customScalarAdapters, value.getTheme());
    }
}
