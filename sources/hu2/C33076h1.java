package hu2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gu2.AISearchData;
import gu2.C30706f;
import gu2.C30734t;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p60.TripUIExternalRecommendationSearchErrorButton;
import p60.TripsUIExternalRecommendationClearSearchButton;
import p60.TripsUIExternalRecommendationRefreshButton;
import p60.TripsUIExternalRecommendationsSearchResultsErrorResponse;
import p60.TripsUIItineraryExternalRecommendationItemAISearchButton;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import t50.TripsUISecondaryButton;
import t50.TripsUITertiaryButton;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: ExternalRecommendationError.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u001f\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0013\"\u0018\u0010\u0019\u001a\u00020\u000b*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001a*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001a*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c\"\u001a\u0010#\u001a\u0004\u0018\u00010 *\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u001a\u0010%\u001a\u0004\u0018\u00010\u001a*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001c\"\u001a\u0010)\u001a\u0004\u0018\u00010&*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lp60/a2;", "data", "Lkotlin/Function0;", "", "onRetry", "onClear", "Lkotlin/Function1;", "Lgu2/a;", "onAISearch", "k", "(Lp60/a2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lp60/d;", PhoneLaunchActivity.TAG, "(Lp60/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "Lk50/c;", "clickstreamAnalytics", Defaults.ABLY_VERSION_PARAM, "(Ltz2/v;Lk50/c;)V", "y", "x", "w", "q", "(Lp60/a2;)Lp60/d;", "errorButton", "Lt50/e4;", "r", "(Lp60/d;)Lt50/e4;", "refreshTripsUISecondaryButton", "p", "clearTripsUISecondaryButton", "Lt50/c4;", "s", "(Lp60/d;)Lt50/c4;", "searchTripsUIPrimaryButton", "t", "searchTripsUISecondaryButton", "Lt50/p4;", "u", "(Lp60/d;)Lt50/p4;", "searchTripsUITertiaryButton", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hu2.h1 */
/* loaded from: classes2.dex */
public final class C33076h1 {

    /* compiled from: ExternalRecommendationError.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationErrorKt$ExternalRecommendationError$1$1", m123675f = "ExternalRecommendationError.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hu2.h1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124665d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIExternalRecommendationsSearchResultsErrorResponse f124666e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f124667f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TripsUIExternalRecommendationsSearchResultsErrorResponse tripsUIExternalRecommendationsSearchResultsErrorResponse, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f124666e = tripsUIExternalRecommendationsSearchResultsErrorResponse;
            this.f124667f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f124666e, this.f124667f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics2;
            C23268a.m68194g();
            if (this.f124665d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C33076h1.m98135q(this.f124666e).getTripsUIExternalRecommendationClearSearchButton() != null) {
                TripsUIExternalRecommendationsSearchResultsErrorResponse tripsUIExternalRecommendationsSearchResultsErrorResponse = this.f124666e;
                InterfaceC74590v interfaceC74590v = this.f124667f;
                TripsUIExternalRecommendationsSearchResultsErrorResponse.ClickstreamAnalytics clickstreamAnalytics = tripsUIExternalRecommendationsSearchResultsErrorResponse.getClickstreamAnalytics();
                if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics2 = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
                    C33076h1.m98142x(interfaceC74590v, tripsUIClickstreamAnalytics2);
                }
            }
            if (C33076h1.m98135q(this.f124666e).getTripsUIExternalRecommendationRefreshButton() != null) {
                TripsUIExternalRecommendationsSearchResultsErrorResponse tripsUIExternalRecommendationsSearchResultsErrorResponse2 = this.f124666e;
                InterfaceC74590v interfaceC74590v2 = this.f124667f;
                TripsUIExternalRecommendationsSearchResultsErrorResponse.ClickstreamAnalytics clickstreamAnalytics2 = tripsUIExternalRecommendationsSearchResultsErrorResponse2.getClickstreamAnalytics();
                if (clickstreamAnalytics2 != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics2.getTripsUIClickstreamAnalytics()) != null) {
                    C33076h1.m98141w(interfaceC74590v2, tripsUIClickstreamAnalytics);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m98124f(@NotNull final TripUIExternalRecommendationSearchErrorButton data, @NotNull final Function0<Unit> onRetry, @NotNull final Function0<Unit> onClear, @NotNull final Function1<? super AISearchData, Unit> onAISearch, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Intrinsics.checkNotNullParameter(onClear, "onClear");
        Intrinsics.checkNotNullParameter(onAISearch, "onAISearch");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1221278488);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRetry) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClear) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAISearch) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1221278488, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ErrorViewButton (ExternalRecommendationError.kt:96)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (data.getTripsUIExternalRecommendationRefreshButton() != null) {
                interfaceC3048aMo12172C.mo12271u(-573688278);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Refresh Button");
                TripsUISecondaryButton tripsUISecondaryButtonM98136r = m98136r(data);
                interfaceC3048aMo12172C.mo12271u(1644072552);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hu2.d1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33076h1.m98128j(onRetry, data, interfaceC74590vM234673a, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C30734t.m91702f(modifierM15206a, null, tripsUISecondaryButtonM98136r, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 3126, 48);
                interfaceC3048aMo12172C.mo12262r();
            } else if (data.getTripsUIExternalRecommendationClearSearchButton() != null) {
                interfaceC3048aMo12172C.mo12271u(-572891795);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "Clear Button");
                TripsUISecondaryButton tripsUISecondaryButtonM98134p = m98134p(data);
                interfaceC3048aMo12172C.mo12271u(1644098121);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: hu2.e1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33076h1.m98125g(onClear, data, interfaceC74590vM234673a, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C30734t.m91702f(modifierM15206a2, null, tripsUISecondaryButtonM98134p, null, null, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 3126, 48);
                interfaceC3048aMo12172C.mo12262r();
            } else if (data.getTripsUIItineraryExternalRecommendationItemAISearchButton() != null) {
                interfaceC3048aMo12172C.mo12271u(-572084741);
                Modifier modifierM15206a3 = C3519q2.m15206a(Modifier.INSTANCE, "AI Search Button");
                TripsUIPrimaryButton tripsUIPrimaryButtonM98137s = m98137s(data);
                TripsUISecondaryButton tripsUISecondaryButtonM98138t = m98138t(data);
                TripsUITertiaryButton tripsUITertiaryButtonM98139u = m98139u(data);
                interfaceC3048aMo12172C.mo12271u(1644126015);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 7168) == 2048);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: hu2.f1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33076h1.m98126h(onAISearch, data, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C30734t.m91702f(modifierM15206a3, tripsUIPrimaryButtonM98137s, tripsUISecondaryButtonM98138t, tripsUITertiaryButtonM98139u, null, null, (Function1) objMo12199O3, interfaceC3048aMo12172C, 6, 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-571239836);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33076h1.m98127i(data, onRetry, onClear, onAISearch, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m98125g(Function0 function0, TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIButton tripsUIButton;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        function0.invoke();
        TripsUISecondaryButton tripsUISecondaryButtonM98134p = m98134p(tripUIExternalRecommendationSearchErrorButton);
        if (tripsUISecondaryButtonM98134p != null && (tripsUIButton = tripsUISecondaryButtonM98134p.getTripsUIButton()) != null && (clickstreamAnalytics = tripsUIButton.getClickstreamAnalytics()) != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m98140v(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m98126h(Function1 function1, TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        function1.invoke(new AISearchData(C41063f.m123527n(), tripUIExternalRecommendationSearchErrorButton.getTripsUIItineraryExternalRecommendationItemAISearchButton().getAction().getTripsUIExternalRecommendationAISearchSheet().getPrimer().getTripsUIRestaurantAISearchPrimer().getTripId()));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m98127i(TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton, Function0 function0, Function0 function02, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98124f(tripUIExternalRecommendationSearchErrorButton, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m98128j(Function0 function0, TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIButton tripsUIButton;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        function0.invoke();
        TripsUISecondaryButton tripsUISecondaryButtonM98136r = m98136r(tripUIExternalRecommendationSearchErrorButton);
        if (tripsUISecondaryButtonM98136r != null && (tripsUIButton = tripsUISecondaryButtonM98136r.getTripsUIButton()) != null && (clickstreamAnalytics = tripsUIButton.getClickstreamAnalytics()) != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m98143y(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m98129k(@NotNull final TripsUIExternalRecommendationsSearchResultsErrorResponse data, @NotNull final Function0<Unit> onRetry, @NotNull final Function0<Unit> onClear, @NotNull final Function1<? super AISearchData, Unit> onAISearch, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Intrinsics.checkNotNullParameter(onClear, "onClear");
        Intrinsics.checkNotNullParameter(onAISearch, "onAISearch");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(504333188);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRetry) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClear) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAISearch) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(504333188, i16, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationError (ExternalRecommendationError.kt:38)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(635039961);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(data, (Function2) objMo12199O, interfaceC3048aMo12172C, i16 & 14);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c interfaceC3070cM12802e = companion.m12802e();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(C1998d1.m7348k(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null), c18518c.m48287W4(interfaceC3048aMo12172C, i17)), "External Recommendation Search Error View");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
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
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18400a1.m45685a(C3519q2.m15206a(companion2, "Heading"), new EGDSTypographyAttributes(data.getPrimary(), null, false, null, null, 0, 62, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.g.f208222k << 6), 0);
            List<String> listM186074e = data.m186074e();
            interfaceC3048aMo12172C.mo12271u(-450300464);
            if (listM186074e != null) {
                Iterator<T> it = listM186074e.iterator();
                while (it.hasNext()) {
                    C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "Description"), new EGDSTypographyAttributes((String) it.next(), null, false, null, null, C33519j.INSTANCE.m99525a(), 30, null), AbstractC52077e.s.f208330b, interfaceC3048aMo12172C, (AbstractC52077e.s.f208339k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            m98124f(m98135q(data), onRetry, onClear, onAISearch, interfaceC3048aMo12172C, i16 & 8176);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33076h1.m98130l(data, onRetry, onClear, onAISearch, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m98130l(TripsUIExternalRecommendationsSearchResultsErrorResponse tripsUIExternalRecommendationsSearchResultsErrorResponse, Function0 function0, Function0 function02, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98129k(tripsUIExternalRecommendationsSearchResultsErrorResponse, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final TripsUISecondaryButton m98134p(TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton) {
        TripsUIExternalRecommendationClearSearchButton.Button button;
        TripsUIExternalRecommendationClearSearchButton tripsUIExternalRecommendationClearSearchButton = tripUIExternalRecommendationSearchErrorButton.getTripsUIExternalRecommendationClearSearchButton();
        if (tripsUIExternalRecommendationClearSearchButton == null || (button = tripsUIExternalRecommendationClearSearchButton.getButton()) == null) {
            return null;
        }
        return button.getTripsUISecondaryButton();
    }

    /* renamed from: q */
    public static final TripUIExternalRecommendationSearchErrorButton m98135q(TripsUIExternalRecommendationsSearchResultsErrorResponse tripsUIExternalRecommendationsSearchResultsErrorResponse) {
        return tripsUIExternalRecommendationsSearchResultsErrorResponse.getButton().getTripUIExternalRecommendationSearchErrorButton();
    }

    /* renamed from: r */
    public static final TripsUISecondaryButton m98136r(TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton) {
        TripsUIExternalRecommendationRefreshButton.Button button;
        TripsUIExternalRecommendationRefreshButton tripsUIExternalRecommendationRefreshButton = tripUIExternalRecommendationSearchErrorButton.getTripsUIExternalRecommendationRefreshButton();
        if (tripsUIExternalRecommendationRefreshButton == null || (button = tripsUIExternalRecommendationRefreshButton.getButton()) == null) {
            return null;
        }
        return button.getTripsUISecondaryButton();
    }

    /* renamed from: s */
    public static final TripsUIPrimaryButton m98137s(TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton) {
        TripsUIItineraryExternalRecommendationItemAISearchButton.Button button;
        TripsUIItineraryExternalRecommendationItemAISearchButton tripsUIItineraryExternalRecommendationItemAISearchButton = tripUIExternalRecommendationSearchErrorButton.getTripsUIItineraryExternalRecommendationItemAISearchButton();
        if (tripsUIItineraryExternalRecommendationItemAISearchButton == null || (button = tripsUIItineraryExternalRecommendationItemAISearchButton.getButton()) == null) {
            return null;
        }
        return button.getTripsUIPrimaryButton();
    }

    /* renamed from: t */
    public static final TripsUISecondaryButton m98138t(TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton) {
        TripsUIItineraryExternalRecommendationItemAISearchButton.Button button;
        TripsUIItineraryExternalRecommendationItemAISearchButton tripsUIItineraryExternalRecommendationItemAISearchButton = tripUIExternalRecommendationSearchErrorButton.getTripsUIItineraryExternalRecommendationItemAISearchButton();
        if (tripsUIItineraryExternalRecommendationItemAISearchButton == null || (button = tripsUIItineraryExternalRecommendationItemAISearchButton.getButton()) == null) {
            return null;
        }
        return button.getTripsUISecondaryButton();
    }

    /* renamed from: u */
    public static final TripsUITertiaryButton m98139u(TripUIExternalRecommendationSearchErrorButton tripUIExternalRecommendationSearchErrorButton) {
        TripsUIItineraryExternalRecommendationItemAISearchButton.Button button;
        TripsUIItineraryExternalRecommendationItemAISearchButton tripsUIItineraryExternalRecommendationItemAISearchButton = tripUIExternalRecommendationSearchErrorButton.getTripsUIItineraryExternalRecommendationItemAISearchButton();
        if (tripsUIItineraryExternalRecommendationItemAISearchButton == null || (button = tripsUIItineraryExternalRecommendationItemAISearchButton.getButton()) == null) {
            return null;
        }
        return button.getTripsUITertiaryButton();
    }

    /* renamed from: v */
    public static final void m98140v(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91651d(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: w */
    public static final void m98141w(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91653f(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: x */
    public static final void m98142x(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91656i(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: y */
    public static final void m98143y(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91658k(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }
}
