package yy1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import ik3.C34874g;
import ik3.PagerState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.C45645n;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import ma3.C46540c;
import md3.AbstractC52077e;
import na3.CarouselFreeScrollVisibleItemStyle;
import ny1.C56410h;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCardContent;
import p183dn.DestinationRecommendationCardImage;
import p183dn.DestinationRecommendationHeading;
import p183dn.DestinationRecommendationImageAttribution;
import p183dn.ThingsToDoCard;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationRecommendationThingsToDoQuery;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import xa3.C81911b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DestinationRecommendationThingsToDoContainer.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\r\u0010\f\u001aG\u0010\u0017\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001b\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a7\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010&\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010$H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010,\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lwm/h$i;", "data", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalyticsData", "", "s", "(Lwm/h$i;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "", "title", "O", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "M", "", "tabs", "Ln0/i1;", "", "thingToDoTabIndex", "Lik3/f;", "carouselState", "Lkotlin/Function1;", "onSelectTab", "Q", "(Ljava/util/List;Ln0/i1;Lik3/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwm/h$a;", "carouselItems", "E", "(Ljava/util/List;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "carouselItem", "adaptiveHeight", "x", "(Lwm/h$a;Lly1/m0;Ln0/i1;Lly1/f0;Landroidx/compose/runtime/a;I)V", "Ldn/t2$a;", "imageAttribution", TextNodeElement.JSON_PROPERTY_TEXT, "Ldn/t2$b;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "C", "(Ldn/t2$a;Ljava/lang/String;Lly1/m0;Ldn/t2$b;Landroidx/compose/runtime/a;I)V", "Ldn/o2;", "details", "G", "(Ldn/o2;Landroidx/compose/runtime/a;I)V", "K", "(Ldn/t2$b;Landroidx/compose/runtime/a;I)V", "Ldn/t8;", "card", "V", "(Ldn/t8;)Ljava/lang/String;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yy1.u */
/* loaded from: classes18.dex */
public final class C86378u {

    /* compiled from: DestinationRecommendationThingsToDoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yy1.u$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationRecommendationCardImage.Attribution f356482d;

        /* renamed from: e */
        public final /* synthetic */ String f356483e;

        /* renamed from: f */
        public final /* synthetic */ DestinationRecommendationCardImage.Image f356484f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC45644m0 f356485g;

        /* compiled from: DestinationRecommendationThingsToDoContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yy1.u$a$a, reason: collision with other inner class name */
        public static final class C90349a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ DestinationRecommendationCardImage.Attribution f356486d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45644m0 f356487e;

            public C90349a(DestinationRecommendationCardImage.Attribution attribution, InterfaceC45644m0 interfaceC45644m0) {
                this.f356486d = attribution;
                this.f356487e = interfaceC45644m0;
            }

            /* renamed from: a */
            public final void m271071a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2111636567, i14, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoCardImage.<anonymous>.<anonymous> (DestinationRecommendationThingsToDoContainer.kt:267)");
                }
                C45645n.m143834k(this.f356486d.getDestinationRecommendationImageAttribution(), C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b), this.f356487e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m271071a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: DestinationRecommendationThingsToDoContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yy1.u$a$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ DestinationRecommendationCardImage.Image f356488d;

            public b(DestinationRecommendationCardImage.Image image) {
                this.f356488d = image;
            }

            /* renamed from: a */
            public final void m271072a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1285446153, i14, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoCardImage.<anonymous>.<anonymous> (DestinationRecommendationThingsToDoContainer.kt:277)");
                }
                C86378u.m271032K(this.f356488d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m271072a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(DestinationRecommendationCardImage.Attribution attribution, String str, DestinationRecommendationCardImage.Image image, InterfaceC45644m0 interfaceC45644m0) {
            this.f356482d = attribution;
            this.f356483e = str;
            this.f356484f = image;
            this.f356485g = interfaceC45644m0;
        }

        /* renamed from: a */
        public final void m271070a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1186520058, i14, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoCardImage.<anonymous> (DestinationRecommendationThingsToDoContainer.kt:263)");
            }
            if (this.f356482d == null || this.f356483e.length() <= 0) {
                interfaceC3048a.mo12271u(-604761624);
                C86378u.m271032K(this.f356484f, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-605556557);
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(-2111636567, true, new C90349a(this.f356482d, this.f356485g), interfaceC3048a, 54))), C3519q2.m15206a(Modifier.INSTANCE, "ThingsToDoCardContentAttribution"), C76975c.m241308e(-1285446153, true, new b(this.f356484f), interfaceC3048a, 54), interfaceC3048a, AbstractC6422c.a.f33425b | 432, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m271070a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationThingsToDoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yy1.u$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationRecommendationThingsToDoQuery.Card> f356489d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f356490e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f356491f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f356492g;

        public b(List<DestinationRecommendationThingsToDoQuery.Card> list, InterfaceC45644m0 interfaceC45644m0, InterfaceC53449i1<Integer> interfaceC53449i1, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
            this.f356489d = list;
            this.f356490e = interfaceC45644m0;
            this.f356491f = interfaceC53449i1;
            this.f356492g = externalDestinationAnalyticsData;
        }

        /* renamed from: a */
        public final void m271073a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1211190788, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoCarousel.<anonymous> (DestinationRecommendationThingsToDoContainer.kt:188)");
            }
            C86378u.m271067x(this.f356489d.get(i14), this.f356490e, this.f356491f, this.f356492g, interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            m271073a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationThingsToDoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yy1.u$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationRecommendationCardImage.Image f356493d;

        public c(DestinationRecommendationCardImage.Image image) {
            this.f356493d = image;
        }

        /* renamed from: a */
        public final void m271074a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-697061377, i14, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoImage.<anonymous> (DestinationRecommendationThingsToDoContainer.kt:323)");
            }
            DestinationRecommendationCardImage.Image image = this.f356493d;
            String url = image != null ? image.getUrl() : null;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url == null ? "" : url, false, null, false, 14, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ThingsToDoImage");
            AbstractC62205g.FillMaximumSize fillMaximumSize = new AbstractC62205g.FillMaximumSize(0.0f, 1, null);
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            EnumC62199a enumC62199a = EnumC62199a.f247573j;
            DestinationRecommendationCardImage.Image image2 = this.f356493d;
            String description = image2 != null ? image2.getDescription() : null;
            C18399a0.m45666b(remote, modifierM15206a, description == null ? "" : description, fillMaximumSize, enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a, 1597488, 0, 8096);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m271074a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationThingsToDoContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.thingstodo.DestinationRecommendationThingsToDoContainerKt$ThingsToDoTabs$2$1$1", m123675f = "DestinationRecommendationThingsToDoContainer.kt", m123676l = {152}, m123677m = "invokeSuspend")
    /* renamed from: yy1.u$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f356494d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f356495e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagerState pagerState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f356495e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f356495e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f356494d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f356495e;
                this.f356494d = 1;
                if (PagerState.m104307s(pagerState, 0, 0.0f, this, 2, null) == objM68194g) {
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

    /* renamed from: A */
    public static final Unit m271022A(ThingsToDoCard thingsToDoCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, m271043V(thingsToDoCard));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m271023B(DestinationRecommendationThingsToDoQuery.Card card, InterfaceC45644m0 interfaceC45644m0, InterfaceC53449i1 interfaceC53449i1, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m271067x(card, interfaceC45644m0, interfaceC53449i1, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m271024C(final DestinationRecommendationCardImage.Attribution attribution, final String str, final InterfaceC45644m0 interfaceC45644m0, final DestinationRecommendationCardImage.Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2012425982);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(attribution) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(image) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2012425982, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoCardImage (DestinationRecommendationThingsToDoContainer.kt:259)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1186520058, true, new a(attribution, str, image, interfaceC45644m0), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), null, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271025D(attribution, str, interfaceC45644m0, image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m271025D(DestinationRecommendationCardImage.Attribution attribution, String str, InterfaceC45644m0 interfaceC45644m0, DestinationRecommendationCardImage.Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m271024C(attribution, str, interfaceC45644m0, image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m271026E(final List<DestinationRecommendationThingsToDoQuery.Card> list, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1661374993);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1661374993, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoCarousel (DestinationRecommendationThingsToDoContainer.kt:163)");
            }
            interfaceC3048aMo12172C.mo12271u(2004684172);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (list.size() == 1) {
                interfaceC3048aMo12172C.mo12271u(2015740071);
                DestinationRecommendationThingsToDoQuery.Card card = (DestinationRecommendationThingsToDoQuery.Card) CollectionsKt.firstOrNull(list);
                if (card != null) {
                    Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    m271067x(card, interfaceC45644m0, interfaceC53449i1, externalDestinationAnalyticsData, interfaceC3048aMo12172C, ((i15 << 3) & 7168) | (i15 & 112) | 384);
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2016088604);
                C46540c.m146582g(list.size(), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "DestinationRecommendationThingsToDoCarousel"), null, null, new CarouselFreeScrollVisibleItemStyle(1, 2, 4), null, null, null, false, false, null, null, null, null, C76975c.m241308e(1211190788, true, new b(list, interfaceC45644m0, interfaceC53449i1, externalDestinationAnalyticsData), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, CarouselFreeScrollVisibleItemStyle.f216068d << 12, 24576, 16364);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271027F(list, interfaceC45644m0, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m271027F(List list, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m271026E(list, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m271028G(final DestinationRecommendationCardContent destinationRecommendationCardContent, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        DestinationRecommendationCardContent.OnEGDSParagraph onEGDSParagraph;
        DestinationRecommendationHeading destinationRecommendationHeading;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1099005199);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationRecommendationCardContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1099005199, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoDescription (DestinationRecommendationThingsToDoContainer.kt:290)");
            }
            DestinationRecommendationCardContent.Heading heading = destinationRecommendationCardContent.getHeading();
            String title = (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading.getTitle();
            String str = title == null ? "" : title;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ThingsToDoDescriptionTitle");
            interfaceC3048aMo12172C.mo12271u(855415651);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: yy1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86378u.m271029H((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(str, hVar, C1998d1.m7352o(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 3) | 24576, 232);
            DestinationRecommendationCardContent.Content content = destinationRecommendationCardContent.getContent();
            String text = (content == null || (onEGDSParagraph = content.getOnEGDSParagraph()) == null) ? null : onEGDSParagraph.getText();
            if (text == null) {
                text = "";
            }
            if (text.length() > 0) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "ThingsToDoDescriptionSubtitle");
                interfaceC3048aMo12172C.mo12271u(855431907);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: yy1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86378u.m271030I((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18400a1.m45686b(text, pVar, C1998d1.m7352o(C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O2, 1, null), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.p.f208309k << 3) | 24576, 232);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271031J(destinationRecommendationCardContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m271029H(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m271030I(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m271031J(DestinationRecommendationCardContent destinationRecommendationCardContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m271028G(destinationRecommendationCardContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m271032K(final DestinationRecommendationCardImage.Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1688677891);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1688677891, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoImage (DestinationRecommendationThingsToDoContainer.kt:319)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-697061377, true, new c(image), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), null, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271033L(image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m271033L(DestinationRecommendationCardImage.Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m271032K(image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m271034M(final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1042649257);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1042649257, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoMainSubtitle (DestinationRecommendationThingsToDoContainer.kt:122)");
            }
            AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18400a1.m45686b(str, pVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), "DestinationRecommendationThingsToDoSubtitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (AbstractC52077e.p.f208309k << 3), 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271035N(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m271035N(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m271034M(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m271036O(final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1503668037);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1503668037, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoMainTitle (DestinationRecommendationThingsToDoContainer.kt:107)");
            }
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18400a1.m45686b(str, gVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), "DestinationRecommendationThingsToDoTitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (AbstractC52077e.g.f208222k << 3), 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271037P(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m271037P(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m271036O(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m271038Q(final List<String> list, final InterfaceC53449i1<Integer> interfaceC53449i1, final PagerState pagerState, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1191966503);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1191966503, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoTabs (DestinationRecommendationThingsToDoContainer.kt:143)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            AbstractC40124b.e eVar = AbstractC40124b.e.f156120f;
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else {
                    arrayList.add(new EGDSTab((String) it.next(), false, 2, null));
                }
            }
            interfaceC3048aMo12172C.mo12271u(-2136922893);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: yy1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86378u.m271039R(coroutineScope, function1, pagerState, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C56410h.m175706g(eVar, arrayList, interfaceC53449i1, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, AbstractC40124b.e.f156121g | ((i15 << 3) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271040S(list, interfaceC53449i1, pagerState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m271039R(InterfaceC84103o0 interfaceC84103o0, Function1 function1, PagerState pagerState, int i14) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(pagerState, null), 3, null);
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m271040S(List list, InterfaceC53449i1 interfaceC53449i1, PagerState pagerState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m271038Q(list, interfaceC53449i1, pagerState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final String m271043V(ThingsToDoCard thingsToDoCard) {
        DestinationRecommendationCardContent.OnEGDSParagraph onEGDSParagraph;
        DestinationRecommendationHeading destinationRecommendationHeading;
        if (thingsToDoCard.m66513b().isEmpty()) {
            return "";
        }
        DestinationRecommendationCardContent destinationRecommendationCardContent = thingsToDoCard.m66513b().get(0).getDestinationRecommendationCardContent();
        DestinationRecommendationCardContent.Heading heading = destinationRecommendationCardContent.getHeading();
        String text = null;
        String title = (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading.getTitle();
        if (title == null) {
            title = "";
        }
        DestinationRecommendationCardContent.Content content = destinationRecommendationCardContent.getContent();
        if (content != null && (onEGDSParagraph = content.getOnEGDSParagraph()) != null) {
            text = onEGDSParagraph.getText();
        }
        Pair pairM122991a = TuplesKt.m122991a(title, text != null ? text : "");
        return ((String) pairM122991a.m122967a()) + ". " + ((String) pairM122991a.m122968b());
    }

    /* renamed from: s */
    public static final void m271062s(@NotNull final DestinationRecommendationThingsToDoQuery.ThingsToDo data, @NotNull final InterfaceC45644m0 linkClickListener, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1790096056);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1790096056, i16, -1, "com.eg.shareduicomponents.destination.thingstodo.DestinationRecommendationThingsToDoContainer (DestinationRecommendationThingsToDoContainer.kt:64)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (data.m252547a().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C86378u.m271063t(data, linkClickListener, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final DestinationRecommendationAnalytics destinationRecommendationAnalytics = data.getImpression().getDestinationRecommendationAnalytics();
            Modifier.Companion companion = Modifier.INSTANCE;
            String referrerId = destinationRecommendationAnalytics.getReferrerId();
            interfaceC3048aMo12172C.mo12271u(713135538);
            int i17 = i16 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics) | (i17 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yy1.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86378u.m271064u(tracking, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C78226i.m245677h(companion, referrerId, false, false, (Function0) objMo12199O, 6, null), 0.0f, 1, null), "DestinationRecommendationThingsToDoContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            DestinationRecommendationThingsToDoQuery.Heading heading = data.getHeading();
            DestinationRecommendationHeading destinationRecommendationHeading = heading != null ? heading.getDestinationRecommendationHeading() : null;
            String title = destinationRecommendationHeading != null ? destinationRecommendationHeading.getTitle() : null;
            if (title == null) {
                title = "";
            }
            m271036O(title, interfaceC3048aMo12172C, 0);
            String subTitle = destinationRecommendationHeading != null ? destinationRecommendationHeading.getSubTitle() : null;
            m271034M(subTitle != null ? subTitle : "", interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            List<DestinationRecommendationThingsToDoQuery.Group> listM252547a = data.m252547a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM252547a, 10));
            Iterator<T> it = listM252547a.iterator();
            while (it.hasNext()) {
                arrayList.add(((DestinationRecommendationThingsToDoQuery.Group) it.next()).getHeading().getDestinationRecommendationHeading().getTitle());
            }
            interfaceC3048aMo12172C.mo12271u(1628084623);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            PagerState pagerStateM104334a = C34874g.m104334a(0, interfaceC3048aMo12172C, 6, 0);
            interfaceC3048aMo12172C.mo12271u(1628089916);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data) | (i17 == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: yy1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86378u.m271065v(tracking, data, externalDestinationAnalyticsData, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m271038Q(arrayList, interfaceC53449i1, pagerStateM104334a, (Function1) objMo12199O3, interfaceC3048aMo12172C, 48);
            m271026E(data.m252547a().get(((Number) interfaceC53449i1.getValue()).intValue()).m252536a(), linkClickListener, externalDestinationAnalyticsData, interfaceC3048aMo12172C, i16 & 1008);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: yy1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271066w(data, linkClickListener, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m271063t(DestinationRecommendationThingsToDoQuery.ThingsToDo thingsToDo, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m271062s(thingsToDo, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m271064u(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m271065v(InterfaceC74590v interfaceC74590v, DestinationRecommendationThingsToDoQuery.ThingsToDo thingsToDo, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14) {
        C45622e0.m143640A1(interfaceC74590v, thingsToDo.m252547a().get(i14).getInteraction().getDestinationRecommendationAnalytics(), externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m271066w(DestinationRecommendationThingsToDoQuery.ThingsToDo thingsToDo, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m271062s(thingsToDo, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m271067x(final DestinationRecommendationThingsToDoQuery.Card card, final InterfaceC45644m0 interfaceC45644m0, final InterfaceC53449i1<Integer> interfaceC53449i1, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        DestinationRecommendationImageAttribution destinationRecommendationImageAttribution;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2113184902);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2113184902, i15, -1, "com.eg.shareduicomponents.destination.thingstodo.ThingsToDoCard (DestinationRecommendationThingsToDoContainer.kt:205)");
            }
            final ThingsToDoCard thingsToDoCard = card.getThingsToDoCard();
            DestinationRecommendationCardImage destinationRecommendationCardImage = thingsToDoCard.getMedia().getDestinationRecommendationCardImage();
            DestinationRecommendationCardImage.Attribution attribution = destinationRecommendationCardImage != null ? destinationRecommendationCardImage.getAttribution() : null;
            String text = (attribution == null || (destinationRecommendationImageAttribution = attribution.getDestinationRecommendationImageAttribution()) == null) ? null : destinationRecommendationImageAttribution.getText();
            if (text == null) {
                text = "";
            }
            interfaceC3048aMo12172C.mo12271u(1671877212);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final DestinationRecommendationAnalytics destinationRecommendationAnalytics = card.getThingsToDoCard().getAnalytics().getDestinationRecommendationAnalytics();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            DestinationRecommendationCardImage.Attribution attribution2 = attribution;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            String referrerId = destinationRecommendationAnalytics.getReferrerId();
            interfaceC3048aMo12172C.mo12271u(1136987412);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: yy1.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86378u.m271068y(interfaceC74590vM234673a, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(companion2, referrerId, false, false, (Function0) objMo12199O2, 6, null);
            interfaceC3048aMo12172C.mo12271u(1136991898);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: yy1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86378u.m271069z(interfaceC53449i12, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM245677h, (Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(1137009719);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(thingsToDoCard);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: yy1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86378u.m271022A(thingsToDoCard, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM14150a, false, (Function1) objMo12199O4, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            DestinationRecommendationCardImage destinationRecommendationCardImage2 = thingsToDoCard.getMedia().getDestinationRecommendationCardImage();
            DestinationRecommendationCardImage.Image image = destinationRecommendationCardImage2 != null ? destinationRecommendationCardImage2.getImage() : null;
            List<ThingsToDoCard.Detail> listM66513b = thingsToDoCard.m66513b();
            m271024C(attribution2, text, interfaceC45644m0, image, interfaceC3048aMo12172C, (i15 << 3) & 896);
            interfaceC3048aMo12172C.mo12271u(-1209457696);
            if (!listM66513b.isEmpty()) {
                m271028G(listM66513b.get(0).getDestinationRecommendationCardContent(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion2, ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6764w(((Number) interfaceC53449i12.getValue()).intValue())), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yy1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86378u.m271023B(card, interfaceC45644m0, interfaceC53449i1, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m271068y(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m271069z(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        int iM134845f = C42769r.m134845f(layoutCoordinates.mo14052b());
        if (((Number) interfaceC53449i1.getValue()).intValue() + iM134845f > ((Number) interfaceC53449i12.getValue()).intValue()) {
            interfaceC53449i1.setValue(0);
        }
        if (((Number) interfaceC53449i12.getValue()).intValue() <= iM134845f) {
            interfaceC53449i12.setValue(Integer.valueOf(iM134845f));
        } else {
            interfaceC53449i1.setValue(Integer.valueOf(((Number) interfaceC53449i12.getValue()).intValue() - iM134845f));
        }
        return Unit.f159932a;
    }
}
