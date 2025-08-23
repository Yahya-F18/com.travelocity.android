package y82;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.p125lx.common.MapConstants;
import gu.UpfunnelInsurtechShoppingQuery;
import k92.C38978a;
import ke.GeoURI;
import ke.HttpURI;
import ke.MailToURI;
import ke.TelURI;
import ke.UiLinkAction;
import ke.Uri;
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
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechDialog;
import p390ku.InsurtechSelectionSection;
import p390ku.UpfunnelInsurtechLink;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import rz2.C66903q;
import s72.C68042r;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;

/* compiled from: InsurtechSelectionSection.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aP\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00002!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aF\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001aF\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001aT\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/a8;", "insurtechSelectionButtonSection", "", "pricePresentationFromStart", "Lgu/f$e;", "pageLevelInfo", "Lkotlin/Function1;", "Lku/p;", "Lkotlin/ParameterName;", "name", "insurtechActionFragment", "", "onInsurtechButtonClicked", "s", "(Lku/a8;ZLgu/f$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "insurtechSelectionSection", "k", "(Lku/a8;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "u", "(Lku/a8;Lgu/f$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "n", "Ln0/i1;", "onRemoveProtectionClick", "removeAction", "x", "(Ln0/i1;Lgu/f$e;Lku/p;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lke/s3$b;", "B", "(Landroidx/compose/runtime/a;I)Lke/s3$b;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.g1 */
/* loaded from: classes19.dex */
public final class C85013g1 {
    /* renamed from: A */
    public static final Unit m267324A(InterfaceC53449i1 interfaceC53449i1, UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, InsurtechActionFragment insurtechActionFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267349x(interfaceC53449i1, pageLevelInfo, insurtechActionFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: B */
    public static final UiLinkAction.Resource m267325B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1461276918);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1461276918, i14, -1, "com.eg.shareduicomponents.insurtech.attach.resource (InsurtechSelectionSection.kt:221)");
        }
        HttpURI httpURI = new HttpURI("", "");
        TelURI telURI = new TelURI("");
        UiLinkAction.Resource resource = new UiLinkAction.Resource("", new Uri("", "", httpURI, new GeoURI(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, null), new MailToURI(""), telURI));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return resource;
    }

    /* renamed from: k */
    public static final void m267336k(final InsurtechSelectionSection insurtechSelectionSection, final Function1<? super InsurtechActionFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-229484887);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechSelectionSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-229484887, i16, -1, "com.eg.shareduicomponents.insurtech.attach.DialogFooterView (InsurtechSelectionSection.kt:67)");
            }
            boolean zM116450f = C38978a.m116450f((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "InsurtechSelectionSectionDialogView");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3070c.b bVarM12808k = companion2.m12808k();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 0.5f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12808k, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            C85037m0.m267430b(insurtechSelectionSection.getPrice().getInsurancePricePresentation(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), new AbstractC52073a.a(null, null, 0, null, 15, null), null, zM116450f, interfaceC3048aMo12172C, (AbstractC52073a.a.f208125f << 6) | (AbstractC52073a.e.f208129f << 3), 8);
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3070c.b bVarM12807j = companion2.m12807j();
            Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion, 0.5f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e2);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            InsurtechButtonFragment insurtechButtonFragment = insurtechSelectionSection.getClickableElement().getInsurtechButtonFragment();
            interfaceC3048aMo12172C.mo12271u(-1927048738);
            if (insurtechButtonFragment == null) {
                unit = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(249255397);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: y82.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85013g1.m267337l(function1, (InsurtechActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C85068u.m267484g(insurtechButtonFragment, null, false, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                insurtechSelectionSection.getClickableElement().getUpfunnelInsurtechLink();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85013g1.m267338m(insurtechSelectionSection, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m267337l(Function1 function1, InsurtechActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m267338m(InsurtechSelectionSection insurtechSelectionSection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267336k(insurtechSelectionSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267339n(@org.jetbrains.annotations.NotNull final p390ku.InsurtechSelectionSection r27, gu.UpfunnelInsurtechShoppingQuery.PageLevelInfo r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p390ku.InsurtechActionFragment, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C85013g1.m267339n(ku.a8, gu.f$e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final InsurtechActionFragment m267340o(InterfaceC53449i1<InsurtechActionFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: p */
    public static final void m267341p(InterfaceC53449i1<InsurtechActionFragment> interfaceC53449i1, InsurtechActionFragment insurtechActionFragment) {
        interfaceC53449i1.setValue(insurtechActionFragment);
    }

    /* renamed from: q */
    public static final Unit m267342q(UpfunnelInsurtechSetResidencyAction.Analytics analytics, InterfaceC53449i1 interfaceC53449i1, UpfunnelInsurtechLink upfunnelInsurtechLink, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i12) {
        if (analytics != null) {
            C68042r.m213549l(interfaceC74590v, analytics.getClientSideAnalytics());
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
        m267341p(interfaceC53449i12, upfunnelInsurtechLink.getAction().getInsurtechActionFragment());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m267343r(InsurtechSelectionSection insurtechSelectionSection, UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267339n(insurtechSelectionSection, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267344s(@org.jetbrains.annotations.NotNull final p390ku.InsurtechSelectionSection r14, boolean r15, gu.UpfunnelInsurtechShoppingQuery.PageLevelInfo r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p390ku.InsurtechActionFragment, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C85013g1.m267344s(ku.a8, boolean, gu.f$e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m267345t(InsurtechSelectionSection insurtechSelectionSection, boolean z14, UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267344s(insurtechSelectionSection, z14, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026c  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267346u(final p390ku.InsurtechSelectionSection r23, gu.UpfunnelInsurtechShoppingQuery.PageLevelInfo r24, final kotlin.jvm.functions.Function1<? super p390ku.InsurtechActionFragment, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C85013g1.m267346u(ku.a8, gu.f$e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m267347v(Function1 function1, InsurtechActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m267348w(InsurtechSelectionSection insurtechSelectionSection, UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267346u(insurtechSelectionSection, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m267349x(final InterfaceC53449i1<Boolean> interfaceC53449i1, final UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, final InsurtechActionFragment insurtechActionFragment, final Function1<? super InsurtechActionFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechDialog insurtechDialogM267460v;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1515455154);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(pageLevelInfo) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechActionFragment) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1515455154, i15, -1, "com.eg.shareduicomponents.insurtech.attach.handleActionDialog (InsurtechSelectionSection.kt:202)");
            }
            if (interfaceC53449i1.getValue().booleanValue() && (insurtechDialogM267460v = C85052q.m267460v(pageLevelInfo, null, "EGDSActionDialog", interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 432)) != null) {
                interfaceC3048aMo12172C.mo12271u(-1210565306);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(insurtechActionFragment) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: y82.w0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85013g1.m267350y(insurtechActionFragment, function1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function12 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1210557141);
                boolean z14 = (i15 & 14) == 4;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: y82.x0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85013g1.m267351z(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C85030k1.m267407c(insurtechDialogM267460v, function12, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85013g1.m267324A(interfaceC53449i1, pageLevelInfo, insurtechActionFragment, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m267350y(InsurtechActionFragment insurtechActionFragment, Function1 function1, boolean z14) {
        if (insurtechActionFragment != null) {
            function1.invoke(insurtechActionFragment);
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m267351z(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }
}
