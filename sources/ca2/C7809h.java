package ca2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import md0.ResidencyDetailsInput;
import md0.hn0;
import md0.m53;
import md0.uq4;
import p390ku.InsurtechResidencyModuleFragment;
import p390ku.UpfunnelInsurtechLink;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import p390ku.UpfunnelInsurtechSpannableText;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qq1.C62942w;
import qr1.C62963h;
import tz2.InterfaceC74590v;

/* compiled from: InsurtechResidencyComponent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002(\u0010\b\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2(\u0010\b\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aA\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132(\u0010\b\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aK\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172(\u0010\b\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lku/o6;", "data", "Lkotlin/Function3;", "Lmd0/l53;", "Lmd0/m53;", "", "Lku/cc$b;", "", "onResidencyChange", "Landroidx/compose/ui/Modifier;", "modifier", "k", "(Lku/o6;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "n", "(Lku/o6;Landroidx/compose/runtime/a;I)V", "Lku/hc;", "insurtechSpannableText", "p", "(Lku/hc;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lku/hc$a;", "item", "r", "(Lku/hc$a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lku/yb;", "link", "h", "(Lku/yb;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lge/y4;", "u", "(Lku/yb;)Lge/y4;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ca2.h */
/* loaded from: classes19.dex */
public final class C7809h {

    /* compiled from: InsurtechResidencyComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ca2.h$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UpfunnelInsurtechSpannableText f40009d;

        /* renamed from: e */
        public final /* synthetic */ Function3<ResidencyDetailsInput, m53, List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> f40010e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function3) {
            this.f40009d = upfunnelInsurtechSpannableText;
            this.f40010e = function3;
        }

        /* renamed from: a */
        public final void m32194a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-687152269, i14, -1, "com.eg.shareduicomponents.insurtech.internal.residencyModule.ResidencySpannableText.<anonymous>.<anonymous> (InsurtechResidencyComponent.kt:107)");
            }
            Iterator<UpfunnelInsurtechSpannableText.Content> it = this.f40009d.m132098a().iterator();
            while (it.hasNext()) {
                C7809h.m32190r(it.next(), this.f40010e, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m32194a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32180h(final p390ku.UpfunnelInsurtechLink r14, final kotlin.jvm.functions.Function3<? super md0.ResidencyDetailsInput, ? super md0.m53, ? super java.util.List<p390ku.UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, kotlin.Unit> r15, androidx.compose.p019ui.Modifier r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca2.C7809h.m32180h(ku.yb, kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m32181i(UpfunnelInsurtechLink upfunnelInsurtechLink, InterfaceC74590v interfaceC74590v, Function3 function3, ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
        UpfunnelInsurtechSetResidencyAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = upfunnelInsurtechLink.getAction().getInsurtechActionFragment().getUpfunnelInsurtechSetResidencyAction();
        if (upfunnelInsurtechSetResidencyAction != null && (analytics = upfunnelInsurtechSetResidencyAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C43319j.m136619c(clientSideAnalytics, interfaceC74590v, null, 2, null);
        }
        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction2 = upfunnelInsurtechLink.getAction().getInsurtechActionFragment().getUpfunnelInsurtechSetResidencyAction();
        function3.invoke(residencyDetailsInput, m53Var, upfunnelInsurtechSetResidencyAction2 != null ? upfunnelInsurtechSetResidencyAction2.m131816c() : null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m32182j(UpfunnelInsurtechLink upfunnelInsurtechLink, Function3 function3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32180h(upfunnelInsurtechLink, function3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32183k(@org.jetbrains.annotations.NotNull final p390ku.InsurtechResidencyModuleFragment r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super md0.ResidencyDetailsInput, ? super md0.m53, ? super java.util.List<p390ku.UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, kotlin.Unit> r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca2.C7809h.m32183k(ku.o6, kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m32184l(Function3 function3, ResidencyDetailsInput residencyDetailsInput, m53 m53Var, List list) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "residencyDetailsInput");
        function3.invoke(residencyDetailsInput, m53Var, list);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m32185m(InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, Function3 function3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32183k(insurtechResidencyModuleFragment, function3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m32186n(final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1418220722);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechResidencyModuleFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1418220722, i15, -1, "com.eg.shareduicomponents.insurtech.internal.residencyModule.ResidencyIcon (InsurtechResidencyComponent.kt:79)");
            }
            InsurtechResidencyModuleFragment.Graphic graphic = insurtechResidencyModuleFragment.getGraphic();
            Icon icon = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
            String id4 = icon != null ? icon.getId() : null;
            interfaceC3048aMo12172C.mo12271u(388303328);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), EnumC59867a.f237976g, C3519q2.m15206a(Modifier.INSTANCE, "Residency Icon"), null, null, interfaceC3048aMo12172C, 432, 24);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ca2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7809h.m32187o(insurtechResidencyModuleFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m32187o(InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32186n(insurtechResidencyModuleFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m32188p(final UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, final Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1812238125);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(upfunnelInsurtechSpannableText) ? 4 : 2) | i14;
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
                C3049b.m12472S(1812238125, i15, -1, "com.eg.shareduicomponents.insurtech.internal.residencyModule.ResidencySpannableText (InsurtechResidencyComponent.kt:100)");
            }
            if (!upfunnelInsurtechSpannableText.m132098a().isEmpty()) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ResidencySpannableText");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C2008g c2008g = C2008g.f10113a;
                C1997d0.m7318a(null, c2008g.m7426g(), c2008g.m7421b(), 0, 0, null, C76975c.m241308e(-687152269, true, new a(upfunnelInsurtechSpannableText, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1573296, 57);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ca2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7809h.m32189q(upfunnelInsurtechSpannableText, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m32189q(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32188p(upfunnelInsurtechSpannableText, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m32190r(final UpfunnelInsurtechSpannableText.Content content, Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1983535952);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function32 = function3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1983535952, i15, -1, "com.eg.shareduicomponents.insurtech.internal.residencyModule.ResidentsSpannableText (InsurtechResidencyComponent.kt:123)");
            }
            EgdsPlainText egdsPlainText = content.getEgdsPlainText();
            interfaceC3048aMo12172C.mo12271u(-1084764807);
            if (egdsPlainText == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C62942w.m195928b(egdsPlainText, C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), 0, 0, null, interfaceC3048a2, 0, 28);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            UpfunnelInsurtechLink upfunnelInsurtechLink = content.getUpfunnelInsurtechLink();
            if (upfunnelInsurtechLink == null) {
                function32 = function3;
            } else {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                function32 = function3;
                m32180h(upfunnelInsurtechLink, function32, C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048a2, C18518c.f60318b), 1, null), interfaceC3048a3, i15 & 112, 0);
                interfaceC3048a2 = interfaceC3048a3;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ca2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7809h.m32191s(content, function32, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m32191s(UpfunnelInsurtechSpannableText.Content content, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32190r(content, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final EgdsInlineLink m32193u(UpfunnelInsurtechLink upfunnelInsurtechLink) {
        return new EgdsInlineLink(upfunnelInsurtechLink.getText(), false, hn0.f192392h, new EgdsInlineLink.LinkAction("", new UiLinkAction(null, new UiLinkAction.Resource("", new Uri("", "", new HttpURI("", ""), null, null, null)), uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", null)))));
    }
}
