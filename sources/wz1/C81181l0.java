package wz1;

import android.content.SharedPreferences;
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
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsPlainText;
import java.util.Iterator;
import jo.DemandSurgeCard;
import jo.DemandSurgeDetailedContentFragment;
import jo.DiscoveryButtonFragment;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryDSSecondaryButtonFragment;
import jo.DiscoveryText;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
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
import p275h1.AbstractC31158c;
import p396l2.C42769r;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import pc3.EnumC59869c;
import qq1.C62942w;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import wz1.C81181l0;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import zz1.C88979f1;
import zz1.DiscoveryCardsProperties;
import zz1.InterfaceC89010v;

/* compiled from: DemandSurgeCard.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ai\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0003¢\u0006\u0004\b\u0019\u0010\u0016\u001a\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u0018\u001a+\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006$²\u0006\u000e\u0010 \u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljo/x;", "cardData", "", "tripId", "Lzz1/w;", "cardsProperties", "", "pageIndex", "tabIndex", "Lzz1/v;", "missingHeight", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "o", "(Landroidx/compose/ui/Modifier;Ljo/x;Ljava/lang/String;Lzz1/w;ILjava/lang/Integer;Lzz1/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onDismiss", "F", "(Ljo/x;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "y", "(Ljo/x;Landroidx/compose/runtime/a;I)V", "C", "H", "A", "l", "(Ljo/x;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "O", "(Ljava/lang/String;)Ljava/lang/String;", "cardHeight", "cardWidth", "", "isCardVisible", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wz1.l0 */
/* loaded from: classes19.dex */
public final class C81181l0 {

    /* compiled from: DemandSurgeCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wz1.l0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DemandSurgeDetailedContentFragment f335214d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f335215e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f335216f;

        /* compiled from: DemandSurgeCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wz1.l0$a$a, reason: collision with other inner class name */
        public static final class C90296a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ DemandSurgeDetailedContentFragment f335217d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC7318s, Unit> f335218e;

            /* JADX WARN: Multi-variable type inference failed */
            public C90296a(DemandSurgeDetailedContentFragment demandSurgeDetailedContentFragment, Function1<? super AbstractC7318s, Unit> function1) {
                this.f335217d = demandSurgeDetailedContentFragment;
                this.f335218e = function1;
            }

            /* renamed from: a */
            public final void m256683a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(951282190, i14, -1, "com.eg.shareduicomponents.discovery.attach.ActionButton.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DemandSurgeCard.kt:262)");
                }
                C81198s.m256723m(this.f335217d, this.f335218e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m256683a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(DemandSurgeDetailedContentFragment demandSurgeDetailedContentFragment, C20475j c20475j, Function1<? super AbstractC7318s, Unit> function1) {
            this.f335214d = demandSurgeDetailedContentFragment;
            this.f335215e = c20475j;
            this.f335216f = function1;
        }

        /* renamed from: a */
        public final void m256682a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1520681176, i14, -1, "com.eg.shareduicomponents.discovery.attach.ActionButton.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DemandSurgeCard.kt:256)");
            }
            DemandSurgeDetailedContentFragment demandSurgeDetailedContentFragment = this.f335214d;
            if (demandSurgeDetailedContentFragment != null) {
                C20475j c20475j = this.f335215e;
                Function1<AbstractC7318s, Unit> function1 = this.f335216f;
                C81206w.m256749d(c20475j, demandSurgeDetailedContentFragment.getSheet(), function1, C76975c.m241308e(951282190, true, new C90296a(demandSurgeDetailedContentFragment, function1), interfaceC3048a, 54), interfaceC3048a, C20475j.f70343e | 3072);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256682a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DemandSurgeCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wz1.l0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DemandSurgeCard f335219d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f335220e;

        /* renamed from: f */
        public final /* synthetic */ String f335221f;

        /* renamed from: g */
        public final /* synthetic */ SharedPreferences f335222g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC89010v f335223h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f335224i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(DemandSurgeCard demandSurgeCard, Function1<? super AbstractC7318s, Unit> function1, String str, SharedPreferences sharedPreferences, InterfaceC89010v interfaceC89010v, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f335219d = demandSurgeCard;
            this.f335220e = function1;
            this.f335221f = str;
            this.f335222g = sharedPreferences;
            this.f335223h = interfaceC89010v;
            this.f335224i = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m256685h(DemandSurgeCard demandSurgeCard, String str, InterfaceC53449i1 interfaceC53449i1, Function1 function1, SharedPreferences sharedPreferences) {
            DemandSurgeCard.Analytics analytics;
            DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
            C81181l0.m256679x(interfaceC53449i1, false);
            DemandSurgeCard.Dismiss dismiss = demandSurgeCard.getDismiss();
            if (dismiss != null && (analytics = dismiss.getAnalytics()) != null && (discoveryClientSideAnalytics = analytics.getDiscoveryClientSideAnalytics()) != null) {
                function1.invoke(new AbstractC7318s.f(discoveryClientSideAnalytics));
            }
            if (str != null) {
                sharedPreferences.edit().putBoolean(str, true).apply();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256686g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1162366414, i14, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeCard.<anonymous> (DemandSurgeCard.kt:126)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 8, null);
            final DemandSurgeCard demandSurgeCard = this.f335219d;
            final Function1<AbstractC7318s, Unit> function1 = this.f335220e;
            final String str = this.f335221f;
            final SharedPreferences sharedPreferences = this.f335222g;
            InterfaceC89010v interfaceC89010v = this.f335223h;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f335224i;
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
            interfaceC3048a.mo12271u(752584363);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(demandSurgeCard) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(sharedPreferences);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wz1.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81181l0.b.m256685h(demandSurgeCard, str, interfaceC53449i1, function1, sharedPreferences);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C81181l0.m256646F(demandSurgeCard, (Function0) objMo12199O, interfaceC3048a, 0);
            C81181l0.m256648H(demandSurgeCard, interfaceC3048a, 0);
            C81181l0.m256641A(demandSurgeCard, interfaceC3048a, 0);
            C88979f1.m279556j0(c2044s, interfaceC89010v, interfaceC3048a, 6);
            C81181l0.m256667l(demandSurgeCard, function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256686g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m256641A(final DemandSurgeCard demandSurgeCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1213776242);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(demandSurgeCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1213776242, i15, -1, "com.eg.shareduicomponents.discovery.attach.DescriptionSection (DemandSurgeCard.kt:223)");
            }
            Iterator<T> it = demandSurgeCard.m112558f().iterator();
            while (it.hasNext()) {
                DiscoveryText.OnEGDSPlainText onEGDSPlainText = ((DemandSurgeCard.Secondary) it.next()).getDiscoveryText().getOnEGDSPlainText();
                EgdsPlainText egdsPlainText = onEGDSPlainText != null ? onEGDSPlainText.getEgdsPlainText() : null;
                interfaceC3048aMo12172C.mo12271u(618073491);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81181l0.m256642B(demandSurgeCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m256642B(DemandSurgeCard demandSurgeCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256641A(demandSurgeCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m256643C(final DemandSurgeCard demandSurgeCard, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(881067345);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(demandSurgeCard) ? 4 : 2) | i14;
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
                C3049b.m12472S(881067345, i15, -1, "com.eg.shareduicomponents.discovery.attach.DismissButton (DemandSurgeCard.kt:191)");
            }
            InterfaceC3070c interfaceC3070cM12811n = InterfaceC3070c.INSTANCE.m12811n();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12811n, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(-751062629);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wz1.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81181l0.m256644D(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C18515R.drawable.icon__close, interfaceC3048aMo12172C, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            EnumC59869c enumC59869c = EnumC59869c.f237998i;
            DemandSurgeCard.Dismiss dismiss = demandSurgeCard.getDismiss();
            String accessibility = dismiss != null ? dismiss.getAccessibility() : null;
            if (accessibility == null) {
                accessibility = "";
            }
            C18470y.m46501b(abstractC31158cM223049c, enumC59867a, modifierM8471d, accessibility, enumC59869c, interfaceC3048aMo12172C, 24624, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81181l0.m256645E(demandSurgeCard, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m256644D(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m256645E(DemandSurgeCard demandSurgeCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256643C(demandSurgeCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m256646F(final DemandSurgeCard demandSurgeCard, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(223117217);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(demandSurgeCard) ? 4 : 2) | i14;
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
                C3049b.m12472S(223117217, i15, -1, "com.eg.shareduicomponents.discovery.attach.IconSection (DemandSurgeCard.kt:159)");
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
            m256680y(demandSurgeCard, interfaceC3048aMo12172C, i15 & 14);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            m256643C(demandSurgeCard, function0, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81181l0.m256647G(demandSurgeCard, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m256647G(DemandSurgeCard demandSurgeCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256646F(demandSurgeCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m256648H(final DemandSurgeCard demandSurgeCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(917552434);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(demandSurgeCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(917552434, i15, -1, "com.eg.shareduicomponents.discovery.attach.TitleSection (DemandSurgeCard.kt:206)");
            }
            String primary = demandSurgeCard.getPrimary();
            if (primary != null) {
                C18465v0.m46468a(primary, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "Demand Surge Primary Text"), 0, 2, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 24576, 40);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81181l0.m256649I(demandSurgeCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m256649I(DemandSurgeCard demandSurgeCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256648H(demandSurgeCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final String m256655O(String str) {
        if (str == null) {
            return null;
        }
        return "demand-surge-card-dismissed-" + str;
    }

    /* renamed from: l */
    public static final void m256667l(final DemandSurgeCard demandSurgeCard, final Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DemandSurgeDetailedContentFragment demandSurgeDetailedContentFragment;
        DemandSurgeDetailedContentFragment.Button button;
        DiscoveryButtonFragment discoveryButtonFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(32314906);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(demandSurgeCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(32314906, i15, -1, "com.eg.shareduicomponents.discovery.attach.ActionButton (DemandSurgeCard.kt:239)");
            }
            interfaceC3048aMo12172C.mo12271u(-1940151003);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            DemandSurgeCard.DetailedContent detailedContent = demandSurgeCard.getDetailedContent();
            final DiscoveryDSSecondaryButtonFragment discoveryDSSecondaryButtonFragment = (detailedContent == null || (demandSurgeDetailedContentFragment = detailedContent.getDemandSurgeDetailedContentFragment()) == null || (button = demandSurgeDetailedContentFragment.getButton()) == null || (discoveryButtonFragment = button.getDiscoveryButtonFragment()) == null) ? null : discoveryButtonFragment.getDiscoveryDSSecondaryButtonFragment();
            if (discoveryDSSecondaryButtonFragment != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Demand Surge Card Action");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null);
                String primary = discoveryDSSecondaryButtonFragment.getPrimary();
                int i17 = i15;
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                interfaceC3048aMo12172C.mo12271u(-1578114917);
                boolean zMo12203Q = ((i17 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(demandSurgeCard) | interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(discoveryDSSecondaryButtonFragment);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wz1.j0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81181l0.m256668m(demandSurgeCard, c20475j, discoveryDSSecondaryButtonFragment, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, modifierM7352o, null, primary, null, false, false, false, null, interfaceC3048aMo12172C, 1572870, 936);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81181l0.m256669n(demandSurgeCard, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m256668m(DemandSurgeCard demandSurgeCard, C20475j c20475j, DiscoveryDSSecondaryButtonFragment discoveryDSSecondaryButtonFragment, Function1 function1) {
        DiscoveryDSSecondaryButtonFragment.OnDemandSurgeOpenSheetAction onDemandSurgeOpenSheetAction;
        DiscoveryDSSecondaryButtonFragment.Analytics analytics;
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
        DemandSurgeCard.DetailedContent detailedContent = demandSurgeCard.getDetailedContent();
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(-1520681176, true, new a(detailedContent != null ? detailedContent.getDemandSurgeDetailedContentFragment() : null, c20475j, function1)), 0, 5, null), false, false, 6, null);
        DiscoveryDSSecondaryButtonFragment.Action action = discoveryDSSecondaryButtonFragment.getAction();
        if (action != null && (onDemandSurgeOpenSheetAction = action.getOnDemandSurgeOpenSheetAction()) != null && (analytics = onDemandSurgeOpenSheetAction.getAnalytics()) != null && (discoveryClientSideAnalytics = analytics.getDiscoveryClientSideAnalytics()) != null) {
            function1.invoke(new AbstractC7318s.e(discoveryClientSideAnalytics));
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m256669n(DemandSurgeCard demandSurgeCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256667l(demandSurgeCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0125  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256670o(androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final jo.DemandSurgeCard r34, java.lang.String r35, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r36, int r37, java.lang.Integer r38, zz1.InterfaceC89010v r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wz1.C81181l0.m256670o(androidx.compose.ui.Modifier, jo.x, java.lang.String, zz1.w, int, java.lang.Integer, zz1.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final int m256671p(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: q */
    public static final Unit m256672q(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m256675t(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m256677v(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m256673r(DemandSurgeCard demandSurgeCard, Function1 function1) {
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
        DemandSurgeCard.ImpressionTracking impressionTracking = demandSurgeCard.getImpressionTracking();
        if (impressionTracking != null && (discoveryClientSideAnalytics = impressionTracking.getDiscoveryClientSideAnalytics()) != null) {
            function1.invoke(new AbstractC7318s.g(discoveryClientSideAnalytics));
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m256674s(Modifier modifier, DemandSurgeCard demandSurgeCard, String str, DiscoveryCardsProperties discoveryCardsProperties, int i14, Integer num, InterfaceC89010v interfaceC89010v, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m256670o(modifier, demandSurgeCard, str, discoveryCardsProperties, i14, num, interfaceC89010v, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m256675t(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: u */
    public static final int m256676u(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: v */
    public static final void m256677v(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: w */
    public static final boolean m256678w(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final void m256679x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final void m256680y(final DemandSurgeCard demandSurgeCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC59867a enumC59867aM213507b;
        EnumC59869c enumC59869cM213511b;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1714772453);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(demandSurgeCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1714772453, i15, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeIcon (DemandSurgeCard.kt:168)");
            }
            DemandSurgeCard.Graphic graphic = demandSurgeCard.getGraphic();
            Icon icon = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
            if (icon != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C3080h.m12843a(C2043r1.m7587v(companion, c18518c.m48412m4(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48375i(interfaceC3048aMo12172C, i16))), C18516a.f60310a.m47862r(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), "Demand Surge Trending Icon");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16));
                Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__trending_up, interfaceC3048aMo12172C, 0);
                uh1 size = icon.getSize();
                if (size == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                    enumC59867aM213507b = EnumC59867a.f237979j;
                }
                EnumC59867a enumC59867a = enumC59867aM213507b;
                wh1 theme = icon.getTheme();
                if (theme == null || (enumC59869cM213511b = C68032h.m213511b(theme)) == null) {
                    enumC59869cM213511b = EnumC59869c.f237993d;
                }
                C18470y.m46501b(abstractC31158cM223049c, enumC59867a, modifierM7348k, icon.getDescription(), enumC59869cM213511b, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81181l0.m256681z(demandSurgeCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m256681z(DemandSurgeCard demandSurgeCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256680y(demandSurgeCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
