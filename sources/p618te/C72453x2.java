package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.bn1;
import nd0.C54475nh;
import org.jetbrains.annotations.NotNull;
import p618te.VacDynamicCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VacDynamicCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/x2;", "Lma/a;", "Lte/m2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/m2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/m2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.x2 */
/* loaded from: classes13.dex */
public final class C72453x2 implements InterfaceC46460a<VacDynamicCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72453x2 f290770a = new C72453x2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "imagePosition", "imageOverlays", "action", "elements", "footer", "content");

    /* renamed from: c */
    public static final int f290772c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VacDynamicCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        VacDynamicCardFragment.Image image = null;
        bn1 bn1Var = null;
        List list2 = null;
        VacDynamicCardFragment.Action1 action1 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72365p2.f290417a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    image = (VacDynamicCardFragment.Image) C46463b.m146338b(C46463b.m146340d(C72409t2.f290574a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bn1Var = (bn1) C46463b.m146338b(C54475nh.f216875a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72420u2.f290644a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    action1 = (VacDynamicCardFragment.Action1) C46463b.m146338b(C46463b.m146339c(C72343n2.f290277a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72387r2.f290493a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72398s2.f290532a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72376q2.f290450a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new VacDynamicCardFragment(list, image, bn1Var, list2, action1, list3, list4, list5);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VacDynamicCardFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72365p2.f290417a, true))).toJson(writer, customScalarAdapters, value.m225879b());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146340d(C72409t2.f290574a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("imagePosition");
        C46463b.m146338b(C54475nh.f216875a).toJson(writer, customScalarAdapters, value.getImagePosition());
        writer.mo193593r0("imageOverlays");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72420u2.f290644a, true))).toJson(writer, customScalarAdapters, value.m225884g());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C72343n2.f290277a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("elements");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72387r2.f290493a, true))).toJson(writer, customScalarAdapters, value.m225881d());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72398s2.f290532a, true))).toJson(writer, customScalarAdapters, value.m225882e());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72376q2.f290450a, true))).toJson(writer, customScalarAdapters, value.m225880c());
    }
}
