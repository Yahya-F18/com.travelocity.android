package kj1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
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
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk1.C6677a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsButton;
import ge.EgdsStandardMessagingCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kj1.C40592z;
import kk1.C40633f;
import kotlin.C20488n0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C77911e;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.wh1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p317ic.AffiliatesAccountDashboardQuery;
import p378kc.AffiliateButton;
import p378kc.AffiliatesAccountDashboardFailureResponse;
import p378kc.AffiliatesAccountDashboardSuccessResponse;
import p378kc.AffiliatesAccountResponse;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesBackAction;
import p378kc.AffiliatesErrorView;
import p378kc.AffiliatesInlineLink;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesMessagingCard;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesOpenCreatorCollectionsAction;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p658v0.C76975c;
import qr1.C62959d;
import qr1.C62963h;
import ri2.C65483a;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75878a;
import uk1.C75879b;
import uk1.InterfaceC75880c;
import uz2.AbstractC76863d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AffiliateAccountDashboard.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001aE\u0010\n\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010 \u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b \u0010!\u001a\u0019\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010-\u001a\u00020\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0003¢\u0006\u0004\b-\u0010.\u001a@\u00105\u001a\u00020\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0*2!\u00104\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b5\u00106\u001a\u0017\u00108\u001a\u00020\u00052\u0006\u0010\r\u001a\u000207H\u0003¢\u0006\u0004\b8\u00109\u001a\u0017\u0010:\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u001eH\u0003¢\u0006\u0004\b:\u0010;\u001a\u0017\u0010<\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u001eH\u0003¢\u0006\u0004\b<\u0010;\u001a-\u0010@\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020>2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b@\u0010A\u001a\u000f\u0010B\u001a\u00020\u0005H\u0003¢\u0006\u0004\bB\u0010C\u001a/\u0010D\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020>2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\bD\u0010E\u001a!\u0010F\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001eH\u0003¢\u0006\u0004\bF\u0010G¨\u0006H"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lic/f$c;", "state", "Lkotlin/Function0;", "", "onBack", "Lkotlin/Function1;", "Lkc/xi$a;", "onAction", "L", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkc/z0;", "data", "E", "(Lkc/z0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/n1;", "C", "(Lkc/n1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onClick", "y", "(Lkc/n1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkc/xi;", "affiliatesMessagingCard", "Lmd3/a;", "egdsTextStyle", "Landroidx/compose/ui/Modifier;", "modifier", "N", "(Lkc/xi;Lkotlin/jvm/functions/Function1;Lmd3/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", GrowthMobileProviderImpl.MESSAGE, "a0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd3/a;Landroidx/compose/runtime/a;I)V", "Lge/b8$g;", "graphic", "Y", "(Lge/b8$g;Landroidx/compose/runtime/a;I)V", "Lge/b8$q;", "rightIcon", "f0", "(Lge/b8$q;Landroidx/compose/runtime/a;I)V", "", "Lkc/n1$d;", "description", "T", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lkc/n1$a;", "programLink", "Lkotlin/ParameterName;", "name", "url", "openWebView", "c0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkc/n1$c;", "G", "(Lkc/n1$c;Landroidx/compose/runtime/a;I)V", "l0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "j0", "title", "Lkc/f;", "backButton", "I", "(Ljava/lang/String;Lkc/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "W", "(Landroidx/compose/runtime/a;I)V", "Q", "(Landroidx/compose/ui/Modifier;Lkc/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "h0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kj1.z */
/* loaded from: classes18.dex */
public final class C40592z {

    /* compiled from: AffiliateAccountDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kj1.z$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesAccountDashboardSuccessResponse f157992d;

        public a(AffiliatesAccountDashboardSuccessResponse affiliatesAccountDashboardSuccessResponse) {
            this.f157992d = affiliatesAccountDashboardSuccessResponse;
        }

        /* renamed from: a */
        public final void m121908a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-770828865, i14, -1, "com.eg.shareduicomponents.affiliate.account.AccountContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AffiliateAccountDashboard.kt:224)");
            }
            C40592z.m121857T(this.f157992d.m118580d(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m121908a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateAccountDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kj1.z$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliatesAccountDashboardSuccessResponse.Option> f157993d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AffiliatesMessagingCard.Action, Unit> f157994e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f157995f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC75880c<List<AffiliatesAnalyticEvent>> f157996g;

        /* renamed from: h */
        public final /* synthetic */ Context f157997h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<String> f157998i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<AffiliatesAccountDashboardSuccessResponse.Option> list, Function1<? super AffiliatesMessagingCard.Action, Unit> function1, InterfaceC74590v interfaceC74590v, InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c, Context context, InterfaceC53449i1<String> interfaceC53449i1) {
            this.f157993d = list;
            this.f157994e = function1;
            this.f157995f = interfaceC74590v;
            this.f157996g = interfaceC75880c;
            this.f157997h = context;
            this.f157998i = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m121910h(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC75880c interfaceC75880c, Context context, InterfaceC74590v interfaceC74590v, AffiliatesMessagingCard.Action it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.getAffiliatesOutwardLinkAction() != null) {
                AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = it.getAffiliatesOutwardLinkAction();
                if (Intrinsics.m123810e(affiliatesOutwardLinkAction.getOpenLinkInExternalView(), Boolean.TRUE)) {
                    function1.invoke(it);
                } else {
                    interfaceC53449i1.setValue(affiliatesOutwardLinkAction.getUrl());
                }
                Iterator<T> it4 = affiliatesOutwardLinkAction.m118372a().iterator();
                while (it4.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesOutwardLinkAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                    if (affiliatesInteractionAnalyticEvent != null) {
                        C75879b.m237759U0(interfaceC74590v, affiliatesInteractionAnalyticEvent, "Affiliate Partners");
                    }
                }
            } else if (it.getAffiliatesOpenCreatorCollectionsAction() != null) {
                List<AffiliatesOpenCreatorCollectionsAction.Analytic> listM119430a = it.getAffiliatesOpenCreatorCollectionsAction().m119430a();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM119430a, 10));
                Iterator<T> it5 = listM119430a.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((AffiliatesOpenCreatorCollectionsAction.Analytic) it5.next()).getAffiliatesAnalyticEvent());
                }
                interfaceC75880c.mo237696a(arrayList);
                C6677a.m29002b(context);
            } else if (it.getAffiliatesOpenCreatorShopAction() != null) {
                C6677a.m29004d(context, false, it.getAffiliatesOpenCreatorShopAction().getCreatorHandle(), null, 10, null);
            } else {
                function1.invoke(it);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m121911g(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1931489243, i15, -1, "com.eg.shareduicomponents.affiliate.account.AccountContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AffiliateAccountDashboard.kt:228)");
            }
            AffiliatesMessagingCard affiliatesMessagingCard = this.f157993d.get(i14).getAffiliatesMessagingCard();
            interfaceC3048a.mo12271u(1272473981);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f157994e) | interfaceC3048a.mo12203Q(this.f157995f) | interfaceC3048a.mo12203Q(this.f157996g) | interfaceC3048a.mo12203Q(this.f157997h);
            final Function1<AffiliatesMessagingCard.Action, Unit> function1 = this.f157994e;
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f157998i;
            final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c = this.f157996g;
            final Context context = this.f157997h;
            final InterfaceC74590v interfaceC74590v = this.f157995f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function12 = new Function1() { // from class: kj1.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40592z.b.m121910h(function1, interfaceC53449i1, interfaceC75880c, context, interfaceC74590v, (AffiliatesMessagingCard.Action) obj);
                    }
                };
                interfaceC3048a.mo12187I(function12);
                objMo12199O = function12;
            }
            interfaceC3048a.mo12262r();
            C40592z.m121851N(affiliatesMessagingCard, (Function1) objMo12199O, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), "accountDashboardMessagingCard"), interfaceC3048a, AbstractC52073a.c.f208127f << 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m121911g(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateAccountDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kj1.z$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesAccountDashboardSuccessResponse f157999d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f158000e;

        public c(AffiliatesAccountDashboardSuccessResponse affiliatesAccountDashboardSuccessResponse, InterfaceC53449i1<String> interfaceC53449i1) {
            this.f157999d = affiliatesAccountDashboardSuccessResponse;
            this.f158000e = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m121913h(InterfaceC53449i1 interfaceC53449i1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC53449i1.setValue(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m121914g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(117941842, i14, -1, "com.eg.shareduicomponents.affiliate.account.AccountContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AffiliateAccountDashboard.kt:277)");
            }
            List<AffiliatesAccountDashboardSuccessResponse.AffiliatesProgramLink> listM118577a = this.f157999d.m118577a();
            interfaceC3048a.mo12271u(1272551520);
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f158000e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kj1.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40592z.c.m121913h(interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C40592z.m121869c0(listM118577a, (Function1) objMo12199O, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m121914g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateAccountDashboard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kj1.z$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsStandardMessagingCard f158001d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f158002e;

        public d(EgdsStandardMessagingCard egdsStandardMessagingCard, AbstractC52073a abstractC52073a) {
            this.f158001d = egdsStandardMessagingCard;
            this.f158002e = abstractC52073a;
        }

        /* renamed from: a */
        public final void m121915a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1876030422, i14, -1, "com.eg.shareduicomponents.affiliate.account.AffiliatesMessagingCard.<anonymous> (AffiliateAccountDashboard.kt:307)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            EgdsStandardMessagingCard egdsStandardMessagingCard = this.f158001d;
            AbstractC52073a abstractC52073a = this.f158002e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C40592z.m121862Y(egdsStandardMessagingCard.getGraphic(), interfaceC3048a, 0);
            C40592z.m121865a0(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), egdsStandardMessagingCard.getMessage(), abstractC52073a, interfaceC3048a, AbstractC52073a.f208120e << 6);
            C40592z.m121875f0(egdsStandardMessagingCard.getRightIcon(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121915a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m121838A(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue("");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m121839B(AffiliatesAccountDashboardSuccessResponse affiliatesAccountDashboardSuccessResponse, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121906y(affiliatesAccountDashboardSuccessResponse, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m121840C(@NotNull final AffiliatesAccountDashboardSuccessResponse data, @NotNull final Function0<Unit> onBack, @NotNull final Function1<? super AffiliatesMessagingCard.Action, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1636648433);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBack) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1636648433, i15, -1, "com.eg.shareduicomponents.affiliate.account.AccountDashboard (AffiliateAccountDashboard.kt:183)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(C1882e.m6778d(companion, C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), "accountDashboard");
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
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            m121846I(data.getHeading(), data.getBackButton().getAffiliateButton(), onBack, interfaceC3048aMo12172C, (i15 << 3) & 896);
            m121860W(interfaceC3048aMo12172C, 0);
            m121844G(data.getCreatorBio(), interfaceC3048aMo12172C, 0);
            m121906y(data, onAction, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121841D(data, onBack, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m121841D(AffiliatesAccountDashboardSuccessResponse affiliatesAccountDashboardSuccessResponse, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121840C(affiliatesAccountDashboardSuccessResponse, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m121842E(@NotNull final AffiliatesAccountDashboardFailureResponse data, @NotNull final Function0<Unit> onBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String text;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(770199769);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBack) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(770199769, i15, -1, "com.eg.shareduicomponents.affiliate.account.AccountDashboardError (AffiliateAccountDashboard.kt:145)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(C1882e.m6778d(companion, C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), "accountDashboardError");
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
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            m121846I(data.getHeading(), data.getBackButton().getAffiliateButton(), onBack, interfaceC3048aMo12172C, (i15 << 3) & 896);
            AffiliatesErrorView affiliatesErrorView = data.getErrorView().getAffiliatesErrorView();
            String token = affiliatesErrorView.getIcon().getIcon().getToken();
            StringBuilder sb4 = new StringBuilder();
            Iterator<T> it = affiliatesErrorView.m117831c().iterator();
            while (it.hasNext()) {
                Iterator<T> it4 = ((AffiliatesErrorView.Message) it.next()).getAffiliatesSpannableText().m119443b().iterator();
                while (it4.hasNext()) {
                    AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it4.next()).getAffiliatesText();
                    if (affiliatesText != null && (text = affiliatesText.getText()) != null) {
                        sb4.append(text);
                    }
                }
            }
            C77911e.m244901e(affiliatesErrorView.getHeading(), sb4.toString(), C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0), interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121843F(data, onBack, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m121843F(AffiliatesAccountDashboardFailureResponse affiliatesAccountDashboardFailureResponse, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121842E(affiliatesAccountDashboardFailureResponse, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m121844G(final AffiliatesAccountDashboardSuccessResponse.CreatorBio creatorBio, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47433am;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-810044841);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(creatorBio) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-810044841, i15, -1, "com.eg.shareduicomponents.affiliate.account.AccountInfo (AffiliateAccountDashboard.kt:509)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1695698819);
                jM47433am = C18516a.f60310a.m47380Yl(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1695699685);
                jM47433am = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(companion, jM47433am, null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM6778d, c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierM7352o = C1998d1.m7352o(InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m121887l0(creatorBio.getAffiliatesAccountCreatorBio().getTitle(), interfaceC3048aMo12172C, 0);
            m121883j0(creatorBio.getAffiliatesAccountCreatorBio().getDescription(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121845H(creatorBio, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m121845H(AffiliatesAccountDashboardSuccessResponse.CreatorBio creatorBio, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121844G(creatorBio, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m121846I(final String str, final AffiliateButton affiliateButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47433am;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(481376594);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(481376594, i16, -1, "com.eg.shareduicomponents.affiliate.account.AccountToolbar (AffiliateAccountDashboard.kt:555)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-1161385094);
                jM47433am = C18516a.f60310a.m47380Yl(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1161384228);
                jM47433am = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(C1882e.m6778d(companion, jM47433am, null, 2, null), 0.0f, 1, null), C18518c.f60317a.m48185J6(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12805h());
            interfaceC3048aMo12172C.mo12271u(509328256);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliateButton) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kj1.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40592z.m121847J(function0, affiliateButton, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m121854Q(modifierMo7508d, affiliateButton, (Function0) objMo12199O, interfaceC3048aMo12172C, i16 & 112, 0);
            m121879h0(c2024l.mo7508d(companion, companion2.m12802e()), str, interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121848K(str, affiliateButton, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m121847J(Function0 function0, AffiliateButton affiliateButton, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        AffiliatesBackAction affiliatesBackAction = affiliateButton.getAction().getAffiliatesButtonAction().getAffiliatesBackAction();
        if (affiliatesBackAction != null) {
            Iterator<T> it = affiliatesBackAction.m119735a().iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesBackAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                if (affiliatesInteractionAnalyticEvent != null) {
                    C75879b.m237753S0(interfaceC74590v, affiliatesInteractionAnalyticEvent, "Affiliate Partners");
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m121848K(String str, AffiliateButton affiliateButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121846I(str, affiliateButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m121849L(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesAccountDashboardQuery.Data>> state, @NotNull final Function0<Unit> onBack, @NotNull final Function1<? super AffiliatesMessagingCard.Action, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesAccountDashboardQuery.AffiliatesAccount affiliatesAccount;
        AffiliatesAccountResponse affiliatesAccountResponse;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1048838854);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBack) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1048838854, i15, -1, "com.eg.shareduicomponents.affiliate.account.AffiliateAccountDashboard (AffiliateAccountDashboard.kt:91)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AbstractC76863d<AffiliatesAccountDashboardQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1387760526);
                C20488n0.m59765b(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1387856161);
                C77911e.m244901e(null, null, null, interfaceC3048aMo12172C, 0, 7);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(-509422676);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1387986113);
                AffiliatesAccountDashboardQuery.Data dataMo240752a = state.getValue().mo240752a();
                AffiliatesAccountResponse.AccountDashboard accountDashboard = (dataMo240752a == null || (affiliatesAccount = dataMo240752a.getAffiliatesAccount()) == null || (affiliatesAccountResponse = affiliatesAccount.getAffiliatesAccountResponse()) == null) ? null : affiliatesAccountResponse.getAccountDashboard();
                if ((accountDashboard != null ? accountDashboard.getAffiliatesAccountDashboardSuccessResponse() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(1388178902);
                    m121840C(accountDashboard.getAffiliatesAccountDashboardSuccessResponse(), onBack, onAction, interfaceC3048aMo12172C, i15 & 1008);
                    Iterator<T> it = accountDashboard.getAffiliatesAccountDashboardSuccessResponse().m118582f().iterator();
                    while (it.hasNext()) {
                        C75879b.m237762V0(interfaceC74590vM234673a, ((AffiliatesAccountDashboardSuccessResponse.ImpressionAnalyticEvent) it.next()).getAffiliatesAnalyticEvent(), "Affiliate Partners");
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if ((accountDashboard != null ? accountDashboard.getAffiliatesAccountDashboardFailureResponse() : null) != null) {
                        interfaceC3048aMo12172C.mo12271u(1388950213);
                        m121842E(accountDashboard.getAffiliatesAccountDashboardFailureResponse(), onBack, interfaceC3048aMo12172C, i15 & 112);
                        Iterator<T> it4 = accountDashboard.getAffiliatesAccountDashboardFailureResponse().m120262d().iterator();
                        while (it4.hasNext()) {
                            C75879b.m237756T0(interfaceC74590vM234673a, ((AffiliatesAccountDashboardFailureResponse.ImpressionAnalytic) it4.next()).getAffiliatesAnalyticEvent(), "Affiliate Partners");
                        }
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(1389589712);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121850M(state, onBack, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m121850M(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121849L(interfaceC53426d3, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121851N(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesMessagingCard r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p378kc.AffiliatesMessagingCard.Action, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r27, androidx.compose.p019ui.Modifier r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kj1.C40592z.m121851N(kc.xi, kotlin.jvm.functions.Function1, md3.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m121852O(Function1 function1, AffiliatesMessagingCard affiliatesMessagingCard) {
        function1.invoke(affiliatesMessagingCard.getAction());
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m121853P(AffiliatesMessagingCard affiliatesMessagingCard, Function1 function1, AbstractC52073a abstractC52073a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121851N(affiliatesMessagingCard, function1, abstractC52073a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m121854Q(Modifier modifier, AffiliateButton affiliateButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        AffiliateButton affiliateButton2;
        final Modifier modifier3;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(641993719);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            affiliateButton2 = affiliateButton;
        } else {
            affiliateButton2 = affiliateButton;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(affiliateButton2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(641993719, i16, -1, "com.eg.shareduicomponents.affiliate.account.BackButton (AffiliateAccountDashboard.kt:597)");
            }
            EgdsButton.Icon icon2 = affiliateButton2.getButton().getEgdsButton().getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(C1998d1.m7348k(modifier3, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), C2329e.m8723g()), "accountDashboardBack");
            interfaceC3048aMo12172C.mo12271u(-409476780);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null), new AbstractC82436f.IconOnly(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__arrow_back, null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-409470712);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kj1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40592z.m121855R(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final AffiliateButton affiliateButton3 = affiliateButton2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121856S(modifier3, affiliateButton3, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m121855R(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m121856S(Modifier modifier, AffiliateButton affiliateButton, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121854Q(modifier, affiliateButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m121857T(final List<AffiliatesAccountDashboardSuccessResponse.Description> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-623408010);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-623408010, i15, -1, "com.eg.shareduicomponents.affiliate.account.Description (AffiliateAccountDashboard.kt:372)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final String pointOfSaleUrl = ((InterfaceC74571c) interfaceC3048aMo12172C.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            StringBuilder sb4 = new StringBuilder();
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                for (AffiliatesSpannableText.InlineContent inlineContent : ((AffiliatesAccountDashboardSuccessResponse.Description) obj).getAffiliatesSpannableText().m119443b()) {
                    if (inlineContent.getAffiliatesText() != null) {
                        sb4.append(inlineContent.getAffiliatesText().getText());
                    } else if (inlineContent.getAffiliatesInlineLink() != null) {
                        sb4.append(" %@");
                        linkedHashMap.put(inlineContent.getAffiliatesInlineLink().getText(), inlineContent.getAffiliatesInlineLink());
                    }
                }
                if (i16 != C41063f.m123529p(list)) {
                    sb4.append("\n");
                }
                i16 = i17;
            }
            ArrayList arrayList = new ArrayList();
            interfaceC3048aMo12172C.mo12271u(-869780339);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                final AffiliatesInlineLink affiliatesInlineLink = (AffiliatesInlineLink) entry.getValue();
                interfaceC3048aMo12172C.mo12271u(-1983496877);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesInlineLink) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(pointOfSaleUrl) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kj1.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40592z.m121858U(affiliatesInlineLink, context, pointOfSaleUrl, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(new EGDSInlineLinkModel(str, true, (Function0) objMo12199O));
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C18409b0.m45711a(new AbstractC72106j.a(new EGDSInlineLinks(string, "%@", arrayList), 0, EnumC72105i.f289076g, false, true, null, EnumC72099c.f289051e, 42, null), modifierM7352o, null, false, interfaceC3048aMo12172C, AbstractC72106j.a.f289092m, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C40592z.m121859V(list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m121858U(AffiliatesInlineLink affiliatesInlineLink, Context context, String str, InterfaceC74590v interfaceC74590v) {
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = affiliatesInlineLink.getAction().getAffiliatesOutwardLinkAction();
        if (affiliatesOutwardLinkAction != null) {
            C65483a.m204830c(C65483a.f262433a, context, str + affiliatesOutwardLinkAction.getUrl(), false, false, false, false, false, 124, null);
            Iterator<T> it = affiliatesOutwardLinkAction.m118372a().iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesOutwardLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                if (affiliatesInteractionAnalyticEvent != null) {
                    C75879b.m237765W0(interfaceC74590v, affiliatesInteractionAnalyticEvent, "Affiliate Partners");
                }
            }
        }
        AffiliatesNavigateAction affiliatesNavigateAction = affiliatesInlineLink.getAction().getAffiliatesNavigateAction();
        if (affiliatesNavigateAction != null) {
            C65483a.m204830c(C65483a.f262433a, context, str + affiliatesNavigateAction.getDestination(), false, false, false, false, false, 124, null);
            Iterator<T> it4 = affiliatesNavigateAction.m117574a().iterator();
            while (it4.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesNavigateAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                if (affiliatesInteractionAnalyticEvent2 != null) {
                    C75879b.m237765W0(interfaceC74590v, affiliatesInteractionAnalyticEvent2, "Affiliate Partners");
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m121859V(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121857T(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m121860W(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1215124241);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1215124241, i14, -1, "com.eg.shareduicomponents.affiliate.account.Divider (AffiliateAccountDashboard.kt:586)");
            }
            C18452r.m46347a(Modifier.INSTANCE, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121861X(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m121861X(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121860W(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m121862Y(final EgdsStandardMessagingCard.Graphic graphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsStandardMessagingCard.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1647674208);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1647674208, i15, -1, "com.eg.shareduicomponents.affiliate.account.LeftIcon (AffiliateAccountDashboard.kt:337)");
            }
            Icon icon = (graphic == null || (onIcon = graphic.getOnIcon()) == null) ? null : onIcon.getIcon();
            if (icon != null) {
                String token = icon.getToken();
                String str = token.length() > 0 ? token : null;
                if (str == null) {
                    str = "icon__" + icon.getId();
                }
                String str2 = str;
                uh1 size = icon.getSize();
                if (size == null) {
                    size = uh1.MEDIUM;
                }
                uh1 uh1Var = size;
                wh1 theme = icon.getTheme();
                if (theme == null) {
                    theme = wh1.UNKNOWN__;
                }
                C62963h.m195963d(null, new C62959d(str2, "", uh1Var, theme, null, null, 48, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 61);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121863Z(graphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m121863Z(EgdsStandardMessagingCard.Graphic graphic, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121862Y(graphic, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m121865a0(final Modifier modifier, String str, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1452994064);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            abstractC52073a2 = abstractC52073a;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1452994064, i15, -1, "com.eg.shareduicomponents.affiliate.account.Message (AffiliateAccountDashboard.kt:327)");
            }
            int i16 = i15 >> 3;
            str2 = str;
            abstractC52073a2 = abstractC52073a;
            C18465v0.m46468a(str2, abstractC52073a2, C1998d1.m7350m(modifier, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52073a.f208120e << 3) | (i16 & 112), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121867b0(modifier, str2, abstractC52073a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m121867b0(Modifier modifier, String str, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121865a0(modifier, str, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r6v13, types: [T, kc.mh] */
    /* renamed from: c0 */
    public static final void m121869c0(final List<AffiliatesAccountDashboardSuccessResponse.AffiliatesProgramLink> list, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        StringBuilder sb4;
        String str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(171118187);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(171118187, i15, -1, "com.eg.shareduicomponents.affiliate.account.ProgramLink (AffiliateAccountDashboard.kt:447)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            StringBuilder sb5 = new StringBuilder();
            StringBuilder sb6 = new StringBuilder();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (list.size() >= 2) {
                Iterator<T> it = list.get(0).getAffiliatesSpannableText().m119443b().iterator();
                while (it.hasNext()) {
                    AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it.next()).getAffiliatesText();
                    if (affiliatesText != null) {
                        sb5.append(affiliatesText.getText());
                    }
                }
                Iterator<T> it4 = list.get(1).getAffiliatesSpannableText().m119443b().iterator();
                while (it4.hasNext()) {
                    ?? affiliatesInlineLink = ((AffiliatesSpannableText.InlineContent) it4.next()).getAffiliatesInlineLink();
                    if (affiliatesInlineLink != 0) {
                        objectRef.f160328d = affiliatesInlineLink;
                        sb6.append(affiliatesInlineLink.getText());
                    }
                }
            }
            interfaceC3048aMo12172C.mo12271u(-1175992146);
            if (sb5.length() > 0) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 5, null);
                String string = sb5.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                interfaceC3048a2 = interfaceC3048aMo12172C;
                sb4 = sb6;
                str = "toString(...)";
                C18465v0.m46468a(string, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), modifierM7352o, 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 56);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                sb4 = sb6;
                str = "toString(...)";
            }
            interfaceC3048a2.mo12262r();
            if (sb4.length() > 0) {
                Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b), 7, null);
                String string2 = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string2, str);
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18409b0.m45711a(new AbstractC72106j.d(string2, EnumC72105i.f289076g, false, true, C18515R.drawable.icon__open_in_new, null, EnumC72099c.f289051e, 36, null), modifierM7352o2, new Function0() { // from class: kj1.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40592z.m121871d0(objectRef, context, function1, interfaceC74590vM234673a);
                    }
                }, false, interfaceC3048a3, AbstractC72106j.d.f289106l, 8);
                interfaceC3048a2 = interfaceC3048a3;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121873e0(list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d0 */
    public static final Unit m121871d0(Ref.ObjectRef objectRef, Context context, Function1 function1, InterfaceC74590v interfaceC74590v) {
        AffiliatesInlineLink.Action action;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;
        AffiliatesInlineLink affiliatesInlineLink = (AffiliatesInlineLink) objectRef.f160328d;
        if (affiliatesInlineLink != null && (action = affiliatesInlineLink.getAction()) != null && (affiliatesOutwardLinkAction = action.getAffiliatesOutwardLinkAction()) != null) {
            if (Intrinsics.m123810e(affiliatesOutwardLinkAction.getOpenLinkInExternalView(), Boolean.TRUE)) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(affiliatesOutwardLinkAction.getUrl())));
            } else {
                function1.invoke(affiliatesOutwardLinkAction.getUrl());
            }
            Iterator<T> it = affiliatesOutwardLinkAction.m118372a().iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesOutwardLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                if (affiliatesInteractionAnalyticEvent != null) {
                    C75879b.m237782b1(interfaceC74590v, affiliatesInteractionAnalyticEvent, "Affiliate Partners");
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m121873e0(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121869c0(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m121875f0(final EgdsStandardMessagingCard.RightIcon rightIcon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1684083610);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rightIcon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1684083610, i15, -1, "com.eg.shareduicomponents.affiliate.account.RightIcon (AffiliateAccountDashboard.kt:353)");
            }
            Icon icon = rightIcon != null ? rightIcon.getIcon() : null;
            if (icon != null) {
                String token = icon.getToken();
                String str = token.length() > 0 ? token : null;
                if (str == null) {
                    str = "icon__" + icon.getId();
                }
                String str2 = str;
                uh1 size = icon.getSize();
                if (size == null) {
                    size = uh1.MEDIUM;
                }
                uh1 uh1Var = size;
                wh1 theme = icon.getTheme();
                if (theme == null) {
                    theme = wh1.UNKNOWN__;
                }
                C62963h.m195963d(null, new C62959d(str2, "", uh1Var, theme, null, null, 48, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 61);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121877g0(rightIcon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m121877g0(EgdsStandardMessagingCard.RightIcon rightIcon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121875f0(rightIcon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final void m121879h0(Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(324291526);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(324291526, i16, -1, "com.eg.shareduicomponents.affiliate.account.Title (AffiliateAccountDashboard.kt:615)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208135f, C33519j.INSTANCE.m99525a(), null, 8, null), modifier3, 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.d.f208128f << 3) | ((i16 << 6) & 896), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121881i0(modifier3, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i0 */
    public static final Unit m121881i0(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121879h0(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m121883j0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1083309464);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1083309464, i15, -1, "com.eg.shareduicomponents.affiliate.account.UserDescription (AffiliateAccountDashboard.kt:540)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121885k0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m121885k0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121883j0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m121887l0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1919213383);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1919213383, i15, -1, "com.eg.shareduicomponents.affiliate.account.UserName (AffiliateAccountDashboard.kt:529)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.f.f208130f << 3), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40592z.m121889m0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m121889m0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121887l0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m121906y(final AffiliatesAccountDashboardSuccessResponse affiliatesAccountDashboardSuccessResponse, final Function1<? super AffiliatesMessagingCard.Action, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(695742648);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(affiliatesAccountDashboardSuccessResponse) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(695742648, i15, -1, "com.eg.shareduicomponents.affiliate.account.AccountContent (AffiliateAccountDashboard.kt:210)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1155154357);
            List<AffiliatesAccountDashboardSuccessResponse.Option> listM118583g = affiliatesAccountDashboardSuccessResponse.m118583g();
            int i16 = i15;
            final ArrayList arrayList = new ArrayList();
            for (Object obj : listM118583g) {
                if (C40555a.m121812a((AffiliatesAccountDashboardSuccessResponse.Option) obj, interfaceC3048aMo12172C, 0)) {
                    arrayList.add(obj);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1155152947);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a(null, interfaceC3048aMo12172C, 0, 1);
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-1188132591);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesAccountDashboardSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(arrayList) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(interfaceC75880cM237693a) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Function1 function12 = new Function1() { // from class: kj1.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C40592z.m121907z(affiliatesAccountDashboardSuccessResponse, arrayList, function1, interfaceC74590vM234673a, interfaceC75880cM237693a, context, interfaceC53449i1, (InterfaceC2252x) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function12);
                objMo12199O2 = function12;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(null, null, null, false, null, null, null, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            boolean z14 = ((CharSequence) interfaceC53449i1.getValue()).length() > 0;
            String str = (String) interfaceC53449i1.getValue();
            interfaceC3048a2.mo12271u(-1155046644);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: kj1.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40592z.m121838A(interfaceC53449i1);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C40633f.m122091f(z14, str, (Function0) objMo12199O3, interfaceC3048a2, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C40592z.m121839B(affiliatesAccountDashboardSuccessResponse, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m121907z(AffiliatesAccountDashboardSuccessResponse affiliatesAccountDashboardSuccessResponse, List list, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC75880c interfaceC75880c, Context context, InterfaceC53449i1 interfaceC53449i1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<AffiliatesAccountDashboardSuccessResponse.Description> listM118580d = affiliatesAccountDashboardSuccessResponse.m118580d();
        if (listM118580d.isEmpty()) {
            listM118580d = null;
        }
        if (listM118580d != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-770828865, true, new a(affiliatesAccountDashboardSuccessResponse)), 3, null);
        }
        InterfaceC2252x.m8446e(LazyColumn, list.size(), null, null, C76975c.m241306c(1931489243, true, new b(list, function1, interfaceC74590v, interfaceC75880c, context, interfaceC53449i1)), 6, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(117941842, true, new c(affiliatesAccountDashboardSuccessResponse, interfaceC53449i1)), 3, null);
        return Unit.f159932a;
    }
}
