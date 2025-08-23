package ig2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import du3.C23268a;
import ge.EgdsHeading;
import ig2.C34253c7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jg2.InterfaceC36605c;
import ke.ClientSideAnalytics;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import oh2.PillFilterModel;
import oh2.PillFilterState;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingAdaptExAnalyticsEvent;
import p681vt.ShoppingAdaptExCampaignEvents;
import rf2.AbstractC65360e0;
import s72.C68042r;
import sy.ListingsToggle;
import sy.LodgingCategorizedUnit;
import sy.LodgingOfferFilters;
import sy.PropertyUnitCategorization;
import tz2.InterfaceC74590v;

/* compiled from: PropertyUnitCategorizationViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#JG\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00140(2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001c2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0&H\u0002¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u0004\u0018\u00010!2\b\u0010+\u001a\u0004\u0018\u00010!2\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00103\u001a\u00020!H\u0002¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010I\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010E\u001a\u0004\bH\u0010#R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00107R\u0014\u0010O\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00140P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010RR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010NR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020a0`8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e¨\u0006g"}, m122960d2 = {"Lig2/c7;", "Landroidx/lifecycle/d1;", "", "Lsy/np$b;", "categorizedListings", "Ljg2/c;", "galleryAnalyticsHandler", "Lsy/v3;", "listingsToggle", "Lsy/w6;", "lodgingOfferFilters", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "onShowFewerRooms", "<init>", "(Ljava/util/List;Ljg2/c;Lsy/v3;Lsy/w6;Ltz2/v;Lkotlin/jvm/functions/Function0;)V", "K3", "()V", "", "newSelectedIdx", "I3", "(I)V", "J3", "z3", "Lrf2/e0;", "interaction", "", "G3", "(Lrf2/e0;)Z", "y3", "()Z", "", "F3", "()Ljava/lang/String;", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "showMoreRooms", "Lkotlin/Function1;", "updateNumFilteredRooms", "Lkotlin/Pair;", "A3", "(IZLkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "template", "filteredRoomsCount", "B3", "(Ljava/lang/String;I)Ljava/lang/String;", "oldIdx", "newIdx", "L3", "(II)V", "matchId", "C3", "(Ljava/lang/String;)Ljava/util/List;", "d", "Ljava/util/List;", "e", "Ljg2/c;", PhoneLaunchActivity.TAG, "Lsy/v3;", "g", "Ltz2/v;", "h", "Lkotlin/jvm/functions/Function0;", "Lke/l;", "i", "Lke/l;", "impressionTrackingBedFilters", "j", "Ljava/lang/String;", "numRoomShownTemplate", "k", "getUniqueKeyImpressionTracking$lodging_productionRelease", "uniqueKeyImpressionTracking", "Loh2/a;", "l", "filters", "m", "I", "defaultIdx", "Law3/e0;", "n", "Law3/e0;", "selectedIdx", "o", "Z", "isLimitedListingEnabled", "p", "Lig2/s0;", "q", "Lkotlin/Lazy;", "D3", "()Lig2/s0;", "localizationHelper", "r", "numFilteredRooms", "Law3/s0;", "Lig2/z6;", "s", "Law3/s0;", "E3", "()Law3/s0;", "propertyUnitCategorizationUiState", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.c7 */
/* loaded from: classes19.dex */
public final class C34253c7 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<PropertyUnitCategorization.CategorizedListing> categorizedListings;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36605c galleryAnalyticsHandler;

    /* renamed from: f, reason: from kotlin metadata */
    public final ListingsToggle listingsToggle;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onShowFewerRooms;

    /* renamed from: i, reason: from kotlin metadata */
    public final ClientSideAnalytics impressionTrackingBedFilters;

    /* renamed from: j, reason: from kotlin metadata */
    public final String numRoomShownTemplate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String uniqueKeyImpressionTracking;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<PillFilterModel> filters;

    /* renamed from: m, reason: from kotlin metadata */
    public final int defaultIdx;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> selectedIdx;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean isLimitedListingEnabled;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> showMoreRooms;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy localizationHelper;

    /* renamed from: r, reason: from kotlin metadata */
    public int numFilteredRooms;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<PropertyUnitCategorizationUiState> propertyUnitCategorizationUiState;

    /* compiled from: PropertyUnitCategorizationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "showMoreRooms", "Lig2/z6;", "<anonymous>", "(IZ)Lig2/z6;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyUnitCategorizationViewModel$propertyUnitCategorizationUiState$1", m123675f = "PropertyUnitCategorizationViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ig2.c7$a */
    public static final class a extends SuspendLambda implements Function3<Integer, Boolean, Continuation<? super PropertyUnitCategorizationUiState>, Object> {

        /* renamed from: d */
        public int f130217d;

        /* renamed from: e */
        public /* synthetic */ int f130218e;

        /* renamed from: f */
        public /* synthetic */ boolean f130219f;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        /* renamed from: w */
        public static final Unit m101991w(C34253c7 c34253c7, int i14) {
            c34253c7.numFilteredRooms = i14;
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Boolean bool, Continuation<? super PropertyUnitCategorizationUiState> continuation) {
            return m101992n(num.intValue(), bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f130217d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            int i14 = this.f130218e;
            boolean z14 = this.f130219f;
            final C34253c7 c34253c7 = C34253c7.this;
            Pair pairM101977A3 = c34253c7.m101977A3(i14, z14, new Function1() { // from class: ig2.b7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C34253c7.a.m101991w(c34253c7, ((Integer) obj2).intValue());
                }
            });
            List list = (List) pairM101977A3.m122967a();
            int iIntValue = ((Number) pairM101977A3.m122968b()).intValue();
            List list2 = C34253c7.this.filters;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            int i15 = 0;
            for (Object obj2 : list2) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                arrayList.add(PillFilterModel.m179642b((PillFilterModel) obj2, null, null, i15 == i14, null, null, 27, null));
                i15 = i16;
            }
            boolean z15 = (C34253c7.this.categorizedListings.isEmpty() || C34253c7.this.filters.isEmpty() || i14 < 0) ? false : true;
            C34253c7 c34253c72 = C34253c7.this;
            return new PropertyUnitCategorizationUiState(list, new PillFilterState(z15, arrayList, c34253c72.m101978B3(c34253c72.numRoomShownTemplate, iIntValue)), z14, C34253c7.this.isLimitedListingEnabled && C34253c7.this.numFilteredRooms > 6, C34253c7.this.m101982F3());
        }

        /* renamed from: n */
        public final Object m101992n(int i14, boolean z14, Continuation<? super PropertyUnitCategorizationUiState> continuation) {
            a aVar = C34253c7.this.new a(continuation);
            aVar.f130218e = i14;
            aVar.f130219f = z14;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    public C34253c7(@NotNull List<PropertyUnitCategorization.CategorizedListing> categorizedListings, @NotNull InterfaceC36605c galleryAnalyticsHandler, ListingsToggle listingsToggle, LodgingOfferFilters lodgingOfferFilters, @NotNull InterfaceC74590v tracking, @NotNull Function0<Unit> onShowFewerRooms) {
        LodgingOfferFilters.Heading heading;
        EgdsHeading egdsHeading;
        LodgingOfferFilters.ImpressionTracking impressionTracking;
        Intrinsics.checkNotNullParameter(categorizedListings, "categorizedListings");
        Intrinsics.checkNotNullParameter(galleryAnalyticsHandler, "galleryAnalyticsHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onShowFewerRooms, "onShowFewerRooms");
        this.categorizedListings = categorizedListings;
        this.galleryAnalyticsHandler = galleryAnalyticsHandler;
        this.listingsToggle = listingsToggle;
        this.tracking = tracking;
        this.onShowFewerRooms = onShowFewerRooms;
        this.impressionTrackingBedFilters = (lodgingOfferFilters == null || (impressionTracking = lodgingOfferFilters.getImpressionTracking()) == null) ? null : impressionTracking.getClientSideAnalytics();
        this.numRoomShownTemplate = (lodgingOfferFilters == null || (heading = lodgingOfferFilters.getHeading()) == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.uniqueKeyImpressionTracking = string;
        List<PillFilterModel> listM123527n = (lodgingOfferFilters == null || (listM123527n = C34301g7.m102116i(lodgingOfferFilters)) == null) ? C41063f.m123527n() : listM123527n;
        this.filters = listM123527n;
        Iterator<PillFilterModel> it = listM123527n.iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            } else if (it.next().getIsSelected()) {
                break;
            } else {
                i14++;
            }
        }
        this.defaultIdx = i14;
        InterfaceC5597e0<Integer> interfaceC5597e0M25784a = C5629u0.m25784a(Integer.valueOf(i14));
        this.selectedIdx = interfaceC5597e0M25784a;
        this.isLimitedListingEnabled = this.listingsToggle != null;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(Boolean.TRUE);
        this.showMoreRooms = interfaceC5597e0M25784a2;
        this.localizationHelper = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ig2.a7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C34253c7.m101966H3(this.f130116d);
            }
        });
        this.propertyUnitCategorizationUiState = C5608k.m25683d0(C5608k.m25702o(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new a(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new PropertyUnitCategorizationUiState(this.categorizedListings, new PillFilterState(false, C41063f.m123527n(), null), false, false, ""));
    }

    /* renamed from: H3 */
    public static final C34432s0 m101966H3(C34253c7 c34253c7) {
        ListingsToggle listingsToggle = c34253c7.listingsToggle;
        return new C34432s0(listingsToggle != null ? listingsToggle.m222219c() : null);
    }

    /* renamed from: A3 */
    public final Pair<List<PropertyUnitCategorization.CategorizedListing>, Integer> m101977A3(int selectedIndex, boolean showMoreRooms, Function1<? super Integer, Unit> updateNumFilteredRooms) {
        List<PropertyUnitCategorization.CategorizedListing> listM101979C3 = (selectedIndex < 0 || selectedIndex >= this.filters.size()) ? this.categorizedListings : m101979C3(this.filters.get(selectedIndex).getMatchId());
        List<PropertyUnitCategorization.CategorizedListing> list = listM101979C3;
        int i14 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((PropertyUnitCategorization.CategorizedListing) it.next()).getLodgingCategorizedUnit() != null && (i14 = i14 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        updateNumFilteredRooms.invoke(Integer.valueOf(i14));
        return (this.isLimitedListingEnabled && showMoreRooms) ? TuplesKt.m122991a(CollectionsKt.m123336i1(list, 6), Integer.valueOf(i14)) : TuplesKt.m122991a(listM101979C3, Integer.valueOf(i14));
    }

    /* renamed from: B3 */
    public final String m101978B3(String template, int filteredRoomsCount) {
        if (template != null) {
            try {
                String strM130407J = C41405k.m130407J(template, "${displayCount}", "%s", false, 4, null);
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str = String.format(strM130407J, Arrays.copyOf(new Object[]{Integer.valueOf(filteredRoomsCount)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (IllegalFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: C3 */
    public final List<PropertyUnitCategorization.CategorizedListing> m101979C3(String matchId) {
        List<PropertyUnitCategorization.CategorizedListing> list = this.categorizedListings;
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            PropertyUnitCategorization.CategorizedListing categorizedListing = (PropertyUnitCategorization.CategorizedListing) obj;
            boolean z14 = i14 == 0 && C34301g7.m102111d(categorizedListing);
            boolean z15 = i14 > 0 && C34301g7.m102111d(categorizedListing) && !m101988y3();
            LodgingCategorizedUnit lodgingCategorizedUnit = categorizedListing.getLodgingCategorizedUnit();
            ArrayList arrayList2 = null;
            List<LodgingCategorizedUnit.PrimarySelection> listM220234l = lodgingCategorizedUnit != null ? lodgingCategorizedUnit.m220234l() : null;
            if (listM220234l != null) {
                arrayList2 = new ArrayList();
                Iterator<T> it = listM220234l.iterator();
                while (it.hasNext()) {
                    List<String> listM220912h = ((LodgingCategorizedUnit.PrimarySelection) it.next()).getPropertyUnit().getPropertyUnit().m220912h();
                    if (listM220912h == null) {
                        listM220912h = C41063f.m123527n();
                    }
                    C41068k.m123544E(arrayList2, listM220912h);
                }
            }
            if ((arrayList2 != null && arrayList2.contains(matchId)) || z14 || z15) {
                arrayList.add(obj);
            }
            i14 = i15;
        }
        return arrayList;
    }

    /* renamed from: D3 */
    public final C34432s0 m101980D3() {
        return (C34432s0) this.localizationHelper.getValue();
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC5625s0<PropertyUnitCategorizationUiState> m101981E3() {
        return this.propertyUnitCategorizationUiState;
    }

    /* renamed from: F3 */
    public final String m101982F3() {
        return this.showMoreRooms.getValue().booleanValue() ? m101980D3().m102360b(this.numFilteredRooms - 6) : m101980D3().m102360b(-1);
    }

    /* renamed from: G3 */
    public final boolean m101983G3(@NotNull AbstractC65360e0 interaction) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC65360e0.n) {
            AbstractC65360e0.n nVar = (AbstractC65360e0.n) interaction;
            String propertyId = nVar.getPropertyGalleryAnalyticsData().getPropertyId();
            if (propertyId != null && StringsKt.toIntOrNull(propertyId) != null) {
                this.galleryAnalyticsHandler.mo109388a(this.tracking, nVar.getPropertyGalleryAnalyticsData());
            }
            return true;
        }
        if (interaction instanceof AbstractC65360e0.p) {
            AbstractC65360e0.p pVar = (AbstractC65360e0.p) interaction;
            String propertyId2 = pVar.getPropertyGalleryAnalyticsData().getPropertyId();
            if (propertyId2 != null && StringsKt.toIntOrNull(propertyId2) != null) {
                this.galleryAnalyticsHandler.mo109388a(this.tracking, pVar.getPropertyGalleryAnalyticsData());
            }
            return true;
        }
        if (interaction instanceof AbstractC65360e0.o) {
            AbstractC65360e0.o oVar = (AbstractC65360e0.o) interaction;
            String propertyId3 = oVar.getPropertyGalleryAnalyticsData().getPropertyId();
            if (propertyId3 != null && StringsKt.toIntOrNull(propertyId3) != null) {
                this.galleryAnalyticsHandler.mo109388a(this.tracking, oVar.getPropertyGalleryAnalyticsData());
            }
            return true;
        }
        if (!(interaction instanceof AbstractC65360e0.b)) {
            return false;
        }
        AbstractC65360e0.b bVar = (AbstractC65360e0.b) interaction;
        List<LodgingAdaptExAnalyticsEvent> listM204487b = bVar.m204487b();
        if (listM204487b != null) {
            for (LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent : listM204487b) {
                List<LodgingAdaptExAnalyticsEvent.Event> listM184122c = lodgingAdaptExAnalyticsEvent.m184122c();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM184122c, 10));
                Iterator<T> it = listM184122c.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((LodgingAdaptExAnalyticsEvent.Event) it.next()).getLodgingAdaptExEvent());
                }
                this.galleryAnalyticsHandler.mo109390c(this.tracking, lodgingAdaptExAnalyticsEvent.getCampaignId(), arrayList2);
            }
        }
        List<ShoppingAdaptExCampaignEvents> listM204486a = bVar.m204486a();
        if (listM204486a != null) {
            for (ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents : listM204486a) {
                List<ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent> listM246003d = shoppingAdaptExCampaignEvents.m246003d();
                if (listM246003d != null) {
                    List<ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent> list = listM246003d;
                    arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent) it4.next()).getShoppingAdaptExEvent());
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    this.galleryAnalyticsHandler.mo109389b(this.tracking, shoppingAdaptExCampaignEvents.getCampaignId(), arrayList);
                }
            }
        }
        return true;
    }

    /* renamed from: I3 */
    public final void m101984I3(int newSelectedIdx) {
        Integer value;
        int iIntValue = this.selectedIdx.getValue().intValue();
        boolean z14 = false;
        boolean z15 = iIntValue == newSelectedIdx;
        if (z15 && this.defaultIdx == newSelectedIdx) {
            z14 = true;
        }
        if (z15) {
            newSelectedIdx = this.defaultIdx;
        }
        if (!z14) {
            m101987L3(iIntValue, newSelectedIdx);
        }
        InterfaceC5597e0<Integer> interfaceC5597e0 = this.selectedIdx;
        do {
            value = interfaceC5597e0.getValue();
            value.intValue();
        } while (!interfaceC5597e0.compareAndSet(value, Integer.valueOf(newSelectedIdx)));
    }

    /* renamed from: J3 */
    public final void m101985J3() {
        ListingsToggle.Analytics analytics;
        ListingsToggle.Toggled toggled;
        Boolean value;
        boolean z14;
        ListingsToggle.Analytics analytics2;
        ListingsToggle.Untoggled untoggled;
        ClientSideAnalytics clientSideAnalytics = null;
        if (this.showMoreRooms.getValue().booleanValue()) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            ListingsToggle listingsToggle = this.listingsToggle;
            if (listingsToggle != null && (analytics = listingsToggle.getAnalytics()) != null && (toggled = analytics.getToggled()) != null) {
                clientSideAnalytics = toggled.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        } else {
            InterfaceC74590v interfaceC74590v2 = this.tracking;
            ListingsToggle listingsToggle2 = this.listingsToggle;
            if (listingsToggle2 != null && (analytics2 = listingsToggle2.getAnalytics()) != null && (untoggled = analytics2.getUntoggled()) != null) {
                clientSideAnalytics = untoggled.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v2, clientSideAnalytics);
        }
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this.showMoreRooms;
        do {
            value = interfaceC5597e0.getValue();
            boolean zBooleanValue = value.booleanValue();
            z14 = !zBooleanValue;
            if (!zBooleanValue) {
                this.onShowFewerRooms.invoke();
            }
        } while (!interfaceC5597e0.compareAndSet(value, Boolean.valueOf(z14)));
    }

    /* renamed from: K3 */
    public final void m101986K3() {
        C68042r.m213549l(this.tracking, this.impressionTrackingBedFilters);
    }

    /* renamed from: L3 */
    public final void m101987L3(int oldIdx, int newIdx) {
        C68042r.m213549l(this.tracking, this.filters.get(oldIdx).getDeselectAnalytics());
        C68042r.m213549l(this.tracking, this.filters.get(newIdx).getSelectAnalytics());
    }

    /* renamed from: y3 */
    public final boolean m101988y3() {
        return this.selectedIdx.getValue().intValue() != this.defaultIdx;
    }

    /* renamed from: z3 */
    public final void m101989z3() {
        this.galleryAnalyticsHandler.mo109391d();
    }
}
