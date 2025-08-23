package p319ih;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p319ih.DealsHeaderFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DealsHeaderFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lih/z0;", "Lma/a;", "Lih/x0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lih/x0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lih/x0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.z0 */
/* loaded from: classes13.dex */
public final class C34605z0 implements InterfaceC46460a<DealsHeaderFragment> {

    /* renamed from: a */
    @NotNull
    public static final C34605z0 f131665a = new C34605z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "description", "disclaimer", "contentContainers", "shoppingJoinListContainer", "errorResponse");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DealsHeaderFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DealsHeaderFragment.Heading heading = null;
        List list = null;
        DealsHeaderFragment.Disclaimer disclaimer = null;
        List list2 = null;
        DealsHeaderFragment.ShoppingJoinListContainer shoppingJoinListContainer = null;
        DealsHeaderFragment.ErrorResponse errorResponse = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (DealsHeaderFragment.Heading) C46463b.m146338b(C46463b.m146340d(C34536d1.f131407a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C34524a1.f131373a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                disclaimer = (DealsHeaderFragment.Disclaimer) C46463b.m146338b(C46463b.m146340d(C34528b1.f131391a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34602y0.f131649a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                shoppingJoinListContainer = (DealsHeaderFragment.ShoppingJoinListContainer) C46463b.m146339c(C34540e1.f131463a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                errorResponse = (DealsHeaderFragment.ErrorResponse) C46463b.m146338b(C46463b.m146339c(C34532c1.f131399a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (shoppingJoinListContainer != null) {
            return new DealsHeaderFragment(heading, list, disclaimer, list2, shoppingJoinListContainer, errorResponse);
        }
        C46471f.m146418a(reader, "shoppingJoinListContainer");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DealsHeaderFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146340d(C34536d1.f131407a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C34524a1.f131373a, false, 1, null))).toJson(writer, customScalarAdapters, value.m103057b());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146340d(C34528b1.f131391a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("contentContainers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34602y0.f131649a, true))).toJson(writer, customScalarAdapters, value.m103056a());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146339c(C34540e1.f131463a, true).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("errorResponse");
        C46463b.m146338b(C46463b.m146339c(C34532c1.f131399a, true)).toJson(writer, customScalarAdapters, value.getErrorResponse());
    }
}
