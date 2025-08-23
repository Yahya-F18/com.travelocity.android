package w62;

import a72.C0323g;
import a72.PropertyTypesGridConfiguration;
import android.content.Context;
import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b72.EnumC6126a;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import d72.PropertyTypeAction;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.q33;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p396l2.C42759h;
import p469o9.C57178i;
import p658v0.C76975c;
import s72.C68042r;
import tz2.InterfaceC74590v;
import us.HomeCard;
import us.PropertyTypesFiltersSection;
import w62.AbstractC78922j;
import w62.C78934v;
import x62.C81738k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import y62.C84903i;
import yt.PropertyTypesOffersQuery;

/* compiled from: NextClickExperienceScreen.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a[\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0099\u0001\u0010(\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010*\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lyt/b$e;", "state", "Lw62/i;", "nextClickExpConfiguration", "Lkotlin/Function1;", "Lw62/j;", "", "onAction", "l", "(Lyt/b$e;Lw62/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "numberOfPages", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Landroidx/compose/foundation/pager/PagerState;", "pager", "Lus/l1;", "section", "configuration", "Lkotlin/Function0;", "pageContent", "s", "(IILandroidx/compose/foundation/pager/PagerState;Lus/l1;Lw62/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lmd0/q33;", "variant", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "contentBottomPaddingSmall", "contentBottomPaddingBig", "contentTopPaddingBelowIndicators", "contentVerticalPagingPadding", "indicatorsTopPaddingBelowStatusBar", "indicatorHeight", "spaceBetweenIndicator", "indicatorCorner", "Landroidx/compose/ui/graphics/Color;", "indicatorBackgroundColor", "indicatorProgressColor", "gridItemsPadding", "", "sliderDuration", "y", "(Lmd0/q33;FFFFFFFFFJJFJLandroidx/compose/runtime/a;III)Lw62/i;", "z", "(Lyt/b$e;)I", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w62.v */
/* loaded from: classes19.dex */
public final class C78934v {

    /* compiled from: NextClickExperienceScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.NextClickExperienceScreenKt$NextClickExperienceScreen$2$1", m123675f = "NextClickExperienceScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w62.v$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323917d;

        /* renamed from: e */
        public final /* synthetic */ PropertyTypesOffersQuery.PropertyTypesOffers f323918e;

        /* renamed from: f */
        public final /* synthetic */ Context f323919f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC29139e f323920g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PropertyTypesOffersQuery.PropertyTypesOffers eVar, Context context, InterfaceC29139e interfaceC29139e, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f323918e = eVar;
            this.f323919f = context;
            this.f323920g = interfaceC29139e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f323918e, this.f323919f, this.f323920g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f323917d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<PropertyTypesOffersQuery.Offer> listM270344a = this.f323918e.m270344a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM270344a, 10));
            Iterator<T> it = listM270344a.iterator();
            while (it.hasNext()) {
                arrayList.add(((PropertyTypesOffersQuery.Offer) it.next()).getHomeCard().m239156h().get(0).getImage().m120543g());
            }
            Context context = this.f323919f;
            InterfaceC29139e interfaceC29139e = this.f323920g;
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C57178i c57178iM178252a = new C57178i.a(context).m178255d((String) it4.next()).m178252a();
                if (interfaceC29139e == null || interfaceC29139e.mo86755b(c57178iM178252a) == null) {
                    C29135a.m86713a(context).mo86755b(c57178iM178252a);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NextClickExperienceScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w62.v$b */
    public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f323921d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f323922e;

        /* renamed from: f */
        public final /* synthetic */ PropertyTypesOffersQuery.PropertyTypesOffers f323923f;

        /* renamed from: g */
        public final /* synthetic */ NextClickExpConfiguration f323924g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC78922j, Unit> f323925h;

        /* renamed from: i */
        public final /* synthetic */ List<InterfaceC53449i1<Boolean>> f323926i;

        /* compiled from: NextClickExperienceScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: w62.v$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyTypesOffersQuery.PropertyTypesOffers f323927d;

            /* renamed from: e */
            public final /* synthetic */ int f323928e;

            /* renamed from: f */
            public final /* synthetic */ NextClickExpConfiguration f323929f;

            /* renamed from: g */
            public final /* synthetic */ List<InterfaceC53449i1<Boolean>> f323930g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC78922j, Unit> f323931h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(PropertyTypesOffersQuery.PropertyTypesOffers eVar, int i14, NextClickExpConfiguration nextClickExpConfiguration, List<? extends InterfaceC53449i1<Boolean>> list, Function1<? super AbstractC78922j, Unit> function1) {
                this.f323927d = eVar;
                this.f323928e = i14;
                this.f323929f = nextClickExpConfiguration;
                this.f323930g = list;
                this.f323931h = function1;
            }

            /* renamed from: k */
            public static final Unit m247814k(Function1 function1, String url, ClientSideAnalytics clientSideAnalytics) {
                Intrinsics.checkNotNullParameter(url, "url");
                function1.invoke(new AbstractC78922j.PropertyDetails(url, clientSideAnalytics));
                return Unit.f159932a;
            }

            /* renamed from: m */
            public static final Unit m247815m(Function1 function1, String url, ClientSideAnalytics clientSideAnalytics) {
                Intrinsics.checkNotNullParameter(url, "url");
                function1.invoke(new AbstractC78922j.MoreProperties(url, clientSideAnalytics));
                return Unit.f159932a;
            }

            /* renamed from: n */
            public static final Unit m247816n(Function1 function1, ClientSideAnalytics clientSideAnalytics) {
                function1.invoke(new AbstractC78922j.Close(clientSideAnalytics));
                return Unit.f159932a;
            }

            /* renamed from: i */
            public final void m247817i(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-122142439, i14, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.NextClickExperienceScreen.<anonymous>.<anonymous>.<anonymous> (NextClickExperienceScreen.kt:122)");
                }
                HomeCard homeCardM270340a = this.f323927d.m270344a().get(this.f323928e).getHomeCard();
                InterfaceC2006f1 contentPadding = this.f323929f.getContentPadding();
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f323930g.get(this.f323928e);
                EnumC52075c textTheme = this.f323929f.getTextTheme();
                long slideDuration = this.f323929f.getSlideDuration();
                interfaceC3048a.mo12271u(286359288);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f323931h);
                final Function1<AbstractC78922j, Unit> function1 = this.f323931h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function2() { // from class: w62.w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78934v.b.a.m247814k(function1, (String) obj, (ClientSideAnalytics) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function2 function2 = (Function2) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(286365399);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f323931h);
                final Function1<AbstractC78922j, Unit> function12 = this.f323931h;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: w62.x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78934v.b.a.m247815m(function12, (String) obj, (ClientSideAnalytics) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function2 function22 = (Function2) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(286371012);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f323931h);
                final Function1<AbstractC78922j, Unit> function13 = this.f323931h;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: w62.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78934v.b.a.m247816n(function13, (ClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C81738k.m258837l(homeCardM270340a, contentPadding, textTheme, slideDuration, interfaceC53449i1, function2, function22, (Function1) objMo12199O3, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m247817i(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(int i14, PagerState pagerState, PropertyTypesOffersQuery.PropertyTypesOffers eVar, NextClickExpConfiguration nextClickExpConfiguration, Function1<? super AbstractC78922j, Unit> function1, List<? extends InterfaceC53449i1<Boolean>> list) {
            this.f323921d = i14;
            this.f323922e = pagerState;
            this.f323923f = eVar;
            this.f323924g = nextClickExpConfiguration;
            this.f323925h = function1;
            this.f323926i = list;
        }

        /* renamed from: a */
        public final void m247810a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1868122301, i16, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.NextClickExperienceScreen.<anonymous>.<anonymous> (NextClickExperienceScreen.kt:114)");
            }
            int i17 = i16;
            int i18 = this.f323921d;
            PagerState pagerState = this.f323922e;
            PropertyTypesOffersQuery.PropertyTypesFiltersSection dVarM270345b = this.f323923f.getPropertyTypesFiltersSection();
            PropertyTypesFiltersSection c76370l1M270342a = dVarM270345b != null ? dVarM270345b.getPropertyTypesFiltersSection() : null;
            NextClickExpConfiguration nextClickExpConfiguration = this.f323924g;
            Function1<AbstractC78922j, Unit> function1 = this.f323925h;
            C78934v.m247802s(i18, i14, pagerState, c76370l1M270342a, nextClickExpConfiguration, function1, C76975c.m241308e(-122142439, true, new a(this.f323923f, i14, nextClickExpConfiguration, this.f323926i, function1), interfaceC3048a, 54), interfaceC3048a, ((i17 << 3) & 112) | 1572864);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m247810a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NextClickExperienceScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w62.v$c */
    public static final class c implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f323932d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f323933e;

        /* renamed from: f */
        public final /* synthetic */ PropertyTypesOffersQuery.PropertyTypesOffers f323934f;

        /* renamed from: g */
        public final /* synthetic */ NextClickExpConfiguration f323935g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC78922j, Unit> f323936h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f323937i;

        /* compiled from: NextClickExperienceScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: w62.v$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyTypesOffersQuery.PropertyTypesOffers f323938d;

            /* renamed from: e */
            public final /* synthetic */ int f323939e;

            /* renamed from: f */
            public final /* synthetic */ NextClickExpConfiguration f323940f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC78922j, Unit> f323941g;

            /* renamed from: h */
            public final /* synthetic */ PagerState f323942h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f323943i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(PropertyTypesOffersQuery.PropertyTypesOffers eVar, int i14, NextClickExpConfiguration nextClickExpConfiguration, Function1<? super AbstractC78922j, Unit> function1, PagerState pagerState, InterfaceC74590v interfaceC74590v) {
                this.f323938d = eVar;
                this.f323939e = i14;
                this.f323940f = nextClickExpConfiguration;
                this.f323941g = function1;
                this.f323942h = pagerState;
                this.f323943i = interfaceC74590v;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: m */
            public static final Unit m247823m(Function1 function1, String url, ClientSideAnalytics clientSideAnalytics) {
                Intrinsics.checkNotNullParameter(url, "url");
                function1.invoke(new AbstractC78922j.PropertyDetails(url, clientSideAnalytics));
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: n */
            public static final Unit m247824n(Function1 function1, String url, ClientSideAnalytics clientSideAnalytics) {
                Intrinsics.checkNotNullParameter(url, "url");
                function1.invoke(new AbstractC78922j.MoreProperties(url, clientSideAnalytics));
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: r */
            public static final Unit m247825r(Function1 function1, ClientSideAnalytics clientSideAnalytics) {
                function1.invoke(new AbstractC78922j.Close(clientSideAnalytics));
                return Unit.f159932a;
            }

            /* renamed from: v */
            public static final Unit m247826v(PagerState pagerState, int i14, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
                if (pagerState.getCurrentPage() == i14) {
                    C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m247827k(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* renamed from: k */
            public final void m247827k(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1642742633, i14, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.NextClickExperienceScreen.<anonymous>.<anonymous>.<anonymous> (NextClickExperienceScreen.kt:158)");
                }
                HomeCard homeCardM270340a = this.f323938d.m270344a().get(this.f323939e).getHomeCard();
                EnumC52075c textTheme = this.f323940f.getTextTheme();
                InterfaceC2006f1 contentPadding = this.f323940f.getContentPadding();
                interfaceC3048a.mo12271u(286414328);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f323941g);
                final Function1<AbstractC78922j, Unit> function1 = this.f323941g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function2() { // from class: w62.z
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78934v.c.a.m247823m(function1, (String) obj, (ClientSideAnalytics) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function2 function2 = (Function2) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(286420439);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f323941g);
                final Function1<AbstractC78922j, Unit> function12 = this.f323941g;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: w62.a0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78934v.c.a.m247824n(function12, (String) obj, (ClientSideAnalytics) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function2 function22 = (Function2) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(286426052);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f323941g);
                final Function1<AbstractC78922j, Unit> function13 = this.f323941g;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: w62.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78934v.c.a.m247825r(function13, (ClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function1 function14 = (Function1) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(286431510);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f323942h) | interfaceC3048a.mo12283y(this.f323939e) | interfaceC3048a.mo12203Q(this.f323943i);
                final PagerState pagerState = this.f323942h;
                final int i15 = this.f323939e;
                final InterfaceC74590v interfaceC74590v = this.f323943i;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: w62.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78934v.c.a.m247826v(pagerState, i15, interfaceC74590v, (ClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C84903i.m267110l(homeCardM270340a, textTheme, contentPadding, function2, function22, function14, (Function1) objMo12199O4, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, PagerState pagerState, PropertyTypesOffersQuery.PropertyTypesOffers eVar, NextClickExpConfiguration nextClickExpConfiguration, Function1<? super AbstractC78922j, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.f323932d = i14;
            this.f323933e = pagerState;
            this.f323934f = eVar;
            this.f323935g = nextClickExpConfiguration;
            this.f323936h = function1;
            this.f323937i = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m247818a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(190237331, i16, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.NextClickExperienceScreen.<anonymous>.<anonymous> (NextClickExperienceScreen.kt:150)");
            }
            int i17 = i16;
            int i18 = this.f323932d;
            PagerState pagerState = this.f323933e;
            PropertyTypesOffersQuery.PropertyTypesFiltersSection dVarM270345b = this.f323934f.getPropertyTypesFiltersSection();
            PropertyTypesFiltersSection c76370l1M270342a = dVarM270345b != null ? dVarM270345b.getPropertyTypesFiltersSection() : null;
            NextClickExpConfiguration nextClickExpConfiguration = this.f323935g;
            Function1<AbstractC78922j, Unit> function1 = this.f323936h;
            C78934v.m247802s(i18, i14, pagerState, c76370l1M270342a, nextClickExpConfiguration, function1, C76975c.m241308e(1642742633, true, new a(this.f323934f, i14, nextClickExpConfiguration, function1, this.f323933e, this.f323937i), interfaceC3048a, 54), interfaceC3048a, ((i17 << 3) & 112) | 1572864);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m247818a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NextClickExperienceScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.NextClickExperienceScreenKt$NextClickPagerOrGrid$4$1$1", m123675f = "NextClickExperienceScreen.kt", m123676l = {216}, m123677m = "invokeSuspend")
    /* renamed from: w62.v$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323944d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f323945e;

        /* renamed from: f */
        public final /* synthetic */ NextClickExpConfiguration f323946f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagerState pagerState, NextClickExpConfiguration nextClickExpConfiguration, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f323945e = pagerState;
            this.f323946f = nextClickExpConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f323945e, this.f323946f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323944d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f323945e;
                int currentPage = pagerState.getCurrentPage() - 1;
                boolean animatePageChange = this.f323946f.getSliderConfiguration().getAnimatePageChange();
                this.f323944d = 1;
                if (C78920h.m247768v(pagerState, currentPage, animatePageChange, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247795l(@org.jetbrains.annotations.NotNull final yt.PropertyTypesOffersQuery.PropertyTypesOffers r32, @org.jetbrains.annotations.NotNull final w62.NextClickExpConfiguration r33, kotlin.jvm.functions.Function1<? super w62.AbstractC78922j, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w62.C78934v.m247795l(yt.b$e, w62.i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m247796m(AbstractC78922j it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m247797n() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m247800q(PropertyTypesOffersQuery.PropertyTypesOffers eVar, NextClickExpConfiguration nextClickExpConfiguration, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247795l(eVar, nextClickExpConfiguration, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m247801r(PropertyTypesOffersQuery.PropertyTypesOffers eVar, NextClickExpConfiguration nextClickExpConfiguration, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247795l(eVar, nextClickExpConfiguration, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m247802s(final int i14, final int i15, @NotNull final PagerState pager, final PropertyTypesFiltersSection c76370l1, @NotNull final NextClickExpConfiguration configuration, @NotNull final Function1<? super AbstractC78922j, Unit> onAction, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> pageContent, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(pager, "pager");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(pageContent, "pageContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-710423775);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(pager) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(c76370l1) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(configuration) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 131072 : 65536;
        }
        if ((1572864 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(pageContent) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i17) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-710423775, i17, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.NextClickPagerOrGrid (NextClickExperienceScreen.kt:193)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 interfaceC84103o0M167644a = ((C53498u) objMo12199O).getCoroutineScope();
            if (c76370l1 == null || i15 != i14 - 1) {
                interfaceC3048aMo12172C.mo12271u(-128761391);
                pageContent.invoke(interfaceC3048aMo12172C, Integer.valueOf((i17 >> 18) & 14));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-129929130);
                PropertyTypesGridConfiguration propertyTypesGridConfigurationM914b = PropertyTypesGridConfiguration.m914b(configuration.getPropertyTypesGridConfiguration(), null, 0.0f, configuration.getPropertyTypesGridConfiguration().getShowBackButton() && i14 > 1, 0, 11, null);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "next_click_property_types_screen");
                interfaceC3048aMo12172C.mo12271u(-1805294171);
                int i18 = 458752 & i17;
                boolean z14 = i18 == 131072;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: w62.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78934v.m247803t(onAction, (ClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function1 function1 = (Function1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1805291466);
                boolean z15 = i18 == 131072;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function2() { // from class: w62.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78934v.m247804u(onAction, (String) obj, (ClientSideAnalytics) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function2 function2 = (Function2) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1805286337);
                boolean z16 = i18 == 131072;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: w62.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78934v.m247805v(onAction, (PropertyTypeAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function12 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1805280711);
                boolean zMo12203Q = ((i17 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0M167644a) | ((i17 & 896) == 256) | ((57344 & i17) == 16384);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function2() { // from class: w62.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78934v.m247806w(i14, interfaceC84103o0M167644a, pager, configuration, (String) obj, (ClientSideAnalytics) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C0323g.m897g(c76370l1, propertyTypesGridConfigurationM914b, modifierM15206a, function1, function2, function12, (Function2) objMo12199O5, interfaceC3048aMo12172C, ((i17 >> 9) & 14) | 384, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w62.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78934v.m247807x(i14, i15, pager, c76370l1, configuration, onAction, pageContent, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m247803t(Function1 function1, ClientSideAnalytics clientSideAnalytics) {
        function1.invoke(new AbstractC78922j.Close(clientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m247804u(Function1 function1, String url, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(new AbstractC78922j.MoreProperties(url, clientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m247805v(Function1 function1, PropertyTypeAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new AbstractC78922j.Theme(action.getUrl(), action.getAnalytics(), action.getType(), action.getView()));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m247806w(int i14, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, NextClickExpConfiguration nextClickExpConfiguration, String url, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (i14 > 1) {
            C84086k.m264625d(interfaceC84103o0, null, null, new d(pagerState, nextClickExpConfiguration, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m247807x(int i14, int i15, PagerState pagerState, PropertyTypesFiltersSection c76370l1, NextClickExpConfiguration nextClickExpConfiguration, Function1 function1, Function2 function2, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m247802s(i14, i15, pagerState, c76370l1, nextClickExpConfiguration, function1, function2, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: y */
    public static final NextClickExpConfiguration m247808y(@NotNull q33 variant, float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, long j14, long j15, float f27, long j16, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        float f28;
        float f29;
        float fM134762p;
        float f34;
        InterfaceC2006f1 interfaceC2006f1M7342e;
        boolean z14;
        long j17;
        boolean z15;
        EnumC6126a enumC6126a;
        InterfaceC2006f1 interfaceC2006f1;
        EnumC52075c enumC52075c;
        Intrinsics.checkNotNullParameter(variant, "variant");
        interfaceC3048a.mo12271u(-819608790);
        float fM48247R4 = (i16 & 2) != 0 ? C18518c.f60317a.m48247R4(interfaceC3048a, C18518c.f60318b) : f14;
        float fM48183J4 = (i16 & 4) != 0 ? C18518c.f60317a.m48183J4(interfaceC3048a, C18518c.f60318b) : f15;
        float fM48295X4 = (i16 & 8) != 0 ? C18518c.f60317a.m48295X4(interfaceC3048a, C18518c.f60318b) : f16;
        float fM48247R42 = (i16 & 16) != 0 ? C18518c.f60317a.m48247R4(interfaceC3048a, C18518c.f60318b) : f17;
        float fM48247R43 = (i16 & 32) != 0 ? C18518c.f60317a.m48247R4(interfaceC3048a, C18518c.f60318b) : f18;
        float fM48295X42 = (i16 & 64) != 0 ? C18518c.f60317a.m48295X4(interfaceC3048a, C18518c.f60318b) : f19;
        float fM134762p2 = (i16 & 128) != 0 ? C42759h.m134762p(6) : f24;
        float fM134762p3 = (i16 & 256) != 0 ? C42759h.m134762p(4) : f25;
        float fM48516z4 = (i16 & 512) != 0 ? C18518c.f60317a.m48516z4(interfaceC3048a, C18518c.f60318b) : f26;
        long jColor = (i16 & 1024) != 0 ? ColorKt.Color(4291354617L) : j14;
        long jColor2 = (i16 & 2048) != 0 ? ColorKt.Color(4279658723L) : j15;
        float fM48183J42 = (i16 & 4096) != 0 ? C18518c.f60317a.m48183J4(interfaceC3048a, C18518c.f60318b) : f27;
        long j18 = (i16 & Segment.SIZE) != 0 ? ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY : j16;
        if (C3049b.m12463J()) {
            f28 = fM48183J42;
            f29 = fM48183J4;
            C3049b.m12472S(-819608790, i14, i15, "com.eg.shareduicomponents.globalnav.nextclickexperience.nextClickScreenDefaultConfiguration (NextClickExperienceScreen.kt:245)");
        } else {
            f28 = fM48183J42;
            f29 = fM48183J4;
        }
        InterfaceC2064y1.Companion companion = InterfaceC2064y1.INSTANCE;
        float top = C1987a2.m7257f(C2007f2.m7416d(companion, interfaceC3048a, 6), interfaceC3048a, 0).getTop();
        float fM134762p4 = C42759h.m134762p(fM48295X42 + top);
        float fM134762p5 = C42759h.m134762p(C42759h.m134762p(fM134762p4 + fM134762p2) + fM48247R42);
        float bottom = C1987a2.m7257f(C2007f2.m7416d(companion, interfaceC3048a, 6), interfaceC3048a, 0).getBottom();
        if (bottom > C18518c.f60317a.m48247R4(interfaceC3048a, C18518c.f60318b)) {
            fM134762p = C42759h.m134762p(bottom + f29);
            f34 = fM48247R43;
        } else {
            fM134762p = C42759h.m134762p(bottom + fM48295X4);
            bottom = fM48247R43;
            f34 = bottom;
        }
        InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(fM48247R4, fM134762p5, fM48247R4, fM134762p);
        if (variant == q33.f198151g) {
            enumC52075c = EnumC52075c.f208141l;
            interfaceC2006f1M7342e = C1998d1.m7340c(0.0f, 0.0f, 3, null);
            InterfaceC2006f1 interfaceC2006f1M7341d2 = C1998d1.m7341d(fM48247R4, fM134762p5, fM48247R4, fM134762p);
            z15 = true;
            j17 = j18;
            z14 = false;
            enumC6126a = EnumC6126a.f32068e;
            interfaceC2006f1 = interfaceC2006f1M7341d2;
        } else {
            EnumC52075c enumC52075c2 = EnumC52075c.f208134e;
            interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, C42759h.m134762p(top + f34), 0.0f, bottom, 5, null);
            InterfaceC2006f1 interfaceC2006f1M7342e2 = C1998d1.m7342e(fM48247R4, 0.0f, fM48247R4, 0.0f, 10, null);
            z14 = true;
            j17 = j18;
            z15 = false;
            enumC6126a = EnumC6126a.f32067d;
            interfaceC2006f1 = interfaceC2006f1M7342e2;
            enumC52075c = enumC52075c2;
        }
        float f35 = fM48247R4;
        NextClickExpConfiguration nextClickExpConfiguration = new NextClickExpConfiguration(variant, fM134762p3, fM134762p2, fM48516z4, C1998d1.m7342e(f35, fM134762p4, f35, 0.0f, 8, null), interfaceC2006f1, interfaceC2006f1M7342e, interfaceC2006f1M7341d, f28, enumC52075c, jColor, jColor2, j17, enumC6126a, false, z14, z15, 0, 131072, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return nextClickExpConfiguration;
    }

    /* renamed from: z */
    public static final int m247809z(PropertyTypesOffersQuery.PropertyTypesOffers eVar) {
        return eVar.m270344a().size() + (eVar.getPropertyTypesFiltersSection() != null ? 1 : 0);
    }

    /* renamed from: o */
    public static final int m247798o(int i14) {
        return i14;
    }

    /* renamed from: p */
    public static final int m247799p(int i14) {
        return i14;
    }
}
