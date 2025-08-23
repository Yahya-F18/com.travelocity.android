package kotlin;

import ac.AffiliatesAvatar;
import ac.AffiliatesCuratedTripItineraryStayContainerFragment;
import ac.AffiliatesCuratedTripLodgingCarouselFragment;
import ac.AffiliatesCuratedTripLodgingItemFragment;
import ac.EgdsAvatar;
import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ge.EgdsStandardBadge;
import java.util.Iterator;
import java.util.List;
import kb2.TripsViewData;
import ke.Image;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C70003w2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj2.C44099k0;
import ma3.C46541d;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesBadgeFragment;
import p237fc.AffiliatesExpandoTextActionFragment;
import p237fc.AffiliatesExpandoTextFragment;
import p237fc.AffiliatesInwardLinkAction;
import p237fc.AffiliatesTravelerCollectionItemLodgingInfoFragment;
import p237fc.AffiliatesTravelerCollectionItemProductInfoFragment;
import p237fc.AffiliatesTripsSaveItemFragment;
import p307i2.C33520k;
import p307i2.C33529t;
import p378kc.AffiliatesIconText;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesPagingNextAction;
import p378kc.AffiliatesPagingPrevAction;
import p396l2.C42759h;
import p497oy.LodgingPriceSection;
import p658v0.C76975c;
import p724x1.TextLayoutResult;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import ri2.C65483a;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sj1.C68800b2;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import uk1.C75879b;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: CuratedTripsHotelCarousel.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b)\u0010*\u001a#\u0010.\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010-\u001a\u0004\u0018\u00010'H\u0003¢\u0006\u0004\b.\u0010/¨\u00065²\u0006\u000e\u00100\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00103\u001a\u0004\u0018\u0001028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lac/l1;", "data", "Lkotlin/Function1;", "Lkb2/k2;", "", "handleSaveResult", "E", "(Lac/l1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lac/v1;", "", "showLoading", "J", "(ILac/v1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "z", "(Landroidx/compose/ui/Modifier;ILac/v1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lac/o;", "affiliatesAvatar", "o", "(Lac/o;Landroidx/compose/runtime/a;I)V", "Lfc/g0;", "affiliatesExpandoTextFragment", "q", "(Lfc/g0;Landroidx/compose/runtime/a;I)V", "Lkc/ce;", "affiliatesIconText", "L", "(Lkc/ce;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lac/v1$d;", "ctaButton", "B", "(Lac/v1$d;Landroidx/compose/runtime/a;I)V", "Lac/v1$f;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "N", "(Lac/v1$f;Landroidx/compose/runtime/a;I)V", "", "name", "P", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lfc/h;", "badge", "ratingDescription", "R", "(Lfc/h;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "lastPage", "isExpanded", "Lx1/o0;", "shouldShowSeeMore", "isExpandable", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.w2 */
/* loaded from: classes18.dex */
public final class C70003w2 {

    /* compiled from: CuratedTripsHotelCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.curatedtrips.CuratedTripsHotelCarouselKt$CuratedTripsHotelCarousel$1$1", m123675f = "CuratedTripsHotelCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: sv1.w2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280269d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f280270e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesCuratedTripLodgingCarouselFragment f280271f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Integer> f280272g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f280273h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PagerState pagerState, AffiliatesCuratedTripLodgingCarouselFragment affiliatesCuratedTripLodgingCarouselFragment, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f280270e = pagerState;
            this.f280271f = affiliatesCuratedTripLodgingCarouselFragment;
            this.f280272g = interfaceC53449i1;
            this.f280273h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f280270e, this.f280271f, this.f280272g, this.f280273h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<AffiliatesPagingPrevAction.Analytic> listM117101a;
            List<AffiliatesPagingNextAction.Analytic> listM120173a;
            C23268a.m68194g();
            if (this.f280269d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C70003w2.m218429G(this.f280272g) != this.f280270e.getCurrentPage()) {
                if (this.f280270e.getCurrentPage() > C70003w2.m218429G(this.f280272g)) {
                    AffiliatesPagingNextAction affiliatesPagingNextAction = this.f280271f.getNextButton().getAffiliatesPagingButton().getAction().getAffiliatesPagingNextAction();
                    if (affiliatesPagingNextAction != null && (listM120173a = affiliatesPagingNextAction.m120173a()) != null) {
                        InterfaceC74590v interfaceC74590v = this.f280273h;
                        Iterator<T> it = listM120173a.iterator();
                        while (it.hasNext()) {
                            AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesPagingNextAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                            C75879b.m237714F0(interfaceC74590v, null, affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null, 1, null);
                        }
                    }
                } else {
                    AffiliatesPagingPrevAction affiliatesPagingPrevAction = this.f280271f.getPreviousButton().getAffiliatesPagingButton().getAction().getAffiliatesPagingPrevAction();
                    if (affiliatesPagingPrevAction != null && (listM117101a = affiliatesPagingPrevAction.m117101a()) != null) {
                        InterfaceC74590v interfaceC74590v2 = this.f280273h;
                        Iterator<T> it4 = listM117101a.iterator();
                        while (it4.hasNext()) {
                            AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesPagingPrevAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                            C75879b.m237714F0(interfaceC74590v2, null, affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null, 1, null);
                        }
                    }
                }
                C70003w2.m218430H(this.f280272g, this.f280270e.getCurrentPage());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CuratedTripsHotelCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.w2$b */
    public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCuratedTripLodgingCarouselFragment f280274d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TripsViewData, Unit> f280275e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f280276f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AffiliatesCuratedTripLodgingCarouselFragment affiliatesCuratedTripLodgingCarouselFragment, Function1<? super TripsViewData, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f280274d = affiliatesCuratedTripLodgingCarouselFragment;
            this.f280275e = function1;
            this.f280276f = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m218471h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m218472g(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1098937857, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHotelCarousel.<anonymous>.<anonymous> (CuratedTripsHotelCarousel.kt:124)");
            }
            AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment = this.f280274d.m1739b().get(i14).getAffiliatesCuratedTripLodgingItemFragment();
            if (affiliatesCuratedTripLodgingItemFragment != null) {
                Function1<TripsViewData, Unit> function1 = this.f280275e;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f280276f;
                interfaceC3048a.mo12271u(-790680719);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sv1.x2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C70003w2.b.m218471h(interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C70003w2.m218432J(i14, affiliatesCuratedTripLodgingItemFragment, function1, (Function1) objMo12199O, interfaceC3048a, (i15 & 14) | 3072);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m218472g(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m218423A(Modifier modifier, int i14, AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218469z(modifier, i14, affiliatesCuratedTripLodgingItemFragment, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m218424B(final AffiliatesCuratedTripLodgingItemFragment.CtaButton ctaButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        AffiliatesCuratedTripLodgingItemFragment.OnAffiliatesButton onAffiliatesButton;
        AffiliatesCuratedTripLodgingItemFragment.Button button;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(16548942);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ctaButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(16548942, i15, -1, "com.eg.shareduicomponents.curatedtrips.CTAButton (CuratedTripsHotelCarousel.kt:389)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            UiPrimaryButton uiPrimaryButton = (ctaButton == null || (onAffiliatesButton = ctaButton.getOnAffiliatesButton()) == null || (button = onAffiliatesButton.getButton()) == null) ? null : button.getUiPrimaryButton();
            if (uiPrimaryButton != null) {
                UiPrimaryButton.Icon icon2 = uiPrimaryButton.getIcon();
                String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(904679657);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(904682505);
                if (numM195972m != null) {
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), new AbstractC82436f.Trailing(numM195972m.intValue(), null, 2, null), uiPrimaryButton.getPrimary(), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "HotelCarouselHotelCTAButton");
                    interfaceC3048aMo12172C.mo12271u(1469597148);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(ctaButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(context);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: sv1.v2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C70003w2.m218425C(ctaButton, interfaceC74590vM234673a, context);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.j2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218426D(ctaButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m218425C(AffiliatesCuratedTripLodgingItemFragment.CtaButton ctaButton, InterfaceC74590v interfaceC74590v, Context context) {
        if (ctaButton.getOnAffiliatesButton().getAction().getAffiliatesOutwardLinkAction() != null) {
            Iterator<T> it = ctaButton.getOnAffiliatesButton().getAction().getAffiliatesOutwardLinkAction().m118372a().iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesOutwardLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                C75879b.m237720H0(interfaceC74590v, null, affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null, 1, null);
            }
            C65483a.f262433a.m204831a(context, ctaButton.getOnAffiliatesButton().getAction().getAffiliatesOutwardLinkAction().getUrl());
        } else if (ctaButton.getOnAffiliatesButton().getAction().getAffiliatesInwardLinkAction() != null) {
            Iterator<T> it4 = ctaButton.getOnAffiliatesButton().getAction().getAffiliatesInwardLinkAction().m79414a().iterator();
            while (it4.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesInwardLinkAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                C75879b.m237720H0(interfaceC74590v, null, affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null, 1, null);
            }
            C65483a.m204830c(C65483a.f262433a, context, ctaButton.getOnAffiliatesButton().getAction().getAffiliatesInwardLinkAction().getUrl(), false, false, false, false, false, 124, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m218426D(AffiliatesCuratedTripLodgingItemFragment.CtaButton ctaButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218424B(ctaButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m218427E(@NotNull final AffiliatesCuratedTripItineraryStayContainerFragment data, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(961631949);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(961631949, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHotelCarousel (CuratedTripsHotelCarousel.kt:86)");
            }
            final AffiliatesCuratedTripLodgingCarouselFragment affiliatesCuratedTripLodgingCarouselFragment = data.getCarousel().getAffiliatesCuratedTripLodgingCarouselFragment();
            interfaceC3048aMo12172C.mo12271u(-367110206);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripLodgingCarouselFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sv1.i2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C70003w2.m218428F(affiliatesCuratedTripLodgingCarouselFragment));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            PagerState pagerStateM8532k = C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, 2);
            interfaceC3048aMo12172C.mo12271u(-367108568);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-367106812);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Integer numValueOf = Integer.valueOf(pagerStateM8532k.getCurrentPage());
            interfaceC3048aMo12172C.mo12271u(-367101987);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(pagerStateM8532k) | interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripLodgingCarouselFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                a aVar = new a(pagerStateM8532k, affiliatesCuratedTripLodgingCarouselFragment, interfaceC53449i12, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O4 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(C1998d1.m7352o(companion2, 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), C42759h.m134762p(c18518c.m48452r4(interfaceC3048aMo12172C, i16) + c18518c.m48295X4(interfaceC3048aMo12172C, i16))), 0.0f, 1, null), "CuratedTripHotelCarousel");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C46541d.m146633a(null, pagerStateM8532k, null, true, false, false, false, null, null, null, C76975c.m241308e(1098937857, true, new b(affiliatesCuratedTripLodgingCarouselFragment, handleSaveResult, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6, 1013);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            m218434L(data.getTitle().getAffiliatesIconText(), companion2, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(592312710);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C1998d1.m7352o(c2024l.mo7508d(C3519q2.m15206a(companion2, "show_loader_spinner"), companion3.m12799b()), 0.0f, 0.0f, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 7, null), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218431I(data, handleSaveResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final int m218428F(AffiliatesCuratedTripLodgingCarouselFragment affiliatesCuratedTripLodgingCarouselFragment) {
        return affiliatesCuratedTripLodgingCarouselFragment.m1739b().size();
    }

    /* renamed from: G */
    public static final int m218429G(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: H */
    public static final void m218430H(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: I */
    public static final Unit m218431I(AffiliatesCuratedTripItineraryStayContainerFragment affiliatesCuratedTripItineraryStayContainerFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218427E(affiliatesCuratedTripItineraryStayContainerFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m218432J(final int i14, @NotNull final AffiliatesCuratedTripLodgingItemFragment data, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, @NotNull final Function1<? super Boolean, Unit> showLoading, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-11890310);
        if ((i15 & 6) == 0) {
            i16 = i14;
            i17 = (interfaceC3048aMo12172C.mo12283y(i16) ? 4 : 2) | i15;
        } else {
            i16 = i14;
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(showLoading) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-11890310, i17, -1, "com.eg.shareduicomponents.curatedtrips.HotelCarouselContent (CuratedTripsHotelCarousel.kt:159)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "HotelCarouselContent");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AffiliatesCuratedTripLodgingItemFragment.Media media = data.getMedia();
            interfaceC3048aMo12172C.mo12271u(-1295186252);
            if (media != null) {
                m218436N(media, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m218469z(c2024l.mo7508d(companion, companion2.m12801d()), i16, data, handleSaveResult, showLoading, interfaceC3048aMo12172C, (i17 << 3) & 65520);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218433K(i14, data, handleSaveResult, showLoading, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m218433K(int i14, AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218432J(i14, affiliatesCuratedTripLodgingItemFragment, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218434L(final p378kc.AffiliatesIconText r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C70003w2.m218434L(kc.ce, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m218435M(AffiliatesIconText affiliatesIconText, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218434L(affiliatesIconText, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m218436N(final AffiliatesCuratedTripLodgingItemFragment.Media media, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1671758865);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(media) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1671758865, i15, -1, "com.eg.shareduicomponents.curatedtrips.HotelImage (CuratedTripsHotelCarousel.kt:439)");
            }
            Image image = media.getImage();
            String strM120543g = image != null ? image.m120543g() : null;
            if (strM120543g == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "HotelCarouselImageImage"), null, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247576m, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24624, 0, 8164);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.q2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218437O(media, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m218437O(AffiliatesCuratedTripLodgingItemFragment.Media media, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218436N(media, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218438P(final java.lang.String r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            r0 = r19
            r9 = r22
            r10 = r23
            r1 = -481935909(0xffffffffe3463ddb, float:-3.6569125E21)
            r2 = r21
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r10 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
        L2c:
            r4 = r20
            goto L41
        L2f:
            r4 = r9 & 48
            if (r4 != 0) goto L2c
            r4 = r20
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3e:
            r5 = 16
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L53
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r11 = r4
            goto L97
        L53:
            if (r3 == 0) goto L59
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r11 = r3
            goto L5a
        L59:
            r11 = r4
        L5a:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L66
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.curatedtrips.HotelName (CuratedTripsHotelCarousel.kt:453)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L66:
            md3.a$e r12 = new md3.a$e
            md3.d r13 = md3.EnumC52076d.f208149f
            md3.c r14 = md3.EnumC52075c.f208141l
            r17 = 12
            r18 = 0
            r15 = 0
            r16 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            java.lang.String r1 = "HotelCarouselHotelName"
            androidx.compose.ui.Modifier r1 = androidx.compose.p019ui.platform.C3519q2.m15206a(r11, r1)
            r2 = r2 & 14
            int r3 = md3.AbstractC52073a.e.f208129f
            int r3 = r3 << 3
            r7 = r2 | r3
            r8 = 56
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r1
            r1 = r12
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L97
            androidx.compose.runtime.C3049b.m12471R()
        L97:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto La5
            sv1.u2 r2 = new sv1.u2
            r2.<init>()
            r1.mo12535a(r2)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C70003w2.m218438P(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public static final Unit m218439Q(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218438P(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m218440R(final AffiliatesBadgeFragment affiliatesBadgeFragment, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesBadgeFragment.Badge badge;
        EgdsStandardBadge egdsStandardBadge;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1978294091);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesBadgeFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1978294091, i15, -1, "com.eg.shareduicomponents.curatedtrips.HotelRating (CuratedTripsHotelCarousel.kt:469)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String text = (affiliatesBadgeFragment == null || (badge = affiliatesBadgeFragment.getBadge()) == null || (egdsStandardBadge = badge.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getText();
            interfaceC3048aMo12172C.mo12271u(-2130185445);
            if (text != null) {
                C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316550k, EnumC77608b.f316456j), C3519q2.m15206a(companion, "HotelCarouselHotelRatingBadge"), text, null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | 48, 24);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2130172353);
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(companion, "HotelCarouselHotelRatingDescription"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.t2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218441S(affiliatesBadgeFragment, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m218441S(AffiliatesBadgeFragment affiliatesBadgeFragment, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218440R(affiliatesBadgeFragment, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m218458o(final AffiliatesAvatar affiliatesAvatar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1607505158);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesAvatar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1607505158, i15, -1, "com.eg.shareduicomponents.curatedtrips.AffiliatesAvatar (CuratedTripsHotelCarousel.kt:255)");
            }
            EgdsAvatar.Image image = affiliatesAvatar.getAvatar().getEgdsAvatar().getImage();
            if (image != null) {
                C18407a.m45697b(new AbstractC75423c.b(new AbstractC62206h.Remote(image.getAffliateImage().getUrl(), false, null, false, 14, null), null, 2, null), EnumC75422b.f305394j, C3519q2.m15206a(Modifier.INSTANCE, "HotelCarouselAffiliatesAvatar"), false, interfaceC3048aMo12172C, 432, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218459p(affiliatesAvatar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m218459p(AffiliatesAvatar affiliatesAvatar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218458o(affiliatesAvatar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m218460q(final AffiliatesExpandoTextFragment affiliatesExpandoTextFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Integer lines;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1080411406);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesExpandoTextFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1080411406, i15, -1, "com.eg.shareduicomponents.curatedtrips.AffiliatesExpandoText (CuratedTripsHotelCarousel.kt:271)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(323554969);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(affiliatesExpandoTextFragment.getTextControl().getExpanded()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(323558430);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(323560876);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "HotelCarouselAffiliatesExpandoText");
            interfaceC3048aMo12172C.mo12271u(323567437);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesExpandoTextFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: sv1.k2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70003w2.m218466w(affiliatesExpandoTextFragment, interfaceC53449i1, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O4, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = affiliatesExpandoTextFragment.getText();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            EnumC52075c enumC52075c = EnumC52075c.f208141l;
            AbstractC52073a.b bVar = new AbstractC52073a.b(enumC52076d, enumC52075c, 0, null, 12, null);
            int iM99604b = C33529t.INSTANCE.m99604b();
            int iIntValue = Integer.MAX_VALUE;
            if (!m218461r(interfaceC53449i1) && (lines = affiliatesExpandoTextFragment.getTextControl().getLines()) != null) {
                iIntValue = lines.intValue();
            }
            interfaceC3048aMo12172C.mo12271u(-720899084);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: sv1.l2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C70003w2.m218467x(interfaceC53449i12, interfaceC53449i1, interfaceC53449i13, (TextLayoutResult) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(text, bVar, null, iM99604b, iIntValue, (Function1) objMo12199O5, interfaceC3048aMo12172C, (i16 << 3) | 199680, 4);
            interfaceC3048aMo12172C.mo12271u(-720888129);
            if (m218464u(interfaceC53449i13)) {
                C18465v0.m46468a(m218461r(interfaceC53449i1) ? affiliatesExpandoTextFragment.getTextControl().getCollapsedLabel() : affiliatesExpandoTextFragment.getTextControl().getExpandedLabel(), new AbstractC52073a.b(enumC52076d, enumC52075c, 0, C33520k.INSTANCE.m99541d(), 4, null), null, 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.m2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218468y(affiliatesExpandoTextFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final boolean m218461r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m218462s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final void m218463t(InterfaceC53449i1<TextLayoutResult> interfaceC53449i1, TextLayoutResult textLayoutResult) {
        interfaceC53449i1.setValue(textLayoutResult);
    }

    /* renamed from: u */
    public static final boolean m218464u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m218465v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w */
    public static final Unit m218466w(AffiliatesExpandoTextFragment affiliatesExpandoTextFragment, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        List<AffiliatesExpandoTextActionFragment.Analytic> listM79411a;
        List<AffiliatesExpandoTextActionFragment.Analytic> listM79411a2;
        m218462s(interfaceC53449i1, !m218461r(interfaceC53449i1));
        if (m218461r(interfaceC53449i1)) {
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment = affiliatesExpandoTextFragment.getExpandAction().getAffiliatesExpandoTextActionFragment();
            if (affiliatesExpandoTextActionFragment != null && (listM79411a2 = affiliatesExpandoTextActionFragment.m79411a()) != null) {
                Iterator<T> it = listM79411a2.iterator();
                while (it.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesExpandoTextActionFragment.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                    String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                    if (payload == null) {
                        payload = "";
                    }
                    C75879b.m237870z0(interfaceC74590v, null, payload, 1, null);
                }
            }
        } else {
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment2 = affiliatesExpandoTextFragment.getCollapseAction().getAffiliatesExpandoTextActionFragment();
            if (affiliatesExpandoTextActionFragment2 != null && (listM79411a = affiliatesExpandoTextActionFragment2.m79411a()) != null) {
                Iterator<T> it4 = listM79411a.iterator();
                while (it4.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesExpandoTextActionFragment.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                    String payload2 = affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null;
                    if (payload2 == null) {
                        payload2 = "";
                    }
                    C75879b.m237864x0(interfaceC74590v, null, payload2, 1, null);
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m218467x(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, TextLayoutResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m218463t(interfaceC53449i1, it);
        if (!m218461r(interfaceC53449i12) && it.m257698i()) {
            m218465v(interfaceC53449i13, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m218468y(AffiliatesExpandoTextFragment affiliatesExpandoTextFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218460q(affiliatesExpandoTextFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m218469z(final Modifier modifier, final int i14, AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment, final Function1<? super TripsViewData, Unit> function1, final Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        final AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment2;
        Function1<? super TripsViewData, Unit> function13;
        Function1<? super Boolean, Unit> function14;
        int i18;
        Modifier.Companion companion;
        C18518c c18518c;
        int i19;
        C2008g c2008g;
        int i24;
        AffiliatesTravelerCollectionItemProductInfoFragment affiliatesTravelerCollectionItemProductInfoFragment;
        AffiliatesTravelerCollectionItemLodgingInfoFragment affiliatesTravelerCollectionItemLodgingInfoFragment;
        AffiliatesTravelerCollectionItemLodgingInfoFragment.PriceSection priceSection;
        AffiliatesTravelerCollectionItemProductInfoFragment affiliatesTravelerCollectionItemProductInfoFragment2;
        AffiliatesTravelerCollectionItemLodgingInfoFragment affiliatesTravelerCollectionItemLodgingInfoFragment2;
        AffiliatesTravelerCollectionItemProductInfoFragment affiliatesTravelerCollectionItemProductInfoFragment3;
        AffiliatesTravelerCollectionItemLodgingInfoFragment affiliatesTravelerCollectionItemLodgingInfoFragment3;
        AffiliatesTravelerCollectionItemLodgingInfoFragment.Rating rating;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-214255598);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            affiliatesCuratedTripLodgingItemFragment2 = affiliatesCuratedTripLodgingItemFragment;
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripLodgingItemFragment2) ? 256 : 128;
        } else {
            affiliatesCuratedTripLodgingItemFragment2 = affiliatesCuratedTripLodgingItemFragment;
        }
        if ((i15 & 3072) == 0) {
            function13 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 2048 : 1024;
        } else {
            function13 = function1;
        }
        if ((i15 & 24576) == 0) {
            function14 = function12;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function14 = function12;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-214255598, i16, -1, "com.eg.shareduicomponents.curatedtrips.BottomContent (CuratedTripsHotelCarousel.kt:184)");
            }
            AbstractC3154b0.Companion companion2 = AbstractC3154b0.INSTANCE;
            Color colorM13116j = Color.m13116j(Color.INSTANCE.m13137g());
            C18516a c18516a = C18516a.f60310a;
            int i25 = C18516a.f60311b;
            Modifier modifierM6776b = C1882e.m6776b(modifier, AbstractC3154b0.Companion.m13221m(companion2, C41063f.m123530q(colorM13116j, Color.m13116j(c18516a.m47482ch(interfaceC3048aMo12172C, i25)), Color.m13116j(c18516a.m47482ch(interfaceC3048aMo12172C, i25)), Color.m13116j(c18516a.m47482ch(interfaceC3048aMo12172C, i25))), 0.0f, 0.0f, 0, 14, null), null, 0.7f, 2, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i26 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM6776b, c18518c2.m48144E5(interfaceC3048aMo12172C, i26), c18518c2.m48501x5(interfaceC3048aMo12172C, i26), c18518c2.m48144E5(interfaceC3048aMo12172C, i26), C42759h.m134762p(C42759h.m134762p(c18518c2.m48152F5(interfaceC3048aMo12172C, i26) + c18518c2.m48112A5(interfaceC3048aMo12172C, i26)) + c18518c2.m48388j4(interfaceC3048aMo12172C, i26)));
            C2008g c2008g2 = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g2.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2008g.f fVarM7434o = c2008g2.m7434o(c18518c2.m48112A5(interfaceC3048aMo12172C, i26));
            Modifier.Companion companion5 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion5);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            int i27 = i16;
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AffiliatesCuratedTripLodgingItemFragment.Avatar avatar = affiliatesCuratedTripLodgingItemFragment2.getAvatar();
            LodgingPriceSection lodgingPriceSection = null;
            AffiliatesAvatar affiliatesAvatar = avatar != null ? avatar.getAffiliatesAvatar() : null;
            interfaceC3048aMo12172C.mo12271u(-309831031);
            if (affiliatesAvatar != null) {
                m218458o(affiliatesAvatar, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesCuratedTripLodgingItemFragment.DescriptionContent descriptionContent = affiliatesCuratedTripLodgingItemFragment2.getDescriptionContent();
            AffiliatesExpandoTextFragment affiliatesExpandoTextFragment = descriptionContent != null ? descriptionContent.getAffiliatesExpandoTextFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-309827273);
            if (affiliatesExpandoTextFragment != null) {
                m218460q(affiliatesExpandoTextFragment, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7352o = C1998d1.m7352o(companion5, 0.0f, c18518c2.m48128C5(interfaceC3048aMo12172C, i26), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g2.m7434o(c18518c2.m48136D5(interfaceC3048aMo12172C, i26)), companion3.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            m218438P(affiliatesCuratedTripLodgingItemFragment2.getName(), InterfaceC2035o1.m7538e(c2038p1, companion5, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0, 0);
            AffiliatesCuratedTripLodgingItemFragment.TripsSaveItem tripsSaveItem = affiliatesCuratedTripLodgingItemFragment2.getTripsSaveItem();
            AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment = tripsSaveItem != null ? tripsSaveItem.getAffiliatesTripsSaveItemFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-309811713);
            if (affiliatesTripsSaveItemFragment == null) {
                c18518c = c18518c2;
                i19 = i26;
                c2008g = c2008g2;
                companion = companion5;
                i18 = 0;
                i24 = 48;
            } else {
                Function1<? super Boolean, Unit> function15 = function14;
                i18 = 0;
                companion = companion5;
                AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment2 = affiliatesTripsSaveItemFragment;
                c18518c = c18518c2;
                i19 = i26;
                int i28 = i17;
                c2008g = c2008g2;
                Function1<? super TripsViewData, Unit> function16 = function13;
                i24 = 48;
                C68800b2.m215011B0(C3519q2.m15206a(companion5, "HotelCarouselHotelFavorite"), i28, affiliatesTripsSaveItemFragment.getTripsSaveItem().getTripsSaveItem(), affiliatesTripsSaveItemFragment2, function15, function16, true, interfaceC3048aMo12172C, ((i27 << 6) & 458752) | (i27 & 112) | 1572870 | (i27 & 57344), 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            AffiliatesCuratedTripLodgingItemFragment.ProductInfo productInfo = affiliatesCuratedTripLodgingItemFragment2.getProductInfo();
            AffiliatesBadgeFragment affiliatesBadgeFragment = (productInfo == null || (affiliatesTravelerCollectionItemProductInfoFragment3 = productInfo.getAffiliatesTravelerCollectionItemProductInfoFragment()) == null || (affiliatesTravelerCollectionItemLodgingInfoFragment3 = affiliatesTravelerCollectionItemProductInfoFragment3.getAffiliatesTravelerCollectionItemLodgingInfoFragment()) == null || (rating = affiliatesTravelerCollectionItemLodgingInfoFragment3.getRating()) == null) ? null : rating.getAffiliatesBadgeFragment();
            AffiliatesCuratedTripLodgingItemFragment.ProductInfo productInfo2 = affiliatesCuratedTripLodgingItemFragment2.getProductInfo();
            m218440R(affiliatesBadgeFragment, (productInfo2 == null || (affiliatesTravelerCollectionItemProductInfoFragment2 = productInfo2.getAffiliatesTravelerCollectionItemProductInfoFragment()) == null || (affiliatesTravelerCollectionItemLodgingInfoFragment2 = affiliatesTravelerCollectionItemProductInfoFragment2.getAffiliatesTravelerCollectionItemLodgingInfoFragment()) == null) ? null : affiliatesTravelerCollectionItemLodgingInfoFragment2.getRatingDescription(), interfaceC3048aMo12172C, i18);
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i19)), companion3.m12798a(), interfaceC3048aMo12172C, i24);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, i18);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a4 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b3, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion4.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion4.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, i18);
            int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, i18);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a5 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a5);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion4.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion4.m14362f());
            AffiliatesCuratedTripLodgingItemFragment.ProductInfo productInfo3 = affiliatesCuratedTripLodgingItemFragment2.getProductInfo();
            if (productInfo3 != null && (affiliatesTravelerCollectionItemProductInfoFragment = productInfo3.getAffiliatesTravelerCollectionItemProductInfoFragment()) != null && (affiliatesTravelerCollectionItemLodgingInfoFragment = affiliatesTravelerCollectionItemProductInfoFragment.getAffiliatesTravelerCollectionItemLodgingInfoFragment()) != null && (priceSection = affiliatesTravelerCollectionItemLodgingInfoFragment.getPriceSection()) != null) {
                lodgingPriceSection = priceSection.getLodgingPriceSection();
            }
            LodgingPriceSection lodgingPriceSection2 = lodgingPriceSection;
            interfaceC3048aMo12172C.mo12271u(174891310);
            if (lodgingPriceSection2 != null) {
                C44099k0.m138564o(lodgingPriceSection2, null, false, 0, interfaceC3048aMo12172C, 0, 14);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            m218424B(affiliatesCuratedTripLodgingItemFragment2.getCtaButton(), interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70003w2.m218423A(modifier, i14, affiliatesCuratedTripLodgingItemFragment2, function1, function12, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
