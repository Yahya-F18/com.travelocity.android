package v02;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import be3.EGDSTeamTabWithIconAndTextItem;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import fo.CategoricalRecommendationsModuleQuery;
import java.util.ArrayList;
import java.util.List;
import jo.CollectionTabbedCarouselTileFragment;
import jo.CollectionTabbedCarouselTilesBodyFragment;
import jo.DiscoveryIncentivesTileContentFragment;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;
import p295ho.CollectionClickstreamAnalytics;
import p396l2.C42769r;
import qr1.C62963h;
import re.IconFragment;
import vq1.C78233p;

/* compiled from: DiscoveryTabsWithIconAndText.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a[\u0010\r\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lfo/a$e;", "catRecsData", "Lkotlin/Function1;", "Ln02/a;", "", "onClickStreamEvent", "", "selectedTabIndex", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "edgePadding", "onTabSelected", PhoneLaunchActivity.TAG, "(Lfo/a$e;Lkotlin/jvm/functions/Function1;ILandroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lbe3/a;", "l", "(Lfo/a$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "Ll2/r;", "size", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v02.k */
/* loaded from: classes19.dex */
public final class C76994k {
    /* JADX WARN: Removed duplicated region for block: B:122:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m241356f(@org.jetbrains.annotations.NotNull final fo.CategoricalRecommendationsModuleQuery.Data r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super n02.InterfaceC53526a, kotlin.Unit> r28, final int r29, androidx.compose.p019ui.Modifier r30, float r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v02.C76994k.m241356f(fo.a$e, kotlin.jvm.functions.Function1, int, androidx.compose.ui.Modifier, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m241357g(Function1 function1, CategoricalRecommendationsModuleQuery.Data data, Function1 function12, int i14) {
        CollectionTabbedCarouselTilesBodyFragment collectionTabbedCarouselTilesBodyFragment;
        List<CollectionTabbedCarouselTilesBodyFragment.Tile> listM112263b;
        CollectionTabbedCarouselTilesBodyFragment.Tile tile;
        CollectionTabbedCarouselTileFragment collectionTabbedCarouselTileFragment;
        CollectionTabbedCarouselTileFragment.SelectedAnalytics selectedAnalytics;
        CollectionClickstreamAnalytics collectionClickstreamAnalytics;
        function1.invoke(Integer.valueOf(i14));
        CategoricalRecommendationsModuleQuery.CollectionBody collectionBody = data.getCategoricalRecommendationsTabs().getCollectionBody();
        if (collectionBody != null && (collectionTabbedCarouselTilesBodyFragment = collectionBody.getCollectionTabbedCarouselTilesBodyFragment()) != null && (listM112263b = collectionTabbedCarouselTilesBodyFragment.m112263b()) != null && (tile = listM112263b.get(i14)) != null && (collectionTabbedCarouselTileFragment = tile.getCollectionTabbedCarouselTileFragment()) != null && (selectedAnalytics = collectionTabbedCarouselTileFragment.getSelectedAnalytics()) != null && (collectionClickstreamAnalytics = selectedAnalytics.getCollectionClickstreamAnalytics()) != null) {
            function12.invoke(new InterfaceC53526a.c(collectionClickstreamAnalytics));
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m241358h(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42769r.m134841b(j14));
    }

    /* renamed from: i */
    public static final Unit m241359i(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m241358h(interfaceC53449i1, layoutCoordinates.mo14052b());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m241360j(CategoricalRecommendationsModuleQuery.Data data, Function1 function1) {
        CollectionTabbedCarouselTilesBodyFragment collectionTabbedCarouselTilesBodyFragment;
        CollectionTabbedCarouselTilesBodyFragment.PresentedAnalytics presentedAnalytics;
        CategoricalRecommendationsModuleQuery.CollectionBody collectionBody = data.getCategoricalRecommendationsTabs().getCollectionBody();
        function1.invoke(new InterfaceC53526a.a((collectionBody == null || (collectionTabbedCarouselTilesBodyFragment = collectionBody.getCollectionTabbedCarouselTilesBodyFragment()) == null || (presentedAnalytics = collectionTabbedCarouselTilesBodyFragment.getPresentedAnalytics()) == null) ? null : presentedAnalytics.getCollectionClickstreamAnalytics()));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m241361k(CategoricalRecommendationsModuleQuery.Data data, Function1 function1, int i14, Modifier modifier, float f14, Function1 function12, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m241356f(data, function1, i14, modifier, f14, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final List<EGDSTeamTabWithIconAndTextItem> m241362l(@NotNull CategoricalRecommendationsModuleQuery.Data data, @NotNull final Function1<? super InterfaceC53526a, Unit> onClickStreamEvent, InterfaceC3048a interfaceC3048a, int i14) {
        IconFragment iconFragment;
        CollectionTabbedCarouselTilesBodyFragment collectionTabbedCarouselTilesBodyFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        Intrinsics.checkNotNullParameter(onClickStreamEvent, "onClickStreamEvent");
        interfaceC3048a.mo12271u(-2103532154);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2103532154, i14, -1, "com.eg.shareduicomponents.discovery.tabs.toTabList (DiscoveryTabsWithIconAndText.kt:72)");
        }
        CategoricalRecommendationsModuleQuery.CollectionBody collectionBody = data.getCategoricalRecommendationsTabs().getCollectionBody();
        ArrayList arrayList = null;
        List<CollectionTabbedCarouselTilesBodyFragment.Tile> listM112263b = (collectionBody == null || (collectionTabbedCarouselTilesBodyFragment = collectionBody.getCollectionTabbedCarouselTilesBodyFragment()) == null) ? null : collectionTabbedCarouselTilesBodyFragment.m112263b();
        if (listM112263b != null) {
            List<CollectionTabbedCarouselTilesBodyFragment.Tile> list = listM112263b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (final CollectionTabbedCarouselTilesBodyFragment.Tile tile : list) {
                String title = tile.getCollectionTabbedCarouselTileFragment().getContent().getDiscoveryIncentivesTileContentFragment().getTitle();
                DiscoveryIncentivesTileContentFragment.Icon icon = tile.getCollectionTabbedCarouselTileFragment().getContent().getDiscoveryIncentivesTileContentFragment().getIcon();
                int iM195970k = C62963h.m195970k((icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken(), null, C18515R.drawable.icon__circle_outlined, interfaceC3048a, 0, 1);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Discovery Tab with Icon And Text " + tile.getCollectionTabbedCarouselTileFragment().getContent().getDiscoveryIncentivesTileContentFragment().getTitle());
                String str = "Discovery Tab with Icon And Text " + tile.getCollectionTabbedCarouselTileFragment().getContent().getDiscoveryIncentivesTileContentFragment().getTitle();
                interfaceC3048a.mo12271u(1198534930);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(tile) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(onClickStreamEvent)) || (i14 & 48) == 32);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: v02.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C76994k.m241363m(tile, onClickStreamEvent);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                arrayList2.add(new EGDSTeamTabWithIconAndTextItem(title, iM195970k, C78233p.m245735z(modifierM15206a, str, null, false, false, false, null, (Function0) objMo12199O, 62, null), false, 8, null));
            }
            arrayList = arrayList2;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: m */
    public static final Unit m241363m(CollectionTabbedCarouselTilesBodyFragment.Tile tile, Function1 function1) {
        CollectionClickstreamAnalytics collectionClickstreamAnalytics;
        CollectionTabbedCarouselTileFragment.PresentedAnalytics presentedAnalytics = tile.getCollectionTabbedCarouselTileFragment().getPresentedAnalytics();
        if (presentedAnalytics != null && (collectionClickstreamAnalytics = presentedAnalytics.getCollectionClickstreamAnalytics()) != null) {
            function1.invoke(new InterfaceC53526a.b(collectionClickstreamAnalytics));
        }
        return Unit.f159932a;
    }
}
