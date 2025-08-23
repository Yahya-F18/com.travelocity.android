package xe2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import cd2.AbstractC7918j1;
import cd2.BrandResultListingLodgingAdTarget;
import cd2.C7963u;
import cd2.C7976x0;
import cd2.InterfaceC7898f1;
import cd2.SponsoredContentCarouselLodgingData;
import cd2.SponsoredContentLodgingData;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18419d0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import du3.C23268a;
import fo.DiscoveryRecommendationsModuleQuery;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jo.DiscoveryClientSideAnalytics;
import js2.AbstractC37958f;
import js2.C37957e;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import ke.HttpURI;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.ChildInput;
import md0.ContextInput;
import md0.DateInput;
import md0.DateTimeInput;
import md0.DiscoveryDestinationContextInput;
import md0.DiscoveryLodgingContextInput;
import md0.DiscoveryPlaceIdInput;
import md0.DiscoveryRecommendationContextInput;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.SponsoredContentContextInput;
import md0.SponsoredContentTargetingInput;
import md0.cm3;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import md0.vr0;
import md0.wl3;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p396l2.C42753b;
import p658v0.C76975c;
import p662v4.C77246a;
import p760y0.SnapshotStateMap;
import qr2.EnumC62979e;
import rz2.C66892f0;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vr2.SponsoredContentAdData;
import x20.MultiListingAdQuery;
import xv3.InterfaceC84103o0;
import z20.BrandResultListing;
import z20.BrandResultsListingCarsAdFragment;
import z20.SponsoredContentBeacon;
import z20.SponsoredContentDate;
import z20.SponsoredContentImageGallery;
import z20.SponsoredContentPlacement;

/* compiled from: SponsoredContentPrefetch.kt */
@Metadata(m122959d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\\\u0010*\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010%\u001a\u001d\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00190 2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+\u001a)\u0010/\u001a\u00020\u00192\u0012\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001c0,2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b/\u00100\u001as\u00108\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\b\b\u0002\u00102\u001a\u0002012#\b\u0002\u00104\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00190 2#\b\u0002\u00107\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00190 H\u0007¢\u0006\u0004\b8\u00109\u001ab\u0010=\u001a\u00020\u00192\b\b\u0002\u00102\u001a\u0002012\b\u0010;\u001a\u0004\u0018\u00010:2#\b\u0002\u00107\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00190 2\b\b\u0002\u0010<\u001a\u00020!2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b=\u0010>\u001a\u0019\u0010@\u001a\u0004\u0018\u00010&2\u0006\u0010?\u001a\u00020:H\u0002¢\u0006\u0004\b@\u0010A\u001a\u008a\u0001\u0010D\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\b\b\u0002\u00102\u001a\u0002012:\b\u0002\u00104\u001a4\u0012\u0015\u0012\u0013\u0018\u00010&¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110&¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00190B2#\b\u0002\u00107\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00190 H\u0007¢\u0006\u0004\bD\u0010E\u001a5\u0010H\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u00102\u001a\u0002012\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u00190 H\u0007¢\u0006\u0004\bH\u0010I\u001a\u008a\u0001\u0010S\u001a\u00020\u00192\u0014\b\u0002\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u001c0,2\u0006\u0010L\u001a\u00020\u00052\b\u0010N\u001a\u0004\u0018\u00010M2!\u0010G\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00190 2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00190O2\b\b\u0002\u0010Q\u001a\u00020!2\u000e\b\u0002\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00190OH\u0007¢\u0006\u0004\bS\u0010T\u001aL\u0010U\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u00102\u001a\u0002012!\u0010G\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00190 2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\bU\u0010V\u001a\u001f\u0010Z\u001a\u00020\u00192\u0006\u0010W\u001a\u00020F2\u0006\u0010Y\u001a\u00020XH\u0002¢\u0006\u0004\bZ\u0010[\u001aR\u0010\\\u001a\u00020\u00192\u0006\u0010W\u001a\u00020F2!\u0010G\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00190 2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(2\u0006\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\b\\\u0010]\u001aB\u0010_\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020^2\u0006\u0010\u0018\u001a\u00020\u00172!\u0010G\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00190 H\u0007¢\u0006\u0004\b_\u0010`\u001aB\u0010c\u001a\u00020\u00192\u0006\u0010b\u001a\u00020a2\u0006\u0010\u0018\u001a\u00020\u00172!\u0010G\u001a\u001d\u0012\u0013\u0012\u001105¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00190 H\u0007¢\u0006\u0004\bc\u0010d\u001a!\u0010f\u001a\u00020e2\u0006\u0010L\u001a\u00020\u00052\b\u0010N\u001a\u0004\u0018\u00010MH\u0000¢\u0006\u0004\bf\u0010g\u001a\u000f\u0010h\u001a\u00020\u0019H\u0003¢\u0006\u0004\bh\u0010i\u001a\u001f\u0010j\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u001eH\u0001¢\u0006\u0004\bj\u0010k¨\u0006l"}, m122960d2 = {"Lmd0/cm3;", "type", "", "Liv/b$f0;", "sponsoredContentList", "Lcd2/g3;", "E0", "(Lmd0/cm3;Ljava/util/List;)Lcd2/g3;", "G0", "(Lmd0/cm3;Ljava/util/List;)Ljava/util/List;", "Lz20/w2;", "item", "F0", "(Lz20/w2;)Lcd2/g3;", "Lmd0/w23;", "propertySearchCriteriaInput", "sponsoredContentPlacement", "Lcd2/f3;", "C0", "(Lmd0/w23;Lz20/w2;)Lcd2/f3;", "Lmd0/u40;", "contextInput", "data", "Lcd2/f1;", "srpViewModel", "", "z0", "(Lmd0/u40;Lcd2/f3;Lcd2/f1;Landroidx/compose/runtime/a;I)V", "Luz2/d;", "Lx20/b$c;", "Lcd2/x0;", "lodgingPropertyViewModel", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isLoading", "updateLazyLoadState", "", "sponsoredContentId", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "K", "(Luz2/d;Lcd2/x0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ILandroidx/compose/runtime/a;II)V", "Ln0/d3;", "Lfo/d$b;", "state", "L0", "(Ln0/d3;Lcd2/f1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "url", "impression", "Lcd2/j1;", "propertyListInteraction", "onInteraction", "S", "(Lcd2/f1;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lz20/x;", "carBrlData", "showLoadingShimmer", "N", "(Landroidx/compose/ui/Modifier;Lz20/x;Lkotlin/jvm/functions/Function1;ZILcd2/f1;Landroidx/compose/runtime/a;II)V", "carsAdFragment", "B0", "(Lz20/x;)Ljava/lang/String;", "Lkotlin/Function2;", "title", "a0", "(Lcd2/f1;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lc02/s;", "interaction", "u0", "(Lcd2/f1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "result", "sponsoredContentLodgingData", "Lmd0/jw2;", "primaryProductShoppingCriteriaInput", "Lkotlin/Function0;", "loadingScreenContent", "showLoadingBar", "isLoadingFinished", "m0", "(Ln0/d3;Lcd2/g3;Lmd0/jw2;Lkotlin/jvm/functions/Function1;Lcd2/f1;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "h0", "(Lcd2/f1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/a;II)V", "discoveryInteraction", "Ltz2/v;", "tracking", "H0", "(Lc02/s;Ltz2/v;)V", "I0", "(Lc02/s;Lkotlin/jvm/functions/Function1;Lcd2/f1;ILtz2/v;)V", "Ljo/c3;", "J0", "(Ljo/c3;Lcd2/f1;Lkotlin/jvm/functions/Function1;)V", "Ljs2/f;", "action", "K0", "(Ljs2/f;Lcd2/f1;Lkotlin/jvm/functions/Function1;)V", "Lmd0/sl3;", "D0", "(Lcd2/g3;Lmd0/jw2;)Lmd0/sl3;", "I", "(Landroidx/compose/runtime/a;I)V", "q0", "(Lmd0/u40;Lcd2/x0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xe2.x0 */
/* loaded from: classes19.dex */
public final class C82639x0 {

    /* compiled from: SponsoredContentPrefetch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentPrefetchKt$AnimatedLoadingBar$1$1", m123675f = "SponsoredContentPrefetch.kt", m123676l = {933}, m123677m = "invokeSuspend")
    /* renamed from: xe2.x0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f341185d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f341186e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C76878a<Float, C76926m> c76878a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f341186e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f341186e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f341185d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.f341186e;
                Float fM123671c = Boxing.m123671c(0.9f);
                C76969y1 c76969y1M240974n = C76914j.m240974n(SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 0, C76927m0.m241042d(), 2, null);
                this.f341185d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: xe2.x0$c */
    public static final class c extends Lambda implements Function1 {

        /* renamed from: d */
        public static final c f341188d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((SponsoredContentLodgingData) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(SponsoredContentLodgingData sponsoredContentLodgingData) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: xe2.x0$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f341189d;

        /* renamed from: e */
        public final /* synthetic */ List f341190e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1 function1, List list) {
            super(1);
            this.f341189d = function1;
            this.f341190e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f341189d.invoke(this.f341190e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: xe2.x0$e */
    public static final class e extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f341191d;

        /* renamed from: e */
        public final /* synthetic */ List f341192e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function1 function1, List list) {
            super(1);
            this.f341191d = function1;
            this.f341192e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f341191d.invoke(this.f341192e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: xe2.x0$f */
    public static final class f extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f341193d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f341194e;

        /* renamed from: f */
        public final /* synthetic */ C7976x0 f341195f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list, ContextInput contextInput, C7976x0 c7976x0) {
            super(4);
            this.f341193d = list;
            this.f341194e = contextInput;
            this.f341195f = c7976x0;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            SponsoredContentLodgingData sponsoredContentLodgingData = (SponsoredContentLodgingData) this.f341193d.get(i14);
            interfaceC3048a.mo12271u(-709456418);
            if (sponsoredContentLodgingData.getProductShoppingCriteriaInput() == null) {
                interfaceC3048a.mo12262r();
            } else {
                String pageName = sponsoredContentLodgingData.getPageName();
                if (pageName == null) {
                    pageName = "";
                }
                String sponsoredContentId = sponsoredContentLodgingData.getSponsoredContentId();
                if (sponsoredContentId == null) {
                    sponsoredContentId = "";
                }
                SponsoredContentContextInput sponsoredContentContextInput = new SponsoredContentContextInput(pageName, sponsoredContentId, null, new AbstractC46506w0.Present(sponsoredContentLodgingData.getVariant()), 4, null);
                AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(sponsoredContentLodgingData.getProductShoppingCriteriaInput());
                String sponsoredContentId2 = sponsoredContentLodgingData.getSponsoredContentId();
                ContextInput contextInput = this.f341194e;
                C7976x0 c7976x0 = this.f341195f;
                interfaceC3048a.mo12271u(-22864084);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = b.f341187d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C82598d.m260907b(contextInput, sponsoredContentContextInput, presentM146518b, null, null, null, false, null, null, null, c7976x0, (Function1) objMo12199O, sponsoredContentId2, 0, interfaceC3048a, 0, 3120, 1016);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SponsoredContentPrefetch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentPrefetchKt$TravelAdsCarouselType$1$1", m123675f = "SponsoredContentPrefetch.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xe2.x0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f341196d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> f341197e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryRecommendationsModuleQuery f341198f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> interfaceC0087n, DiscoveryRecommendationsModuleQuery discoveryRecommendationsModuleQuery, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f341197e = interfaceC0087n;
            this.f341198f = discoveryRecommendationsModuleQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f341197e, this.f341198f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f341196d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f341197e, this.f341198f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final Unit m260971A0(ContextInput contextInput, SponsoredContentCarouselLodgingData sponsoredContentCarouselLodgingData, InterfaceC7898f1 interfaceC7898f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261059z0(contextInput, sponsoredContentCarouselLodgingData, interfaceC7898f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final String m260973B0(BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment) {
        try {
            BrandResultsListingCarsAdFragment.ClickAction clickAction = brandResultsListingCarsAdFragment.getClickAction();
            Object objM260910a = C82600e.m260910a(clickAction != null ? clickAction.getSponsoredContentClickAction() : null);
            if (objM260910a != null) {
                return C37957e.m113776f(objM260910a);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @NotNull
    /* renamed from: C0 */
    public static final SponsoredContentCarouselLodgingData m260975C0(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput, SponsoredContentPlacement sponsoredContentPlacement) {
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "propertySearchCriteriaInput");
        return new SponsoredContentCarouselLodgingData(m260981F0(sponsoredContentPlacement), propertySearchCriteriaInput.getPrimary().getDestination().m147220h().m146515a(), propertySearchCriteriaInput.getPrimary().getDestination().m147217e().m146515a(), propertySearchCriteriaInput);
    }

    @NotNull
    /* renamed from: D0 */
    public static final SponsoredContentContextInput m260977D0(@NotNull SponsoredContentLodgingData sponsoredContentLodgingData, PrimaryProductShoppingCriteriaInput primaryProductShoppingCriteriaInput) {
        AbstractC46506w0<PrimaryCarCriteriaInput> abstractC46506w0M152375a;
        PrimaryCarCriteriaInput primaryCarCriteriaInputM146515a;
        AbstractC46506w0<String> abstractC46506w0M161440f;
        AbstractC46506w0<PrimaryPropertyCriteriaInput> abstractC46506w0M152379e;
        PrimaryPropertyCriteriaInput primaryPropertyCriteriaInputM146515a;
        Intrinsics.checkNotNullParameter(sponsoredContentLodgingData, "sponsoredContentLodgingData");
        SponsoredContentTargetingInput sponsoredContentTargetingInput = new SponsoredContentTargetingInput(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
        String strM146515a = null;
        if (primaryProductShoppingCriteriaInput != null && (abstractC46506w0M152379e = primaryProductShoppingCriteriaInput.m152379e()) != null && (primaryPropertyCriteriaInputM146515a = abstractC46506w0M152379e.m146515a()) != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            Iterator<T> it = primaryPropertyCriteriaInputM146515a.m153518f().iterator();
            int iIntValue = 0;
            int adults = 0;
            while (it.hasNext()) {
                adults += ((RoomInput) it.next()).getAdults();
            }
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(Integer.valueOf(adults));
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            PropertyDateRangeInput propertyDateRangeInputM146515a = primaryPropertyCriteriaInputM146515a.m153515c().m146515a();
            AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(propertyDateRangeInputM146515a != null ? propertyDateRangeInputM146515a.getCheckInDate() : null);
            PropertyDateRangeInput propertyDateRangeInputM146515a2 = primaryPropertyCriteriaInputM146515a.m153515c().m146515a();
            AbstractC46506w0 abstractC46506w0M146519c3 = companion2.m146519c(propertyDateRangeInputM146515a2 != null ? propertyDateRangeInputM146515a2.getCheckOutDate() : null);
            AbstractC46506w0 abstractC46506w0M146519c4 = companion2.m146519c(primaryPropertyCriteriaInputM146515a.getDestination().m147220h().m146515a());
            AbstractC46506w0 abstractC46506w0M146519c5 = companion2.m146519c(null);
            Iterator<T> it4 = primaryPropertyCriteriaInputM146515a.m153518f().iterator();
            while (it4.hasNext()) {
                List<ChildInput> listM146515a = ((RoomInput) it4.next()).m162682b().m146515a();
                Integer numValueOf = listM146515a != null ? Integer.valueOf(listM146515a.size()) : null;
                Intrinsics.m123812g(numValueOf);
                iIntValue += numValueOf.intValue();
            }
            sponsoredContentTargetingInput = new SponsoredContentTargetingInput(abstractC46506w0M146519c, null, abstractC46506w0M146519c2, abstractC46506w0M146519c3, abstractC46506w0M146519c4, companion2.m146519c(Integer.valueOf(iIntValue)), AbstractC46506w0.INSTANCE.m146519c(wl3.f205495g), abstractC46506w0M146519c5, 2, null);
        }
        if (primaryProductShoppingCriteriaInput != null && (abstractC46506w0M152375a = primaryProductShoppingCriteriaInput.m152375a()) != null && (primaryCarCriteriaInputM146515a = abstractC46506w0M152375a.m146515a()) != null) {
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c6 = companion3.m146519c(primaryCarCriteriaInputM146515a.getPickUpLocation().m161440f().m146515a());
            CarRentalLocationInput carRentalLocationInputM146515a = primaryCarCriteriaInputM146515a.m161941d().m146515a();
            if (carRentalLocationInputM146515a != null && (abstractC46506w0M161440f = carRentalLocationInputM146515a.m161440f()) != null) {
                strM146515a = abstractC46506w0M161440f.m146515a();
            }
            AbstractC46506w0 abstractC46506w0M146519c7 = companion3.m146519c(strM146515a);
            AbstractC46506w0 abstractC46506w0M146519c8 = companion3.m146519c(wl3.f205495g);
            DateTimeInput pickUpDateTime = primaryCarCriteriaInputM146515a.getPickUpDateTime();
            AbstractC46506w0 abstractC46506w0M146519c9 = companion3.m146519c(new DateInput(pickUpDateTime.getDay(), pickUpDateTime.getMonth(), pickUpDateTime.getYear()));
            DateTimeInput dropOffDateTime = primaryCarCriteriaInputM146515a.getDropOffDateTime();
            sponsoredContentTargetingInput = new SponsoredContentTargetingInput(companion3.m146519c(1), null, companion3.m146519c(new DateInput(dropOffDateTime.getDay(), dropOffDateTime.getMonth(), dropOffDateTime.getYear())), abstractC46506w0M146519c9, abstractC46506w0M146519c7, companion3.m146519c(1), abstractC46506w0M146519c8, abstractC46506w0M146519c6, 2, null);
        }
        String pageName = sponsoredContentLodgingData.getPageName();
        String str = pageName == null ? "" : pageName;
        String sponsoredContentId = sponsoredContentLodgingData.getSponsoredContentId();
        return new SponsoredContentContextInput(str, sponsoredContentId == null ? "" : sponsoredContentId, AbstractC46506w0.INSTANCE.m146518b(sponsoredContentTargetingInput), null, 8, null);
    }

    /* renamed from: E0 */
    public static final SponsoredContentLodgingData m260979E0(@NotNull cm3 type, @NotNull List<PropertySearchQuery.PropertySearchListing> sponsoredContentList) {
        Object next;
        PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement;
        SponsoredContentPlacement sponsoredContentPlacement;
        SponsoredContentPlacement sponsoredContentPlacement2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(sponsoredContentList, "sponsoredContentList");
        Iterator<T> it = sponsoredContentList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement2 = ((PropertySearchQuery.PropertySearchListing) next).getOnSponsoredContentPlacement();
            if (((onSponsoredContentPlacement2 == null || (sponsoredContentPlacement2 = onSponsoredContentPlacement2.getSponsoredContentPlacement()) == null) ? null : sponsoredContentPlacement2.getProductType()) == type) {
                break;
            }
        }
        PropertySearchQuery.PropertySearchListing propertySearchListing = (PropertySearchQuery.PropertySearchListing) next;
        if (propertySearchListing == null || (onSponsoredContentPlacement = propertySearchListing.getOnSponsoredContentPlacement()) == null || (sponsoredContentPlacement = onSponsoredContentPlacement.getSponsoredContentPlacement()) == null) {
            return null;
        }
        return m260981F0(sponsoredContentPlacement);
    }

    @NotNull
    /* renamed from: F0 */
    public static final SponsoredContentLodgingData m260981F0(SponsoredContentPlacement sponsoredContentPlacement) {
        SponsoredContentPlacement.SponsoredContentContext sponsoredContentContext;
        SponsoredContentPlacement.Targeting targeting;
        cm3 productType;
        SponsoredContentPlacement.SponsoredContentContext sponsoredContentContext2;
        SponsoredContentPlacement.SponsoredContentContext sponsoredContentContext3;
        SponsoredContentPlacement.SponsoredContentContext sponsoredContentContext4;
        BrandResultListingLodgingAdTarget brandResultListingLodgingAdTargetM32780k = null;
        String pageName = (sponsoredContentPlacement == null || (sponsoredContentContext4 = sponsoredContentPlacement.getSponsoredContentContext()) == null) ? null : sponsoredContentContext4.getPageName();
        String str = pageName == null ? "" : pageName;
        String sponsoredContentId = (sponsoredContentPlacement == null || (sponsoredContentContext3 = sponsoredContentPlacement.getSponsoredContentContext()) == null) ? null : sponsoredContentContext3.getSponsoredContentId();
        String str2 = sponsoredContentId == null ? "" : sponsoredContentId;
        String variant = (sponsoredContentPlacement == null || (sponsoredContentContext2 = sponsoredContentPlacement.getSponsoredContentContext()) == null) ? null : sponsoredContentContext2.getVariant();
        String str3 = variant == null ? "" : variant;
        String strName = (sponsoredContentPlacement == null || (productType = sponsoredContentPlacement.getProductType()) == null) ? null : productType.name();
        String str4 = strName == null ? "" : strName;
        if (sponsoredContentPlacement != null && (sponsoredContentContext = sponsoredContentPlacement.getSponsoredContentContext()) != null && (targeting = sponsoredContentContext.getTargeting()) != null) {
            brandResultListingLodgingAdTargetM32780k = C7963u.m32780k(targeting);
        }
        return new SponsoredContentLodgingData(str4, str2, str3, str, brandResultListingLodgingAdTargetM32780k, null, 0, 96, null);
    }

    @NotNull
    /* renamed from: G0 */
    public static final List<SponsoredContentLodgingData> m260983G0(@NotNull cm3 type, @NotNull List<PropertySearchQuery.PropertySearchListing> sponsoredContentList) {
        SponsoredContentPlacement sponsoredContentPlacement;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(sponsoredContentList, "sponsoredContentList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sponsoredContentList.iterator();
        while (true) {
            cm3 productType = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement = ((PropertySearchQuery.PropertySearchListing) next).getOnSponsoredContentPlacement();
            if (onSponsoredContentPlacement != null && (sponsoredContentPlacement = onSponsoredContentPlacement.getSponsoredContentPlacement()) != null) {
                productType = sponsoredContentPlacement.getProductType();
            }
            if (productType == type) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement2 = ((PropertySearchQuery.PropertySearchListing) it4.next()).getOnSponsoredContentPlacement();
            arrayList2.add(m260981F0(onSponsoredContentPlacement2 != null ? onSponsoredContentPlacement2.getSponsoredContentPlacement() : null));
        }
        return arrayList2;
    }

    /* renamed from: H0 */
    public static final void m260985H0(AbstractC7318s abstractC7318s, InterfaceC74590v interfaceC74590v) {
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
        if (abstractC7318s instanceof AbstractC7318s.j) {
            DiscoveryClientSideAnalytics discoveryClientSideAnalytics2 = ((AbstractC7318s.j) abstractC7318s).getData().getDiscoveryUILinkAction().getAnalytics().getDiscoveryClientSideAnalytics();
            if (discoveryClientSideAnalytics2 != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, discoveryClientSideAnalytics2.getReferrerId(), discoveryClientSideAnalytics2.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
                return;
            }
            return;
        }
        if (!(abstractC7318s instanceof AbstractC7318s.m) || (discoveryClientSideAnalytics = ((AbstractC7318s.m) abstractC7318s).getData().getAnalytics().getDiscoveryClientSideAnalytics()) == null) {
            return;
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, discoveryClientSideAnalytics.getReferrerId(), discoveryClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
    }

    /* renamed from: I */
    public static final void m260986I(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-345879894);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-345879894, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.AnimatedLoadingBar (SponsoredContentPrefetch.kt:929)");
            }
            interfaceC3048aMo12172C.mo12271u(1993236274);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C76882b.m240842b(0.0f, 0.0f, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C76878a c76878a = (C76878a) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1993238108);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c76878a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(c76878a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            C18419d0.m45841a(C3519q2.m15206a(Modifier.INSTANCE, "Progress bar"), (Float) c76878a.m240822n(), null, interfaceC3048aMo12172C, 6, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xe2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82639x0.m260988J(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I0 */
    public static final void m260987I0(@NotNull AbstractC7318s discoveryInteraction, @NotNull Function1<? super AbstractC7918j1, Unit> interaction, @NotNull InterfaceC7898f1 srpViewModel, int i14, @NotNull InterfaceC74590v tracking) {
        MultiListingAdQuery.Data dataMo240752a;
        MultiListingAdQuery.SponsoredContent sponsoredContent;
        MultiListingAdQuery.MultiListingAd multiListingAd;
        SponsoredContentBeacon sponsoredContentBeacon;
        String viewabilityBeacon;
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        AbstractC76863d<MultiListingAdQuery.Data> value = srpViewModel.mo32446o2().getValue();
        if (value == null || (dataMo240752a = value.mo240752a()) == null || (sponsoredContent = dataMo240752a.getSponsoredContent()) == null || (multiListingAd = sponsoredContent.getMultiListingAd()) == null) {
            return;
        }
        String value2 = multiListingAd.getLink().getDiscoveryUILinkAction().getResource().getUri().getValue();
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics = multiListingAd.getLink().getDiscoveryUILinkAction().getAnalytics().getDiscoveryClientSideAnalytics();
        List<String> listM111748e = discoveryClientSideAnalytics != null ? discoveryClientSideAnalytics.m111748e() : null;
        if (discoveryInteraction instanceof AbstractC7318s.p) {
            DiscoveryClientSideAnalytics data = ((AbstractC7318s.p) discoveryInteraction).getData();
            if (data != null) {
                m260989J0(data, srpViewModel, interaction);
            }
            MultiListingAdQuery.Beacons beacons = multiListingAd.getBeacons();
            if (beacons == null || (sponsoredContentBeacon = beacons.getSponsoredContentBeacon()) == null || (viewabilityBeacon = sponsoredContentBeacon.getViewabilityBeacon()) == null || srpViewModel.mo32437H().contains(viewabilityBeacon)) {
                return;
            }
            interaction.invoke(new AbstractC7918j1.p(new SponsoredContentAdData(null, null, null, C41062e.m123518e(viewabilityBeacon), null, null, null, 119, null)));
            srpViewModel.mo32437H().add(viewabilityBeacon);
            return;
        }
        if (discoveryInteraction instanceof AbstractC7318s.l) {
            m260989J0(((AbstractC7318s.l) discoveryInteraction).getData(), srpViewModel, interaction);
            return;
        }
        if (!(discoveryInteraction instanceof AbstractC7318s.j)) {
            if (discoveryInteraction instanceof AbstractC7318s.m) {
                if (!srpViewModel.getIsFbcSrpClickRefactoringEnabled()) {
                    interaction.invoke(new AbstractC7918j1.v(((AbstractC7318s.m) discoveryInteraction).getData(), value2));
                    return;
                }
                m260985H0(discoveryInteraction, tracking);
                EnumC62979e enumC62979e = EnumC62979e.f251232f;
                String str = srpViewModel.getTraceIdsMap().get(multiListingAd);
                HttpURI httpURI = ((AbstractC7318s.m) discoveryInteraction).getData().getResource().getUri().getHttpURI();
                C82600e.m260912c(cm3.f189275o, interaction, null, new SponsoredContentAdData(Integer.valueOf(i14), null, value2, null, str, httpURI != null ? httpURI.getValue() : null, enumC62979e, 10, null), 4, null);
                return;
            }
            return;
        }
        if (!srpViewModel.getIsFbcSrpClickRefactoringEnabled()) {
            AbstractC7318s.j jVar = (AbstractC7318s.j) discoveryInteraction;
            interaction.invoke(new AbstractC7918j1.u(jVar.getData(), value2));
            if (listM111748e != null) {
                Iterator<T> it = listM111748e.iterator();
                while (it.hasNext()) {
                    interaction.invoke(new AbstractC7918j1.u(jVar.getData(), (String) it.next()));
                }
                return;
            }
            return;
        }
        m260985H0(discoveryInteraction, tracking);
        if (value2 == null) {
            value2 = "";
        }
        String str2 = value2;
        EnumC62979e enumC62979e2 = EnumC62979e.f251232f;
        String str3 = srpViewModel.getTraceIdsMap().get(multiListingAd);
        HttpURI httpURI2 = ((AbstractC7318s.j) discoveryInteraction).getData().getDiscoveryUILinkAction().getResource().getUri().getHttpURI();
        C82600e.m260912c(cm3.f189275o, interaction, null, new SponsoredContentAdData(Integer.valueOf(i14), null, str2, listM111748e, str3, httpURI2 != null ? httpURI2.getValue() : null, enumC62979e2, 2, null), 4, null);
    }

    /* renamed from: J */
    public static final Unit m260988J(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m260986I(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final void m260989J0(@NotNull DiscoveryClientSideAnalytics data, @NotNull InterfaceC7898f1 srpViewModel, @NotNull Function1<? super AbstractC7918j1, Unit> interaction) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (srpViewModel.mo32440R1().contains(data.getReferrerId())) {
            return;
        }
        String referrerId = data.getReferrerId();
        String linkName = data.getLinkName();
        vr0 eventType = data.getEventType();
        String rawValue = eventType != null ? eventType.getRawValue() : null;
        if (rawValue == null) {
            rawValue = "";
        }
        srpViewModel.mo32442f2(referrerId, linkName, rawValue);
        interaction.invoke(new AbstractC7918j1.w0(data));
        srpViewModel.mo32440R1().add(data.getReferrerId());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m260990K(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<x20.BrandResultsListingCarsAdQuery.Data> r18, @org.jetbrains.annotations.NotNull final cd2.C7976x0 r19, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r20, final java.lang.String r21, int r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82639x0.m260990K(uz2.d, cd2.x0, kotlin.jvm.functions.Function1, java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K0 */
    public static final void m260991K0(@NotNull AbstractC37958f action, @NotNull InterfaceC7898f1 srpViewModel, @NotNull Function1<? super AbstractC7918j1, Unit> interaction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (action instanceof AbstractC37958f.AdImpressionCallback) {
            ClientSideAnalytics clientSideAnalytics = ((AbstractC37958f.AdImpressionCallback) action).getClientSideAnalytics();
            if (clientSideAnalytics != null) {
                srpViewModel.mo32442f2(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue());
                return;
            }
            return;
        }
        if (action instanceof AbstractC37958f.BeaconCallback) {
            interaction.invoke(new AbstractC7918j1.r0(((AbstractC37958f.BeaconCallback) action).getUrl()));
            return;
        }
        if (action instanceof AbstractC37958f.GamBeaconCallback) {
            for (String str : ((AbstractC37958f.GamBeaconCallback) action).m113779a()) {
                if (!srpViewModel.mo32437H().contains(str)) {
                    interaction.invoke(new AbstractC7918j1.r0(str));
                    srpViewModel.mo32437H().add(str);
                }
            }
        }
    }

    /* renamed from: L */
    public static final Unit m260992L(AbstractC76863d abstractC76863d, C7976x0 c7976x0, Function1 function1, String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m260990K(abstractC76863d, c7976x0, function1, str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final void m260993L0(@NotNull InterfaceC53426d3<? extends AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data>> state, @NotNull InterfaceC7898f1 srpViewModel) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> value = state.getValue();
        if (value instanceof AbstractC76863d.Loading) {
            srpViewModel.mo32441c1(EnumC82592a.f340906e);
            return;
        }
        if (value instanceof AbstractC76863d.Success) {
            srpViewModel.mo32441c1(EnumC82592a.f340907f);
            srpViewModel.mo32436G1().setValue(state.getValue());
        } else {
            if (!(value instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            srpViewModel.mo32441c1(EnumC82592a.f340907f);
        }
    }

    /* renamed from: M */
    public static final Unit m260994M(boolean z14) {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0140  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m260995N(androidx.compose.p019ui.Modifier r28, final z20.BrandResultsListingCarsAdFragment r29, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r30, boolean r31, final int r32, @org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82639x0.m260995N(androidx.compose.ui.Modifier, z20.x, kotlin.jvm.functions.Function1, boolean, int, cd2.f1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m260996O(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m260997P(BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment, InterfaceC7898f1 interfaceC7898f1, BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment2, int i14, Function1 function1) {
        BrandResultsListingCarsAdFragment.Action action;
        BrandResultsListingCarsAdFragment.Analytics analytics;
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;
        List<String> listM120889b = null;
        function1.invoke(C82600e.m260915f(new SponsoredContentAdData(Integer.valueOf(i14), brandResultsListingCarsAdFragment.getHeading(), null, null, interfaceC7898f1.getTraceIdsMap().get(brandResultsListingCarsAdFragment2), m260973B0(brandResultsListingCarsAdFragment), EnumC62979e.f251230d, 12, null)));
        cm3 cm3Var = cm3.f189269i;
        BrandResultsListingCarsAdFragment.ClickAction clickAction = brandResultsListingCarsAdFragment.getClickAction();
        C82600e.m260912c(cm3Var, function1, clickAction != null ? clickAction.getSponsoredContentClickAction() : null, null, 8, null);
        BrandResultsListingCarsAdFragment.CallToAction callToAction = brandResultsListingCarsAdFragment.getCallToAction();
        if (callToAction != null && (action = callToAction.getAction()) != null && (analytics = action.getAnalytics()) != null && (clientSideIncludeURLsAnalytics = analytics.getClientSideIncludeURLsAnalytics()) != null) {
            listM120889b = clientSideIncludeURLsAnalytics.m120889b();
        }
        function1.invoke(new AbstractC7918j1.p(new SponsoredContentAdData(null, null, null, listM120889b, null, null, null, 119, null)));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m260998Q(BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment, Function1 function1, InterfaceC74590v interfaceC74590v) {
        SponsoredContentBeacon sponsoredContentBeacon;
        List<String> listM272005a;
        BrandResultsListingCarsAdFragment.Beacons beacons = brandResultsListingCarsAdFragment.getBeacons();
        if (beacons != null && (sponsoredContentBeacon = beacons.getSponsoredContentBeacon()) != null && (listM272005a = sponsoredContentBeacon.m272005a()) != null) {
            function1.invoke(new AbstractC7918j1.p(new SponsoredContentAdData(null, null, null, listM272005a, null, null, null, 119, null)));
        }
        C68042r.m213549l(interfaceC74590v, brandResultsListingCarsAdFragment.getImpressionAnalytics().getClientSideIncludeURLsAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m260999R(Modifier modifier, BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment, Function1 function1, boolean z14, int i14, InterfaceC7898f1 interfaceC7898f1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m260995N(modifier, brandResultsListingCarsAdFragment, function1, z14, i14, interfaceC7898f1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011c  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261000S(@org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r17, final int r18, androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82639x0.m261000S(cd2.f1, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final void m261001T(InterfaceC7898f1 interfaceC7898f1, Function1<? super String, Unit> function1, String str) {
        if (interfaceC7898f1.mo32437H().contains(str)) {
            return;
        }
        function1.invoke(str);
        interfaceC7898f1.mo32437H().add(str);
    }

    /* renamed from: U */
    public static final Unit m261002U(String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m261003V(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m261004W(BrandResultListing brandResultListing, Function1 function1, InterfaceC7898f1 interfaceC7898f1, int i14) {
        String value = brandResultListing.getLink().getResource().getUri().getValue();
        List<String> listM120889b = brandResultListing.getLink().getAnalytics().getClientSideIncludeURLsAnalytics().m120889b();
        if (listM120889b == null) {
            listM120889b = C41063f.m123527n();
        }
        List<String> list = listM120889b;
        String strI1 = StringsKt.m130330i1(value, "adurl=", null, 2, null);
        C82600e.m260912c(cm3.f189272l, function1, null, new SponsoredContentAdData(Integer.valueOf(i14), brandResultListing.getHeading(), value, list, interfaceC7898f1.getTraceIdsMap().get(brandResultListing), strI1, EnumC62979e.f251230d), 4, null);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m261005X(BrandResultListing brandResultListing, InterfaceC7898f1 interfaceC7898f1, Function1 function1) {
        SponsoredContentBeacon sponsoredContentBeacon;
        String viewabilityBeacon;
        BrandResultListing.Beacons beacons = brandResultListing.getBeacons();
        if (beacons != null && (sponsoredContentBeacon = beacons.getSponsoredContentBeacon()) != null && (viewabilityBeacon = sponsoredContentBeacon.getViewabilityBeacon()) != null) {
            m261001T(interfaceC7898f1, function1, viewabilityBeacon);
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m261006Y(InterfaceC7898f1 interfaceC7898f1, int i14, Modifier modifier, Function1 function1, Function1 function12, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261000S(interfaceC7898f1, i14, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m261007Z(InterfaceC7898f1 interfaceC7898f1, int i14, Modifier modifier, Function1 function1, Function1 function12, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261000S(interfaceC7898f1, i14, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0120  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261009a0(@org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r26, final int r27, androidx.compose.p019ui.Modifier r28, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r29, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82639x0.m261009a0(cd2.f1, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m261011b0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m261013c0(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m261015d0(ClientSideAnalytics clientSideAnalytics, SponsoredContentImageGallery sponsoredContentImageGallery, Function1 function1, InterfaceC7898f1 interfaceC7898f1, int i14, InterfaceC74590v interfaceC74590v) {
        int i15;
        SponsoredContentImageGallery.Analytics analytics;
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;
        SponsoredContentImageGallery.Resource resource;
        Uri uri;
        if (clientSideAnalytics != null) {
            String referrerId = clientSideAnalytics.getReferrerId();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(referrerId);
            sb4.append(":");
            i15 = i14;
            sb4.append(i15);
            InterfaceC74590v.a.m234672f(interfaceC74590v, sb4.toString(), clientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        } else {
            i15 = i14;
        }
        SponsoredContentImageGallery.Link link = sponsoredContentImageGallery.getLink();
        List<String> listM120889b = null;
        String value = (link == null || (resource = link.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        String strI1 = value != null ? StringsKt.m130330i1(value, "adurl=", null, 2, null) : null;
        cm3 cm3Var = cm3.f189274n;
        String heading = sponsoredContentImageGallery.getHeading();
        SponsoredContentImageGallery.Link link2 = sponsoredContentImageGallery.getLink();
        if (link2 != null && (analytics = link2.getAnalytics()) != null && (clientSideIncludeURLsAnalytics = analytics.getClientSideIncludeURLsAnalytics()) != null) {
            listM120889b = clientSideIncludeURLsAnalytics.m120889b();
        }
        C82600e.m260912c(cm3Var, function1, null, new SponsoredContentAdData(Integer.valueOf(i15), heading, value, listM120889b, interfaceC7898f1.getTraceIdsMap().get(sponsoredContentImageGallery), strI1, EnumC62979e.f251231e), 4, null);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m261017e0(SponsoredContentImageGallery sponsoredContentImageGallery, InterfaceC74590v interfaceC74590v, int i14, InterfaceC7898f1 interfaceC7898f1, Function2 function2) {
        String viewabilityBeacon;
        ClientSideAnalytics clientSideAnalytics;
        SponsoredContentImageGallery.ImpressionAnalytics impressionAnalytics = sponsoredContentImageGallery.getImpressionAnalytics();
        if (impressionAnalytics != null && (clientSideAnalytics = impressionAnalytics.getClientSideAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId() + ":" + i14, clientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue(), null, 8, null);
        }
        SponsoredContentImageGallery.Beacons beacons = sponsoredContentImageGallery.getBeacons();
        if (beacons != null && (viewabilityBeacon = beacons.getViewabilityBeacon()) != null && !interfaceC7898f1.mo32437H().contains(viewabilityBeacon)) {
            function2.invoke(sponsoredContentImageGallery.getHeading(), viewabilityBeacon);
            interfaceC7898f1.mo32437H().add(viewabilityBeacon);
        }
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m261019f0(InterfaceC7898f1 interfaceC7898f1, int i14, Modifier modifier, Function2 function2, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261009a0(interfaceC7898f1, i14, modifier, function2, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m261021g0(InterfaceC7898f1 interfaceC7898f1, int i14, Modifier modifier, Function2 function2, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261009a0(interfaceC7898f1, i14, modifier, function2, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261023h0(@org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r32, androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r34, final int r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82639x0.m261023h0(cd2.f1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i0 */
    public static final Unit m261025i0(Function1 function1, InterfaceC7898f1 interfaceC7898f1, int i14, InterfaceC74590v interfaceC74590v, AbstractC7318s discoveryInteraction) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        m260987I0(discoveryInteraction, function1, interfaceC7898f1, i14, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m261027j0(InterfaceC7898f1 interfaceC7898f1, Function1 function1, AbstractC37958f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m260991K0(action, interfaceC7898f1, function1);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m261029k0(InterfaceC7898f1 interfaceC7898f1, Modifier modifier, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261023h0(interfaceC7898f1, modifier, function1, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m261031l0(InterfaceC7898f1 interfaceC7898f1, Modifier modifier, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m261023h0(interfaceC7898f1, modifier, function1, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0123  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261033m0(kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<? extends java.lang.Object>> r30, @org.jetbrains.annotations.NotNull final cd2.SponsoredContentLodgingData r31, final md0.PrimaryProductShoppingCriteriaInput r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, boolean r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82639x0.m261033m0(n0.d3, cd2.g3, md0.jw2, kotlin.jvm.functions.Function1, cd2.f1, kotlin.jvm.functions.Function2, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n0 */
    public static final Unit m261035n0() {
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m261037o0(InterfaceC7898f1 interfaceC7898f1, Function1 function1, AbstractC37958f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m260991K0(action, interfaceC7898f1, function1);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m261039p0(InterfaceC53426d3 interfaceC53426d3, SponsoredContentLodgingData sponsoredContentLodgingData, PrimaryProductShoppingCriteriaInput primaryProductShoppingCriteriaInput, Function1 function1, InterfaceC7898f1 interfaceC7898f1, Function2 function2, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261033m0(interfaceC53426d3, sponsoredContentLodgingData, primaryProductShoppingCriteriaInput, function1, interfaceC7898f1, function2, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final void m261041q0(@NotNull final ContextInput contextInput, @NotNull final C7976x0 srpViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        SponsoredContentCarouselLodgingData sponsoredPropertiesCarouselData;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2057911923);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(contextInput) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(srpViewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2057911923, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.PreLoadSponsoredContent (SponsoredContentPrefetch.kt:944)");
            }
            interfaceC3048aMo12172C.mo12271u(404444881);
            if (srpViewModel.mo32436G1().getValue() == null && (sponsoredPropertiesCarouselData = srpViewModel.getSponsoredPropertiesCarouselData()) != null) {
                m261059z0(contextInput, sponsoredPropertiesCarouselData, srpViewModel, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 3) & 896));
            }
            interfaceC3048aMo12172C.mo12262r();
            if (srpViewModel.getIsCarsUniversalBrlVariantEnabled() && srpViewModel.getMesoCarsLazyLoadExperiment().isControl()) {
                SnapshotStateMap<String, BrandResultsListingCarsAdFragment> snapshotStateMapMo32447p0 = srpViewModel.mo32447p0();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, BrandResultsListingCarsAdFragment> entry : snapshotStateMapMo32447p0.entrySet()) {
                    if (entry.getValue() == null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                final ArrayList arrayList = new ArrayList();
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    SponsoredContentLodgingData sponsoredContentLodgingData = srpViewModel.m32842S3().get((String) ((Map.Entry) it.next()).getKey());
                    if (sponsoredContentLodgingData != null) {
                        arrayList.add(sponsoredContentLodgingData);
                    }
                }
                interfaceC3048aMo12172C.mo12271u(404464661);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(arrayList) | interfaceC3048aMo12172C.mo12203Q(contextInput);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xe2.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C82639x0.m261043r0(arrayList, contextInput, srpViewModel, (InterfaceC2252x) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2080b.m7739a(null, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xe2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82639x0.m261047t0(contextInput, srpViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r0 */
    public static final Unit m261043r0(List list, ContextInput contextInput, C7976x0 c7976x0, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.mo7967j(list.size(), new d(new Function1() { // from class: xe2.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C82639x0.m261045s0((SponsoredContentLodgingData) obj);
            }
        }, list), new e(c.f341188d, list), C76975c.m241306c(-632812321, true, new f(list, contextInput, c7976x0)));
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Object m261045s0(SponsoredContentLodgingData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.hashCode());
    }

    /* renamed from: t0 */
    public static final Unit m261047t0(ContextInput contextInput, C7976x0 c7976x0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m261041q0(contextInput, c7976x0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261049u0(@org.jetbrains.annotations.NotNull final cd2.InterfaceC7898f1 r32, androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82639x0.m261049u0(cd2.f1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v0 */
    public static final InterfaceC3324l0 m261051v0(float f14, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(c42753b.getValue(), 0, C42753b.m134727l(c42753b.getValue()) + layout.mo6757S0(f14), 0, 0, 13, null));
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: xe2.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C82639x0.m261053w0(abstractC3298c1Mo14089Y0, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: w0 */
    public static final Unit m261053w0(AbstractC3298c1 abstractC3298c1, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m261055x0(InterfaceC7898f1 interfaceC7898f1, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261049u0(interfaceC7898f1, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m261057y0(InterfaceC7898f1 interfaceC7898f1, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261049u0(interfaceC7898f1, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final void m261059z0(@NotNull ContextInput contextInput, @NotNull final SponsoredContentCarouselLodgingData data, @NotNull final InterfaceC7898f1 srpViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b;
        final ContextInput contextInput2;
        InterfaceC3048a interfaceC3048a2;
        SponsoredContentPlacement.DateEnd dateEnd;
        SponsoredContentDate sponsoredContentDate;
        SponsoredContentPlacement.DateStart dateStart;
        SponsoredContentDate sponsoredContentDate2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2127591924);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contextInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(srpViewModel) : interfaceC3048aMo12172C.mo12203Q(srpViewModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            contextInput2 = contextInput;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2127591924, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.TravelAdsCarouselType (SponsoredContentPrefetch.kt:156)");
            }
            SelectedValueInput selectedValueInput = new SelectedValueInput("minCarouselAds", Constants.PROMOTION_ID);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = data.getPropertySearchCriteriaInput().m161537d().m146515a();
            if (shoppingSearchCriteriaInputM146515a != null) {
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a2 = data.getPropertySearchCriteriaInput().m161537d().m146515a();
                List<SelectedValueInput> listM146515a = (shoppingSearchCriteriaInputM146515a2 == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a2.m150482g()) == null) ? null : abstractC46506w0M150482g.m146515a();
                if (listM146515a == null) {
                    listM146515a = C41063f.m123527n();
                }
                shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInputM146515a, null, null, null, null, companion.m146518b(CollectionsKt.m123320W0(listM146515a, selectedValueInput)), 15, null);
            } else {
                shoppingSearchCriteriaInputM150476b = null;
            }
            AbstractC46506w0.Present presentM146518b = companion.m146518b(shoppingSearchCriteriaInputM150476b);
            AbstractC46506w0.Present presentM146518b2 = companion.m146518b(xx1.f206408l);
            String regionId = data.getRegionId();
            if (regionId == null) {
                regionId = "";
            }
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(new DiscoveryDestinationContextInput(companion.m146519c(data.m32451a()), null, companion.m146519c(new DiscoveryPlaceIdInput(regionId, null, 2, null)), 2, null));
            AbstractC46506w0.Present presentM146518b3 = companion.m146518b("HS");
            BrandResultListingLodgingAdTarget target = data.getSponsoredContentLodgingData().getTarget();
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c((target == null || (dateStart = target.getDateStart()) == null || (sponsoredContentDate2 = dateStart.getSponsoredContentDate()) == null) ? null : C7963u.m32781l(sponsoredContentDate2));
            BrandResultListingLodgingAdTarget target2 = data.getSponsoredContentLodgingData().getTarget();
            DiscoveryRecommendationsModuleQuery discoveryRecommendationsModuleQuery = new DiscoveryRecommendationsModuleQuery(nh0.f196373g, contextInput, C41062e.m123518e(si0.f200811g), ki0.f194350h, "-1", new DiscoveryRecommendationContextInput(abstractC46506w0M146519c, null, companion.m146519c(new DiscoveryLodgingContextInput(abstractC46506w0M146519c2, companion.m146519c((target2 == null || (dateEnd = target2.getDateEnd()) == null || (sponsoredContentDate = dateEnd.getSponsoredContentDate()) == null) ? null : C7963u.m32781l(sponsoredContentDate)), null, null, null, presentM146518b, 28, null)), null, null, presentM146518b2, presentM146518b3, null, 154, null), ti0.f201541r, companion.m146518b("lodging_srp:lodging_sponsored_properties"));
            contextInput2 = contextInput;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x(discoveryRecommendationsModuleQuery, null, false, false, interfaceC3048a2, 0, 14);
            interfaceC3048a2.mo12271u(-1991062844);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC0087nM209699x) | interfaceC3048a2.mo12203Q(discoveryRecommendationsModuleQuery);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(interfaceC0087nM209699x, discoveryRecommendationsModuleQuery, null);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(discoveryRecommendationsModuleQuery, (Function2) objMo12199O, interfaceC3048a2, 0);
            m260993L0(C77246a.m242495c(interfaceC0087nM209699x.getState(), null, null, null, interfaceC3048a2, 0, 7), srpViewModel);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xe2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82639x0.m260971A0(contextInput2, data, srpViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* compiled from: SponsoredContentPrefetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe2.x0$b */
    public static final class b implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final b f341187d = new b();

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m261060a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m261060a(boolean z14) {
        }
    }
}
