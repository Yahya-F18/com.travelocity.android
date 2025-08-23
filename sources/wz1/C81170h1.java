package wz1;

import android.content.res.Resources;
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
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import coil.compose.C8509h;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsPlainText;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Iterator;
import jo.BundleAndSaveOpenSheetActionFragment;
import jo.DemandSurgeOpenSheetActionFragment;
import jo.DemandSurgeSheetContentFragment;
import jo.DiscoveryButtonActionFragment;
import jo.DiscoverySecondaryButtonFragment;
import jo.DiscoveryText;
import jo.GenericDismissibleDiscoveryCard;
import jo.GenericDismissibleDiscoveryCardContext;
import ke.ClientSideAnalytics;
import ke.Mark;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.wh1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import pc3.EnumC59869c;
import qq1.C62942w;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import wz1.C81170h1;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xz1.AbstractC84418b;
import xz1.C84417a;
import zz1.C88979f1;
import zz1.DiscoveryCardsProperties;
import zz1.InterfaceC89010v;

/* compiled from: GenericDismissibleDiscoveryCard.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ai\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0003¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u0019\u001a+\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u001e¢\u0006\u0004\b \u0010!\u001a3\u0010&\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0003¢\u0006\u0004\b&\u0010'\u001a3\u0010(\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0003¢\u0006\u0004\b(\u0010'\u001a7\u0010-\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.\u001aE\u00100\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010\t2\u0006\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b0\u00101¨\u00064²\u0006\u000e\u00103\u001a\u0002028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljo/q9;", "cardData", "Lzz1/w;", "cardsProperties", "", "pageIndex", "tabIndex", "", "tripId", "Lzz1/v;", "missingHeight", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "w", "(Landroidx/compose/ui/Modifier;Ljo/q9;Lzz1/w;ILjava/lang/Integer;Ljava/lang/String;Lzz1/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onDismiss", "D", "(Ljo/q9;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "t", "B", "(Ljo/q9;Landroidx/compose/runtime/a;I)V", "J", "r", "n", "(Ljo/q9;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljo/r9$a;", "", "U", "(Ljo/r9$a;)J", "Lcq1/j;", "bottomSheetDialogHelper", "Ljo/q9$c;", "detailedContent", "F", "(Lcq1/j;Ljo/q9$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "H", "Ljo/x7;", "buttonFragment", "Lc02/s$q$a;", "cardType", "V", "(Ljo/x7;Lkotlin/jvm/functions/Function1;Lc02/s$q$a;)V", "elementId", "T", "(Ljava/lang/String;Ljo/x7;Ljo/q9$c;Lcq1/j;Lkotlin/jvm/functions/Function1;)V", "", "isCardVisible", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wz1.h1 */
/* loaded from: classes19.dex */
public final class C81170h1 {

    /* compiled from: GenericDismissibleDiscoveryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wz1.h1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GenericDismissibleDiscoveryCard f335174d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC84418b f335175e;

        /* renamed from: f */
        public final /* synthetic */ Long f335176f;

        /* renamed from: g */
        public final /* synthetic */ String f335177g;

        /* renamed from: h */
        public final /* synthetic */ C84417a f335178h;

        /* renamed from: i */
        public final /* synthetic */ String f335179i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f335180j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC89010v f335181k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f335182l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, AbstractC84418b abstractC84418b, Long l14, String str, C84417a c84417a, String str2, Function1<? super AbstractC7318s, Unit> function1, InterfaceC89010v interfaceC89010v, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f335174d = genericDismissibleDiscoveryCard;
            this.f335175e = abstractC84418b;
            this.f335176f = l14;
            this.f335177g = str;
            this.f335178h = c84417a;
            this.f335179i = str2;
            this.f335180j = function1;
            this.f335181k = interfaceC89010v;
            this.f335182l = interfaceC53449i1;
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final kotlin.Unit m256636h(xz1.AbstractC84418b r1, java.lang.Long r2, java.lang.String r3, jo.GenericDismissibleDiscoveryCard r4, kotlin.InterfaceC53449i1 r5, xz1.C84417a r6, java.lang.String r7, kotlin.jvm.functions.Function1 r8) {
            /*
                r0 = 0
                wz1.C81170h1.m256599N(r5, r0)
                boolean r5 = r1 instanceof xz1.AbstractC84418b.c
                r0 = 0
                if (r5 == 0) goto L12
                if (r2 == 0) goto L10
                java.lang.String r3 = r2.toString()
                goto L16
            L10:
                r3 = r0
                goto L16
            L12:
                boolean r2 = r1 instanceof xz1.AbstractC84418b.a
                if (r2 == 0) goto L10
            L16:
                if (r3 == 0) goto L1b
                r6.m265620c(r1, r7, r3)
            L1b:
                jo.q9$d r1 = r4.getDismiss()
                if (r1 == 0) goto L35
                jo.q9$a r1 = r1.getAnalytics()
                if (r1 == 0) goto L35
                ke.l r1 = r1.getClientSideAnalytics()
                if (r1 == 0) goto L35
                c02.s$r r2 = new c02.s$r
                r2.<init>(r1)
                r8.invoke(r2)
            L35:
                kotlin.Unit r1 = kotlin.Unit.f159932a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: wz1.C81170h1.a.m256636h(xz1.b, java.lang.Long, java.lang.String, jo.q9, n0.i1, xz1.a, java.lang.String, kotlin.jvm.functions.Function1):kotlin.Unit");
        }

        /* renamed from: g */
        public final void m256637g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1990560225, i14, -1, "com.eg.shareduicomponents.discovery.attach.GenericDismissibleDiscoveryCard.<anonymous> (GenericDismissibleDiscoveryCard.kt:135)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 8, null);
            final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard = this.f335174d;
            final AbstractC84418b abstractC84418b = this.f335175e;
            final Long l14 = this.f335176f;
            final String str = this.f335177g;
            final C84417a c84417a = this.f335178h;
            final String str2 = this.f335179i;
            final Function1<AbstractC7318s, Unit> function1 = this.f335180j;
            InterfaceC89010v interfaceC89010v = this.f335181k;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f335182l;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-1744008946);
            boolean zMo12268t = interfaceC3048a.mo12268t(abstractC84418b) | interfaceC3048a.mo12268t(l14) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(c84417a) | interfaceC3048a.mo12268t(str2) | interfaceC3048a.mo12203Q(genericDismissibleDiscoveryCard) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wz1.g1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81170h1.a.m256636h(abstractC84418b, l14, str, genericDismissibleDiscoveryCard, interfaceC53449i1, c84417a, str2, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C81170h1.m256589D(genericDismissibleDiscoveryCard, (Function0) objMo12199O, interfaceC3048a, 0);
            C81170h1.m256595J(genericDismissibleDiscoveryCard, interfaceC3048a, 0);
            C81170h1.m256626r(genericDismissibleDiscoveryCard, interfaceC3048a, 0);
            C88979f1.m279556j0(c2044s, interfaceC89010v, interfaceC3048a, 6);
            C81170h1.m256622n(genericDismissibleDiscoveryCard, function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256637g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GenericDismissibleDiscoveryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wz1.h1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GenericDismissibleDiscoveryCard.DetailedContent f335183d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f335184e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(GenericDismissibleDiscoveryCard.DetailedContent detailedContent, Function1<? super AbstractC7318s, Unit> function1) {
            this.f335183d = detailedContent;
            this.f335184e = function1;
        }

        /* renamed from: a */
        public final void m256638a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(896397835, i14, -1, "com.eg.shareduicomponents.discovery.attach.ShowBundleAndSaveBottomSheet.<anonymous> (GenericDismissibleDiscoveryCard.kt:323)");
            }
            C81153c.m256574c(this.f335183d.getGenericDismissibleDiscoveryDetailedContent(), this.f335184e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256638a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GenericDismissibleDiscoveryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wz1.h1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GenericDismissibleDiscoveryCard.DetailedContent f335185d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f335186e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(GenericDismissibleDiscoveryCard.DetailedContent detailedContent, Function1<? super AbstractC7318s, Unit> function1) {
            this.f335185d = detailedContent;
            this.f335186e = function1;
        }

        /* renamed from: a */
        public final void m256639a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-16610688, i14, -1, "com.eg.shareduicomponents.discovery.attach.ShowDemandSurgeBottomSheet.<anonymous> (GenericDismissibleDiscoveryCard.kt:342)");
            }
            DemandSurgeSheetContentFragment demandSurgeSheetContentFragment = this.f335185d.getGenericDismissibleDiscoveryDetailedContent().getSheetContent().getDemandSurgeSheetContentFragment();
            if (demandSurgeSheetContentFragment != null) {
                C81190o0.m256688b(demandSurgeSheetContentFragment, this.f335186e, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256639a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GenericDismissibleDiscoveryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wz1.h1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f335187d;

        /* renamed from: e */
        public final /* synthetic */ DiscoverySecondaryButtonFragment f335188e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f335189f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f335190g;

        /* renamed from: h */
        public final /* synthetic */ GenericDismissibleDiscoveryCard.DetailedContent f335191h;

        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, DiscoverySecondaryButtonFragment discoverySecondaryButtonFragment, Function1<? super AbstractC7318s, Unit> function1, C20475j c20475j, GenericDismissibleDiscoveryCard.DetailedContent detailedContent) {
            this.f335187d = str;
            this.f335188e = discoverySecondaryButtonFragment;
            this.f335189f = function1;
            this.f335190g = c20475j;
            this.f335191h = detailedContent;
        }

        /* renamed from: a */
        public final void m256640a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            DiscoveryButtonActionFragment discoveryButtonActionFragment;
            BundleAndSaveOpenSheetActionFragment bundleAndSaveOpenSheetActionFragment;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1520194618, i14, -1, "com.eg.shareduicomponents.discovery.attach.showBottomSheetForElement.<anonymous> (GenericDismissibleDiscoveryCard.kt:384)");
            }
            String str = this.f335187d;
            String clickAnalytics = null;
            if (Intrinsics.m123810e(str, "bundle-and-save-card")) {
                interfaceC3048a.mo12271u(844621574);
                DiscoverySecondaryButtonFragment discoverySecondaryButtonFragment = this.f335188e;
                Function1<AbstractC7318s, Unit> function1 = this.f335189f;
                DiscoverySecondaryButtonFragment.Action action = this.f335188e.getAction();
                if (action != null && (discoveryButtonActionFragment = action.getDiscoveryButtonActionFragment()) != null && (bundleAndSaveOpenSheetActionFragment = discoveryButtonActionFragment.getBundleAndSaveOpenSheetActionFragment()) != null) {
                    clickAnalytics = bundleAndSaveOpenSheetActionFragment.getClickAnalytics();
                }
                C81170h1.m256607V(discoverySecondaryButtonFragment, function1, new AbstractC7318s.q.a.BundleAndSave(clickAnalytics));
                C81170h1.m256591F(this.f335190g, this.f335191h, this.f335189f, interfaceC3048a, C20475j.f70343e);
                interfaceC3048a.mo12262r();
            } else if (Intrinsics.m123810e(str, "demand-surge-card")) {
                interfaceC3048a.mo12271u(845329831);
                C81170h1.m256608W(this.f335188e, this.f335189f, null, 4, null);
                C81170h1.m256593H(this.f335190g, this.f335191h, this.f335189f, interfaceC3048a, C20475j.f70343e);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(845590820);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m256640a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m256586A(Modifier modifier, GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, DiscoveryCardsProperties discoveryCardsProperties, int i14, Integer num, String str, InterfaceC89010v interfaceC89010v, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m256631w(modifier, genericDismissibleDiscoveryCard, discoveryCardsProperties, i14, num, str, interfaceC89010v, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m256587B(final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC59867a enumC59867aM213507b;
        EnumC59869c enumC59869cM213511b;
        String str;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1136027747);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(genericDismissibleDiscoveryCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1136027747, i15, -1, "com.eg.shareduicomponents.discovery.attach.GenericDismissibleDiscoveryCardIcon (GenericDismissibleDiscoveryCard.kt:199)");
            }
            GenericDismissibleDiscoveryCard.Graphic graphic = genericDismissibleDiscoveryCard.getGraphic();
            Icon icon = (graphic == null || (uIGraphicFragment2 = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment2.getOnIcon()) == null) ? null : onIcon.getIcon();
            GenericDismissibleDiscoveryCard.Graphic graphic2 = genericDismissibleDiscoveryCard.getGraphic();
            Mark mark = (graphic2 == null || (uIGraphicFragment = graphic2.getUIGraphicFragment()) == null || (onMark = uIGraphicFragment.getOnMark()) == null) ? null : onMark.getMark();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7563G = C2043r1.m7563G(companion, null, false, 3, null);
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7563G);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1928300870);
            if (icon == null) {
                str = "Bundle and Save Icon";
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C3519q2.m15206a(C2043r1.m7587v(companion, c18518c.m48412m4(interfaceC3048aMo12172C, i16)), "Bundle and Save Icon"), C2329e.m8720d(c18518c.m48375i(interfaceC3048aMo12172C, i16))), C18516a.f60310a.m47862r(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16));
                Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__trending_up, interfaceC3048aMo12172C, 0);
                uh1 size = icon.getSize();
                if (size == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                    enumC59867aM213507b = EnumC59867a.f237979j;
                }
                wh1 theme = icon.getTheme();
                if (theme == null || (enumC59869cM213511b = C68032h.m213511b(theme)) == null) {
                    enumC59869cM213511b = EnumC59869c.f237993d;
                }
                String description = icon.getDescription();
                str = "Bundle and Save Icon";
                C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM7348k, description, enumC59869cM213511b, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Mark.Url url = mark != null ? mark.getUrl() : null;
            interfaceC3048aMo12172C.mo12271u(-1928273317);
            if (url != null) {
                Modifier modifierM15206a = C3519q2.m15206a(companion, str);
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM12843a = C3080h.m12843a(C2043r1.m7587v(modifierM15206a, c18518c2.m48412m4(interfaceC3048aMo12172C, i17)), C2329e.m8720d(c18518c2.m48375i(interfaceC3048aMo12172C, i17)));
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM12843a);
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                C18430g0.m45933b(C8509h.m34586a(url.getHttpURI().getValue(), null, null, null, 0, interfaceC3048aMo12172C, 0, 30), C2043r1.m7587v(companion, c18518c2.m48412m4(interfaceC3048aMo12172C, i17)), mark.getDescription(), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81170h1.m256588C(genericDismissibleDiscoveryCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m256588C(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256587B(genericDismissibleDiscoveryCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m256589D(final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1008686753);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(genericDismissibleDiscoveryCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1008686753, i15, -1, "com.eg.shareduicomponents.discovery.attach.IconSection (GenericDismissibleDiscoveryCard.kt:179)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            m256587B(genericDismissibleDiscoveryCard, interfaceC3048aMo12172C, i15 & 14);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            m256628t(genericDismissibleDiscoveryCard, function0, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81170h1.m256590E(genericDismissibleDiscoveryCard, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m256590E(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256589D(genericDismissibleDiscoveryCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m256591F(C20475j c20475j, GenericDismissibleDiscoveryCard.DetailedContent detailedContent, Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final C20475j c20475j2;
        final GenericDismissibleDiscoveryCard.DetailedContent detailedContent2;
        final Function1<? super AbstractC7318s, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-679229923);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(detailedContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c20475j2 = c20475j;
            detailedContent2 = detailedContent;
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-679229923, i15, -1, "com.eg.shareduicomponents.discovery.attach.ShowBundleAndSaveBottomSheet (GenericDismissibleDiscoveryCard.kt:317)");
            }
            c20475j2 = c20475j;
            detailedContent2 = detailedContent;
            function12 = function1;
            C81162f.m256579c(c20475j2, detailedContent2, function12, C76975c.m241308e(896397835, true, new b(detailedContent, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C20475j.f70343e | 3072 | (i15 & 14) | (i15 & 112) | (i15 & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81170h1.m256592G(c20475j2, detailedContent2, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m256592G(C20475j c20475j, GenericDismissibleDiscoveryCard.DetailedContent detailedContent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m256591F(c20475j, detailedContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m256593H(C20475j c20475j, GenericDismissibleDiscoveryCard.DetailedContent detailedContent, Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final C20475j c20475j2;
        final GenericDismissibleDiscoveryCard.DetailedContent detailedContent2;
        final Function1<? super AbstractC7318s, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(271555436);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(detailedContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c20475j2 = c20475j;
            detailedContent2 = detailedContent;
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(271555436, i15, -1, "com.eg.shareduicomponents.discovery.attach.ShowDemandSurgeBottomSheet (GenericDismissibleDiscoveryCard.kt:336)");
            }
            c20475j2 = c20475j;
            detailedContent2 = detailedContent;
            function12 = function1;
            C81212z.m256755c(c20475j2, detailedContent2, function12, C76975c.m241308e(-16610688, true, new c(detailedContent, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C20475j.f70343e | 3072 | (i15 & 14) | (i15 & 112) | (i15 & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81170h1.m256594I(c20475j2, detailedContent2, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m256594I(C20475j c20475j, GenericDismissibleDiscoveryCard.DetailedContent detailedContent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m256593H(c20475j, detailedContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m256595J(final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-547593678);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(genericDismissibleDiscoveryCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-547593678, i15, -1, "com.eg.shareduicomponents.discovery.attach.TitleSection (GenericDismissibleDiscoveryCard.kt:244)");
            }
            String primary = genericDismissibleDiscoveryCard.getPrimary();
            if (primary != null) {
                C18465v0.m46468a(primary, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "Bundle and Save Primary Text"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81170h1.m256596K(genericDismissibleDiscoveryCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m256596K(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256595J(genericDismissibleDiscoveryCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m256605T(String str, DiscoverySecondaryButtonFragment discoverySecondaryButtonFragment, GenericDismissibleDiscoveryCard.DetailedContent detailedContent, C20475j c20475j, Function1<? super AbstractC7318s, Unit> function1) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(-1520194618, true, new d(str, discoverySecondaryButtonFragment, function1, c20475j, detailedContent)), 0, 5, null), false, false, 6, null);
    }

    /* renamed from: U */
    public static final long m256606U(@NotNull GenericDismissibleDiscoveryCardContext.Ttl ttl) {
        Intrinsics.checkNotNullParameter(ttl, "<this>");
        return LocalDate.of(ttl.getYear(), ttl.getMonth(), ttl.getDay()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /* renamed from: V */
    public static final void m256607V(DiscoverySecondaryButtonFragment discoverySecondaryButtonFragment, Function1<? super AbstractC7318s, Unit> function1, AbstractC7318s.q.a aVar) {
        DiscoveryButtonActionFragment discoveryButtonActionFragment;
        ClientSideAnalytics clientSideAnalytics;
        DemandSurgeOpenSheetActionFragment.Analytics analytics;
        BundleAndSaveOpenSheetActionFragment.Analytics analytics2;
        DiscoverySecondaryButtonFragment.Action action = discoverySecondaryButtonFragment.getAction();
        if (action == null || (discoveryButtonActionFragment = action.getDiscoveryButtonActionFragment()) == null) {
            return;
        }
        BundleAndSaveOpenSheetActionFragment bundleAndSaveOpenSheetActionFragment = discoveryButtonActionFragment.getBundleAndSaveOpenSheetActionFragment();
        if (bundleAndSaveOpenSheetActionFragment == null || (analytics2 = bundleAndSaveOpenSheetActionFragment.getAnalytics()) == null || (clientSideAnalytics = analytics2.getClientSideAnalytics()) == null) {
            DemandSurgeOpenSheetActionFragment demandSurgeOpenSheetActionFragment = discoveryButtonActionFragment.getDemandSurgeOpenSheetActionFragment();
            clientSideAnalytics = (demandSurgeOpenSheetActionFragment == null || (analytics = demandSurgeOpenSheetActionFragment.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        }
        if (clientSideAnalytics != null) {
            function1.invoke(new AbstractC7318s.q(clientSideAnalytics, aVar));
        }
    }

    /* renamed from: W */
    public static /* synthetic */ void m256608W(DiscoverySecondaryButtonFragment discoverySecondaryButtonFragment, Function1 function1, AbstractC7318s.q.a aVar, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            aVar = null;
        }
        m256607V(discoverySecondaryButtonFragment, function1, aVar);
    }

    /* renamed from: n */
    public static final void m256622n(final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, final Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1736512742);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(genericDismissibleDiscoveryCard) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1736512742, i15, -1, "com.eg.shareduicomponents.discovery.attach.ActionButton (GenericDismissibleDiscoveryCard.kt:279)");
            }
            final GenericDismissibleDiscoveryCard.DetailedContent detailedContent = genericDismissibleDiscoveryCard.getDetailedContent();
            if (detailedContent == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.f1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C81170h1.m256623o(genericDismissibleDiscoveryCard, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-1940090235);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            final DiscoverySecondaryButtonFragment discoverySecondaryButtonFragment = detailedContent.getGenericDismissibleDiscoveryDetailedContent().getButton().getGenericDismissibleDiscoverButtonFragment().getDiscoverySecondaryButtonFragment();
            if (discoverySecondaryButtonFragment != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Bundle and Save Card Action");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null);
                String primary = discoverySecondaryButtonFragment.getPrimary();
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                interfaceC3048aMo12172C.mo12271u(-1578054528);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(genericDismissibleDiscoveryCard) | interfaceC3048aMo12172C.mo12203Q(discoverySecondaryButtonFragment) | interfaceC3048aMo12172C.mo12203Q(detailedContent) | interfaceC3048aMo12172C.mo12203Q(c20475j);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: wz1.u0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81170h1.m256624p(genericDismissibleDiscoveryCard, discoverySecondaryButtonFragment, detailedContent, c20475j, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(obj);
                    objMo12199O = obj;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, modifierM7352o, null, primary, null, true, false, false, null, interfaceC3048a2, 1572870, 936);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: wz1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C81170h1.m256625q(genericDismissibleDiscoveryCard, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m256623o(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256622n(genericDismissibleDiscoveryCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m256624p(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, DiscoverySecondaryButtonFragment discoverySecondaryButtonFragment, GenericDismissibleDiscoveryCard.DetailedContent detailedContent, C20475j c20475j, Function1 function1) {
        GenericDismissibleDiscoveryCardContext genericDismissibleDiscoveryCardContext;
        GenericDismissibleDiscoveryCard.CardContext cardContext = genericDismissibleDiscoveryCard.getCardContext();
        m256605T((cardContext == null || (genericDismissibleDiscoveryCardContext = cardContext.getGenericDismissibleDiscoveryCardContext()) == null) ? null : genericDismissibleDiscoveryCardContext.getElementId(), discoverySecondaryButtonFragment, detailedContent, c20475j, function1);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m256625q(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256622n(genericDismissibleDiscoveryCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m256626r(final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-141134962);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(genericDismissibleDiscoveryCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-141134962, i15, -1, "com.eg.shareduicomponents.discovery.attach.DescriptionSection (GenericDismissibleDiscoveryCard.kt:260)");
            }
            Iterator<T> it = genericDismissibleDiscoveryCard.m112294i().iterator();
            while (it.hasNext()) {
                DiscoveryText.OnEGDSPlainText onEGDSPlainText = ((GenericDismissibleDiscoveryCard.Secondary) it.next()).getDiscoveryText().getOnEGDSPlainText();
                EgdsPlainText egdsPlainText = onEGDSPlainText != null ? onEGDSPlainText.getEgdsPlainText() : null;
                interfaceC3048aMo12172C.mo12271u(618131475);
                if (egdsPlainText != null) {
                    C62942w.m195928b(egdsPlainText, C3519q2.m15206a(Modifier.INSTANCE, "Demand Surge Secondaries"), 0, 0, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 12) | 48, 12);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81170h1.m256627s(genericDismissibleDiscoveryCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m256627s(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256626r(genericDismissibleDiscoveryCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m256628t(final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1616125009);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(genericDismissibleDiscoveryCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1616125009, i15, -1, "com.eg.shareduicomponents.discovery.attach.DismissButton (GenericDismissibleDiscoveryCard.kt:188)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1275284256);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wz1.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81170h1.m256629u(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__close, interfaceC3048aMo12172C, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            EnumC59869c enumC59869c = EnumC59869c.f237998i;
            GenericDismissibleDiscoveryCard.Dismiss dismiss = genericDismissibleDiscoveryCard.getDismiss();
            String accessibility = dismiss != null ? dismiss.getAccessibility() : null;
            if (accessibility == null) {
                accessibility = "";
            }
            C18470y.m46501b(abstractC31158cM223049c, enumC59867a, modifierM8471d, accessibility, enumC59869c, interfaceC3048aMo12172C, 24624, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81170h1.m256630v(genericDismissibleDiscoveryCard, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m256629u(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m256630v(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256628t(genericDismissibleDiscoveryCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0126  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256631w(androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull final jo.GenericDismissibleDiscoveryCard r35, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r36, int r37, java.lang.Integer r38, java.lang.String r39, zz1.InterfaceC89010v r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wz1.C81170h1.m256631w(androidx.compose.ui.Modifier, jo.q9, zz1.w, int, java.lang.Integer, java.lang.String, zz1.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final boolean m256632x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m256633y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final Unit m256634z(GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard, AbstractC84418b abstractC84418b, Function1 function1) {
        ClientSideAnalytics clientSideAnalytics;
        GenericDismissibleDiscoveryCard.ImpressionTracking impressionTracking = genericDismissibleDiscoveryCard.getImpressionTracking();
        if (impressionTracking != null && (clientSideAnalytics = impressionTracking.getClientSideAnalytics()) != null) {
            function1.invoke(new AbstractC7318s.l(C81191o1.m256705p(clientSideAnalytics), 0, 2, null));
        }
        if (Intrinsics.m123810e(abstractC84418b, AbstractC84418b.a.f347869c)) {
            function1.invoke(new AbstractC7318s.b(genericDismissibleDiscoveryCard.getImpressionAnalytics()));
        }
        return Unit.f159932a;
    }
}
