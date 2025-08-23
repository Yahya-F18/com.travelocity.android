package p488or;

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
import md0.v11;
import nd0.C54067cd;
import org.jetbrains.annotations.NotNull;
import p488or.FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lor/q;", "Lma/a;", "Lor/g$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lor/g$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lor/g$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: or.q */
/* loaded from: classes14.dex */
public final class C58268q implements InterfaceC46460a<FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFareSection> {

    /* renamed from: a */
    @NotNull
    public static final C58268q f231810a = new C58268q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cardTheme", "title", "content", "detailsAndFares", "upgradedAction", "upgradeFarePrice", "analyticsList");

    /* renamed from: c */
    public static final int f231812c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFareSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        v11 v11Var = null;
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.Title title = null;
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.Content content = null;
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.DetailsAndFares detailsAndFares = null;
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradedAction upgradedAction = null;
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFarePrice upgradeFarePrice = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    v11Var = (v11) C46463b.m146338b(C54067cd.f216456a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    title = (FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.Title) C46463b.m146338b(C46463b.m146339c(C58266o.f231804a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    content = (FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.Content) C46463b.m146338b(C46463b.m146339c(C58261j.f231789a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    detailsAndFares = (FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.DetailsAndFares) C46463b.m146338b(C46463b.m146339c(C58262k.f231792a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    upgradedAction = (FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradedAction) C46463b.m146338b(C46463b.m146339c(C58269r.f231813a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    upgradeFarePrice = (FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFarePrice) C46463b.m146338b(C46463b.m146340d(C58267p.f231807a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C58259h.f231783a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFareSection(v11Var, title, content, detailsAndFares, upgradedAction, upgradeFarePrice, listFromJson);
                    }
                    C46471f.m146418a(reader, "analyticsList");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFareSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cardTheme");
        C46463b.m146338b(C54067cd.f216456a).toJson(writer, customScalarAdapters, value.getCardTheme());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C58266o.f231804a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C58261j.f231789a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("detailsAndFares");
        C46463b.m146338b(C46463b.m146339c(C58262k.f231792a, true)).toJson(writer, customScalarAdapters, value.getDetailsAndFares());
        writer.mo193593r0("upgradedAction");
        C46463b.m146338b(C46463b.m146339c(C58269r.f231813a, true)).toJson(writer, customScalarAdapters, value.getUpgradedAction());
        writer.mo193593r0("upgradeFarePrice");
        C46463b.m146338b(C46463b.m146340d(C58267p.f231807a, false, 1, null)).toJson(writer, customScalarAdapters, value.getUpgradeFarePrice());
        writer.mo193593r0("analyticsList");
        C46463b.m146337a(C46463b.m146339c(C58259h.f231783a, true)).toJson(writer, customScalarAdapters, value.m182261a());
    }
}
