package sy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyUnitCategorization;

/* compiled from: PropertyUnitCategorizationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/er;", "Lma/a;", "Lsy/np$p0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/np$p0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/np$p0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.er */
/* loaded from: classes15.dex */
public final class C70409er implements InterfaceC46460a<PropertyUnitCategorization.StickyBar> {

    /* renamed from: a */
    @NotNull
    public static final C70409er f282037a = new C70409er();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("propertyPrice", "stickyButton", "displayPrice", AppsFlyerConstants.PRICE, "qualifier", "subText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyUnitCategorization.StickyBar fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyUnitCategorization.PropertyPrice propertyPrice = null;
        PropertyUnitCategorization.StickyButton stickyButton = null;
        String strFromJson = null;
        PropertyUnitCategorization.Price price = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                propertyPrice = (PropertyUnitCategorization.PropertyPrice) C46463b.m146338b(C46463b.m146339c(C71040vq.f284760a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                stickyButton = (PropertyUnitCategorization.StickyButton) C46463b.m146338b(C46463b.m146339c(C70446fr.f282170a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                price = (PropertyUnitCategorization.Price) C46463b.m146338b(C46463b.m146339c(C70966tq.f284522a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new PropertyUnitCategorization.StickyBar(propertyPrice, stickyButton, strFromJson, price, strFromJson2, strFromJson3);
                }
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyUnitCategorization.StickyBar value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("propertyPrice");
        C46463b.m146338b(C46463b.m146339c(C71040vq.f284760a, true)).toJson(writer, customScalarAdapters, value.getPropertyPrice());
        writer.mo193593r0("stickyButton");
        C46463b.m146338b(C46463b.m146339c(C70446fr.f282170a, true)).toJson(writer, customScalarAdapters, value.getStickyButton());
        writer.mo193593r0("displayPrice");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDisplayPrice());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146338b(C46463b.m146339c(C70966tq.f284522a, true)).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("qualifier");
        c46496r0.toJson(writer, customScalarAdapters, value.getQualifier());
        writer.mo193593r0("subText");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubText());
    }
}
