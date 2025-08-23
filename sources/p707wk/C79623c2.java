package p707wk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityImageHeaderCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityImageHeaderCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/c2;", "Lma/a;", "Lwk/b2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/b2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/b2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.c2 */
/* loaded from: classes13.dex */
public final class C79623c2 implements InterfaceC46460a<ActivityImageHeaderCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C79623c2 f328552a = new C79623c2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("activityId", "contents", "mediaTile", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "analytics", "badges", "saveItem", "clickAction");

    /* renamed from: c */
    public static final int f328554c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityImageHeaderCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        ActivityImageHeaderCardFragment.MediaTile mediaTile = null;
        ActivityImageHeaderCardFragment.Image image = null;
        ActivityImageHeaderCardFragment.Analytics analytics = null;
        ActivityImageHeaderCardFragment.Badges badges = null;
        ActivityImageHeaderCardFragment.SaveItem saveItem = null;
        ActivityImageHeaderCardFragment.ClickAction clickAction = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79693h2.f328891a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    mediaTile = (ActivityImageHeaderCardFragment.MediaTile) C46463b.m146338b(C46463b.m146339c(C79721j2.f329005a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    image = (ActivityImageHeaderCardFragment.Image) C46463b.m146338b(C46463b.m146339c(C79707i2.f328962a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    analytics = (ActivityImageHeaderCardFragment.Analytics) C46463b.m146338b(C46463b.m146339c(C79651e2.f328729a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    badges = (ActivityImageHeaderCardFragment.Badges) C46463b.m146338b(C46463b.m146339c(C79665f2.f328785a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    saveItem = (ActivityImageHeaderCardFragment.SaveItem) C46463b.m146338b(C46463b.m146339c(C79749l2.f329096a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    clickAction = (ActivityImageHeaderCardFragment.ClickAction) C46463b.m146338b(C46463b.m146339c(C79679g2.f328850a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new ActivityImageHeaderCardFragment(strFromJson, list, mediaTile, image, analytics, badges, saveItem, clickAction);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityImageHeaderCardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("activityId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getActivityId());
        writer.mo193593r0("contents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79693h2.f328891a, true))).toJson(writer, customScalarAdapters, value.m250948e());
        writer.mo193593r0("mediaTile");
        C46463b.m146338b(C46463b.m146339c(C79721j2.f329005a, true)).toJson(writer, customScalarAdapters, value.getMediaTile());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C79707i2.f328962a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C79651e2.f328729a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146339c(C79665f2.f328785a, true)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0("saveItem");
        C46463b.m146338b(C46463b.m146339c(C79749l2.f329096a, true)).toJson(writer, customScalarAdapters, value.getSaveItem());
        writer.mo193593r0("clickAction");
        C46463b.m146338b(C46463b.m146339c(C79679g2.f328850a, true)).toJson(writer, customScalarAdapters, value.getClickAction());
    }
}
