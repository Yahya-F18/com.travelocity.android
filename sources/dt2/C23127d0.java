package dt2;

import android.content.Context;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import db3.EGDSColorTheme;
import dt2.C23127d0;
import i50.TripsUIMessagingCard;
import i50.TripsUIMessagingLinkCard;
import iz2.InterfaceC35841c;
import java.util.List;
import k40.SharedUIAndroid_TripsMultiItemPurchaseQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uq4;
import md0.v44;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68036l;
import s72.C68039o;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.EnumC76865f;
import wt2.C80866a;

/* compiled from: TripsMultiItemPurchaseView.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u0015\u0010 \u001a\u00020\u0011*\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b \u0010!\"\u0018\u0010%\u001a\u00020\"*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u001a\u0010)\u001a\u0004\u0018\u00010&*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u001a\u0010-\u001a\u0004\u0018\u00010**\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u001a\u0010/\u001a\u0004\u0018\u00010&*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010(\"\u001a\u00103\u001a\u0004\u0018\u000100*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\"\u0018\u00106\u001a\u00020&*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\" \u0010:\u001a\n\u0012\u0004\u0012\u00020&\u0018\u000107*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u001a\u0010@\u001a\u0004\u0018\u00010=*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006B²\u0006\f\u0010A\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lk40/a$b;", "state", "Liz2/c;", "forceRefresh", "Lwt2/a;", "intentLauncher", "", "y", "(Ln0/d3;Liz2/c;Lwt2/a;Landroidx/compose/runtime/a;II)V", "u", "(Landroidx/compose/runtime/a;I)V", "Lk40/a$c;", "tripsMultiItemPurchase", "w", "(Lk40/a$c;Lwt2/a;Landroidx/compose/runtime/a;II)V", "Ldb3/c;", "backgroundTheme", "q", "(Lk40/a$c;Ldb3/c;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Li50/p;", "tripsUIMessagingLinkCard", "o", "(Landroidx/compose/ui/Modifier;Li50/p;Landroidx/compose/runtime/a;I)V", "theme", "k", "(Landroidx/compose/ui/Modifier;Li50/p;Ldb3/c;Landroidx/compose/runtime/a;I)V", "s", "Lmd0/v44;", "O", "(Lmd0/v44;Landroidx/compose/runtime/a;I)Ldb3/c;", "Lke/n;", "H", "(Lk40/a$c;)Lke/n;", "impressionAnalytics", "", "L", "(Lk40/a$c;)Ljava/lang/String;", "linkUri", "Lmd0/uq4;", "K", "(Lk40/a$c;)Lmd0/uq4;", "linkTarget", "I", "linkAccessibility", "Lke/l;", "J", "(Lk40/a$c;)Lke/l;", "linkClickAnalytics", "M", "(Li50/p;)Ljava/lang/String;", "primary", "", "N", "(Li50/p;)Ljava/util/List;", "secondaries", "P", "(Lk40/a$c;)Li50/p;", "Llq/fi;", "G", "(Li50/p;)Llq/fi;", "headingGraph", "currentOnRefresh", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dt2.d0 */
/* loaded from: classes2.dex */
public final class C23127d0 {

    /* compiled from: TripsMultiItemPurchaseView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dt2.d0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase f80576d;

        /* renamed from: e */
        public final /* synthetic */ v44 f80577e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68178c f80578f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f80579g;

        /* renamed from: h */
        public final /* synthetic */ C80866a f80580h;

        /* renamed from: i */
        public final /* synthetic */ Context f80581i;

        /* renamed from: j */
        public final /* synthetic */ EGDSColorTheme f80582j;

        /* compiled from: TripsMultiItemPurchaseView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dt2.d0$a$a, reason: collision with other inner class name */
        public static final class C89639a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase f80583d;

            /* renamed from: e */
            public final /* synthetic */ EGDSColorTheme f80584e;

            public C89639a(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, EGDSColorTheme eGDSColorTheme) {
                this.f80583d = tripsMultiItemPurchase;
                this.f80584e = eGDSColorTheme;
            }

            /* renamed from: a */
            public final void m67760a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2058461550, i14, -1, "com.eg.shareduicomponents.trips.attach.TripsMultiItemPurchaseSuccessView.<anonymous>.<anonymous> (TripsMultiItemPurchaseView.kt:166)");
                }
                C23127d0.m67745q(this.f80583d, this.f80584e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m67760a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, v44 v44Var, EnumC68178c enumC68178c, InterfaceC74590v interfaceC74590v, C80866a c80866a, Context context, EGDSColorTheme eGDSColorTheme) {
            this.f80576d = tripsMultiItemPurchase;
            this.f80577e = v44Var;
            this.f80578f = enumC68178c;
            this.f80579g = interfaceC74590v;
            this.f80580h = c80866a;
            this.f80581i = context;
            this.f80582j = eGDSColorTheme;
        }

        /* renamed from: i */
        public static final Unit m67757i(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String strM67721I = C23127d0.m67721I(tripsMultiItemPurchase);
            if (strM67721I != null) {
                C77035t.m241632d0(semantics, strM67721I);
            }
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m67758k(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, InterfaceC74590v interfaceC74590v, C80866a c80866a, Context context) {
            String strM67724L = C23127d0.m67724L(tripsMultiItemPurchase);
            uq4 uq4VarM67723K = C23127d0.m67723K(tripsMultiItemPurchase);
            if (strM67724L != null && uq4VarM67723K != null) {
                C68042r.m213549l(interfaceC74590v, C23127d0.m67722J(tripsMultiItemPurchase));
                c80866a.m255862c(context, strM67724L, uq4VarM67723K == uq4.f202406g, false, false, false);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m67759h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-555111359, i14, -1, "com.eg.shareduicomponents.trips.attach.TripsMultiItemPurchaseSuccessView.<anonymous> (TripsMultiItemPurchaseView.kt:150)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "MultiItemPurchaseCard"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48183J4(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048a.mo12271u(-1466860573);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f80576d);
            final SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase = this.f80576d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dt2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23127d0.a.m67757i(tripsMultiItemPurchase, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-2058461550, true, new C89639a(this.f80576d, this.f80582j), interfaceC3048a, 54), 2, null), C68039o.m213526f(this.f80577e), null, null, this.f80578f, false, false, 76, null);
            interfaceC3048a.mo12271u(-1466840937);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f80576d) | interfaceC3048a.mo12203Q(this.f80579g) | interfaceC3048a.mo12268t(this.f80580h) | interfaceC3048a.mo12203Q(this.f80581i);
            final SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase2 = this.f80576d;
            final InterfaceC74590v interfaceC74590v = this.f80579g;
            final C80866a c80866a = this.f80580h;
            final Context context = this.f80581i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: dt2.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C23127d0.a.m67758k(tripsMultiItemPurchase2, interfaceC74590v, c80866a, context);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM241497e, (Function0) objMo12199O2, interfaceC3048a, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m67759h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m67713A(InterfaceC53426d3 interfaceC53426d3, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m67754z(interfaceC53426d3).invoke(EnumC76865f.f311913e);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m67714B(InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, C80866a c80866a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67753y(interfaceC53426d3, interfaceC35841c, c80866a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final UIGraphicFragment m67719G(TripsUIMessagingLinkCard tripsUIMessagingLinkCard) {
        TripsUIMessagingCard.Icon icon = tripsUIMessagingLinkCard.getTripsUIMessagingCard().getIcon();
        if (icon != null) {
            return icon.getUIGraphicFragment();
        }
        return null;
    }

    /* renamed from: H */
    public static final ClientSideImpressionEventAnalytics m67720H(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase) {
        return tripsMultiItemPurchase.getTripsUIAttachSavingsBanner().getImpressionAnalytics().getClientSideImpressionEventAnalytics();
    }

    /* renamed from: I */
    public static final String m67721I(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase) {
        TripsUIMessagingLinkCard.Link link;
        UiLinkAction uiLinkAction;
        TripsUIMessagingLinkCard tripsUIMessagingLinkCard = tripsMultiItemPurchase.getTripsUIAttachSavingsBanner().getContent().getTripsUIMessagingLinkCard();
        if (tripsUIMessagingLinkCard == null || (link = tripsUIMessagingLinkCard.getLink()) == null || (uiLinkAction = link.getUiLinkAction()) == null) {
            return null;
        }
        return uiLinkAction.getAccessibility();
    }

    /* renamed from: J */
    public static final ClientSideAnalytics m67722J(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase) {
        TripsUIMessagingLinkCard.Link link;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        TripsUIMessagingLinkCard tripsUIMessagingLinkCard = tripsMultiItemPurchase.getTripsUIAttachSavingsBanner().getContent().getTripsUIMessagingLinkCard();
        if (tripsUIMessagingLinkCard == null || (link = tripsUIMessagingLinkCard.getLink()) == null || (uiLinkAction = link.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: K */
    public static final uq4 m67723K(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase) {
        TripsUIMessagingLinkCard.Link link;
        UiLinkAction uiLinkAction;
        TripsUIMessagingLinkCard tripsUIMessagingLinkCard = tripsMultiItemPurchase.getTripsUIAttachSavingsBanner().getContent().getTripsUIMessagingLinkCard();
        if (tripsUIMessagingLinkCard == null || (link = tripsUIMessagingLinkCard.getLink()) == null || (uiLinkAction = link.getUiLinkAction()) == null) {
            return null;
        }
        return uiLinkAction.getTarget();
    }

    /* renamed from: L */
    public static final String m67724L(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase) {
        TripsUIMessagingLinkCard.Link link;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        TripsUIMessagingLinkCard tripsUIMessagingLinkCard = tripsMultiItemPurchase.getTripsUIAttachSavingsBanner().getContent().getTripsUIMessagingLinkCard();
        if (tripsUIMessagingLinkCard == null || (link = tripsUIMessagingLinkCard.getLink()) == null || (uiLinkAction = link.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) {
            return null;
        }
        return uri.getValue();
    }

    /* renamed from: M */
    public static final String m67725M(TripsUIMessagingLinkCard tripsUIMessagingLinkCard) {
        return tripsUIMessagingLinkCard.getTripsUIMessagingCard().getPrimary();
    }

    /* renamed from: N */
    public static final List<String> m67726N(TripsUIMessagingLinkCard tripsUIMessagingLinkCard) {
        return tripsUIMessagingLinkCard.getTripsUIMessagingCard().m99869c();
    }

    /* renamed from: O */
    public static final EGDSColorTheme m67727O(v44 v44Var, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSColorTheme eGDSColorThemeM122970e;
        interfaceC3048a.mo12271u(-725275682);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-725275682, i14, -1, "com.eg.shareduicomponents.trips.attach.getTheme (TripsMultiItemPurchaseView.kt:323)");
        }
        Pair<EGDSColorTheme, EGDSColorTheme> pairM213529i = C68039o.m213529i(v44Var, interfaceC3048a, i14 & 14);
        if (v44Var == v44.f204559k) {
            Pair<EGDSColorTheme, EGDSColorTheme> pair = C2654u.m10476a(interfaceC3048a, 0) ? pairM213529i : null;
            if (pair == null || (eGDSColorThemeM122970e = pair.m122971f()) == null) {
                eGDSColorThemeM122970e = pairM213529i.m122970e();
            }
        } else {
            eGDSColorThemeM122970e = pairM213529i.m122970e();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM122970e;
    }

    /* renamed from: P */
    public static final TripsUIMessagingLinkCard m67728P(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase) {
        return tripsMultiItemPurchase.getTripsUIAttachSavingsBanner().getContent().getTripsUIMessagingLinkCard();
    }

    /* renamed from: k */
    public static final void m67739k(@NotNull final Modifier modifier, @NotNull final TripsUIMessagingLinkCard tripsUIMessagingLinkCard, @NotNull final EGDSColorTheme theme, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(tripsUIMessagingLinkCard, "tripsUIMessagingLinkCard");
        Intrinsics.checkNotNullParameter(theme, "theme");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1513304199);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIMessagingLinkCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(theme) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1513304199, i15, -1, "com.eg.shareduicomponents.trips.attach.ContentSection (TripsMultiItemPurchaseView.kt:272)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7425f(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-790088439);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIMessagingLinkCard);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dt2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23127d0.m67740l(tripsUIMessagingLinkCard, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion2, true, (Function1) objMo12199O);
            String strM67725M = m67725M(tripsUIMessagingLinkCard);
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            C2711a4.m10603b(strM67725M, modifierM241497e, theme.getOnSurface(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c72522f.m228468O(interfaceC3048aMo12172C, i16), interfaceC3048aMo12172C, 0, 0, 65528);
            final List<String> listM67726N = m67726N(tripsUIMessagingLinkCard);
            if (listM67726N == null || listM67726N.isEmpty()) {
                listM67726N = null;
            }
            interfaceC3048aMo12172C.mo12271u(-790078188);
            if (listM67726N == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                C2049t1.m7612a(C2043r1.m7587v(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-961563612);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(listM67726N);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dt2.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23127d0.m67741m(listM67726N, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(CollectionsKt.m123302E0(listM67726N, " ", null, null, 0, null, null, 62, null), C77028m.m241497e(companion2, true, (Function1) objMo12199O2), theme.getOnSurfaceVariant(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c72522f.m228452G(interfaceC3048aMo12172C, i16), interfaceC3048a2, 0, 0, 65528);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23127d0.m67742n(modifier, tripsUIMessagingLinkCard, theme, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m67740l(TripsUIMessagingLinkCard tripsUIMessagingLinkCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, m67725M(tripsUIMessagingLinkCard));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m67741m(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, CollectionsKt.m123302E0(list, " ", null, null, 0, null, null, 62, null));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m67742n(Modifier modifier, TripsUIMessagingLinkCard tripsUIMessagingLinkCard, EGDSColorTheme eGDSColorTheme, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67739k(modifier, tripsUIMessagingLinkCard, eGDSColorTheme, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67743o(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final i50.TripsUIMessagingLinkCard r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dt2.C23127d0.m67743o(androidx.compose.ui.Modifier, i50.p, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: p */
    public static final Unit m67744p(Modifier modifier, TripsUIMessagingLinkCard tripsUIMessagingLinkCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67743o(modifier, tripsUIMessagingLinkCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m67745q(@NotNull final SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, @NotNull final EGDSColorTheme backgroundTheme, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsMultiItemPurchase, "tripsMultiItemPurchase");
        Intrinsics.checkNotNullParameter(backgroundTheme, "backgroundTheme");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-831761860);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsMultiItemPurchase) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(backgroundTheme) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-831761860, i15, -1, "com.eg.shareduicomponents.trips.attach.MultiItemPurchaseCardBody (TripsMultiItemPurchaseView.kt:192)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            TripsUIMessagingLinkCard tripsUIMessagingLinkCardM67728P = m67728P(tripsMultiItemPurchase);
            interfaceC3048aMo12172C.mo12271u(-1093519505);
            if (tripsUIMessagingLinkCardM67728P != null) {
                m67743o(C1998d1.m7350m(companion, c18518c.m48516z4(interfaceC3048aMo12172C, i16), 0.0f, 2, null), tripsUIMessagingLinkCardM67728P, interfaceC3048aMo12172C, 0);
                int i17 = (i15 << 3) & 896;
                m67739k(C3519q2.m15206a(C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), "MultiItemPurchaseContext"), tripsUIMessagingLinkCardM67728P, backgroundTheme, interfaceC3048aMo12172C, i17);
                m67747s(C3519q2.m15206a(companion, "TrailingIcon"), tripsUIMessagingLinkCardM67728P, backgroundTheme, interfaceC3048aMo12172C, i17 | 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23127d0.m67746r(tripsMultiItemPurchase, backgroundTheme, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m67746r(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, EGDSColorTheme eGDSColorTheme, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67745q(tripsMultiItemPurchase, eGDSColorTheme, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m67747s(@NotNull Modifier modifier, @NotNull final TripsUIMessagingLinkCard tripsUIMessagingLinkCard, @NotNull final EGDSColorTheme theme, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(tripsUIMessagingLinkCard, "tripsUIMessagingLinkCard");
        Intrinsics.checkNotNullParameter(theme, "theme");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1840738046);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIMessagingLinkCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(theme) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1840738046, i15, -1, "com.eg.shareduicomponents.trips.attach.TrailingIcon (TripsMultiItemPurchaseView.kt:305)");
            }
            TripsUIMessagingLinkCard.TrailingIcon trailingIcon = tripsUIMessagingLinkCard.getTrailingIcon();
            if (trailingIcon == null) {
                modifier2 = modifier;
            } else {
                int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), trailingIcon.getIcon().getToken());
                interfaceC3048aMo12172C.mo12271u(-512311041);
                if (iM213517a > 0) {
                    modifier2 = modifier;
                    C18470y.m46503d(iM213517a, EnumC59867a.f237977h, modifier2, null, theme.getOnSurface(), interfaceC3048aMo12172C, ((i15 << 6) & 896) | 48, 8);
                } else {
                    modifier2 = modifier;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23127d0.m67748t(modifier2, tripsUIMessagingLinkCard, theme, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m67748t(Modifier modifier, TripsUIMessagingLinkCard tripsUIMessagingLinkCard, EGDSColorTheme eGDSColorTheme, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67747s(modifier, tripsUIMessagingLinkCard, eGDSColorTheme, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m67749u(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-235957419);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-235957419, i14, -1, "com.eg.shareduicomponents.trips.attach.TripsMultiItemPurchaseLoadingView (TripsMultiItemPurchaseView.kt:98)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C23124c.f80557a.m67711a(), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272727d, false, false, 108, null), C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "MultiItemPurchaseLoadingCard"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23127d0.m67750v(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m67750v(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67749u(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m67751w(@NotNull SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, final C80866a c80866a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase2;
        Intrinsics.checkNotNullParameter(tripsMultiItemPurchase, "tripsMultiItemPurchase");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1237232525);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsMultiItemPurchase) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c80866a) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tripsMultiItemPurchase2 = tripsMultiItemPurchase;
        } else {
            if (i17 != 0) {
                c80866a = C80866a.f334067a;
            }
            C80866a c80866a2 = c80866a;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1237232525, i16, -1, "com.eg.shareduicomponents.trips.attach.TripsMultiItemPurchaseSuccessView (TripsMultiItemPurchaseView.kt:133)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v.a.m234672f(tracking, m67720H(tripsMultiItemPurchase).getReferrerId(), m67720H(tripsMultiItemPurchase).getLinkName(), m67720H(tripsMultiItemPurchase).getEvent(), null, 8, null);
            TripsUIMessagingLinkCard tripsUIMessagingLinkCardM67728P = m67728P(tripsMultiItemPurchase);
            v44 backgroundTheme = tripsUIMessagingLinkCardM67728P != null ? tripsUIMessagingLinkCardM67728P.getBackgroundTheme() : null;
            EGDSColorTheme eGDSColorThemeM67727O = m67727O(backgroundTheme, interfaceC3048aMo12172C, 0);
            tripsMultiItemPurchase2 = tripsMultiItemPurchase;
            C21575f.m63405d(eGDSColorThemeM67727O, C76975c.m241308e(-555111359, true, new a(tripsMultiItemPurchase2, backgroundTheme, (backgroundTheme == null || backgroundTheme == v44.f204561m) ? EnumC68178c.f272728e : EnumC68178c.f272727d, tracking, c80866a2, context, eGDSColorThemeM67727O), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            c80866a = c80866a2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23127d0.m67752x(tripsMultiItemPurchase2, c80866a, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m67752x(SharedUIAndroid_TripsMultiItemPurchaseQuery.TripsMultiItemPurchase tripsMultiItemPurchase, C80866a c80866a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67751w(tripsMultiItemPurchase, c80866a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67753y(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<k40.SharedUIAndroid_TripsMultiItemPurchaseQuery.Data>> r17, iz2.InterfaceC35841c r18, wt2.C80866a r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dt2.C23127d0.m67753y(n0.d3, iz2.c, wt2.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final InterfaceC35841c m67754z(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }
}
