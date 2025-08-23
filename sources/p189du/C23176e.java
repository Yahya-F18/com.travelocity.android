package p189du;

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
import p189du.CollectionHeroTile;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CollectionHeroTileImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldu/e;", "Lma/a;", "Ldu/c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldu/c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldu/c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.e */
/* loaded from: classes14.dex */
public final class C23176e implements InterfaceC46460a<CollectionHeroTile> {

    /* renamed from: a */
    @NotNull
    public static final C23176e f80808a = new C23176e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("content", "offers", "carouselCTAButton", "selectedAnalytics", "previousSelectedAnalytics", "nextSelectedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionHeroTile fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CollectionHeroTile.Content content = null;
        List listFromJson = null;
        CollectionHeroTile.CarouselCTAButton carouselCTAButton = null;
        CollectionHeroTile.SelectedAnalytics selectedAnalytics = null;
        CollectionHeroTile.PreviousSelectedAnalytics previousSelectedAnalytics = null;
        CollectionHeroTile.NextSelectedAnalytics nextSelectedAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                content = (CollectionHeroTile.Content) C46463b.m146339c(C23180f.f80816a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C23188h.f80832a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                carouselCTAButton = (CollectionHeroTile.CarouselCTAButton) C46463b.m146339c(C23172d.f80789a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                selectedAnalytics = (CollectionHeroTile.SelectedAnalytics) C46463b.m146338b(C46463b.m146339c(C23196j.f80853a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                previousSelectedAnalytics = (CollectionHeroTile.PreviousSelectedAnalytics) C46463b.m146338b(C46463b.m146339c(C23192i.f80843a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                nextSelectedAnalytics = (CollectionHeroTile.NextSelectedAnalytics) C46463b.m146338b(C46463b.m146339c(C23184g.f80824a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "offers");
            throw new KotlinNothingValueException();
        }
        if (carouselCTAButton != null) {
            return new CollectionHeroTile(content, listFromJson, carouselCTAButton, selectedAnalytics, previousSelectedAnalytics, nextSelectedAnalytics);
        }
        C46471f.m146418a(reader, "carouselCTAButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionHeroTile value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("content");
        C46463b.m146339c(C23180f.f80816a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("offers");
        C46463b.m146337a(C46463b.m146339c(C23188h.f80832a, true)).toJson(writer, customScalarAdapters, value.m67855d());
        writer.mo193593r0("carouselCTAButton");
        C46463b.m146339c(C23172d.f80789a, true).toJson(writer, customScalarAdapters, value.getCarouselCTAButton());
        writer.mo193593r0("selectedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C23196j.f80853a, true)).toJson(writer, customScalarAdapters, value.getSelectedAnalytics());
        writer.mo193593r0("previousSelectedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C23192i.f80843a, true)).toJson(writer, customScalarAdapters, value.getPreviousSelectedAnalytics());
        writer.mo193593r0("nextSelectedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C23184g.f80824a, true)).toJson(writer, customScalarAdapters, value.getNextSelectedAnalytics());
    }
}
