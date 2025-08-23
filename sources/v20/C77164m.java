package v20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import v20.ShoppingBannerContentFragment;

/* compiled from: ShoppingBannerContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lv20/m;", "Lma/a;", "Lv20/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lv20/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lv20/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v20.m */
/* loaded from: classes15.dex */
public final class C77164m implements InterfaceC46460a<ShoppingBannerContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C77164m f313571a = new C77164m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("actions", "badges", "graphic", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "supportingText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingBannerContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        ShoppingBannerContentFragment.Graphic graphic = null;
        ShoppingBannerContentFragment.Title title = null;
        ShoppingBannerContentFragment.Subtitle subtitle = null;
        ShoppingBannerContentFragment.SupportingText supportingText = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C77158j.f313551a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C77160k.f313555a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                graphic = (ShoppingBannerContentFragment.Graphic) C46463b.m146338b(C46463b.m146339c(C77162l.f313567a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                title = (ShoppingBannerContentFragment.Title) C46463b.m146338b(C46463b.m146339c(C77170p.f313583a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                subtitle = (ShoppingBannerContentFragment.Subtitle) C46463b.m146338b(C46463b.m146339c(C77166n.f313575a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new ShoppingBannerContentFragment(list, list2, graphic, title, subtitle, supportingText);
                }
                supportingText = (ShoppingBannerContentFragment.SupportingText) C46463b.m146338b(C46463b.m146339c(C77168o.f313579a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingBannerContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C77158j.f313551a, true))).toJson(writer, customScalarAdapters, value.m242244a());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C77160k.f313555a, true))).toJson(writer, customScalarAdapters, value.m242245b());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C77162l.f313567a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C77170p.f313583a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146339c(C77166n.f313575a, true)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("supportingText");
        C46463b.m146338b(C46463b.m146339c(C77168o.f313579a, true)).toJson(writer, customScalarAdapters, value.getSupportingText());
    }
}
