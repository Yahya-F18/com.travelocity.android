package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBulletedList;
import ge.EgdsParagraph;
import java.util.Iterator;
import java.util.List;
import kotlin.C20513v1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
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
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43318i;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p324iu.InsurtechDialogQuery;
import p390ku.DialogIllustration;
import p390ku.InsurtechActionDialogFooter;
import p390ku.InsurtechDialog;
import p390ku.InsurtechLearnMoreDialogContent;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qq1.C62940u;
import rz2.C66903q;
import s72.C68042r;
import tc3.AbstractC72106j;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: LearnMoreLoaded.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\u000e\u0010\u001c\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Liu/a$b;", "data", "Lkotlin/Function0;", "", "onPrimaryButtonClicked", "C", "(Liu/a$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "heading", "x", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lku/c;", "dialogIllustration", "z", "(Lku/c;Landroidx/compose/runtime/a;I)V", "Lku/f3$a;", "dialogContent", "s", "(Lku/f3$a;Landroidx/compose/runtime/a;I)V", "Lku/g$b;", "dialogFooter", "Ltz2/v;", "tracking", "u", "(Lku/g$b;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "l", "(Lku/g$b;Ltz2/v;Landroidx/compose/runtime/a;I)V", "", "showWebView", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ea2.q */
/* loaded from: classes19.dex */
public final class C24391q {

    /* compiled from: LearnMoreLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ea2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InsurtechActionDialogFooter.Action> f86754d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f86755e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f86756f;

        public a(List<InsurtechActionDialogFooter.Action> list, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
            this.f86754d = list;
            this.f86755e = interfaceC74590v;
            this.f86756f = function0;
        }

        /* renamed from: a */
        public final void m72095a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1407584316, i14, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreLoaded.<anonymous> (LearnMoreLoaded.kt:73)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(modifierM7573h, c18518c.m48152F5(interfaceC3048a, i15), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, c18518c.m48152F5(interfaceC3048a, i15), 7, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            List<InsurtechActionDialogFooter.Action> list = this.f86754d;
            InterfaceC74590v interfaceC74590v = this.f86755e;
            Function0<Unit> function0 = this.f86756f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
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
            interfaceC3048a.mo12271u(2027493541);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C24391q.m72089u((InsurtechActionDialogFooter.Action) it.next(), interfaceC74590v, function0, interfaceC3048a, 0);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m72095a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LearnMoreLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ea2.q$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechLearnMoreDialogContent f86757d;

        public b(InsurtechLearnMoreDialogContent insurtechLearnMoreDialogContent) {
            this.f86757d = insurtechLearnMoreDialogContent;
        }

        /* renamed from: a */
        public final void m72096a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InsurtechLearnMoreDialogContent.Graphic graphic;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-306990660, i14, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreLoaded.<anonymous> (LearnMoreLoaded.kt:90)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7347j(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), paddingValues), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            InsurtechLearnMoreDialogContent insurtechLearnMoreDialogContent = this.f86757d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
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
            DialogIllustration dialogIllustration = (insurtechLearnMoreDialogContent == null || (graphic = insurtechLearnMoreDialogContent.getGraphic()) == null) ? null : graphic.getDialogIllustration();
            interfaceC3048a.mo12271u(2027512683);
            if (dialogIllustration != null) {
                C24391q.m72094z(dialogIllustration, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            String heading = insurtechLearnMoreDialogContent != null ? insurtechLearnMoreDialogContent.getHeading() : null;
            interfaceC3048a.mo12271u(2027517808);
            if (heading != null) {
                C24391q.m72092x(heading, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            List<InsurtechLearnMoreDialogContent.DialogContent> listM131945a = insurtechLearnMoreDialogContent != null ? insurtechLearnMoreDialogContent.m131945a() : null;
            interfaceC3048a.mo12271u(2027522304);
            if (listM131945a != null) {
                Iterator<T> it = listM131945a.iterator();
                while (it.hasNext()) {
                    C24391q.m72087s((InsurtechLearnMoreDialogContent.DialogContent) it.next(), interfaceC3048a, 0);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m72096a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m72061A(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "loadedIllustration");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m72062B(DialogIllustration dialogIllustration, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m72094z(dialogIllustration, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m72063C(@NotNull final InsurtechDialogQuery.Data data, @NotNull final Function0<Unit> onPrimaryButtonClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InsurtechDialog.DialogContent dialogContent;
        InsurtechDialog.DialogFooter dialogFooter;
        InsurtechActionDialogFooter insurtechActionDialogFooter;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(282257278);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClicked) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(282257278, i15, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreLoaded (LearnMoreLoaded.kt:60)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            InsurtechDialogQuery.InsurtechDialog insurtechDialog = data.getInsurtechDialog();
            InsurtechDialog insurtechDialog2 = insurtechDialog != null ? insurtechDialog.getInsurtechDialog() : null;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "loadedScreen"), null, null, C76975c.m241308e(-1407584316, true, new a((insurtechDialog2 == null || (dialogFooter = insurtechDialog2.getDialogFooter()) == null || (insurtechActionDialogFooter = dialogFooter.getInsurtechActionDialogFooter()) == null) ? null : insurtechActionDialogFooter.m131978a(), tracking, onPrimaryButtonClicked), interfaceC3048aMo12172C, 54), null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-306990660, true, new b((insurtechDialog2 == null || (dialogContent = insurtechDialog2.getDialogContent()) == null) ? null : dialogContent.getInsurtechLearnMoreDialogContent()), interfaceC3048aMo12172C, 54), interfaceC3048a2, 3078, 12582912, 131062);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ea2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24391q.m72064D(data, onPrimaryButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m72064D(InsurtechDialogQuery.Data data, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m72063C(data, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m72080l(final InsurtechActionDialogFooter.Action action, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1295789948);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1295789948, i15, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.DialogFooterLink (LearnMoreLoaded.kt:206)");
            }
            interfaceC3048aMo12172C.mo12271u(-428448647);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InsurtechActionDialogFooter.OnEGDSStandardLink onEGDSStandardLink = action.getOnEGDSStandardLink();
            if (onEGDSStandardLink != null) {
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
                interfaceC3048aMo12172C.mo12271u(-658663472);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ea2.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C24391q.m72083o((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O2, 1, null), "loadedTncLink");
                AbstractC72106j.c cVar = new AbstractC72106j.c(onEGDSStandardLink.getText(), C43318i.m136614d(onEGDSStandardLink.getSize()), false, false, 0.0f, 0, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(-658654830);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(onEGDSStandardLink);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ea2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C24391q.m72084p(interfaceC74590v, onEGDSStandardLink, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
                boolean zM72081m = m72081m(interfaceC53449i1);
                String value = onEGDSStandardLink.getAction().getResource().getValue();
                interfaceC3048aMo12172C.mo12271u(-658646847);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: ea2.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C24391q.m72085q(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20513v1.m59823i(zM72081m, value, (Function0) objMo12199O4, interfaceC3048aMo12172C, 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ea2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24391q.m72086r(action, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final boolean m72081m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m72082n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final Unit m72083o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m72084p(InterfaceC74590v interfaceC74590v, InsurtechActionDialogFooter.OnEGDSStandardLink onEGDSStandardLink, InterfaceC53449i1 interfaceC53449i1) {
        C68042r.m213549l(interfaceC74590v, onEGDSStandardLink.getAction().getAnalytics().getClientSideAnalytics());
        m72082n(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m72085q(InterfaceC53449i1 interfaceC53449i1) {
        m72082n(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m72086r(InsurtechActionDialogFooter.Action action, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m72080l(action, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m72087s(final InsurtechLearnMoreDialogContent.DialogContent dialogContent, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(161604125);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(161604125, i15, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreDialogContent (LearnMoreLoaded.kt:147)");
            }
            EgdsParagraph egdsParagraph = dialogContent.getEgdsParagraph();
            interfaceC3048aMo12172C.mo12271u(-1793884570);
            if (egdsParagraph != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C62940u.m195924b(C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), "loadedParagraph"), null, false, null, null, 0, egdsParagraph, interfaceC3048aMo12172C, 0, 62);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsBulletedList egdsBulletedList = dialogContent.getEgdsBulletedList();
            if (egdsBulletedList != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C58214b.m182112b(C3519q2.m15206a(C1998d1.m7351n(companion2, c18518c2.m48152F5(interfaceC3048aMo12172C, i17), c18518c2.m48144E5(interfaceC3048aMo12172C, i17), c18518c2.m48152F5(interfaceC3048aMo12172C, i17), c18518c2.m48152F5(interfaceC3048aMo12172C, i17)), "loadedBulletedList"), egdsBulletedList, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ea2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24391q.m72088t(dialogContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m72088t(InsurtechLearnMoreDialogContent.DialogContent dialogContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m72087s(dialogContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m72089u(final InsurtechActionDialogFooter.Action action, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-542010131);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-542010131, i15, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreDialogFooter (LearnMoreLoaded.kt:181)");
            }
            m72080l(action, interfaceC74590v, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            final InsurtechActionDialogFooter.OnUIPrimaryButton onUIPrimaryButton = action.getOnUIPrimaryButton();
            if (onUIPrimaryButton != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "loadedPrimaryButton");
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, onUIPrimaryButton.getPrimary(), false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(-1404726497);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(onUIPrimaryButton) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ea2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C24391q.m72090v(interfaceC74590v, onUIPrimaryButton, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ea2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24391q.m72091w(action, interfaceC74590v, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m72090v(InterfaceC74590v interfaceC74590v, InsurtechActionDialogFooter.OnUIPrimaryButton onUIPrimaryButton, Function0 function0) {
        InsurtechActionDialogFooter.Analytics1 analytics = onUIPrimaryButton.getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m72091w(InsurtechActionDialogFooter.Action action, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m72089u(action, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m72092x(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-142553758);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-142553758, i15, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreDialogHeading (LearnMoreLoaded.kt:113)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, new AbstractC52073a.f(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), "loadedHeading"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.f.f208130f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ea2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24391q.m72093y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m72093y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m72092x(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m72094z(final DialogIllustration dialogIllustration, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1103230191);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogIllustration) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1103230191, i15, -1, "com.eg.shareduicomponents.insurtech.learnmoredialog.LearnMoreDialogIllustration (LearnMoreLoaded.kt:131)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1905752980);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ea2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24391q.m72061A((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(dialogIllustration.getUrl(), false, null, false, 14, null), C1998d1.m7352o(modifierM241495c, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), null, new AbstractC62205g.SizeValue(c18518c.m48508y4(interfaceC3048aMo12172C, i16), c18518c.m48508y4(interfaceC3048aMo12172C, i16), null), null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8116);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ea2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24391q.m72062B(dialogIllustration, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
