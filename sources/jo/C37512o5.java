package jo;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jo.DiscoveryIncentivesMediaTileFragment;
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

/* compiled from: DiscoveryIncentivesMediaTileFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/o5;", "Lma/a;", "Ljo/l5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/l5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/l5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.o5 */
/* loaded from: classes14.dex */
public final class C37512o5 implements InterfaceC46460a<DiscoveryIncentivesMediaTileFragment> {

    /* renamed from: a */
    @NotNull
    public static final C37512o5 f143972a = new C37512o5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("media", "content", "cardLink", AppsFlyerConstants.PRICE, "productRatingSummary");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoveryIncentivesMediaTileFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DiscoveryIncentivesMediaTileFragment.Media media = null;
        DiscoveryIncentivesMediaTileFragment.Content content = null;
        DiscoveryIncentivesMediaTileFragment.CardLink cardLink = null;
        DiscoveryIncentivesMediaTileFragment.Price price = null;
        DiscoveryIncentivesMediaTileFragment.ProductRatingSummary productRatingSummary = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                media = (DiscoveryIncentivesMediaTileFragment.Media) C46463b.m146339c(C37524p5.f144017a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                content = (DiscoveryIncentivesMediaTileFragment.Content) C46463b.m146339c(C37500n5.f143936a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                cardLink = (DiscoveryIncentivesMediaTileFragment.CardLink) C46463b.m146339c(C37488m5.f143907a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                price = (DiscoveryIncentivesMediaTileFragment.Price) C46463b.m146339c(C37536q5.f144045a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                productRatingSummary = (DiscoveryIncentivesMediaTileFragment.ProductRatingSummary) C46463b.m146338b(C46463b.m146339c(C37547r5.f144094a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (media == null) {
            C46471f.m146418a(reader, "media");
            throw new KotlinNothingValueException();
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (cardLink == null) {
            C46471f.m146418a(reader, "cardLink");
            throw new KotlinNothingValueException();
        }
        if (price != null) {
            return new DiscoveryIncentivesMediaTileFragment(media, content, cardLink, price, productRatingSummary);
        }
        C46471f.m146418a(reader, AppsFlyerConstants.PRICE);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DiscoveryIncentivesMediaTileFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("media");
        C46463b.m146339c(C37524p5.f144017a, true).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("content");
        C46463b.m146339c(C37500n5.f143936a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("cardLink");
        C46463b.m146339c(C37488m5.f143907a, true).toJson(writer, customScalarAdapters, value.getCardLink());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146339c(C37536q5.f144045a, true).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("productRatingSummary");
        C46463b.m146338b(C46463b.m146339c(C37547r5.f144094a, true)).toJson(writer, customScalarAdapters, value.getProductRatingSummary());
    }
}
