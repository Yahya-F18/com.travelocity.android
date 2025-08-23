package p650uq;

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
import p650uq.FlightsOneClickFareUpgradeCardLoadedFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsOneClickFareUpgradeCardLoadedFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luq/x;", "Lma/a;", "Luq/i$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luq/i$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luq/i$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.x */
/* loaded from: classes14.dex */
public final class C76203x implements InterfaceC46460a<FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection> {

    /* renamed from: a */
    @NotNull
    public static final C76203x f309039a = new C76203x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cardTheme", "title", "content", "detailsAndFares", "upgradedAction", "upgradeFarePrice", "analyticsList");

    /* renamed from: c */
    public static final int f309041c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        v11 v11Var = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.Title1 title1 = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.Content1 content1 = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.DetailsAndFares detailsAndFares = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.UpgradedAction upgradedAction = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFarePrice upgradeFarePrice = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    v11Var = (v11) C46463b.m146338b(C54067cd.f216456a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    title1 = (FlightsOneClickFareUpgradeCardLoadedFragment.Title1) C46463b.m146338b(C46463b.m146339c(C76194u.f309012a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    content1 = (FlightsOneClickFareUpgradeCardLoadedFragment.Content1) C46463b.m146338b(C46463b.m146339c(C76170m.f308911a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    detailsAndFares = (FlightsOneClickFareUpgradeCardLoadedFragment.DetailsAndFares) C46463b.m146338b(C46463b.m146339c(C76176o.f308929a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    upgradedAction = (FlightsOneClickFareUpgradeCardLoadedFragment.UpgradedAction) C46463b.m146338b(C46463b.m146339c(C76206y.f309048a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    upgradeFarePrice = (FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFarePrice) C46463b.m146338b(C46463b.m146340d(C76200w.f309030a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C76164k.f308886a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection(v11Var, title1, content1, detailsAndFares, upgradedAction, upgradeFarePrice, listFromJson);
                    }
                    C46471f.m146418a(reader, "analyticsList");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cardTheme");
        C46463b.m146338b(C54067cd.f216456a).toJson(writer, customScalarAdapters, value.getCardTheme());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C76194u.f309012a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C76170m.f308911a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("detailsAndFares");
        C46463b.m146338b(C46463b.m146339c(C76176o.f308929a, true)).toJson(writer, customScalarAdapters, value.getDetailsAndFares());
        writer.mo193593r0("upgradedAction");
        C46463b.m146338b(C46463b.m146339c(C76206y.f309048a, true)).toJson(writer, customScalarAdapters, value.getUpgradedAction());
        writer.mo193593r0("upgradeFarePrice");
        C46463b.m146338b(C46463b.m146340d(C76200w.f309030a, false, 1, null)).toJson(writer, customScalarAdapters, value.getUpgradeFarePrice());
        writer.mo193593r0("analyticsList");
        C46463b.m146337a(C46463b.m146339c(C76164k.f308886a, true)).toJson(writer, customScalarAdapters, value.m238551a());
    }
}
