package n62;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.flights.C9223R;
import dd3.EnumC21643f;
import gb3.C29275d;
import ge.EgdsHeading;
import hr.FlightsMerchHubLoadedQuery;
import hr.FlightsMerchHubPriceSummaryQuery;
import java.util.Iterator;
import java.util.List;
import kotlin.C20486m1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l22.C42811x;
import ma.AbstractC46506w0;
import md0.EnumC51946zk;
import md0.FlightsAncillaryCriteriaInput;
import md0.p01;
import md0.um0;
import md3.AbstractC52073a;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubBannerFragment;
import p356jr.FlightsMerchHubMessagingCardFragment;
import p415lq.UIGraphicFragment;
import p415lq.UIMessagingCardFragment;
import p607t1.C71330i;
import p62.MerchHubFooterModel;
import p62.PostAncillaryErrorDialogButtonModel;
import p62.PostAncillaryMerchHubModel;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import p760y0.SnapshotStateMap;
import qq1.C62931l;
import qr1.C62963h;
import re.IconFragment;
import rr1.IconVO;
import sb3.EnumC68177b;
import uz2.AbstractC76863d;

/* compiled from: PostAncillaryMerchPage.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a'\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\n\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ay\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00192\u0016\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 \u001ao\u0010!\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00192\u0016\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b!\u0010\"\u001a'\u0010#\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lnd3/w;", "titleItem", "Lkotlin/Function0;", "", "titleBackButtonAction", "r", "(Lnd3/w;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lhr/b$f;", "alertBannerAttribute", "t", "(Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lhr/b$d;", "footerMessagingCard", "l", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lp62/g;", "postAncillaryMerchHubModel", "Ly0/x;", "", "", "dialogState", "footerSecondaryButtonClick", "Lkotlin/Function1;", "webLink", "Lhr/d$d;", "priceSummaryData", "Lp62/c;", "postAncillaryErrorDialogButtonModel", "p", "(Landroidx/compose/ui/Modifier;Lp62/g;Ly0/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lp62/c;Landroidx/compose/runtime/a;II)V", "j", "(Lp62/g;Ly0/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lp62/c;Landroidx/compose/runtime/a;I)V", "x", "(Lp62/g;Lp62/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "n", "(Lp62/g;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.v0 */
/* loaded from: classes19.dex */
public final class C53783v0 {

    /* compiled from: PostAncillaryMerchPage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n62.v0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f215516d;

        /* renamed from: e */
        public final /* synthetic */ UIMessagingCardFragment f215517e;

        public a(Modifier modifier, UIMessagingCardFragment uIMessagingCardFragment) {
            this.f215516d = modifier;
            this.f215517e = uIMessagingCardFragment;
        }

        /* renamed from: a */
        public final void m168561a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(459763240, i14, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryFooterMessagingCard.<anonymous>.<anonymous>.<anonymous> (PostAncillaryMerchPage.kt:135)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(this.f215516d, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b));
            UIMessagingCardFragment uIMessagingCardFragment = this.f215517e;
            Modifier modifier = this.f215516d;
            int i15 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String primary = uIMessagingCardFragment.getPrimary();
            if (primary == null) {
                primary = "";
            }
            C62931l.m195906b(null, new EgdsHeading(primary, um0.f202306m), null, null, 0, interfaceC3048a2, 0, 29);
            List<String> listM141081c = uIMessagingCardFragment.m141081c();
            interfaceC3048a2.mo12271u(-1903293786);
            if (listM141081c != null) {
                for (String str : listM141081c) {
                    int i16 = i15;
                    C2049t1.m7612a(C1998d1.m7352o(modifier, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048a2, i16);
                    i15 = i16;
                    C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048a2 = interfaceC3048a;
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m168561a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PostAncillaryMerchPage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n62.v0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PostAncillaryMerchHubModel f215518d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f215519e;

        /* renamed from: f */
        public final /* synthetic */ PostAncillaryErrorDialogButtonModel f215520f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f215521g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f215522h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f215523i;

        /* renamed from: j */
        public final /* synthetic */ Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> f215524j;

        /* compiled from: PostAncillaryMerchPage.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: n62.v0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PostAncillaryMerchHubModel f215525d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f215526e;

            /* renamed from: f */
            public final /* synthetic */ PostAncillaryErrorDialogButtonModel f215527f;

            /* renamed from: g */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f215528g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f215529h;

            /* renamed from: i */
            public final /* synthetic */ Function1<String, Unit> f215530i;

            /* renamed from: j */
            public final /* synthetic */ Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> f215531j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(PostAncillaryMerchHubModel postAncillaryMerchHubModel, Modifier modifier, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, SnapshotStateMap<String, Boolean> snapshotStateMap, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12) {
                this.f215525d = postAncillaryMerchHubModel;
                this.f215526e = modifier;
                this.f215527f = postAncillaryErrorDialogButtonModel;
                this.f215528g = snapshotStateMap;
                this.f215529h = function0;
                this.f215530i = function1;
                this.f215531j = function12;
            }

            /* renamed from: a */
            public final void m168563a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2081740835, i14, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMerchPage.<anonymous>.<anonymous> (PostAncillaryMerchPage.kt:164)");
                }
                PostAncillaryMerchHubModel postAncillaryMerchHubModel = this.f215525d;
                Modifier modifier = this.f215526e;
                PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel = this.f215527f;
                SnapshotStateMap<String, Boolean> snapshotStateMap = this.f215528g;
                Function0<Unit> function0 = this.f215529h;
                Function1<String, Unit> function1 = this.f215530i;
                Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12 = this.f215531j;
                Modifier.Companion companion = Modifier.INSTANCE;
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C53783v0.m168552r(postAncillaryMerchHubModel.getTitleItem(), postAncillaryMerchHubModel.getPostAncillaryLoadedModel().m186575f(), interfaceC3048a, 0);
                Modifier modifierM6667f = ScrollKt.m6667f(InterfaceC2039q.m7546b(c2044s, C1882e.m6777c(C3519q2.m15206a(modifier, "Merch_Hub_Page"), C18516a.f60310a.m47731lp(interfaceC3048a, C18516a.f60311b), C3220s1.m13574a()), 1.0f, false, 2, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7571f = C2043r1.m7571f(C1998d1.m7349l(modifierM6667f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15)), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7571f);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C53783v0.m168548n(postAncillaryMerchHubModel, modifier, interfaceC3048a, 0);
                C2049t1.m7612a(C1998d1.m7352o(modifier, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
                C53783v0.m168558x(postAncillaryMerchHubModel, postAncillaryErrorDialogButtonModel, modifier, interfaceC3048a, 0);
                C53783v0.m168546l(modifier, postAncillaryMerchHubModel.m186579c(), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                EGDSToolBarTitleItem titleItem = postAncillaryMerchHubModel.getTitleItem();
                interfaceC3048a.mo12271u(-267293105);
                if (titleItem != null) {
                    C53783v0.m168544j(postAncillaryMerchHubModel, snapshotStateMap, function0, function1, function12, postAncillaryErrorDialogButtonModel, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m168563a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(PostAncillaryMerchHubModel postAncillaryMerchHubModel, Modifier modifier, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, SnapshotStateMap<String, Boolean> snapshotStateMap, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12) {
            this.f215518d = postAncillaryMerchHubModel;
            this.f215519e = modifier;
            this.f215520f = postAncillaryErrorDialogButtonModel;
            this.f215521g = snapshotStateMap;
            this.f215522h = function0;
            this.f215523i = function1;
            this.f215524j = function12;
        }

        /* renamed from: a */
        public final void m168562a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1271153185, i14, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMerchPage.<anonymous> (PostAncillaryMerchPage.kt:163)");
            }
            C2774l3.m10993a(null, null, 0L, 0L, null, 0.0f, C76975c.m241308e(2081740835, true, new a(this.f215518d, this.f215519e, this.f215520f, this.f215521g, this.f215522h, this.f215523i, this.f215524j), interfaceC3048a, 54), interfaceC3048a, 1572864, 63);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168562a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m168544j(PostAncillaryMerchHubModel postAncillaryMerchHubModel, final SnapshotStateMap<String, Boolean> snapshotStateMap, final Function0<Unit> function0, final Function1<? super String, Unit> function1, final Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12, final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, InterfaceC3048a interfaceC3048a, final int i14) {
        final PostAncillaryMerchHubModel postAncillaryMerchHubModel2;
        int i15;
        SnapshotStateMap<String, Boolean> snapshotStateMap2;
        Function0<Unit> function02;
        Function1<? super String, Unit> function13;
        Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1337315869);
        if ((i14 & 6) == 0) {
            postAncillaryMerchHubModel2 = postAncillaryMerchHubModel;
            i15 = (interfaceC3048aMo12172C.mo12203Q(postAncillaryMerchHubModel2) ? 4 : 2) | i14;
        } else {
            postAncillaryMerchHubModel2 = postAncillaryMerchHubModel;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            snapshotStateMap2 = snapshotStateMap;
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateMap2) ? 32 : 16;
        } else {
            snapshotStateMap2 = snapshotStateMap;
        }
        if ((i14 & 384) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i14 & 3072) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 2048 : 1024;
        } else {
            function13 = function1;
        }
        if ((i14 & 24576) == 0) {
            function14 = function12;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function14 = function12;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1337315869, i15, -1, "com.eg.shareduicomponents.flights.postancillary.MerchHubFooterCall (PostAncillaryMerchPage.kt:217)");
            }
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = new FlightsAncillaryCriteriaInput(null, null, null, AbstractC46506w0.INSTANCE.m146518b(EnumC51946zk.f207681j), p01.f197417j, null, null, postAncillaryMerchHubModel2.getTripId(), null, 359, null);
            String tripId = postAncillaryMerchHubModel2.getTripId();
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C53785w0.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            C53745d1.m168462b(flightsAncillaryCriteriaInput, null, null, null, null, false, null, null, null, snapshotStateMap2, tripId, (C53785w0) abstractC4086d1M258242e, new MerchHubFooterModel(function02, function13, postAncillaryMerchHubModel2.m186578b(), postAncillaryMerchHubModel2.getPostAncillaryLoadedModel().m186575f(), function14, postAncillaryMerchHubModel2.getPostAncillaryLoadedModel().m186574e()), postAncillaryErrorDialogButtonModel, interfaceC3048aMo12172C, (i15 << 24) & 1879048192, (i15 >> 6) & 7168, 510);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53783v0.m168545k(postAncillaryMerchHubModel2, snapshotStateMap, function0, function1, function12, postAncillaryErrorDialogButtonModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m168545k(PostAncillaryMerchHubModel postAncillaryMerchHubModel, SnapshotStateMap snapshotStateMap, Function0 function0, Function1 function1, Function1 function12, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168544j(postAncillaryMerchHubModel, snapshotStateMap, function0, function1, function12, postAncillaryErrorDialogButtonModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168546l(androidx.compose.p019ui.Modifier r26, java.util.List<hr.FlightsMerchHubLoadedQuery.MessagingCard> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n62.C53783v0.m168546l(androidx.compose.ui.Modifier, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m168547m(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m168546l(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m168548n(final PostAncillaryMerchHubModel postAncillaryMerchHubModel, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1316126820);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(postAncillaryMerchHubModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1316126820, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryHeaderCall (PostAncillaryMerchPage.kt:278)");
            }
            m168554t(postAncillaryMerchHubModel.m186577a(), interfaceC3048aMo12172C, 0, 0);
            AbstractC76863d<String> abstractC76863dM186580d = postAncillaryMerchHubModel.m186580d();
            if (abstractC76863dM186580d instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(422843162);
                C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC76863dM186580d instanceof AbstractC76863d.Error) && !(abstractC76863dM186580d instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(-2064572080);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(422972742);
                String strMo240752a = postAncillaryMerchHubModel.m186580d().mo240752a();
                if (strMo240752a != null) {
                    C62931l.m195906b(null, new EgdsHeading(strMo240752a, um0.f202303j), null, null, 0, interfaceC3048aMo12172C, 0, 29);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            AbstractC76863d<String> abstractC76863dM186582f = postAncillaryMerchHubModel.m186582f();
            if (abstractC76863dM186582f instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(423222416);
                C2049t1.m7612a(C1998d1.m7352o(modifier, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
            } else {
                if (!(abstractC76863dM186582f instanceof AbstractC76863d.Error) && !(abstractC76863dM186582f instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(-2064559852);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(423425807);
                String strMo240752a2 = postAncillaryMerchHubModel.m186582f().mo240752a();
                if (strMo240752a2 == null) {
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    C2049t1.m7612a(C1998d1.m7352o(modifier, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18465v0.m46468a(strMo240752a2, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53783v0.m168549o(postAncillaryMerchHubModel, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m168549o(PostAncillaryMerchHubModel postAncillaryMerchHubModel, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168548n(postAncillaryMerchHubModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168550p(androidx.compose.p019ui.Modifier r12, @org.jetbrains.annotations.NotNull final p62.PostAncillaryMerchHubModel r13, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r15, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r16, final kotlin.jvm.functions.Function1<? super hr.FlightsMerchHubPriceSummaryQuery.PriceSummary, kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final p62.PostAncillaryErrorDialogButtonModel r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n62.C53783v0.m168550p(androidx.compose.ui.Modifier, p62.g, y0.x, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, p62.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m168551q(Modifier modifier, PostAncillaryMerchHubModel postAncillaryMerchHubModel, SnapshotStateMap snapshotStateMap, Function0 function0, Function1 function1, Function1 function12, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m168550p(modifier, postAncillaryMerchHubModel, snapshotStateMap, function0, function1, function12, postAncillaryErrorDialogButtonModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m168552r(final EGDSToolBarTitleItem eGDSToolBarTitleItem, @NotNull final Function0<Unit> titleBackButtonAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(titleBackButtonAction, "titleBackButtonAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2145259353);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSToolBarTitleItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(titleBackButtonAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2145259353, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMerchToolbar (PostAncillaryMerchPage.kt:57)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, new EGDSToolBarNavigationItem(EnumC54971t.f217475e, null, false, C71330i.m223057b(C9223R.string.back_button, interfaceC3048aMo12172C, 0), titleBackButtonAction, 6, null), eGDSToolBarTitleItem == null ? new EGDSToolBarTitleItem("", null, null, 6, null) : eGDSToolBarTitleItem, null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "Merch_Hub_Page_TitleBar"), null, interfaceC3048a2, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53783v0.m168553s(eGDSToolBarTitleItem, titleBackButtonAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m168553s(EGDSToolBarTitleItem eGDSToolBarTitleItem, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168552r(eGDSToolBarTitleItem, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m168554t(List<FlightsMerchHubLoadedQuery.Placard> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final List<FlightsMerchHubLoadedQuery.Placard> list2;
        int i16;
        int i17;
        int i18;
        IconFragment iconFragment;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon;
        FlightsMerchHubMessagingCardFragment.MessagingCard messagingCard;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-20609330);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
            list2 = list;
        } else if ((i14 & 6) == 0) {
            list2 = list;
            i16 = i14 | (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2);
        } else {
            list2 = list;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            List<FlightsMerchHubLoadedQuery.Placard> list3 = i19 != 0 ? null : list2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-20609330, i16, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMessagingCard (PostAncillaryMerchPage.kt:75)");
            }
            interfaceC3048aMo12172C.mo12271u(-349706032);
            int i24 = 0;
            if (list3 == null) {
                i17 = 0;
            } else {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    FlightsMerchHubBannerFragment flightsMerchHubBannerFragment = ((FlightsMerchHubLoadedQuery.Placard) it.next()).getFlightsMerchHubBannerFragment();
                    FlightsMerchHubBannerFragment.Banner banner = flightsMerchHubBannerFragment != null ? flightsMerchHubBannerFragment.getBanner() : null;
                    interfaceC3048aMo12172C.mo12271u(-349704178);
                    if (banner == null) {
                        i18 = i24;
                    } else {
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM15206a = C3519q2.m15206a(companion, "Merch_Hub_Alert_Banner");
                        String heading = banner.getHeading();
                        String message = banner.getMessage();
                        FlightsMerchHubBannerFragment.Icon icon2 = banner.getIcon();
                        IconVO iconVO = new IconVO(C62963h.m195970k((icon2 == null || (iconFragment = icon2.getIconFragment()) == null) ? null : iconFragment.getId(), null, C18515R.drawable.icon__warning, interfaceC3048aMo12172C, 0, 1), null, null, null, null, null, 62, null);
                        interfaceC3048aMo12172C.mo12271u(-1295028637);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: n62.s0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C53783v0.m168555u();
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        i18 = i24;
                        C20486m1.m59757z(modifierM15206a, heading, message, iconVO, (Function0) objMo12199O, false, null, null, null, null, null, null, null, null, null, null, null, EnumC68177b.f272716h, false, interfaceC3048a2, 24582, 12582912, 393184);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                        C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i18);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i24 = i18;
                }
                i17 = i24;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (list3 != null) {
                Iterator<T> it4 = list3.iterator();
                while (it4.hasNext()) {
                    FlightsMerchHubMessagingCardFragment flightsMerchHubMessagingCardFragment = ((FlightsMerchHubLoadedQuery.Placard) it4.next()).getFlightsMerchHubMessagingCardFragment();
                    UIMessagingCardFragment uIMessagingCardFragment = (flightsMerchHubMessagingCardFragment == null || (messagingCard = flightsMerchHubMessagingCardFragment.getMessagingCard()) == null) ? null : messagingCard.getUIMessagingCardFragment();
                    interfaceC3048aMo12172C.mo12271u(-349678198);
                    if (uIMessagingCardFragment != null) {
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "Merch_Hub_Alert_Banner");
                        String primary = uIMessagingCardFragment.getPrimary();
                        List<String> listM141081c = uIMessagingCardFragment.m141081c();
                        String str = listM141081c != null ? listM141081c.get(i17) : null;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = str;
                        UIMessagingCardFragment.Graphic graphic = uIMessagingCardFragment.getGraphic();
                        IconVO iconVO2 = new IconVO(C62963h.m195970k((graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getId(), null, C18515R.drawable.icon__warning, interfaceC3048aMo12172C, 0, 1), null, null, null, null, null, 62, null);
                        interfaceC3048aMo12172C.mo12271u(-1294998077);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: n62.t0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C53783v0.m168556v();
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                        C20486m1.m59757z(modifierM15206a2, primary, str2, iconVO2, (Function0) objMo12199O2, false, null, null, null, null, null, null, null, null, null, null, null, null, false, interfaceC3048a3, 24582, 0, 524256);
                        interfaceC3048aMo12172C = interfaceC3048a3;
                        C2049t1.m7612a(C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i17);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            list2 = list3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53783v0.m168557w(list2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m168555u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m168556v() {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m168557w(List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m168554t(list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m168558x(final PostAncillaryMerchHubModel postAncillaryMerchHubModel, final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1310505361);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(postAncillaryMerchHubModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1310505361, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PostMerchHubAncillaryCall (PostAncillaryMerchPage.kt:248)");
            }
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaSeatInput = postAncillaryMerchHubModel.getPostAncillaryLoadedModel().getFlightsAncillaryCriteriaSeatInput();
            interfaceC3048aMo12172C.mo12271u(-616991494);
            if (flightsAncillaryCriteriaSeatInput == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                C42811x.m135026b(C3519q2.m15206a(modifier, "Merch_Hub_Page_Seat_ancillary"), flightsAncillaryCriteriaSeatInput, postAncillaryMerchHubModel.getPostAncillaryLoadedModel().getAncillaryCardSeatActions(), postAncillaryErrorDialogButtonModel.getSeatInlineError(), null, false, null, interfaceC3048aMo12172C, 0, 112);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaBagInput = postAncillaryMerchHubModel.getPostAncillaryLoadedModel().getFlightsAncillaryCriteriaBagInput();
            if (flightsAncillaryCriteriaBagInput != null) {
                C2049t1.m7612a(C1998d1.m7352o(modifier, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048a2, 0);
                interfaceC3048a3 = interfaceC3048a2;
                C42811x.m135026b(C3519q2.m15206a(modifier, "Merch_Hub_Page_Bag_ancillary"), flightsAncillaryCriteriaBagInput, postAncillaryMerchHubModel.getPostAncillaryLoadedModel().getAncillaryCardBagActions(), postAncillaryErrorDialogButtonModel.getBagInlineError(), null, false, null, interfaceC3048a3, 0, 112);
            } else {
                interfaceC3048a3 = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53783v0.m168559y(postAncillaryMerchHubModel, postAncillaryErrorDialogButtonModel, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m168559y(PostAncillaryMerchHubModel postAncillaryMerchHubModel, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168558x(postAncillaryMerchHubModel, postAncillaryErrorDialogButtonModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
