package cd2;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import fo.DiscoveryRecommendationsModuleQuery;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import md0.ContextInput;
import md0.cm3;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;
import pz2.InterfaceC61717d;
import uz2.AbstractC76863d;
import x20.MultiListingAdQuery;
import xe2.C82618n;
import xe2.EnumC82592a;
import z20.BrandResultListing;
import z20.BrandResultsListingCarsAdFragment;
import z20.SponsoredContentImageGallery;

/* compiled from: LodgingSponsoredViewModel.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001JN\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH&¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0011H&¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\"\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\"\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\"0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\"\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010&0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010$R\"\u0010.\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020+\u0018\u00010*0)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u001c\u00104\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000205\u0018\u00010*0)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010-R\"\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u0001080!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010$R\u001c\u0010@\u001a\u00020;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010J¨\u0006N"}, m122960d2 = {"Lcd2/f1;", "", "Lmd0/u40;", "context", "", "lastVisibleIndexOfPropertyList", "Lmd0/cm3;", "sponsoredContentProductType", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "", "k0", "(Lmd0/u40;ILmd0/cm3;Lkotlin/jvm/functions/Function1;)Z", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "f2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "H", "()Ljava/util/List;", "impressionURLs", "R1", "referrerIds", "", "getTraceIdsMap", "()Ljava/util/Map;", "traceIdsMap", "Ly0/x;", "Lz20/k;", "A1", "()Ly0/x;", "lodgingBRLResponseMap", "Lz20/d2;", "n0", "lodgingDEGResponseMap", "Ln0/i1;", "Luz2/d;", "Lfo/d$b;", "G1", "()Ln0/i1;", "travelAdsCarouselData", "Lxe2/a;", "z", "()Lxe2/a;", "c1", "(Lxe2/a;)V", "travelAdsCarouselLoadingState", "Lx20/f$d;", "o2", "fbcData", "Lz20/x;", "p0", "carBrlDataMap", "Lcd2/u0;", "E", "()Lcd2/u0;", "setScrollTracking", "(Lcd2/u0;)V", "scrollTracking", "Lxe2/n;", "m3", "()Lxe2/n;", "sponsoredContentLazyFetchManager", "Lpz2/d;", "r0", "()Lpz2/d;", "mesoCarsLazyLoadExperiment", "N", "()Z", "isMeSoViewabilityCriteriaEnabled", "O", "isFbcSrpClickRefactoringEnabled", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.f1 */
/* loaded from: classes19.dex */
public interface InterfaceC7898f1 {

    /* compiled from: LodgingSponsoredViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.f1$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ boolean m32450a(InterfaceC7898f1 interfaceC7898f1, ContextInput contextInput, int i14, cm3 cm3Var, Function1 function1, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadSponsoredAdsContent");
            }
            if ((i15 & 4) != 0) {
                cm3Var = null;
            }
            return interfaceC7898f1.mo32443k0(contextInput, i14, cm3Var, function1);
        }
    }

    @NotNull
    /* renamed from: A1 */
    SnapshotStateMap<Integer, BrandResultListing> mo32434A1();

    @NotNull
    /* renamed from: E */
    LodgingPropertyListingScrollTracking getScrollTracking();

    @NotNull
    /* renamed from: G1 */
    InterfaceC53449i1<AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data>> mo32436G1();

    @NotNull
    /* renamed from: H */
    List<String> mo32437H();

    /* renamed from: N */
    boolean getIsMeSoViewabilityCriteriaEnabled();

    /* renamed from: O */
    boolean getIsFbcSrpClickRefactoringEnabled();

    @NotNull
    /* renamed from: R1 */
    List<String> mo32440R1();

    /* renamed from: c1 */
    void mo32441c1(@NotNull EnumC82592a enumC82592a);

    /* renamed from: f2 */
    void mo32442f2(@NotNull String referrerId, String linkName, @NotNull String eventType);

    @NotNull
    Map<Object, String> getTraceIdsMap();

    /* renamed from: k0 */
    boolean mo32443k0(@NotNull ContextInput context, int lastVisibleIndexOfPropertyList, cm3 sponsoredContentProductType, @NotNull Function1<? super AbstractC7918j1, Unit> interaction);

    @NotNull
    /* renamed from: m3 */
    C82618n mo32444m3();

    @NotNull
    /* renamed from: n0 */
    SnapshotStateMap<Integer, SponsoredContentImageGallery> mo32445n0();

    @NotNull
    /* renamed from: o2 */
    InterfaceC53449i1<AbstractC76863d<MultiListingAdQuery.Data>> mo32446o2();

    @NotNull
    /* renamed from: p0 */
    SnapshotStateMap<String, BrandResultsListingCarsAdFragment> mo32447p0();

    @NotNull
    /* renamed from: r0 */
    InterfaceC61717d getMesoCarsLazyLoadExperiment();

    @NotNull
    /* renamed from: z */
    EnumC82592a getTravelAdsCarouselLoadingState();
}
