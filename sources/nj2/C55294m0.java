package nj2;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2815t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsInlineLink;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import ii2.C34640c1;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C73890v0;
import kotlin.C73891w;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import mj2.OneKeyMessagingCardAction;
import nj2.C55294m0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71326e;
import p655uw.OneKeyMessagingCard;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.LoyaltyIconInfoContentSection;
import qc3.AbstractC62206h;
import qq1.C62915c0;
import qq1.C62919e0;
import qq1.C62938s;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import s72.C68032h;
import s72.UISPrimePageIdentity;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: OneKeyMessagingCardBanner.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0017\u001a\u00020\r2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a=\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\"\u0010#\u001a5\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b*\u0010+\u001a+\u0010.\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b.\u0010/\u001a5\u00102\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00101\u001a\u0002002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b2\u00103\u001a\u0015\u00105\u001a\u0004\u0018\u000104*\u00020 H\u0000¢\u0006\u0004\b5\u00106\u001a\u0015\u00107\u001a\u0004\u0018\u000104*\u00020$H\u0000¢\u0006\u0004\b7\u00108¨\u0006;²\u0006\u0010\u0010:\u001a\u0004\u0018\u0001098\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luw/u;", "oneKeyMessagingCard", "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/c;", "border", "Lmj2/q;", "oneKeyMessagingCardAction", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "", "K", "(Luw/u;Landroidx/compose/ui/Modifier;Lsb3/c;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "", "isExpandedLayout", "M", "(Luw/u;Lsb3/c;ZLmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "P", "(Luw/u;Ls72/s;Landroidx/compose/runtime/a;II)V", "Luw/u$k;", "graphic", "G", "(Luw/u$k;Landroidx/compose/runtime/a;I)V", "isInverse", "E", "(Landroidx/compose/ui/Modifier;Luw/u;Lmj2/q;ZLs72/s;Landroidx/compose/runtime/a;II)V", "Luw/u$n;", "link", "Ltz2/v;", "tracking", "w", "(Luw/u$n;ZLtz2/v;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "Luw/u$y;", "tertiaryButton", "T", "(Luw/u$y;ZLtz2/v;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "Luw/u$x;", "primaryButton", "R", "(Luw/u$x;Ltz2/v;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "", "heading", "u", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lmd3/a;", "defaultTextStyle", "z", "(Luw/u;Lmd3/a;Ls72/s;Landroidx/compose/runtime/a;II)V", "Luw/u$j;", "disclaimer", "r", "(Landroidx/compose/ui/Modifier;Luw/u$j;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "Lke/l;", "c0", "(Luw/u$y;)Lke/l;", "b0", "(Luw/u$x;)Lke/l;", "Lzj/c3;", "dialogData", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nj2.m0 */
/* loaded from: classes2.dex */
public final class C55294m0 {

    /* compiled from: OneKeyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.m0$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyMessagingCard f218871d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f218872e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f218873f;

        /* renamed from: g */
        public final /* synthetic */ UISPrimePageIdentity f218874g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<LoyaltyIconInfoContentSection> f218875h;

        public a(OneKeyMessagingCard oneKeyMessagingCard, AbstractC52073a abstractC52073a, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC53449i1<LoyaltyIconInfoContentSection> interfaceC53449i1) {
            this.f218871d = oneKeyMessagingCard;
            this.f218872e = abstractC52073a;
            this.f218873f = interfaceC74590v;
            this.f218874g = uISPrimePageIdentity;
            this.f218875h = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m172061h(EgdsInlineLink egdsInlineLink, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, LoyaltyIconInfoContentSection loyaltyIconInfoContentSection, InterfaceC53449i1 interfaceC53449i1) {
            C73890v0.m233047e(egdsInlineLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics(), interfaceC74590v, uISPrimePageIdentity);
            C55294m0.m172006B(interfaceC53449i1, loyaltyIconInfoContentSection);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172062g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            InterfaceC74590v interfaceC74590v;
            UISPrimePageIdentity uISPrimePageIdentity;
            InterfaceC53449i1<LoyaltyIconInfoContentSection> interfaceC53449i1;
            EgdsInlineLink egdsInlineLink;
            LoyaltyIconInfoContentSection loyaltyIconInfoContentSection;
            InterfaceC53449i1<LoyaltyIconInfoContentSection> interfaceC53449i12;
            InterfaceC74590v interfaceC74590v2;
            UISPrimePageIdentity uISPrimePageIdentity2;
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                interfaceC3048a3.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1255324652, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.MessageSection.<anonymous> (OneKeyMessagingCardBanner.kt:364)");
            }
            List<OneKeyMessagingCard.Content> listM240298a = this.f218871d.getOneKeyMessagingCardMessage().m240298a();
            AbstractC52073a abstractC52073a = this.f218872e;
            InterfaceC74590v interfaceC74590v3 = this.f218873f;
            UISPrimePageIdentity uISPrimePageIdentity3 = this.f218874g;
            InterfaceC53449i1<LoyaltyIconInfoContentSection> interfaceC53449i13 = this.f218875h;
            for (OneKeyMessagingCard.Content content : listM240298a) {
                OneKeyMessagingCard.OnEGDSStylizedText onEGDSStylizedText = content.getOnEGDSStylizedText();
                EgdsStylizedText egdsStylizedText = onEGDSStylizedText != null ? onEGDSStylizedText.getEgdsStylizedText() : null;
                interfaceC3048a3.mo12271u(536934401);
                if (egdsStylizedText == null) {
                    interfaceC3048a2 = interfaceC3048a3;
                } else {
                    char c14 = 3;
                    AbstractC52073a abstractC52073aM195859f = egdsStylizedText.getSize() == null ? C62919e0.m195859f(egdsStylizedText, Reflection.m123839c(abstractC52073a.getClass())) : C62919e0.m195863j(egdsStylizedText, null, 0, 3, null);
                    interfaceC3048a3.mo12271u(670709923);
                    Iterator<String> it = C73891w.m233068u(egdsStylizedText.getText() + " ").iterator();
                    while (it.hasNext()) {
                        C18465v0.m46468a(it.next(), abstractC52073aM195859f, null, 0, 0, null, interfaceC3048a, AbstractC52073a.f208120e << 3, 60);
                        interfaceC3048a3 = interfaceC3048a;
                        c14 = c14;
                    }
                    interfaceC3048a2 = interfaceC3048a3;
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
                OneKeyMessagingCard.OnLoyaltyMembershipAnchorCurrencyLink onLoyaltyMembershipAnchorCurrencyLink = content.getOnLoyaltyMembershipAnchorCurrencyLink();
                interfaceC3048a2.mo12271u(536952073);
                if (onLoyaltyMembershipAnchorCurrencyLink == null) {
                    interfaceC74590v = interfaceC74590v3;
                    uISPrimePageIdentity = uISPrimePageIdentity3;
                    interfaceC53449i1 = interfaceC53449i13;
                } else {
                    final LoyaltyIconInfoContentSection loyaltyIconInfoContentSection2 = onLoyaltyMembershipAnchorCurrencyLink.getDialog().getLoyaltyIconInfoContentSection();
                    final EgdsInlineLink egdsInlineLink2 = onLoyaltyMembershipAnchorCurrencyLink.getLink().getEgdsInlineLink();
                    interfaceC3048a2.mo12271u(670724743);
                    Iterator<String> it4 = C73891w.m233068u(egdsInlineLink2.getText() + " ").iterator();
                    while (it4.hasNext()) {
                        EgdsInlineLink egdsInlineLink3 = new EgdsInlineLink(it4.next(), egdsInlineLink2.getDisabled(), egdsInlineLink2.getLinkTextSize(), egdsInlineLink2.getLinkAction());
                        interfaceC3048a2.mo12271u(433816925);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(egdsInlineLink2) | interfaceC3048a2.mo12203Q(interfaceC74590v3) | interfaceC3048a2.mo12203Q(uISPrimePageIdentity3) | interfaceC3048a2.mo12203Q(loyaltyIconInfoContentSection2);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            final InterfaceC74590v interfaceC74590v4 = interfaceC74590v3;
                            final UISPrimePageIdentity uISPrimePageIdentity4 = uISPrimePageIdentity3;
                            final InterfaceC53449i1<LoyaltyIconInfoContentSection> interfaceC53449i14 = interfaceC53449i13;
                            objMo12199O = new Function0() { // from class: nj2.l0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C55294m0.a.m172061h(egdsInlineLink2, interfaceC74590v4, uISPrimePageIdentity4, loyaltyIconInfoContentSection2, interfaceC53449i14);
                                }
                            };
                            egdsInlineLink = egdsInlineLink2;
                            loyaltyIconInfoContentSection = loyaltyIconInfoContentSection2;
                            interfaceC53449i12 = interfaceC53449i14;
                            interfaceC74590v2 = interfaceC74590v4;
                            uISPrimePageIdentity2 = uISPrimePageIdentity4;
                            interfaceC3048a2.mo12187I(objMo12199O);
                        } else {
                            uISPrimePageIdentity2 = uISPrimePageIdentity3;
                            loyaltyIconInfoContentSection = loyaltyIconInfoContentSection2;
                            interfaceC74590v2 = interfaceC74590v3;
                            interfaceC53449i12 = interfaceC53449i13;
                            egdsInlineLink = egdsInlineLink2;
                        }
                        interfaceC3048a2.mo12262r();
                        C62938s.m195917d(egdsInlineLink3, (Function0) objMo12199O, null, interfaceC3048a2, 0, 4);
                        interfaceC3048a2 = interfaceC3048a;
                        egdsInlineLink2 = egdsInlineLink;
                        interfaceC53449i13 = interfaceC53449i12;
                        interfaceC74590v3 = interfaceC74590v2;
                        loyaltyIconInfoContentSection2 = loyaltyIconInfoContentSection;
                        uISPrimePageIdentity3 = uISPrimePageIdentity2;
                    }
                    interfaceC74590v = interfaceC74590v3;
                    uISPrimePageIdentity = uISPrimePageIdentity3;
                    interfaceC53449i1 = interfaceC53449i13;
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a3 = interfaceC3048a;
                uISPrimePageIdentity3 = uISPrimePageIdentity;
                interfaceC53449i13 = interfaceC53449i1;
                interfaceC74590v3 = interfaceC74590v;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m172062g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.m0$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyMessagingCard f218876d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68178c f218877e;

        /* renamed from: f */
        public final /* synthetic */ OneKeyMessagingCardAction f218878f;

        /* renamed from: g */
        public final /* synthetic */ UISPrimePageIdentity f218879g;

        public b(OneKeyMessagingCard oneKeyMessagingCard, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f218876d = oneKeyMessagingCard;
            this.f218877e = enumC68178c;
            this.f218878f = oneKeyMessagingCardAction;
            this.f218879g = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m172063a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(924210608, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyLoyaltySpannableMessagingCardBanner.<anonymous> (OneKeyMessagingCardBanner.kt:73)");
            }
            boolean z14 = C42759h.m134761m(BoxWithConstraints.mo7530f(), C42759h.m134762p((float) 575)) > 0;
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            OneKeyMessagingCard oneKeyMessagingCard = this.f218876d;
            EnumC68178c enumC68178c = this.f218877e;
            OneKeyMessagingCardAction oneKeyMessagingCardAction = this.f218878f;
            UISPrimePageIdentity uISPrimePageIdentity = this.f218879g;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i15 = UISPrimePageIdentity.f272094d;
            C55294m0.m172017M(oneKeyMessagingCard, enumC68178c, z14, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, i15 << 12, 0);
            OneKeyMessagingCard.Disclaimer disclaimer = oneKeyMessagingCard.getDisclaimer();
            interfaceC3048a.mo12271u(421154544);
            if (disclaimer != null) {
                C55294m0.m172051r(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), disclaimer, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, i15 << 9, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m172063a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.m0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyMessagingCard f218880d;

        /* renamed from: e */
        public final /* synthetic */ boolean f218881e;

        /* renamed from: f */
        public final /* synthetic */ OneKeyMessagingCardAction f218882f;

        /* renamed from: g */
        public final /* synthetic */ UISPrimePageIdentity f218883g;

        public c(OneKeyMessagingCard oneKeyMessagingCard, boolean z14, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f218880d = oneKeyMessagingCard;
            this.f218881e = z14;
            this.f218882f = oneKeyMessagingCardAction;
            this.f218883g = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m172064a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            UISPrimePageIdentity uISPrimePageIdentity;
            OneKeyMessagingCard oneKeyMessagingCard;
            OneKeyMessagingCardAction oneKeyMessagingCardAction;
            List<OneKeyMessagingCard.Button> listM240227a;
            List<OneKeyMessagingCard.Link> listM240231e;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1620161763, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyMessagingCard.<anonymous> (OneKeyMessagingCardBanner.kt:123)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion2.m12809l();
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i15));
            OneKeyMessagingCard oneKeyMessagingCard2 = this.f218880d;
            boolean z14 = this.f218881e;
            OneKeyMessagingCardAction oneKeyMessagingCardAction2 = this.f218882f;
            UISPrimePageIdentity uISPrimePageIdentity2 = this.f218883g;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12809l, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            OneKeyMessagingCard.Graphic graphic = oneKeyMessagingCard2.getGraphic();
            interfaceC3048a.mo12271u(1426849388);
            if (graphic != null) {
                C55294m0.m172011G(graphic, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = UISPrimePageIdentity.f272094d;
            C55294m0.m172020P(oneKeyMessagingCard2, uISPrimePageIdentity2, interfaceC3048a, i16 << 3, 0);
            interfaceC3048a.mo12271u(375247265);
            if (z14 || (((listM240227a = oneKeyMessagingCard2.m240227a()) == null || listM240227a.isEmpty()) && ((listM240231e = oneKeyMessagingCard2.m240231e()) == null || listM240231e.isEmpty()))) {
                uISPrimePageIdentity = uISPrimePageIdentity2;
                oneKeyMessagingCard = oneKeyMessagingCard2;
                oneKeyMessagingCardAction = oneKeyMessagingCardAction2;
            } else {
                uISPrimePageIdentity = uISPrimePageIdentity2;
                oneKeyMessagingCard = oneKeyMessagingCard2;
                oneKeyMessagingCardAction = oneKeyMessagingCardAction2;
                C55294m0.m172009E(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), oneKeyMessagingCard, oneKeyMessagingCardAction, false, uISPrimePageIdentity, interfaceC3048a, i16 << 12, 8);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(1426878410);
            if (z14) {
                C55294m0.m172009E(null, oneKeyMessagingCard, oneKeyMessagingCardAction, false, uISPrimePageIdentity, interfaceC3048a, i16 << 12, 9);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m172064a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.m0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyMessagingCard.OnUIPrimaryButton f218884d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f218885e;

        /* renamed from: f */
        public final /* synthetic */ UISPrimePageIdentity f218886f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyMessagingCardAction f218887g;

        public d(OneKeyMessagingCard.OnUIPrimaryButton onUIPrimaryButton, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            this.f218884d = onUIPrimaryButton;
            this.f218885e = interfaceC74590v;
            this.f218886f = uISPrimePageIdentity;
            this.f218887g = oneKeyMessagingCardAction;
        }

        /* renamed from: h */
        public static final Unit m172066h(OneKeyMessagingCard.OnUIPrimaryButton onUIPrimaryButton, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            Function1<String, Unit> function1M164605e;
            OneKeyMessagingCard.OnUILinkAction onUILinkAction;
            OneKeyMessagingCard.Resource1 resource;
            C73890v0.m233047e(C55294m0.m172034b0(onUIPrimaryButton), interfaceC74590v, uISPrimePageIdentity);
            if (oneKeyMessagingCardAction != null && (function1M164605e = oneKeyMessagingCardAction.m164605e()) != null) {
                OneKeyMessagingCard.Action1 action = onUIPrimaryButton.getAction();
                function1M164605e.invoke((action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (resource = onUILinkAction.getResource()) == null) ? null : resource.getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172067g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(871272780, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.PrimaryButton.<anonymous> (OneKeyMessagingCardBanner.kt:314)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardPrimaryButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340252f), null, this.f218884d.getPrimary(), false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(1112183009);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f218884d) | interfaceC3048a.mo12203Q(this.f218885e) | interfaceC3048a.mo12203Q(this.f218886f) | interfaceC3048a.mo12268t(this.f218887g);
            final OneKeyMessagingCard.OnUIPrimaryButton onUIPrimaryButton = this.f218884d;
            final InterfaceC74590v interfaceC74590v = this.f218885e;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f218886f;
            final OneKeyMessagingCardAction oneKeyMessagingCardAction = this.f218887g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55294m0.d.m172066h(onUIPrimaryButton, interfaceC74590v, uISPrimePageIdentity, oneKeyMessagingCardAction);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m172067g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.m0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyMessagingCard.OnUITertiaryButton f218888d;

        /* renamed from: e */
        public final /* synthetic */ boolean f218889e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f218890f;

        /* renamed from: g */
        public final /* synthetic */ UISPrimePageIdentity f218891g;

        /* renamed from: h */
        public final /* synthetic */ OneKeyMessagingCardAction f218892h;

        public e(OneKeyMessagingCard.OnUITertiaryButton onUITertiaryButton, boolean z14, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            this.f218888d = onUITertiaryButton;
            this.f218889e = z14;
            this.f218890f = interfaceC74590v;
            this.f218891g = uISPrimePageIdentity;
            this.f218892h = oneKeyMessagingCardAction;
        }

        /* renamed from: h */
        public static final Unit m172069h(OneKeyMessagingCard.OnUITertiaryButton onUITertiaryButton, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            Function1<String, Unit> function1M164605e;
            OneKeyMessagingCard.OnUILinkAction1 onUILinkAction;
            OneKeyMessagingCard.Resource2 resource;
            C73890v0.m233047e(C55294m0.m172036c0(onUITertiaryButton), interfaceC74590v, uISPrimePageIdentity);
            if (oneKeyMessagingCardAction != null && (function1M164605e = oneKeyMessagingCardAction.m164605e()) != null) {
                OneKeyMessagingCard.Action2 action = onUITertiaryButton.getAction();
                function1M164605e.invoke((action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (resource = onUILinkAction.getResource()) == null) ? null : resource.getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172070g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-945341930, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.TertiaryButton.<anonymous> (OneKeyMessagingCardBanner.kt:288)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardTertiaryButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null), null, this.f218888d.getPrimary(), this.f218889e, false, false, null, 114, null);
            interfaceC3048a.mo12271u(1352066465);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f218888d) | interfaceC3048a.mo12203Q(this.f218890f) | interfaceC3048a.mo12203Q(this.f218891g) | interfaceC3048a.mo12268t(this.f218892h);
            final OneKeyMessagingCard.OnUITertiaryButton onUITertiaryButton = this.f218888d;
            final InterfaceC74590v interfaceC74590v = this.f218890f;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f218891g;
            final OneKeyMessagingCardAction oneKeyMessagingCardAction = this.f218892h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.o0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55294m0.e.m172069h(onUITertiaryButton, interfaceC74590v, uISPrimePageIdentity, oneKeyMessagingCardAction);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m172070g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final LoyaltyIconInfoContentSection m172005A(InterfaceC53449i1<LoyaltyIconInfoContentSection> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: B */
    public static final void m172006B(InterfaceC53449i1<LoyaltyIconInfoContentSection> interfaceC53449i1, LoyaltyIconInfoContentSection loyaltyIconInfoContentSection) {
        interfaceC53449i1.setValue(loyaltyIconInfoContentSection);
    }

    /* renamed from: C */
    public static final Unit m172007C(InterfaceC53449i1 interfaceC53449i1) {
        m172006B(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m172008D(OneKeyMessagingCard oneKeyMessagingCard, AbstractC52073a abstractC52073a, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172059z(oneKeyMessagingCard, abstractC52073a, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0175  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172009E(androidx.compose.p019ui.Modifier r17, final p655uw.OneKeyMessagingCard r18, final mj2.OneKeyMessagingCardAction r19, boolean r20, s72.UISPrimePageIdentity r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55294m0.m172009E(androidx.compose.ui.Modifier, uw.u, mj2.q, boolean, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m172010F(Modifier modifier, OneKeyMessagingCard oneKeyMessagingCard, OneKeyMessagingCardAction oneKeyMessagingCardAction, boolean z14, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172009E(modifier, oneKeyMessagingCard, oneKeyMessagingCardAction, z14, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* renamed from: G */
    public static final void m172011G(final OneKeyMessagingCard.Graphic graphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ?? r14;
        int i16;
        String str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1012033748);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1012033748, i15, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyCardIcon (OneKeyMessagingCardBanner.kt:180)");
            }
            OneKeyMessagingCard.OnIllustration onIllustration = graphic.getOnIllustration();
            interfaceC3048aMo12172C.mo12271u(368782026);
            if (onIllustration == null) {
                str = null;
                i16 = 1;
                r14 = 0;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, onIllustration.getId());
                interfaceC3048aMo12172C.mo12271u(-426854303);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: nj2.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C55294m0.m172012H((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onIllustration.getUrl(), false, null, false, 14, null);
                String description = onIllustration.getDescription();
                r14 = 0;
                i16 = 1;
                str = null;
                C18399a0.m45666b(remote, modifierM241498f, description, null, null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 0, 0, 8184);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            OneKeyMessagingCard.OnMark onMark = graphic.getOnMark();
            interfaceC3048aMo12172C.mo12271u(368794078);
            if (onMark != null) {
                Integer numM195972m = C62963h.m195972m(onMark.getToken(), str, interfaceC3048aMo12172C, r14, i16);
                interfaceC3048aMo12172C.mo12271u(368795715);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48354f2(interfaceC3048aMo12172C, C18518c.f60318b)), onMark.getToken());
                    interfaceC3048aMo12172C.mo12271u(1019783752);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: nj2.j0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C55294m0.m172013I((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18430g0.m45932a(iIntValue, C77028m.m241498f(modifierM15206a2, r14, (Function1) objMo12199O2, i16, str), onMark.getDescription(), interfaceC3048aMo12172C, 0, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            OneKeyMessagingCard.OnIcon onIcon = graphic.getOnIcon();
            if (onIcon != null) {
                Integer numM195972m2 = C62963h.m195972m(onIcon.getIcon().getToken(), str, interfaceC3048aMo12172C, r14, i16);
                interfaceC3048aMo12172C.mo12271u(368810515);
                if (numM195972m2 != null) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18470y.m46501b(C71326e.m223049c(numM195972m2.intValue(), interfaceC3048aMo12172C, r14), C68031g.m213507b(onIcon.getIcon().getSize()), C3519q2.m15206a(Modifier.INSTANCE, onIcon.getIcon().getToken()), onIcon.getIcon().getDescription(), C68032h.m213511b(onIcon.getIcon().getTheme()), interfaceC3048a2, 0, 0);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172014J(graphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m172012H(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m172013I(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m172014J(OneKeyMessagingCard.Graphic graphic, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172011G(graphic, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172015K(@org.jetbrains.annotations.NotNull final p655uw.OneKeyMessagingCard r15, androidx.compose.p019ui.Modifier r16, sb3.EnumC68178c r17, mj2.OneKeyMessagingCardAction r18, s72.UISPrimePageIdentity r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55294m0.m172015K(uw.u, androidx.compose.ui.Modifier, sb3.c, mj2.q, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m172016L(OneKeyMessagingCard oneKeyMessagingCard, Modifier modifier, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172015K(oneKeyMessagingCard, modifier, enumC68178c, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m172017M(final OneKeyMessagingCard oneKeyMessagingCard, final EnumC68178c enumC68178c, final boolean z14, final OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        EnumC68178c enumC68178c2;
        InterfaceC3048a interfaceC3048a2;
        String referrerId;
        final UISPrimePageIdentity uISPrimePageIdentity2 = uISPrimePageIdentity;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(585291739);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(oneKeyMessagingCard) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            enumC68178c2 = enumC68178c;
        } else {
            enumC68178c2 = enumC68178c;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(enumC68178c2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(oneKeyMessagingCardAction) ? 2048 : 1024;
        }
        int i17 = i15 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity2) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity2) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(585291739, i16, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyMessagingCard (OneKeyMessagingCardBanner.kt:106)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            OneKeyMessagingCard.ImpressionTracking impressionTracking = oneKeyMessagingCard.getImpressionTracking();
            final ClientSideAnalytics clientSideAnalytics = impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null;
            String str = (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) ? "oneKeyMessagingCard" : referrerId;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCard");
            interfaceC3048aMo12172C.mo12271u(534296085);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 57344) == 16384 || ((i16 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity2)));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55294m0.m172018N(clientSideAnalytics, tracking, uISPrimePageIdentity2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(true, C78233p.m245735z(modifierM15206a, str, null, false, false, false, null, (Function0) objMo12199O, 62, null), null, EnumC68177b.f272713e, enumC68178c2, false, false, false, null, null, C76975c.m241308e(-1620161763, true, new c(oneKeyMessagingCard, z14, oneKeyMessagingCardAction, uISPrimePageIdentity2), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i16 << 9) & 57344) | 3078, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final UISPrimePageIdentity uISPrimePageIdentity3 = uISPrimePageIdentity2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172019O(oneKeyMessagingCard, enumC68178c, z14, oneKeyMessagingCardAction, uISPrimePageIdentity3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m172018N(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity) {
        if (clientSideAnalytics != null) {
            C73890v0.m233047e(clientSideAnalytics, interfaceC74590v, uISPrimePageIdentity);
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m172019O(OneKeyMessagingCard oneKeyMessagingCard, EnumC68178c enumC68178c, boolean z14, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172017M(oneKeyMessagingCard, enumC68178c, z14, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m172020P(OneKeyMessagingCard oneKeyMessagingCard, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        UISPrimePageIdentity uISPrimePageIdentity2;
        final OneKeyMessagingCard oneKeyMessagingCard2 = oneKeyMessagingCard;
        final UISPrimePageIdentity uISPrimePageIdentity3 = uISPrimePageIdentity;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1846886858);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(oneKeyMessagingCard2) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity3) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity3) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Unit unit = null;
            if (i17 != 0) {
                uISPrimePageIdentity3 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1846886858, i18, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyMessagingCardContent (OneKeyMessagingCardBanner.kt:160)");
            }
            String oneKeyMessagingCardHeading = oneKeyMessagingCard2.getOneKeyMessagingCardHeading();
            interfaceC3048aMo12172C.mo12271u(-1605001420);
            if (oneKeyMessagingCardHeading == null) {
                uISPrimePageIdentity2 = uISPrimePageIdentity3;
            } else {
                m172054u(oneKeyMessagingCardHeading, interfaceC3048aMo12172C, 0);
                uISPrimePageIdentity2 = uISPrimePageIdentity3;
                m172059z(oneKeyMessagingCard2, new AbstractC52073a.c(null, null, 0, null, 15, null), uISPrimePageIdentity2, interfaceC3048aMo12172C, ((i18 << 3) & 896) | (i18 & 14) | (AbstractC52073a.c.f208127f << 3) | (UISPrimePageIdentity.f272094d << 6), 0);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                oneKeyMessagingCard2 = oneKeyMessagingCard;
                m172059z(oneKeyMessagingCard2, new AbstractC52073a.d(null, null, 0, null, 15, null), uISPrimePageIdentity2, interfaceC3048aMo12172C, ((i18 << 3) & 896) | (i18 & 14) | (AbstractC52073a.d.f208128f << 3) | (UISPrimePageIdentity.f272094d << 6), 0);
            } else {
                oneKeyMessagingCard2 = oneKeyMessagingCard;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            uISPrimePageIdentity3 = uISPrimePageIdentity2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172021Q(oneKeyMessagingCard2, uISPrimePageIdentity3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m172021Q(OneKeyMessagingCard oneKeyMessagingCard, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172020P(oneKeyMessagingCard, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m172022R(final OneKeyMessagingCard.OnUIPrimaryButton onUIPrimaryButton, final InterfaceC74590v interfaceC74590v, final OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-408040308);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(onUIPrimaryButton) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(oneKeyMessagingCardAction) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-408040308, i16, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.PrimaryButton (OneKeyMessagingCardBanner.kt:312)");
            }
            C53482q.m167585a(C2815t1.m11189b().m167645d(Boolean.FALSE), C76975c.m241308e(871272780, true, new d(onUIPrimaryButton, interfaceC74590v, uISPrimePageIdentity, oneKeyMessagingCardAction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final UISPrimePageIdentity uISPrimePageIdentity2 = uISPrimePageIdentity;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172023S(onUIPrimaryButton, interfaceC74590v, oneKeyMessagingCardAction, uISPrimePageIdentity2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m172023S(OneKeyMessagingCard.OnUIPrimaryButton onUIPrimaryButton, InterfaceC74590v interfaceC74590v, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172022R(onUIPrimaryButton, interfaceC74590v, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m172024T(final OneKeyMessagingCard.OnUITertiaryButton onUITertiaryButton, final boolean z14, final InterfaceC74590v interfaceC74590v, final OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        OneKeyMessagingCardAction oneKeyMessagingCardAction2;
        final UISPrimePageIdentity uISPrimePageIdentity2;
        UISPrimePageIdentity uISPrimePageIdentity3 = uISPrimePageIdentity;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(117794134);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(onUITertiaryButton) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            oneKeyMessagingCardAction2 = oneKeyMessagingCardAction;
        } else {
            oneKeyMessagingCardAction2 = oneKeyMessagingCardAction;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(oneKeyMessagingCardAction2) ? 2048 : 1024;
            }
        }
        int i17 = i15 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity3) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uISPrimePageIdentity2 = uISPrimePageIdentity3;
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity3 = null;
            }
            UISPrimePageIdentity uISPrimePageIdentity4 = uISPrimePageIdentity3;
            if (C3049b.m12463J()) {
                C3049b.m12472S(117794134, i16, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.TertiaryButton (OneKeyMessagingCardBanner.kt:286)");
            }
            C53482q.m167585a(C2815t1.m11189b().m167645d(Boolean.FALSE), C76975c.m241308e(-945341930, true, new e(onUITertiaryButton, z14, interfaceC74590v, uISPrimePageIdentity4, oneKeyMessagingCardAction2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            uISPrimePageIdentity2 = uISPrimePageIdentity4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172025U(onUITertiaryButton, z14, interfaceC74590v, oneKeyMessagingCardAction, uISPrimePageIdentity2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m172025U(OneKeyMessagingCard.OnUITertiaryButton onUITertiaryButton, boolean z14, InterfaceC74590v interfaceC74590v, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172024T(onUITertiaryButton, z14, interfaceC74590v, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final ClientSideAnalytics m172034b0(@NotNull OneKeyMessagingCard.OnUIPrimaryButton onUIPrimaryButton) {
        OneKeyMessagingCard.OnUILinkAction onUILinkAction;
        OneKeyMessagingCard.Analytics1 analytics;
        Intrinsics.checkNotNullParameter(onUIPrimaryButton, "<this>");
        OneKeyMessagingCard.Action1 action = onUIPrimaryButton.getAction();
        if (action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (analytics = onUILinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: c0 */
    public static final ClientSideAnalytics m172036c0(@NotNull OneKeyMessagingCard.OnUITertiaryButton onUITertiaryButton) {
        OneKeyMessagingCard.OnUILinkAction1 onUILinkAction;
        OneKeyMessagingCard.Analytics2 analytics;
        Intrinsics.checkNotNullParameter(onUITertiaryButton, "<this>");
        OneKeyMessagingCard.Action2 action = onUITertiaryButton.getAction();
        if (action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (analytics = onUILinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: r */
    public static final void m172051r(final Modifier modifier, OneKeyMessagingCard.Disclaimer disclaimer, final OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        OneKeyMessagingCard.Disclaimer disclaimer2;
        Modifier modifier2;
        Unit unit;
        final UISPrimePageIdentity uISPrimePageIdentity2 = uISPrimePageIdentity;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1245215020);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            disclaimer2 = disclaimer;
        } else {
            disclaimer2 = disclaimer;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(disclaimer2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(oneKeyMessagingCardAction) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity2) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1245215020, i16, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.DisclaimerSection (OneKeyMessagingCardBanner.kt:409)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "oneKeyMessagingCardDisclaimer");
            OneKeyMessagingCard.OnEGDSStandardLink onEGDSStandardLink = disclaimer2.getOnEGDSStandardLink();
            final EgdsStandardLink egdsStandardLink = onEGDSStandardLink != null ? onEGDSStandardLink.getEgdsStandardLink() : null;
            interfaceC3048aMo12172C.mo12271u(113263687);
            if (egdsStandardLink == null) {
                modifier2 = modifierM15206a;
                unit = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(1453574206);
                boolean zMo12203Q = ((i16 & 7168) == 2048 || ((i16 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity2))) | interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: nj2.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55294m0.m172052s(egdsStandardLink, tracking, uISPrimePageIdentity2, oneKeyMessagingCardAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifierM15206a;
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O, modifier2, 0.0f, null, interfaceC3048aMo12172C, 0, 24);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                OneKeyMessagingCard.OnEGDSStylizedText1 onEGDSStylizedText = disclaimer2.getOnEGDSStylizedText();
                EgdsStylizedText egdsStylizedText = onEGDSStylizedText != null ? onEGDSStylizedText.getEgdsStylizedText() : null;
                if (egdsStylizedText != null) {
                    C62919e0.m195855b(modifier2, egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, 0, 28);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final UISPrimePageIdentity uISPrimePageIdentity3 = uISPrimePageIdentity2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final OneKeyMessagingCard.Disclaimer disclaimer3 = disclaimer2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172053t(modifier, disclaimer3, oneKeyMessagingCardAction, uISPrimePageIdentity3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m172052s(EgdsStandardLink egdsStandardLink, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
        Function1<String, Unit> function1M164606f;
        C73890v0.m233047e(egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics(), interfaceC74590v, uISPrimePageIdentity);
        if (oneKeyMessagingCardAction != null && (function1M164606f = oneKeyMessagingCardAction.m164606f()) != null) {
            function1M164606f.invoke(egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m172053t(Modifier modifier, OneKeyMessagingCard.Disclaimer disclaimer, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172051r(modifier, disclaimer, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m172054u(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1237084932);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1237084932, i15, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.HeadingSection (OneKeyMessagingCardBanner.kt:333)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardHeader"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.d.f208128f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172055v(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m172055v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172054u(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m172056w(final OneKeyMessagingCard.Link link, final boolean z14, final InterfaceC74590v interfaceC74590v, final OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        boolean z15;
        final UISPrimePageIdentity uISPrimePageIdentity2 = uISPrimePageIdentity;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1446422659);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(link) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            z15 = z14;
        } else {
            z15 = z14;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(oneKeyMessagingCardAction) ? 2048 : 1024;
        }
        int i17 = i15 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity2) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity2) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1446422659, i16, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.Link (OneKeyMessagingCardBanner.kt:259)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardLink");
            AbstractC72106j.c cVar = new AbstractC72106j.c(link.getText(), EnumC72105i.f289076g, z15, false, 0.0f, 0, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(1584990612);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(link) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((57344 & i16) == 16384 || ((i16 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity2))) | ((i16 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55294m0.m172057x(link, oneKeyMessagingCardAction, interfaceC74590v, uISPrimePageIdentity2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final UISPrimePageIdentity uISPrimePageIdentity3 = uISPrimePageIdentity2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172058y(link, z14, interfaceC74590v, oneKeyMessagingCardAction, uISPrimePageIdentity3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m172057x(OneKeyMessagingCard.Link link, OneKeyMessagingCardAction oneKeyMessagingCardAction, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity) {
        Function1<String, Unit> function1M164606f;
        C73890v0.m233047e(link.getAction().getAnalytics().getClientSideAnalytics(), interfaceC74590v, uISPrimePageIdentity);
        if (oneKeyMessagingCardAction != null && (function1M164606f = oneKeyMessagingCardAction.m164606f()) != null) {
            function1M164606f.invoke(link.getAction().getResource().getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m172058y(OneKeyMessagingCard.Link link, boolean z14, InterfaceC74590v interfaceC74590v, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172056w(link, z14, interfaceC74590v, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m172059z(@NotNull final OneKeyMessagingCard oneKeyMessagingCard, @NotNull final AbstractC52073a defaultTextStyle, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final UISPrimePageIdentity uISPrimePageIdentity2;
        UISPrimePageIdentity uISPrimePageIdentity3 = uISPrimePageIdentity;
        Intrinsics.checkNotNullParameter(oneKeyMessagingCard, "oneKeyMessagingCard");
        Intrinsics.checkNotNullParameter(defaultTextStyle, "defaultTextStyle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-361360337);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(oneKeyMessagingCard) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(defaultTextStyle) : interfaceC3048aMo12172C.mo12203Q(defaultTextStyle) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity3) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity3) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uISPrimePageIdentity2 = uISPrimePageIdentity3;
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity3 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-361360337, i16, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.MessageSection (OneKeyMessagingCardBanner.kt:349)");
            }
            interfaceC3048aMo12172C.mo12271u(1447351310);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1447355661);
            if (m172005A(interfaceC53449i1) != null) {
                LoyaltyIconInfoContentSection loyaltyIconInfoContentSectionM172005A = m172005A(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(1447358714);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: nj2.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55294m0.m172007C(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C34640c1.m103290b(loyaltyIconInfoContentSectionM172005A, (Function0) objMo12199O2, interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            UISPrimePageIdentity uISPrimePageIdentity4 = uISPrimePageIdentity3;
            C1997d0.m7318a(C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardMessage"), null, null, 0, 0, null, C76975c.m241308e(-1255324652, true, new a(oneKeyMessagingCard, defaultTextStyle, tracking, uISPrimePageIdentity4, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            uISPrimePageIdentity2 = uISPrimePageIdentity4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55294m0.m172008D(oneKeyMessagingCard, defaultTextStyle, uISPrimePageIdentity2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
