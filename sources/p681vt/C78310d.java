package p681vt;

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
import p681vt.ProductHighlight;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductHighlightImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvt/d;", "Lma/a;", "Lvt/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lvt/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lvt/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vt.d */
/* loaded from: classes14.dex */
public final class C78310d implements InterfaceC46460a<ProductHighlight.OnProductHighlightsSection> {

    /* renamed from: a */
    @NotNull
    public static final C78310d f320787a = new C78310d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("highlightsType", "content", "adaptExCampaignEvents");

    /* renamed from: c */
    public static final int f320789c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductHighlight.OnProductHighlightsSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ProductHighlight.Content content = null;
        ProductHighlight.AdaptExCampaignEvents adaptExCampaignEvents = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                content = (ProductHighlight.Content) C46463b.m146338b(C46463b.m146339c(C78309c.f320784a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                adaptExCampaignEvents = (ProductHighlight.AdaptExCampaignEvents) C46463b.m146338b(C46463b.m146339c(C78308b.f320781a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new ProductHighlight.OnProductHighlightsSection(strFromJson, content, adaptExCampaignEvents);
        }
        C46471f.m146418a(reader, "highlightsType");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductHighlight.OnProductHighlightsSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("highlightsType");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHighlightsType());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C78309c.f320784a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("adaptExCampaignEvents");
        C46463b.m146338b(C46463b.m146339c(C78308b.f320781a, true)).toJson(writer, customScalarAdapters, value.getAdaptExCampaignEvents());
    }
}
