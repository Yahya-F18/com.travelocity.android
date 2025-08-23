package oy2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2815t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18464v;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsStylizedText;
import io.ably.lib.transport.Defaults;
import ix2.ClientSideAttributes;
import ix2.InterfaceC35731n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.EnumC50355ru;
import md0.bn1;
import md0.tn3;
import md0.vo1;
import md0.yj0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import oy2.C59082d0;
import p197e2.C23846d;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import p618te.DynamicCardActionFragment;
import p618te.DynamicCardContentFragment;
import p618te.DynamicCardGroupFragment;
import p618te.VacDynamicCardFragment;
import p618te.VacIcon;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p724x1.C81407g0;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qq1.C62919e0;
import qr1.C62963h;
import re.VacAnalyticsFragment;
import s72.C68031g;
import s72.C68032h;
import s72.C68039o;
import sb3.EGDSCardContent;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: DynamicCard.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u009a\u0001\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001a\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001f\u001a\u00020\u00112\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u001f\u0010 \u001ar\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tH\u0007¢\u0006\u0004\b\"\u0010#\u001ar\u0010$\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tH\u0007¢\u0006\u0004\b$\u0010#\u001ar\u0010%\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tH\u0007¢\u0006\u0004\b%\u0010#\u001al\u0010'\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010&2Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tH\u0007¢\u0006\u0004\b'\u0010(\u001al\u0010*\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010)2Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tH\u0007¢\u0006\u0004\b*\u0010+\u001aj\u0010,\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020)2Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tH\u0003¢\u0006\u0004\b,\u0010+\u001aj\u0010-\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020)2Q\u0010\u0012\u001aM\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tH\u0003¢\u0006\u0004\b-\u0010+\u001a\u0019\u00100\u001a\u00020/2\b\u0010\u0005\u001a\u0004\u0018\u00010.H\u0003¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020&H\u0003¢\u0006\u0004\b2\u00103\u001a\u0019\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b7\u00108\u001a+\u0010:\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010&2\u0006\u00109\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b:\u0010;\u001a\u0019\u0010=\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010<H\u0003¢\u0006\u0004\b=\u0010>¨\u0006B²\u0006\u000e\u0010@\u001a\u00020?8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020?8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020?8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "extraHeight", "Lte/m2;", "src", "Ln0/i1;", "", "overlaySelection", "Lkotlin/Function3;", "Lte/j0;", "Lkotlin/ParameterName;", "name", "cardActionFrag", "", TextNodeElement.JSON_PROPERTY_TEXT, "actionLocation", "", "handleAction", "Lix2/b;", "clientSideAttributes", "Y", "(Landroidx/compose/ui/Modifier;FLte/m2;Ln0/i1;Lkotlin/jvm/functions/Function3;Lix2/b;Landroidx/compose/runtime/a;II)V", "dynamicCard", "Lkotlin/Function0;", "dcElements", "S", "(Ln0/i1;Lte/m2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "", "Lte/m2$h;", "imageOverlays", "L", "(Ljava/util/List;Ln0/i1;Landroidx/compose/runtime/a;I)V", "dynamicCardFrag", "x", "(Lte/m2;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "A", "y", "Lte/l1;", "D", "(Lte/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lte/s1;", "G", "(Lte/s1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "I", "N", "Lmd0/vo1;", "Landroidx/compose/foundation/layout/g$e;", "l0", "(Lmd0/vo1;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/g$e;", Defaults.ABLY_VERSION_PARAM, "(Lte/l1;Landroidx/compose/runtime/a;I)V", "Lmd0/ru;", "buttonType", "Lxb3/k;", "i0", "(Lmd0/ru;)Lxb3/k;", "isIconLeading", "j0", "(Lte/l1;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lte/l1$e;", "Q", "(Lte/l1$e;Landroidx/compose/runtime/a;I)V", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oy2.d0 */
/* loaded from: classes2.dex */
public final class C59082d0 {

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy2.d0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSButtonAttributes f234913d;

        /* renamed from: e */
        public final /* synthetic */ Function3<DynamicCardActionFragment, String, String, Unit> f234914e;

        /* renamed from: f */
        public final /* synthetic */ DynamicCardContentFragment f234915f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EGDSButtonAttributes eGDSButtonAttributes, Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> function3, DynamicCardContentFragment dynamicCardContentFragment) {
            this.f234913d = eGDSButtonAttributes;
            this.f234914e = function3;
            this.f234915f = dynamicCardContentFragment;
        }

        /* renamed from: h */
        public static final Unit m184947h(Function3 function3, DynamicCardContentFragment dynamicCardContentFragment) {
            DynamicCardActionFragment dynamicCardActionFragment = dynamicCardContentFragment.getAction().getDynamicCardActionFragment();
            DynamicCardContentFragment.Text text = dynamicCardContentFragment.getText();
            function3.invoke(dynamicCardActionFragment, text != null ? text.getValue() : null, "Button");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m184948g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-963311700, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardContent.<anonymous>.<anonymous> (DynamicCard.kt:437)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            EGDSButtonAttributes eGDSButtonAttributes = this.f234913d;
            interfaceC3048a.mo12271u(1900109875);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f234914e) | interfaceC3048a.mo12203Q(this.f234915f);
            final Function3<DynamicCardActionFragment, String, String, Unit> function3 = this.f234914e;
            final DynamicCardContentFragment dynamicCardContentFragment = this.f234915f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oy2.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C59082d0.a.m184947h(function3, dynamicCardContentFragment);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7573h, null, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m184948g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy2.d0$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DynamicCardGroupFragment f234916d;

        /* renamed from: e */
        public final /* synthetic */ Function3<DynamicCardActionFragment, String, String, Unit> f234917e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(DynamicCardGroupFragment dynamicCardGroupFragment, Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> function3) {
            this.f234916d = dynamicCardGroupFragment;
            this.f234917e = function3;
        }

        /* renamed from: a */
        public final void m184949a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1375868456, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardGroupElements.<anonymous> (DynamicCard.kt:486)");
            }
            interfaceC3048a.mo12271u(-540908105);
            for (DynamicCardGroupFragment.GroupElement groupElement : this.f234916d.m226141a()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                Modifier modifierMo7513c = FlowRow.mo7513c(companion, companion2.m12806i());
                Function3<DynamicCardActionFragment, String, String, Unit> function3 = this.f234917e;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierMo7513c);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                String str = groupElement.get__typename();
                if (Intrinsics.m123810e(str, "DynamicCardContent")) {
                    interfaceC3048a.mo12271u(1983765228);
                    C59082d0.m184885D(groupElement.getDynamicCardContentFragment(), function3, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else if (Intrinsics.m123810e(str, "DynamicCardComposition")) {
                    interfaceC3048a.mo12271u(1983768870);
                    C59086g.m184962c(groupElement.getDynamicCardCompositionFragment(), interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1367367383);
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            if (Intrinsics.m123810e(this.f234916d.getSeparator(), Boolean.TRUE)) {
                C18452r.m46347a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m184949a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy2.d0$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<VacDynamicCardFragment.ImageOverlay> f234918d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f234919e;

        public c(List<VacDynamicCardFragment.ImageOverlay> list, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f234918d = list;
            this.f234919e = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m184951h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m184952g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            VacDynamicCardFragment.Action action;
            DynamicCardActionFragment dynamicCardActionFragment;
            DynamicCardActionFragment.Event event;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1656116051, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardImageOverlay.<anonymous> (DynamicCard.kt:293)");
            }
            for (VacDynamicCardFragment.ImageOverlay imageOverlay : this.f234918d) {
                interfaceC3048a.mo12271u(-1230920312);
                VacDynamicCardFragment.OnDynamicCardOverlayToggle onDynamicCardOverlayToggle = imageOverlay.getOnDynamicCardOverlayToggle();
                if (Intrinsics.m123810e((onDynamicCardOverlayToggle == null || (action = onDynamicCardOverlayToggle.getAction()) == null || (dynamicCardActionFragment = action.getDynamicCardActionFragment()) == null || (event = dynamicCardActionFragment.getEvent()) == null) ? null : event.getEventId(), "DCF_TRIPS_FAVORITE")) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    boolean zBooleanValue = this.f234919e.getValue().booleanValue();
                    interfaceC3048a.mo12271u(-1230909366);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f234919e);
                    final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f234919e;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: oy2.e0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C59082d0.c.m184951h(interfaceC53449i1, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    C18464v.m46459d(companion, zBooleanValue, (Function1) objMo12199O, "Favorite Selected", "Favorite Unselected", "Favorite Selected", "Favorite Unselected", interfaceC3048a2, 1797126, 0);
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m184952g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy2.d0$d */
    public static final class d implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<VacDynamicCardFragment.ImageOverlay> f234920d;

        public d(List<VacDynamicCardFragment.ImageOverlay> list) {
            this.f234920d = list;
        }

        /* renamed from: a */
        public final void m184953a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1362641878, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardImageOverlay.<anonymous> (DynamicCard.kt:320)");
            }
            Iterator<VacDynamicCardFragment.ImageOverlay> it = this.f234920d.iterator();
            while (it.hasNext()) {
                VacDynamicCardFragment.OnDynamicCardOverlayText onDynamicCardOverlayText = it.next().getOnDynamicCardOverlayText();
                interfaceC3048a.mo12271u(-1230876135);
                if (onDynamicCardOverlayText == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C18465v0.m46468a(onDynamicCardOverlayText.getTitle(), new AbstractC52073a.f(EnumC52076d.f208150g, EnumC52075c.f208140k, 0, null, 12, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.f.f208130f << 3, 60);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m184953a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy2.d0$e */
    public static final class e implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DynamicCardGroupFragment f234921d;

        /* renamed from: e */
        public final /* synthetic */ Function3<DynamicCardActionFragment, String, String, Unit> f234922e;

        /* JADX WARN: Multi-variable type inference failed */
        public e(DynamicCardGroupFragment dynamicCardGroupFragment, Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> function3) {
            this.f234921d = dynamicCardGroupFragment;
            this.f234922e = function3;
        }

        /* renamed from: a */
        public final void m184954a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(32391090, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardInlineContent.<anonymous> (DynamicCard.kt:512)");
            }
            for (DynamicCardGroupFragment.InlineContent inlineContent : this.f234921d.m226142b()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                Modifier modifierMo7513c = FlowRow.mo7513c(companion, companion2.m12806i());
                Function3<DynamicCardActionFragment, String, String, Unit> function3 = this.f234922e;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierMo7513c);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C59082d0.m184885D(inlineContent.getDynamicCardContentFragment(), function3, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m184954a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy2.d0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f234923d;

        /* compiled from: DynamicCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: oy2.d0$f$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f234924d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f234924d = function2;
            }

            /* renamed from: a */
            public final void m184956a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1672501082, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.LayoutDynamicCard.<anonymous>.<anonymous> (DynamicCard.kt:159)");
                }
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f234924d;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
                function2.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m184956a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f234923d = function2;
        }

        /* renamed from: a */
        public final void m184955a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(573802536, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.LayoutDynamicCard.<anonymous> (DynamicCard.kt:157)");
            }
            C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(-1672501082, true, new a(this.f234923d), interfaceC3048a, 54), 2, null), null, interfaceC3048a, EGDSCardContent.f272734d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m184955a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy2.d0$g */
    public static final class g implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f234925d;

        /* renamed from: e */
        public final /* synthetic */ VacDynamicCardFragment f234926e;

        /* renamed from: f */
        public final /* synthetic */ float f234927f;

        /* renamed from: g */
        public final /* synthetic */ Function3<DynamicCardActionFragment, String, String, Unit> f234928g;

        /* compiled from: DynamicCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: oy2.d0$g$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ VacDynamicCardFragment f234929d;

            /* renamed from: e */
            public final /* synthetic */ float f234930e;

            /* renamed from: f */
            public final /* synthetic */ Function3<DynamicCardActionFragment, String, String, Unit> f234931f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(VacDynamicCardFragment vacDynamicCardFragment, float f14, Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> function3) {
                this.f234929d = vacDynamicCardFragment;
                this.f234930e = f14;
                this.f234931f = function3;
            }

            /* renamed from: a */
            public final void m184958a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1803431838, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.VacDynamicCardV3.<anonymous>.<anonymous> (DynamicCard.kt:138)");
                }
                C59082d0.m184943x(this.f234929d, this.f234930e, this.f234931f, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m184958a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53449i1<Boolean> interfaceC53449i1, VacDynamicCardFragment vacDynamicCardFragment, float f14, Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> function3) {
            this.f234925d = interfaceC53449i1;
            this.f234926e = vacDynamicCardFragment;
            this.f234927f = f14;
            this.f234928g = function3;
        }

        /* renamed from: a */
        public final void m184957a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(606878358, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.VacDynamicCardV3.<anonymous> (DynamicCard.kt:138)");
            }
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f234925d;
            VacDynamicCardFragment vacDynamicCardFragment = this.f234926e;
            C59082d0.m184900S(interfaceC53449i1, vacDynamicCardFragment, C76975c.m241308e(1803431838, true, new a(vacDynamicCardFragment, this.f234927f, this.f234928g), interfaceC3048a, 54), interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m184957a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy2.d0$h */
    public /* synthetic */ class h {

        /* renamed from: a */
        public static final /* synthetic */ int[] f234932a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f234933b;

        static {
            int[] iArr = new int[bn1.values().length];
            try {
                iArr[bn1.f188640g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bn1.f188641h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f234932a = iArr;
            int[] iArr2 = new int[vo1.values().length];
            try {
                iArr2[vo1.f204911i.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[vo1.f204909g.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[vo1.f204910h.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f234933b = iArr2;
        }
    }

    /* compiled from: DynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy2.d0$i */
    public static final class i implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f234934d;

        /* renamed from: e */
        public final /* synthetic */ DynamicCardContentFragment f234935e;

        /* renamed from: f */
        public final /* synthetic */ VacIcon f234936f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f234937g;

        public i(boolean z14, DynamicCardContentFragment dynamicCardContentFragment, VacIcon vacIcon, Modifier modifier) {
            this.f234934d = z14;
            this.f234935e = dynamicCardContentFragment;
            this.f234936f = vacIcon;
            this.f234937g = modifier;
        }

        /* renamed from: a */
        public final void m184959a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Integer numM195972m;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1260930904, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.getContentBaseView.<anonymous> (DynamicCard.kt:576)");
            }
            interfaceC3048a.mo12271u(608069924);
            if (!this.f234934d) {
                DynamicCardContentFragment dynamicCardContentFragment = this.f234935e;
                C59082d0.m184898Q(dynamicCardContentFragment != null ? dynamicCardContentFragment.getText() : null, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(608072827);
            VacIcon vacIcon = this.f234936f;
            if ((vacIcon != null ? vacIcon.getId() : null) == null || (numM195972m = C62963h.m195972m(this.f234936f.getId(), "icon__", interfaceC3048a, 48, 0)) == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                VacIcon vacIcon2 = this.f234936f;
                interfaceC3048a2 = interfaceC3048a;
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048a, 0), C68031g.m213507b(vacIcon2.getSize()), this.f234937g, vacIcon2.getDescription(), C68032h.m213511b(vacIcon2.getTheme()), interfaceC3048a2, 0, 0);
            }
            interfaceC3048a2.mo12262r();
            if (this.f234934d) {
                DynamicCardContentFragment dynamicCardContentFragment2 = this.f234935e;
                C59082d0.m184898Q(dynamicCardContentFragment2 != null ? dynamicCardContentFragment2.getText() : null, interfaceC3048a2, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m184959a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184882A(@org.jetbrains.annotations.NotNull final p618te.VacDynamicCardFragment r10, final float r11, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super p618te.DynamicCardActionFragment, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oy2.C59082d0.m184882A(te.m2, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: B */
    public static final Unit m184883B(VacDynamicCardFragment vacDynamicCardFragment, float f14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184882A(vacDynamicCardFragment, f14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m184884C(VacDynamicCardFragment vacDynamicCardFragment, float f14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184943x(vacDynamicCardFragment, f14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m184885D(DynamicCardContentFragment dynamicCardContentFragment, @NotNull final Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC82436f leading;
        DynamicCardContentFragment.Badge badge;
        String text;
        DynamicCardContentFragment.Icon icon;
        final DynamicCardContentFragment dynamicCardContentFragment2 = dynamicCardContentFragment;
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(93892566);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dynamicCardContentFragment2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(93892566, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardContent (DynamicCard.kt:416)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = null;
            VacIcon vacIcon = (dynamicCardContentFragment2 == null || (icon = dynamicCardContentFragment2.getIcon()) == null) ? null : icon.getVacIcon();
            if (dynamicCardContentFragment2 == null || (badge = dynamicCardContentFragment2.getBadge()) == null || (text = badge.getText()) == null || !(!StringsKt.m130339n0(text))) {
                if ((dynamicCardContentFragment2 != null ? dynamicCardContentFragment2.getAction() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(697790309);
                    DynamicCardActionFragment.Properties properties = dynamicCardContentFragment2.getAction().getDynamicCardActionFragment().getProperties();
                    if ((properties != null ? properties.getButtonType() : null) != null) {
                        interfaceC3048aMo12172C.mo12271u(299606243);
                        interfaceC3048aMo12172C.mo12271u(299608332);
                        if ((vacIcon != null ? vacIcon.getId() : null) != null) {
                            Integer numM195972m = C62963h.m195972m(vacIcon.getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
                            leading = numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), null, 2, null) : null;
                        } else {
                            leading = AbstractC82436f.d.f340245d;
                        }
                        AbstractC82436f abstractC82436f = leading;
                        interfaceC3048aMo12172C.mo12262r();
                        DynamicCardActionFragment.Properties properties2 = dynamicCardContentFragment2.getAction().getDynamicCardActionFragment().getProperties();
                        if (abstractC82436f != null) {
                            DynamicCardContentFragment.Text text2 = dynamicCardContentFragment2.getText();
                            eGDSButtonAttributes = new EGDSButtonAttributes(m184925i0(properties2.getButtonType()), abstractC82436f, text2 != null ? text2.getValue() : null, false, !(properties2.getDisabled() != null ? r1.booleanValue() : false), false, null, 104, null);
                        }
                        if (eGDSButtonAttributes != null) {
                            C53482q.m167585a(C2815t1.m11189b().m167645d(Boolean.FALSE), C76975c.m241308e(-963311700, true, new a(eGDSButtonAttributes, handleAction, dynamicCardContentFragment2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (dynamicCardContentFragment2.getAction().getDynamicCardActionFragment().getDialog() != null) {
                        interfaceC3048aMo12172C.mo12271u(699025008);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(299648360);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dynamicCardContentFragment2) | ((i15 & 112) == 32);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: oy2.k
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C59082d0.m184886E(handleAction, dynamicCardContentFragment2);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m184927j0(dynamicCardContentFragment2, false, C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), interfaceC3048aMo12172C, (i15 & 14) | 48, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(699303698);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    Unit unit = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12262r();
                    dynamicCardContentFragment2 = dynamicCardContentFragment;
                } else {
                    interfaceC3048aMo12172C.mo12271u(699316997);
                    dynamicCardContentFragment2 = dynamicCardContentFragment;
                    m184927j0(dynamicCardContentFragment2, true, null, interfaceC3048aMo12172C, (i15 & 14) | 48, 4);
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(697673067);
                m184941v(dynamicCardContentFragment2, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184887F(dynamicCardContentFragment2, handleAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m184886E(Function3 function3, DynamicCardContentFragment dynamicCardContentFragment) {
        DynamicCardActionFragment dynamicCardActionFragment = dynamicCardContentFragment.getAction().getDynamicCardActionFragment();
        DynamicCardContentFragment.Text text = dynamicCardContentFragment.getText();
        function3.invoke(dynamicCardActionFragment, text != null ? text.getValue() : null, "text/icon");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m184887F(DynamicCardContentFragment dynamicCardContentFragment, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184885D(dynamicCardContentFragment, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m184888G(final DynamicCardGroupFragment dynamicCardGroupFragment, @NotNull final Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(131089046);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dynamicCardGroupFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(131089046, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardGroup (DynamicCard.kt:464)");
            }
            if (dynamicCardGroupFragment != null) {
                if (dynamicCardGroupFragment.m226141a() != null) {
                    interfaceC3048aMo12172C.mo12271u(581774122);
                    m184890I(dynamicCardGroupFragment, handleAction, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (dynamicCardGroupFragment.m226142b() != null) {
                    interfaceC3048aMo12172C.mo12271u(581876298);
                    m184895N(dynamicCardGroupFragment, handleAction, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(581940685);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184889H(dynamicCardGroupFragment, handleAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m184889H(DynamicCardGroupFragment dynamicCardGroupFragment, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184888G(dynamicCardGroupFragment, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m184890I(final DynamicCardGroupFragment dynamicCardGroupFragment, final Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1449423725);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dynamicCardGroupFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1449423725, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardGroupElements (DynamicCard.kt:479)");
            }
            List<DynamicCardGroupFragment.GroupElement> listM226141a = dynamicCardGroupFragment.m226141a();
            if (listM226141a == null || listM226141a.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C59082d0.m184891J(dynamicCardGroupFragment, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C1997d0.m7318a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), m184931l0(dynamicCardGroupFragment.getInlineJustify(), interfaceC3048aMo12172C, 0), C2008g.f10113a.m7436q(C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b), InterfaceC3070c.INSTANCE.m12806i()), 0, 0, null, C76975c.m241308e(1375868456, true, new b(dynamicCardGroupFragment, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: oy2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184892K(dynamicCardGroupFragment, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m184891J(DynamicCardGroupFragment dynamicCardGroupFragment, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184890I(dynamicCardGroupFragment, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m184892K(DynamicCardGroupFragment dynamicCardGroupFragment, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184890I(dynamicCardGroupFragment, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* renamed from: L */
    public static final void m184893L(final List<VacDynamicCardFragment.ImageOverlay> list, @NotNull final InterfaceC53449i1<Boolean> overlaySelection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float f14;
        ?? r04;
        VacDynamicCardFragment.OnDynamicCardOverlayToggle onDynamicCardOverlayToggle;
        yj0 position;
        yj0 position2;
        Intrinsics.checkNotNullParameter(overlaySelection, "overlaySelection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1420109976);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(overlaySelection) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1420109976, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardImageOverlay (DynamicCard.kt:271)");
            }
            List<VacDynamicCardFragment.ImageOverlay> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<VacDynamicCardFragment.ImageOverlay> it = list.iterator();
                while (true) {
                    String rawValue = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    VacDynamicCardFragment.ImageOverlay next = it.next();
                    String str = next.get__typename();
                    if (Intrinsics.m123810e(str, "DynamicCardOverlayText")) {
                        VacDynamicCardFragment.OnDynamicCardOverlayText onDynamicCardOverlayText = next.getOnDynamicCardOverlayText();
                        if (onDynamicCardOverlayText != null && (position2 = onDynamicCardOverlayText.getPosition()) != null) {
                            rawValue = position2.getRawValue();
                        }
                    } else if (Intrinsics.m123810e(str, "DynamicCardOverlayToggle") && (onDynamicCardOverlayToggle = next.getOnDynamicCardOverlayToggle()) != null && (position = onDynamicCardOverlayToggle.getPosition()) != null) {
                        rawValue = position.getRawValue();
                    }
                    if (Intrinsics.m123810e(rawValue, "TOP_RIGHT")) {
                        arrayList.add(next);
                    } else if (Intrinsics.m123810e(rawValue, "BOTTOM_LEFT")) {
                        arrayList2.add(next);
                    }
                }
                interfaceC3048aMo12172C.mo12271u(1282075247);
                if (arrayList.isEmpty()) {
                    f14 = 0.0f;
                    r04 = 1;
                } else {
                    Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                    C2008g c2008g = C2008g.f10113a;
                    C2008g.m mVarM7427h = c2008g.m7427h();
                    C2008g.e eVarM7422c = c2008g.m7422c();
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1656116051, true, new c(arrayList, overlaySelection), interfaceC3048aMo12172C, 54);
                    r04 = 1;
                    f14 = 0.0f;
                    C1997d0.m7318a(modifierM7573h, eVarM7422c, mVarM7427h, 0, 0, null, interfaceC76973aM241308e, interfaceC3048aMo12172C, 1573302, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
                if (!arrayList2.isEmpty()) {
                    Modifier modifierM7569d = C2043r1.m7569d(Modifier.INSTANCE, f14, r04, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(modifierM7569d, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 6, null);
                    C2008g c2008g2 = C2008g.f10113a;
                    C1997d0.m7318a(modifierM7352o, c2008g2.m7426g(), c2008g2.m7420a(), 0, 0, null, C76975c.m241308e(1362641878, r04, new d(arrayList2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1573296, 56);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184894M(list, overlaySelection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m184894M(List list, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184893L(list, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m184895N(final DynamicCardGroupFragment dynamicCardGroupFragment, final Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(105946359);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dynamicCardGroupFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(105946359, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardInlineContent (DynamicCard.kt:505)");
            }
            List<DynamicCardGroupFragment.InlineContent> listM226142b = dynamicCardGroupFragment.m226142b();
            if (listM226142b == null || listM226142b.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C59082d0.m184896O(dynamicCardGroupFragment, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C2008g.e eVarM184931l0 = m184931l0(dynamicCardGroupFragment.getInlineJustify(), interfaceC3048aMo12172C, 0);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.m mVarM7436q = c2008g.m7436q(c18518c.m48112A5(interfaceC3048aMo12172C, i16), InterfaceC3070c.INSTANCE.m12806i());
            Modifier.Companion companion = Modifier.INSTANCE;
            C1997d0.m7318a(C2043r1.m7573h(companion, 0.0f, 1, null), eVarM184931l0, mVarM7436q, 0, 0, null, C76975c.m241308e(32391090, true, new e(dynamicCardGroupFragment, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 56);
            if (Intrinsics.m123810e(dynamicCardGroupFragment.getSeparator(), Boolean.TRUE)) {
                C18452r.m46347a(C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: oy2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184897P(dynamicCardGroupFragment, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m184896O(DynamicCardGroupFragment dynamicCardGroupFragment, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184895N(dynamicCardGroupFragment, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m184897P(DynamicCardGroupFragment dynamicCardGroupFragment, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184895N(dynamicCardGroupFragment, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m184898Q(final DynamicCardContentFragment.Text text, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1347453640);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1347453640, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardText (DynamicCard.kt:599)");
            }
            tn3 tn3Var = null;
            List<String> listM225851a = text != null ? text.m225851a() : null;
            if (listM225851a != null && listM225851a.isEmpty()) {
                tn3Var = tn3.f201664g;
            }
            if (text != null) {
                C62919e0.m195855b(Modifier.INSTANCE, new EgdsStylizedText(text.getValue(), text.getTheme(), tn3Var, String.valueOf(text.getSize())), 0, 0, 0, interfaceC3048aMo12172C, 6, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184899R(text, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m184899R(DynamicCardContentFragment.Text text, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184898Q(text, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m184900S(@NotNull InterfaceC53449i1<Boolean> interfaceC53449i1, @NotNull final VacDynamicCardFragment dynamicCard, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> dcElements, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1<Boolean> overlaySelection = interfaceC53449i1;
        Intrinsics.checkNotNullParameter(overlaySelection, "overlaySelection");
        Intrinsics.checkNotNullParameter(dynamicCard, "dynamicCard");
        Intrinsics.checkNotNullParameter(dcElements, "dcElements");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(130178841);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(overlaySelection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dynamicCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dcElements) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(130178841, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.LayoutDynamicCard (DynamicCard.kt:155)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(573802536, true, new f(dcElements), interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(274038540);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            VacDynamicCardFragment.Image image = dynamicCard.getImage();
            if ((image != null ? image.getUrl() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(-94541760);
                int i16 = i15;
                if (dynamicCard.getImagePosition() != null) {
                    interfaceC3048aMo12172C.mo12271u(-94517518);
                    bn1 imagePosition = dynamicCard.getImagePosition();
                    int i17 = imagePosition != null ? h.f234932a[imagePosition.ordinal()] : -1;
                    if (i17 == 1) {
                        interfaceC3048aMo12172C.mo12271u(-94471452);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
                        interfaceC3048aMo12172C.mo12271u(274050709);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: oy2.x
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C59082d0.m184903V(interfaceC53434f1, (C42769r) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM14163a = C3351x0.m14163a(modifierM7573h, (Function1) objMo12199O2);
                        C2008g c2008g = C2008g.f10113a;
                        C2008g.e eVarM7426g = c2008g.m7426g();
                        InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048aMo12172C, 0);
                        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14163a);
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
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                        C2038p1 c2038p1 = C2038p1.f10238a;
                        Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7574i(companion2, ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6764w(m184901T(interfaceC53434f1))), 1.0f, false, 2, null);
                        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                        C2044s c2044s = C2044s.f10280a;
                        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                        int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
                        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                        if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                            interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                            interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                        C2024l c2024l = C2024l.f10204a;
                        overlaySelection = interfaceC53449i1;
                        C18399a0.m45666b(new AbstractC62206h.Remote(dynamicCard.getImage().getUrl(), false, null, false, 14, null), null, null, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 0, 0, 8182);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        m184893L(dynamicCard.m225884g(), overlaySelection, interfaceC3048aMo12172C, (i16 << 3) & 112);
                        interfaceC3048aMo12172C.mo12244l();
                        interfaceC3048aMo12172C.mo12244l();
                        Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7569d(InterfaceC2035o1.m7538e(c2038p1, companion2, 2.0f, false, 2, null), 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
                        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
                        C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion4.m14358b();
                        if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                            interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                            interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion4.m14362f());
                        interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
                        interfaceC3048aMo12172C.mo12244l();
                        interfaceC3048aMo12172C.mo12244l();
                        interfaceC3048aMo12172C.mo12262r();
                        Unit unit = Unit.f159932a;
                    } else if (i17 != 2) {
                        interfaceC3048aMo12172C.mo12271u(-92006208);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, companion5);
                        InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a5 = companion6.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a3, companion6.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion6.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion6.m14358b();
                        if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                            interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                            interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion6.m14362f());
                        C2044s c2044s2 = C2044s.f10280a;
                        interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
                        interfaceC3048aMo12172C.mo12244l();
                        interfaceC3048aMo12172C.mo12262r();
                        Unit unit2 = Unit.f159932a;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-92899132);
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        Modifier modifierM7573h2 = C2043r1.m7573h(companion7, 0.0f, 1, null);
                        C2008g c2008g2 = C2008g.f10113a;
                        C2008g.m mVarM7427h = c2008g2.m7427h();
                        InterfaceC3070c.Companion companion8 = InterfaceC3070c.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7539a4 = C2036p.m7539a(mVarM7427h, companion8.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a6 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i6 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f6 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h2);
                        InterfaceC3377c.Companion companion9 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a6 = companion9.m14357a();
                        if (interfaceC3048aMo12172C.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048aMo12172C.mo12250n();
                        if (interfaceC3048aMo12172C.getInserting()) {
                            interfaceC3048aMo12172C.mo12213V(function0M14357a6);
                        } else {
                            interfaceC3048aMo12172C.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a6 = C53451i3.m167455a(interfaceC3048aMo12172C);
                        C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC3321k0M7539a4, companion9.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC53486rMo12239i6, companion9.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b6 = companion9.m14358b();
                        if (interfaceC3048aM167455a6.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a6.mo12199O(), Integer.valueOf(iM167445a6))) {
                            interfaceC3048aM167455a6.mo12187I(Integer.valueOf(iM167445a6));
                            interfaceC3048aM167455a6.mo12235g(Integer.valueOf(iM167445a6), function2M14358b6);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a6, modifierM12883f6, companion9.m14362f());
                        C2044s c2044s3 = C2044s.f10280a;
                        InterfaceC3321k0 interfaceC3321k0M7539a5 = C2036p.m7539a(c2008g2.m7427h(), companion8.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a7 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i7 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f7 = C3093f.m12883f(interfaceC3048aMo12172C, companion7);
                        Function0<InterfaceC3377c> function0M14357a7 = companion9.m14357a();
                        if (interfaceC3048aMo12172C.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048aMo12172C.mo12250n();
                        if (interfaceC3048aMo12172C.getInserting()) {
                            interfaceC3048aMo12172C.mo12213V(function0M14357a7);
                        } else {
                            interfaceC3048aMo12172C.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a7 = C53451i3.m167455a(interfaceC3048aMo12172C);
                        C53451i3.m167457c(interfaceC3048aM167455a7, interfaceC3321k0M7539a5, companion9.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a7, interfaceC53486rMo12239i7, companion9.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b7 = companion9.m14358b();
                        if (interfaceC3048aM167455a7.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a7.mo12199O(), Integer.valueOf(iM167445a7))) {
                            interfaceC3048aM167455a7.mo12187I(Integer.valueOf(iM167445a7));
                            interfaceC3048aM167455a7.mo12235g(Integer.valueOf(iM167445a7), function2M14358b7);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a7, modifierM12883f7, companion9.m14362f());
                        C18399a0.m45666b(new AbstractC62206h.Remote(dynamicCard.getImage().getUrl(), false, null, false, 14, null), null, null, null, EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 24576, 0, 8174);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        Modifier modifierM7569d = C2043r1.m7569d(companion7, 0.0f, 1, null);
                        InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion8.m12812o(), false);
                        int iM167445a8 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i8 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f8 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
                        Function0<InterfaceC3377c> function0M14357a8 = companion9.m14357a();
                        if (interfaceC3048aMo12172C.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048aMo12172C.mo12250n();
                        if (interfaceC3048aMo12172C.getInserting()) {
                            interfaceC3048aMo12172C.mo12213V(function0M14357a8);
                        } else {
                            interfaceC3048aMo12172C.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a8 = C53451i3.m167455a(interfaceC3048aMo12172C);
                        C53451i3.m167457c(interfaceC3048aM167455a8, interfaceC3321k0M7207h2, companion9.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a8, interfaceC53486rMo12239i8, companion9.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b8 = companion9.m14358b();
                        if (interfaceC3048aM167455a8.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a8.mo12199O(), Integer.valueOf(iM167445a8))) {
                            interfaceC3048aM167455a8.mo12187I(Integer.valueOf(iM167445a8));
                            interfaceC3048aM167455a8.mo12235g(Integer.valueOf(iM167445a8), function2M14358b8);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a8, modifierM12883f8, companion9.m14362f());
                        C2024l c2024l2 = C2024l.f10204a;
                        m184893L(dynamicCard.m225884g(), interfaceC53449i1, interfaceC3048aMo12172C, (i16 << 3) & 112);
                        interfaceC3048aMo12172C.mo12244l();
                        interfaceC3048aMo12172C.mo12244l();
                        InterfaceC3321k0 interfaceC3321k0M7539a6 = C2036p.m7539a(c2008g2.m7427h(), companion8.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a9 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i9 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f9 = C3093f.m12883f(interfaceC3048aMo12172C, companion7);
                        Function0<InterfaceC3377c> function0M14357a9 = companion9.m14357a();
                        if (interfaceC3048aMo12172C.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048aMo12172C.mo12250n();
                        if (interfaceC3048aMo12172C.getInserting()) {
                            interfaceC3048aMo12172C.mo12213V(function0M14357a9);
                        } else {
                            interfaceC3048aMo12172C.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a9 = C53451i3.m167455a(interfaceC3048aMo12172C);
                        C53451i3.m167457c(interfaceC3048aM167455a9, interfaceC3321k0M7539a6, companion9.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a9, interfaceC53486rMo12239i9, companion9.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b9 = companion9.m14358b();
                        if (interfaceC3048aM167455a9.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a9.mo12199O(), Integer.valueOf(iM167445a9))) {
                            interfaceC3048aM167455a9.mo12187I(Integer.valueOf(iM167445a9));
                            interfaceC3048aM167455a9.mo12235g(Integer.valueOf(iM167445a9), function2M14358b9);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a9, modifierM12883f9, companion9.m14362f());
                        interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
                        interfaceC3048aMo12172C.mo12244l();
                        interfaceC3048aMo12172C.mo12244l();
                        interfaceC3048aMo12172C.mo12262r();
                        Unit unit3 = Unit.f159932a;
                        overlaySelection = interfaceC53449i1;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-91735826);
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(274140757);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: oy2.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C59082d0.m184904W(interfaceC53434f1, (C42769r) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18399a0.m45666b(new AbstractC62206h.Remote(dynamicCard.getImage().getUrl(), false, null, false, 14, null), C3351x0.m14163a(companion10, (Function1) objMo12199O3), null, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 24624, 0, 8164);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Modifier modifierM7574i = C2043r1.m7574i(companion10, ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6764w(m184901T(interfaceC53434f1)));
                    InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a10 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i10 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f10 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
                    InterfaceC3377c.Companion companion11 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a10 = companion11.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a10);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a10 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a10, interfaceC3321k0M7207h3, companion11.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a10, interfaceC53486rMo12239i10, companion11.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b10 = companion11.m14358b();
                    if (interfaceC3048aM167455a10.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a10.mo12199O(), Integer.valueOf(iM167445a10))) {
                        interfaceC3048aM167455a10.mo12187I(Integer.valueOf(iM167445a10));
                        interfaceC3048aM167455a10.mo12235g(Integer.valueOf(iM167445a10), function2M14358b10);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a10, modifierM12883f10, companion11.m14362f());
                    C2024l c2024l3 = C2024l.f10204a;
                    m184893L(dynamicCard.m225884g(), overlaySelection, interfaceC3048aMo12172C, (i16 << 3) & 112);
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-91023756);
                Modifier.Companion companion12 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a7 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a11 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i11 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f11 = C3093f.m12883f(interfaceC3048aMo12172C, companion12);
                InterfaceC3377c.Companion companion13 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a11 = companion13.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a11);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a11 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a11, interfaceC3321k0M7539a7, companion13.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a11, interfaceC53486rMo12239i11, companion13.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b11 = companion13.m14358b();
                if (interfaceC3048aM167455a11.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a11.mo12199O(), Integer.valueOf(iM167445a11))) {
                    interfaceC3048aM167455a11.mo12187I(Integer.valueOf(iM167445a11));
                    interfaceC3048aM167455a11.mo12235g(Integer.valueOf(iM167445a11), function2M14358b11);
                }
                C53451i3.m167457c(interfaceC3048aM167455a11, modifierM12883f11, companion13.m14362f());
                C2044s c2044s4 = C2044s.f10280a;
                interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184905X(overlaySelection, dynamicCard, dcElements, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final int m184901T(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: U */
    public static final void m184902U(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: V */
    public static final Unit m184903V(InterfaceC53434f1 interfaceC53434f1, C42769r c42769r) {
        m184902U(interfaceC53434f1, C42769r.m134845f(c42769r.getPackedValue()));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m184904W(InterfaceC53434f1 interfaceC53434f1, C42769r c42769r) {
        m184902U(interfaceC53434f1, C42769r.m134845f(c42769r.getPackedValue()));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m184905X(InterfaceC53449i1 interfaceC53449i1, VacDynamicCardFragment vacDynamicCardFragment, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184900S(interfaceC53449i1, vacDynamicCardFragment, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0147  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184906Y(androidx.compose.p019ui.Modifier r28, float r29, @org.jetbrains.annotations.NotNull final p618te.VacDynamicCardFragment r30, kotlin.InterfaceC53449i1<java.lang.Boolean> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super p618te.DynamicCardActionFragment, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r32, ix2.ClientSideAttributes r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oy2.C59082d0.m184906Y(androidx.compose.ui.Modifier, float, te.m2, n0.i1, kotlin.jvm.functions.Function3, ix2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Z */
    public static final int m184907Z(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: a0 */
    public static final Unit m184909a0(VacDynamicCardFragment vacDynamicCardFragment, InterfaceC35731n interfaceC35731n, ClientSideAttributes clientSideAttributes) {
        Object next;
        List<VacDynamicCardFragment.Analytic> listM225879b = vacDynamicCardFragment.m225879b();
        VacAnalyticsFragment vacAnalyticsFragment = null;
        if (listM225879b != null) {
            Iterator<T> it = listM225879b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((VacDynamicCardFragment.Analytic) next).getVacAnalyticsFragment().getOnVirtualAgentControlImpressionAnalyticEvent() != null) {
                    break;
                }
            }
            VacDynamicCardFragment.Analytic analytic = (VacDynamicCardFragment.Analytic) next;
            if (analytic != null) {
                vacAnalyticsFragment = analytic.getVacAnalyticsFragment();
            }
        }
        InterfaceC35731n.a.m106908c(interfaceC35731n, vacAnalyticsFragment, clientSideAttributes, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m184911b0(Function3 function3, VacDynamicCardFragment vacDynamicCardFragment) {
        VacDynamicCardFragment.Action1 action = vacDynamicCardFragment.getAction();
        function3.invoke(action != null ? action.getDynamicCardActionFragment() : null, null, "cardContainer");
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m184913c0(Modifier modifier, float f14, VacDynamicCardFragment vacDynamicCardFragment, InterfaceC53449i1 interfaceC53449i1, Function3 function3, ClientSideAttributes clientSideAttributes, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184906Y(modifier, f14, vacDynamicCardFragment, interfaceC53449i1, function3, clientSideAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m184915d0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: e0 */
    public static final int m184917e0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: f0 */
    public static final void m184919f0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: g0 */
    public static final Unit m184921g0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m184915d0(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m184919f0(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final AbstractC82441k m184925i0(EnumC50355ru enumC50355ru) {
        String rawValue = enumC50355ru != null ? enumC50355ru.getRawValue() : null;
        return Intrinsics.m123810e(rawValue, EnumC50355ru.f199392g.getRawValue()) ? new AbstractC82441k.Primary(EnumC82438h.f340252f) : Intrinsics.m123810e(rawValue, EnumC50355ru.f199393h.getRawValue()) ? new AbstractC82441k.Secondary(EnumC82438h.f340252f) : Intrinsics.m123810e(rawValue, EnumC50355ru.f199394i.getRawValue()) ? new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null) : new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184927j0(final p618te.DynamicCardContentFragment r16, final boolean r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            r1 = r16
            r2 = r17
            r4 = r20
            r0 = -409233085(0xffffffffe79b9943, float:-1.469588E24)
            r3 = r19
            androidx.compose.runtime.a r12 = r3.mo12172C(r0)
            r3 = r21 & 1
            if (r3 == 0) goto L16
            r3 = r4 | 6
            goto L26
        L16:
            r3 = r4 & 6
            if (r3 != 0) goto L25
            boolean r3 = r12.mo12203Q(r1)
            if (r3 == 0) goto L22
            r3 = 4
            goto L23
        L22:
            r3 = 2
        L23:
            r3 = r3 | r4
            goto L26
        L25:
            r3 = r4
        L26:
            r5 = r21 & 2
            if (r5 == 0) goto L2d
            r3 = r3 | 48
            goto L3d
        L2d:
            r5 = r4 & 48
            if (r5 != 0) goto L3d
            boolean r5 = r12.mo12274v(r2)
            if (r5 == 0) goto L3a
            r5 = 32
            goto L3c
        L3a:
            r5 = 16
        L3c:
            r3 = r3 | r5
        L3d:
            r5 = r21 & 4
            if (r5 == 0) goto L46
            r3 = r3 | 384(0x180, float:5.38E-43)
        L43:
            r6 = r18
            goto L58
        L46:
            r6 = r4 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L43
            r6 = r18
            boolean r7 = r12.mo12268t(r6)
            if (r7 == 0) goto L55
            r7 = 256(0x100, float:3.59E-43)
            goto L57
        L55:
            r7 = 128(0x80, float:1.794E-43)
        L57:
            r3 = r3 | r7
        L58:
            r7 = r3 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r7 != r8) goto L6a
            boolean r7 = r12.mo12229d()
            if (r7 != 0) goto L65
            goto L6a
        L65:
            r12.mo12256p()
            r3 = r6
            goto Lb1
        L6a:
            if (r5 == 0) goto L70
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            r15 = r5
            goto L71
        L70:
            r15 = r6
        L71:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L7d
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.getContentBaseView (DynamicCard.kt:572)"
            androidx.compose.runtime.C3049b.m12472S(r0, r3, r5, r6)
        L7d:
            if (r1 == 0) goto L8a
            te.l1$d r0 = r1.getIcon()
            if (r0 == 0) goto L8a
            te.q3 r0 = r0.getVacIcon()
            goto L8b
        L8a:
            r0 = 0
        L8b:
            oy2.d0$i r3 = new oy2.d0$i
            r3.<init>(r2, r1, r0, r15)
            r0 = 54
            r5 = -1260930904(0xffffffffb4d7b8a8, float:-4.0181226E-7)
            r6 = 1
            v0.a r11 = p658v0.C76975c.m241308e(r5, r6, r3, r12, r0)
            r13 = 1572864(0x180000, float:2.204052E-39)
            r14 = 63
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            androidx.compose.foundation.layout.C1997d0.m7318a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto Lb0
            androidx.compose.runtime.C3049b.m12471R()
        Lb0:
            r3 = r15
        Lb1:
            n0.i2 r6 = r12.mo12181F()
            if (r6 == 0) goto Lc1
            oy2.m r0 = new oy2.m
            r5 = r21
            r0.<init>()
            r6.mo12535a(r0)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oy2.C59082d0.m184927j0(te.l1, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k0 */
    public static final Unit m184929k0(DynamicCardContentFragment dynamicCardContentFragment, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184927j0(dynamicCardContentFragment, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final C2008g.e m184931l0(vo1 vo1Var, InterfaceC3048a interfaceC3048a, int i14) {
        C2008g.e eVarM7435p;
        interfaceC3048a.mo12271u(-821695358);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-821695358, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.getHorizontalArrangement (DynamicCard.kt:526)");
        }
        int i15 = vo1Var != null ? h.f234933b[vo1Var.ordinal()] : -1;
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-735447195);
            eVarM7435p = C2008g.f10113a.m7435p(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), InterfaceC3070c.INSTANCE.m12808k());
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-735444349);
            eVarM7435p = C2008g.f10113a.m7435p(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), InterfaceC3070c.INSTANCE.m12807j());
            interfaceC3048a.mo12262r();
        } else if (i15 != 3) {
            interfaceC3048a.mo12271u(-735440187);
            eVarM7435p = C2008g.f10113a.m7435p(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), InterfaceC3070c.INSTANCE.m12808k());
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-735441534);
            interfaceC3048a.mo12262r();
            eVarM7435p = C2008g.f10113a.m7424e();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eVarM7435p;
    }

    /* renamed from: v */
    public static final void m184941v(final DynamicCardContentFragment dynamicCardContentFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        VacIcon vacIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1721746477);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dynamicCardContentFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1721746477, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.CreateBadgeContent (DynamicCard.kt:536)");
            }
            DynamicCardContentFragment.Badge badge = dynamicCardContentFragment.getBadge();
            if (Intrinsics.m123810e(badge != null ? badge.get__typename() : null, "EGDSStandardBadge")) {
                String size = dynamicCardContentFragment.getBadge().getSize();
                AbstractC77610d.Standard standard = new AbstractC77610d.Standard(EnumC77615i.f316544e, C68039o.m213521a(size != null ? C81407g0.m257590a(size, C23846d.INSTANCE.m70119a()) : null, EnumC77608b.f316456j));
                String text = dynamicCardContentFragment.getBadge().getText();
                String accessibility = dynamicCardContentFragment.getBadge().getAccessibility();
                interfaceC3048aMo12172C.mo12271u(-531597909);
                DynamicCardContentFragment.Graphic graphic = dynamicCardContentFragment.getBadge().getGraphic();
                String id4 = (graphic == null || (vacIcon = graphic.getVacIcon()) == null) ? null : vacIcon.getId();
                interfaceC3048aMo12172C.mo12271u(-531597071);
                Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC79166b.a aVar = numM195972m != null ? new AbstractC79166b.a(numM195972m.intValue(), null, null, 6, null) : null;
                interfaceC3048aMo12172C.mo12262r();
                C7810a.m32195a(standard, null, text, aVar, accessibility, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | (AbstractC79166b.a.f326108e << 9), 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184942w(dynamicCardContentFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m184942w(DynamicCardContentFragment dynamicCardContentFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184941v(dynamicCardContentFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m184943x(@NotNull final VacDynamicCardFragment dynamicCardFrag, final float f14, @NotNull final Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dynamicCardFrag, "dynamicCardFrag");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-269079693);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dynamicCardFrag) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-269079693, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DcElements (DynamicCard.kt:340)");
            }
            if (dynamicCardFrag.m225880c() != null) {
                interfaceC3048aMo12172C.mo12271u(-1248433799);
                m184944y(dynamicCardFrag, f14, handleAction, interfaceC3048aMo12172C, i15 & 1022);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1248351432);
                m184882A(dynamicCardFrag, f14, handleAction, interfaceC3048aMo12172C, i15 & 1022);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59082d0.m184884C(dynamicCardFrag, f14, handleAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final void m184944y(@NotNull final VacDynamicCardFragment dynamicCardFrag, final float f14, @NotNull final Function3<? super DynamicCardActionFragment, ? super String, ? super String, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(dynamicCardFrag, "dynamicCardFrag");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(109769986);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(dynamicCardFrag) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(109769986, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DcElementsContent (DynamicCard.kt:381)");
            }
            List<VacDynamicCardFragment.Content> listM225880c = dynamicCardFrag.m225880c();
            interfaceC3048aMo12172C.mo12271u(616178690);
            if (listM225880c != null) {
                interfaceC3048aMo12172C.mo12271u(616179707);
                int i16 = 0;
                for (Object obj : listM225880c) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    m184888G(((VacDynamicCardFragment.Content) obj).getDynamicCardGroupFragment(), handleAction, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                    interfaceC3048aMo12172C.mo12271u(616183355);
                    if (i16 != listM225880c.size() - 1) {
                        C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i17;
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion, f14), interfaceC3048aMo12172C, 0);
            List<VacDynamicCardFragment.Footer> listM225882e = dynamicCardFrag.m225882e();
            if (listM225882e != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(616196766);
                int i18 = 0;
                for (Object obj2 : listM225882e) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    m184885D(((VacDynamicCardFragment.Footer) obj2).getDynamicCardContentFragment(), handleAction, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                    interfaceC3048aMo12172C.mo12271u(616200538);
                    if (i18 != listM225882e.size() - 1) {
                        C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i18 = i19;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C59082d0.m184945z(dynamicCardFrag, f14, handleAction, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m184945z(VacDynamicCardFragment vacDynamicCardFragment, float f14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184944y(vacDynamicCardFragment, f14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
