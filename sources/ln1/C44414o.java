package ln1;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import bh.LegalImportantInfoQuery;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import ge.EgdsHeading;
import ge.EgdsTextStandardListItem;
import ge.EgdsUnorderedList;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jm1.C37256n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.oq0;
import md0.um0;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import mn1.C52637b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import oq1.C58214b;
import oq1.C58217e;
import oq1.C58227o;
import org.jetbrains.annotations.NotNull;
import p180dh.CollapsibleImportantInfoContentFragment;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qq1.C62931l;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import u93.C75302a;
import uo1.C76115c;
import vq1.C78226i;
import z93.EGDSCardAttributesCheckout;
import z93.EGDSCardContentCheckout;
import z93.EnumC86966b;
import z93.EnumC86967c;

/* compiled from: LegalCollapsibleCard.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a5\u0010\u000e\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001b\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010#\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0!H\u0003¢\u0006\u0004\b#\u0010$¨\u0006%²\u0006\u0010\u0010 \u001a\u0004\u0018\u00010\u001f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "sessionId", "buildVariant", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lkotlin/Function1;", "", "trackFullSheetEvent", "Lbh/b$g;", "collapsibleSectionData", "p", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Lbh/b$g;Landroidx/compose/runtime/a;I)V", "s", "(Lbh/b$g;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "A", "(Lbh/b$g;Landroidx/compose/runtime/a;I)V", "Lge/vb;", "importantContentList", "n", "(Landroidx/compose/ui/Modifier;Lge/vb;Landroidx/compose/runtime/a;I)V", "headerTitle", "Lmd0/oq0;", "theme", "I", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/oq0;Landroidx/compose/runtime/a;I)V", "C", "(Lbh/b$g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Lbh/b$g;Landroidx/compose/runtime/a;I)V", "Lbh/b$j;", "selectedLineItem", "Lkotlin/Function0;", "onCancelButtonClick", "x", "(Landroidx/compose/ui/Modifier;Lbh/b$j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ln1.o */
/* loaded from: classes18.dex */
public final class C44414o {

    /* compiled from: LegalCollapsibleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ln1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegalImportantInfoQuery.ImportantInfoCollapsibleSection f178280d;

        /* renamed from: e */
        public final /* synthetic */ String f178281e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f178282f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, String str, Function1<? super String, Unit> function1) {
            this.f178280d = importantInfoCollapsibleSection;
            this.f178281e = str;
            this.f178282f = function1;
        }

        /* renamed from: a */
        public final void m139850a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1657956045, i14, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleCard.<anonymous> (LegalCollapsibleCard.kt:110)");
            }
            C44414o.m139842s(this.f178280d, this.f178281e, this.f178282f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m139850a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LegalCollapsibleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ln1.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f178283d;

        public b(String str) {
            this.f178283d = str;
        }

        /* renamed from: a */
        public final void m139851a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(302889146, i14, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.ThemedHeader.<anonymous> (LegalCollapsibleCard.kt:249)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LegalCollapsibleThemedHeading");
            C18465v0.m46468a(this.f178283d, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null), modifierM15206a, 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m139851a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m139813A(final LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        LegalImportantInfoQuery.Content content;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1649595336);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(importantInfoCollapsibleSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1649595336, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleImportantInfoContent (LegalCollapsibleCard.kt:160)");
            }
            CollapsibleImportantInfoContentFragment collapsibleImportantInfoContentFragment = (importantInfoCollapsibleSection == null || (content = importantInfoCollapsibleSection.getContent()) == null) ? null : content.getCollapsibleImportantInfoContentFragment();
            if ((collapsibleImportantInfoContentFragment != null ? collapsibleImportantInfoContentFragment.getEgdsUnorderedList() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(1293412202);
                m139837n(Modifier.INSTANCE, collapsibleImportantInfoContentFragment.getEgdsUnorderedList(), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if ((collapsibleImportantInfoContentFragment != null ? collapsibleImportantInfoContentFragment.getEgdsBulletedList() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(1293580284);
                    C58214b.m182112b(C3519q2.m15206a(Modifier.INSTANCE, "BulletedList"), collapsibleImportantInfoContentFragment.getEgdsBulletedList(), interfaceC3048aMo12172C, 6, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if ((collapsibleImportantInfoContentFragment != null ? collapsibleImportantInfoContentFragment.getEgdsOrderedList() : null) != null) {
                        interfaceC3048aMo12172C.mo12271u(1293852991);
                        C58217e.m182119b(collapsibleImportantInfoContentFragment.getEgdsOrderedList(), C3519q2.m15206a(Modifier.INSTANCE, "OrderedList"), interfaceC3048aMo12172C, 48, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        if ((collapsibleImportantInfoContentFragment != null ? collapsibleImportantInfoContentFragment.getImportantInfoLineItemListFragment() : null) != null) {
                            interfaceC3048aMo12172C.mo12271u(1294133975);
                            interfaceC3048aMo12172C.mo12262r();
                        } else {
                            interfaceC3048aMo12172C.mo12271u(1294145817);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                    }
                }
            }
            interfaceC3048aMo12172C.mo12271u(-2098915526);
            List<LegalImportantInfoQuery.LineItem> listM28406f = importantInfoCollapsibleSection != null ? importantInfoCollapsibleSection.m28406f() : null;
            if (listM28406f != null && !listM28406f.isEmpty()) {
                C18452r.m46347a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44414o.m139814B(importantInfoCollapsibleSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m139814B(LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m139813A(importantInfoCollapsibleSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m139815C(final LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC53449i1 interfaceC53449i1;
        Object obj;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-475173134);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(importantInfoCollapsibleSection) ? 4 : 2) | i14 : i14;
        int i16 = 32;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-475173134, i17, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleImportantInfoListItems (LegalCollapsibleCard.kt:267)");
            }
            interfaceC3048aMo12172C.mo12271u(-171830057);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            Object obj2 = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-171826873);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ln1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44414o.m139818F(interfaceC53449i12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM238276b = C76115c.m238276b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LegalCollapsibleContainerCardInstructionsItems");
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
            List<LegalImportantInfoQuery.LineItem> listM28406f = importantInfoCollapsibleSection != null ? importantInfoCollapsibleSection.m28406f() : null;
            interfaceC3048aMo12172C.mo12271u(-1688583975);
            if (listM28406f == null) {
                interfaceC53449i1 = interfaceC53449i12;
            } else {
                int i18 = 0;
                for (Object obj3 : listM28406f) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    final LegalImportantInfoQuery.LineItem lineItem = (LegalImportantInfoQuery.LineItem) obj3;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion3, "LegalCollapsibleContainerCardLineItems"), 0.0f, 1, obj2);
                    interfaceC3048aMo12172C.mo12271u(913767826);
                    boolean zMo12203Q = ((i17 & 112) == i16) | interfaceC3048aMo12172C.mo12203Q(lineItem);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: ln1.j
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C44414o.m139819G(function1, lineItem, interfaceC53449i12);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM8471d = C2258n.m8471d(modifierM7573h, false, null, null, (Function0) objMo12199O3, 7, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    int i24 = i18;
                    InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i12;
                    C62931l.m195906b(C3519q2.m15206a(companion3, "LegalCollapsibleContainerCardLineItemsHeading"), new EgdsHeading(lineItem.getLineItemsFragment().getTitle(), zM238276b ? um0.f202306m : um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 6, 28);
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "LegalCollapsibleContainerCardLineItemsTrailingIcon");
                    String description = lineItem.getLineItemsFragment().getTrailingIcon().getIcon().getDescription();
                    Integer numM195972m = C62963h.m195972m(lineItem.getLineItemsFragment().getTrailingIcon().getIcon().getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
                    interfaceC3048aMo12172C.mo12271u(-1840331364);
                    AbstractC31158c abstractC31158cM223049c = numM195972m == null ? null : C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1840335836);
                    if (abstractC31158cM223049c == null) {
                        abstractC31158cM223049c = C18522g.f60324a.m48536E(interfaceC3048aMo12172C, C18522g.f60325b);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18470y.m46501b(abstractC31158cM223049c, EnumC59867a.f237977h, modifierM15206a2, description, null, interfaceC3048aMo12172C, 432, 16);
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12271u(-1688529735);
                    if (i24 < importantInfoCollapsibleSection.m28406f().size() - 1) {
                        obj = null;
                        C18452r.m46347a(C1998d1.m7350m(C2043r1.m7573h(companion3, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), interfaceC3048aMo12172C, 0);
                    } else {
                        obj = null;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC53449i12 = interfaceC53449i13;
                    obj2 = obj;
                    i18 = i19;
                    i16 = 32;
                }
                interfaceC53449i1 = interfaceC53449i12;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            m139847x(Modifier.INSTANCE, m139816D(interfaceC53449i1), function0, interfaceC3048aMo12172C, 390);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return C44414o.m139820H(importantInfoCollapsibleSection, function1, i14, (InterfaceC3048a) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final LegalImportantInfoQuery.LineItem m139816D(InterfaceC53449i1<LegalImportantInfoQuery.LineItem> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: E */
    public static final void m139817E(InterfaceC53449i1<LegalImportantInfoQuery.LineItem> interfaceC53449i1, LegalImportantInfoQuery.LineItem lineItem) {
        interfaceC53449i1.setValue(lineItem);
    }

    /* renamed from: F */
    public static final Unit m139818F(InterfaceC53449i1 interfaceC53449i1) {
        m139817E(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m139819G(Function1 function1, LegalImportantInfoQuery.LineItem lineItem, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(lineItem.getLineItemsFragment().getClickAnalytics().getLinkName());
        m139817E(interfaceC53449i1, lineItem);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m139820H(LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139815C(importantInfoCollapsibleSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m139821I(@NotNull final Modifier modifier, @NotNull final String headerTitle, final oq0 oq0Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1859563287);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(headerTitle) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(oq0Var) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1859563287, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.ThemedHeader (LegalCollapsibleCard.kt:232)");
            }
            C75302a.m236090f(new EGDSCardAttributesCheckout(new EGDSCardContentCheckout(true, null, C76975c.m241308e(302889146, true, new b(headerTitle), interfaceC3048aMo12172C, 54), 2, null), oq0Var == oq0.f197206k ? EnumC86966b.f359234o : EnumC86966b.f359225f, null, null, EnumC86967c.f359239d, false, false, 76, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "LegalCollapsiblePositiveThemeCard"), null, interfaceC3048aMo12172C, EGDSCardAttributesCheckout.f359215i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44414o.m139822J(modifier, headerTitle, oq0Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m139822J(Modifier modifier, String str, oq0 oq0Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139821I(modifier, str, oq0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m139837n(final Modifier modifier, EgdsUnorderedList egdsUnorderedList, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final EgdsUnorderedList egdsUnorderedList2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1494908346);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsUnorderedList) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsUnorderedList2 = egdsUnorderedList;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1494908346, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.DisplayUnorderedListContent (LegalCollapsibleCard.kt:200)");
            }
            if (C76115c.m238276b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(1973584453);
                EgdsUnorderedList.ListItem listItem = (EgdsUnorderedList.ListItem) CollectionsKt.firstOrNull(egdsUnorderedList.m88383c());
                interfaceC3048aMo12172C.mo12271u(-1598898962);
                if (listItem != null) {
                    EgdsTextStandardListItem egdsTextStandardListItem = listItem.getEgdsTextStandardListItem();
                    String text = egdsTextStandardListItem != null ? egdsTextStandardListItem.getText() : null;
                    if (text == null) {
                        text = "";
                    }
                    EgdsTextStandardListItem egdsTextStandardListItem2 = listItem.getEgdsTextStandardListItem();
                    m139821I(modifier, text, egdsTextStandardListItem2 != null ? egdsTextStandardListItem2.getStyle() : null, interfaceC3048aMo12172C, i15 & 14);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                egdsUnorderedList2 = egdsUnorderedList;
                C58227o.m182139e(EgdsUnorderedList.m88381b(egdsUnorderedList2, null, CollectionsKt.m123343m0(egdsUnorderedList.m88383c(), 1), null, 5, null), C3519q2.m15206a(modifier, "UnorderedList"), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                egdsUnorderedList2 = egdsUnorderedList;
                interfaceC3048aMo12172C.mo12271u(1974244691);
                C58227o.m182139e(egdsUnorderedList2, C3519q2.m15206a(modifier, "UnorderedList"), interfaceC3048aMo12172C, (i15 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44414o.m139838o(modifier, egdsUnorderedList2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m139838o(Modifier modifier, EgdsUnorderedList egdsUnorderedList, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m139837n(modifier, egdsUnorderedList, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m139839p(@NotNull final Modifier modifier, @NotNull final String sessionId, @NotNull final String buildVariant, @NotNull final xx1 lineOfBusiness, @NotNull final Function1<? super String, Unit> trackFullSheetEvent, final LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(buildVariant, "buildVariant");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(trackFullSheetEvent, "trackFullSheetEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1603033604);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(sessionId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(buildVariant) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackFullSheetEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(importantInfoCollapsibleSection) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1603033604, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleCard (LegalCollapsibleCard.kt:88)");
            }
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1391931684);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i15 & 112) == 32) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ln1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44414o.m139840q(interfaceC74589u, sessionId, lineOfBusiness);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(1657956045, true, new a(importantInfoCollapsibleSection, buildVariant, trackFullSheetEvent), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C78226i.m245677h(modifierM7573h, "legal_important_info_collapsible", false, true, (Function0) objMo12199O, 2, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44414o.m139841r(modifier, sessionId, buildVariant, lineOfBusiness, trackFullSheetEvent, importantInfoCollapsibleSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m139840q(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("legal_important_info_collapsible", null, null, str, null, xx1Var, 22, null));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m139841r(Modifier modifier, String str, String str2, xx1 xx1Var, Function1 function1, LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139839p(modifier, str, str2, xx1Var, function1, importantInfoCollapsibleSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m139842s(final LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, final String str, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1423818390);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(importantInfoCollapsibleSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423818390, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleCardContent (LegalCollapsibleCard.kt:125)");
            }
            final String strM223057b = C71330i.m223057b(C9031R.string.legal_collapsible_important_information_label, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(808966515);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ln1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44414o.m139843t(strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "LegalCollapsibleContainerCard");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = i15 >> 3;
            m139845v(str, importantInfoCollapsibleSection, interfaceC3048aMo12172C, (i16 & 14) | ((i15 << 3) & 112));
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "LegalCollapsibleContainerCardContent");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            int i17 = i15 & 14;
            m139813A(importantInfoCollapsibleSection, interfaceC3048aMo12172C, i17);
            m139815C(importantInfoCollapsibleSection, function1, interfaceC3048aMo12172C, (i16 & 112) | i17);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44414o.m139844u(importantInfoCollapsibleSection, str, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m139843t(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m139844u(LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m139842s(importantInfoCollapsibleSection, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m139845v(final String str, final LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        int i16;
        AbstractC62206h local;
        DefaultConstructorMarker defaultConstructorMarker;
        LegalImportantInfoQuery.LeadingIcon leadingIcon;
        Icon icon;
        LegalImportantInfoQuery.Graphics graphics;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIllustration onIllustration;
        LegalImportantInfoQuery.Graphics graphics2;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnIllustration onIllustration2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(849679991);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(importantInfoCollapsibleSection) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(849679991, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleCardHeader (LegalCollapsibleCard.kt:337)");
            }
            if (C76115c.m238276b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(1017081403);
                String heading = importantInfoCollapsibleSection != null ? importantInfoCollapsibleSection.getHeading() : null;
                if (heading != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    C62931l.m195906b(C3519q2.m15206a(companion, "LegalCollapsibleContainerCardHeading"), new EgdsHeading(heading, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 6, 28);
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1017554184);
                int iM165372a = C52637b.m165372a(str, C2654u.m10476a(interfaceC3048aMo12172C, 0));
                interfaceC3048aMo12172C.mo12271u(1695394920);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion3.m12453a()) {
                    objMo12199O = (importantInfoCollapsibleSection == null || (graphics2 = importantInfoCollapsibleSection.getGraphics()) == null || (uIGraphicFragment2 = graphics2.getUIGraphicFragment()) == null || (onIllustration2 = uIGraphicFragment2.getOnIllustration()) == null) ? null : onIllustration2.getLink();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                String str2 = (String) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1695399391);
                String strMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (strMo12199O == companion3.m12453a()) {
                    if (importantInfoCollapsibleSection == null || (graphics = importantInfoCollapsibleSection.getGraphics()) == null || (uIGraphicFragment = graphics.getUIGraphicFragment()) == null || (onIllustration = uIGraphicFragment.getOnIllustration()) == null || (strMo12199O = onIllustration.getDescription()) == null) {
                        strMo12199O = (importantInfoCollapsibleSection == null || (leadingIcon = importantInfoCollapsibleSection.getLeadingIcon()) == null || (icon = leadingIcon.getIcon()) == null) ? "" : icon.getDescription();
                    }
                    interfaceC3048aMo12172C.mo12187I(strMo12199O);
                }
                String str3 = (String) strMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                String heading2 = importantInfoCollapsibleSection != null ? importantInfoCollapsibleSection.getHeading() : null;
                if (heading2 != null) {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    C2008g c2008g = C2008g.f10113a;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c2.m48112A5(interfaceC3048aMo12172C, i17)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
                    InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion5.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    Modifier modifierM15206a = C3519q2.m15206a(companion4, str2 != null ? "LegalCollapsibleContainerCardLeadingIconRemote" : "LegalCollapsibleContainerCardLeadingIconLocal");
                    if (str2 != null) {
                        i16 = i17;
                        c18518c = c18518c2;
                        local = new AbstractC62206h.Remote(str2, false, null, false, 14, null);
                        defaultConstructorMarker = null;
                    } else {
                        c18518c = c18518c2;
                        i16 = i17;
                        defaultConstructorMarker = null;
                        local = new AbstractC62206h.Local(iM165372a, false, 2, null);
                    }
                    C18399a0.m45666b(local, modifierM15206a, str3, new AbstractC62205g.SizeValue(c18518c.m48152F5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16), defaultConstructorMarker), null, null, EnumC62201c.f247589g, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1573248, 0, 8112);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    C62931l.m195906b(C3519q2.m15206a(companion4, "LegalCollapsibleContainerCardHeading"), new EgdsHeading(heading2, um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 6, 28);
                    interfaceC3048aMo12172C.mo12244l();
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44414o.m139846w(str, importantInfoCollapsibleSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m139846w(String str, LegalImportantInfoQuery.ImportantInfoCollapsibleSection importantInfoCollapsibleSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139845v(str, importantInfoCollapsibleSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m139847x(Modifier modifier, final LegalImportantInfoQuery.LineItem lineItem, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(34868674);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lineItem) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(34868674, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleFullSheet (LegalCollapsibleCard.kt:401)");
            }
            if (lineItem == null) {
                modifier2 = modifier;
            } else {
                interfaceC3048aMo12172C.mo12271u(-696993917);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ln1.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C44414o.m139848y(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                C44403f0.m139801q(modifier2, (Function0) objMo12199O, lineItem.getLineItemsFragment().getContent().getImportantInfoCollapsibleFullSheetContentFragment(), interfaceC3048aMo12172C, i15 & 14, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44414o.m139849z(modifier2, lineItem, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m139848y(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m139849z(Modifier modifier, LegalImportantInfoQuery.LineItem lineItem, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139847x(modifier, lineItem, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
