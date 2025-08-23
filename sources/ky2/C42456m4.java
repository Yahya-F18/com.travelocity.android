package ky2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import ky2.C42456m4;
import org.jetbrains.annotations.NotNull;
import p618te.ChatEGDSSpannableTextFragment;
import p618te.ChatEGDSStylizedTextFragment;
import p618te.VirtualAgentControlActionableElementFragment;
import p618te.VirtualAgentControlActionableFragment;
import p618te.VirtualAgentControlDynamicCardFragment;
import p658v0.C76975c;
import sb3.EnumC68178c;

/* compiled from: VacDynamicCard.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aB\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lte/n5;", "data", "Lkotlin/Function1;", "Lte/e5;", "Lkotlin/ParameterName;", "name", "actionFrag", "", "actionClick", "n", "(Landroidx/compose/ui/Modifier;Lte/n5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lte/u;", "p", "(Lte/u;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lte/d0;", "r", "(Lte/d0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lte/a5;", "Lkotlin/Function0;", "h", "(Lte/a5;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "k", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.m4 */
/* loaded from: classes2.dex */
public final class C42456m4 {

    /* compiled from: VacDynamicCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.m4$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VirtualAgentControlDynamicCardFragment f168470d;

        /* renamed from: e */
        public final /* synthetic */ Function1<VirtualAgentControlActionableFragment, Unit> f168471e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(VirtualAgentControlDynamicCardFragment virtualAgentControlDynamicCardFragment, Function1<? super VirtualAgentControlActionableFragment, Unit> function1) {
            this.f168470d = virtualAgentControlDynamicCardFragment;
            this.f168471e = function1;
        }

        /* renamed from: h */
        public static final Unit m133686h(Function1 function1, VirtualAgentControlActionableFragment virtualAgentControlActionableFragment) {
            function1.invoke(virtualAgentControlActionableFragment);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m133687g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(112786931, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacDynamicCard.<anonymous> (VacDynamicCard.kt:48)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(C1998d1.m7349l(companion, c18518c.m48120B5(interfaceC3048a2, i15), c18518c.m48112A5(interfaceC3048a2, i15)), 0.0f, 1, null), null, false, 3, null);
            VirtualAgentControlDynamicCardFragment virtualAgentControlDynamicCardFragment = this.f168470d;
            final Function1<VirtualAgentControlActionableFragment, Unit> function1 = this.f168471e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7561E);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(1151861185);
            for (VirtualAgentControlDynamicCardFragment.Element element : virtualAgentControlDynamicCardFragment.m225980b()) {
                String str = element.get__typename();
                switch (str.hashCode()) {
                    case -2005607582:
                        if (str.equals("EGDSStylizedText")) {
                            interfaceC3048a2.mo12271u(1348021702);
                            VirtualAgentControlDynamicCardFragment.OnEGDSStylizedText onEGDSStylizedText = element.getOnEGDSStylizedText();
                            ChatEGDSStylizedTextFragment chatEGDSStylizedTextFragment = onEGDSStylizedText != null ? onEGDSStylizedText.getChatEGDSStylizedTextFragment() : null;
                            if (chatEGDSStylizedTextFragment != null) {
                                C42456m4.m133683r(chatEGDSStylizedTextFragment, null, interfaceC3048a2, 0, 2);
                                Unit unit = Unit.f159932a;
                            }
                            interfaceC3048a2.mo12262r();
                            break;
                        } else {
                            interfaceC3048a2.mo12271u(1151918658);
                            interfaceC3048a2.mo12262r();
                            System.out.println((Object) "typeName not found in VirtualAgentControlDynamicCardElement");
                            break;
                        }
                    case -1967749414:
                        if (str.equals("EGDSSpannableText")) {
                            interfaceC3048a2.mo12271u(1348255907);
                            VirtualAgentControlDynamicCardFragment.OnEGDSSpannableText onEGDSSpannableText = element.getOnEGDSSpannableText();
                            ChatEGDSSpannableTextFragment chatEGDSSpannableTextFragment = onEGDSSpannableText != null ? onEGDSSpannableText.getChatEGDSSpannableTextFragment() : null;
                            if (chatEGDSSpannableTextFragment != null) {
                                C42456m4.m133681p(chatEGDSSpannableTextFragment, null, interfaceC3048a2, 0, 2);
                                Unit unit2 = Unit.f159932a;
                            }
                            interfaceC3048a2.mo12262r();
                            break;
                        } else {
                            interfaceC3048a2.mo12271u(1151918658);
                            interfaceC3048a2.mo12262r();
                            System.out.println((Object) "typeName not found in VirtualAgentControlDynamicCardElement");
                            break;
                        }
                    case 1084883864:
                        if (str.equals("VirtualAgentControlHorizontalBreak")) {
                            interfaceC3048a2.mo12271u(1349425599);
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            C18518c c18518c2 = C18518c.f60317a;
                            int i16 = C18518c.f60318b;
                            C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(companion3, 0.0f, c18518c2.m48517z5(interfaceC3048a2, i16), 0.0f, c18518c2.m48517z5(interfaceC3048a2, i16), 5, null), "EGDSDivider"), interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        } else {
                            interfaceC3048a2.mo12271u(1151918658);
                            interfaceC3048a2.mo12262r();
                            System.out.println((Object) "typeName not found in VirtualAgentControlDynamicCardElement");
                            break;
                        }
                    case 1710576147:
                        if (str.equals("VirtualAgentControlActionable")) {
                            interfaceC3048a2.mo12271u(1348525638);
                            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
                            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                            if (interfaceC3048a2.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a2.mo12250n();
                            if (interfaceC3048a2.getInserting()) {
                                interfaceC3048a2.mo12213V(function0M14357a2);
                            } else {
                                interfaceC3048a2.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                            C2044s c2044s2 = C2044s.f10280a;
                            VirtualAgentControlDynamicCardFragment.OnVirtualAgentControlActionable onVirtualAgentControlActionable = element.getOnVirtualAgentControlActionable();
                            final VirtualAgentControlActionableFragment virtualAgentControlActionableFragment = onVirtualAgentControlActionable != null ? onVirtualAgentControlActionable.getVirtualAgentControlActionableFragment() : null;
                            interfaceC3048a2.mo12271u(1690759334);
                            if (virtualAgentControlActionableFragment != null) {
                                interfaceC3048a2.mo12271u(1690761502);
                                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12268t(virtualAgentControlActionableFragment);
                                Object objMo12199O = interfaceC3048a2.mo12199O();
                                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function0() { // from class: ky2.l4
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return C42456m4.a.m133686h(function1, virtualAgentControlActionableFragment);
                                        }
                                    };
                                    interfaceC3048a2.mo12187I(objMo12199O);
                                }
                                Function0 function0 = (Function0) objMo12199O;
                                interfaceC3048a2.mo12262r();
                                VirtualAgentControlActionableElementFragment virtualAgentControlActionableElementFragment = virtualAgentControlActionableFragment.getElement().getVirtualAgentControlActionableElementFragment();
                                C42456m4.m133673h(virtualAgentControlActionableElementFragment, null, function0, interfaceC3048a2, 0, 2);
                                interfaceC3048a2 = interfaceC3048a;
                                C42456m4.m133676k(virtualAgentControlActionableElementFragment, null, function0, interfaceC3048a2, 0, 2);
                            }
                            interfaceC3048a2.mo12262r();
                            interfaceC3048a2.mo12244l();
                            interfaceC3048a2.mo12262r();
                            break;
                        } else {
                            interfaceC3048a2.mo12271u(1151918658);
                            interfaceC3048a2.mo12262r();
                            System.out.println((Object) "typeName not found in VirtualAgentControlDynamicCardElement");
                            break;
                        }
                        break;
                    default:
                        interfaceC3048a2.mo12271u(1151918658);
                        interfaceC3048a2.mo12262r();
                        System.out.println((Object) "typeName not found in VirtualAgentControlDynamicCardElement");
                        break;
                }
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m133687g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133673h(@org.jetbrains.annotations.NotNull final p618te.VirtualAgentControlActionableElementFragment r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42456m4.m133673h(te.a5, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m133674i(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m133675j(VirtualAgentControlActionableElementFragment virtualAgentControlActionableElementFragment, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133673h(virtualAgentControlActionableElementFragment, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133676k(@org.jetbrains.annotations.NotNull final p618te.VirtualAgentControlActionableElementFragment r21, androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42456m4.m133676k(te.a5, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m133677l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m133678m(VirtualAgentControlActionableElementFragment virtualAgentControlActionableElementFragment, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133676k(virtualAgentControlActionableElementFragment, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m133679n(@NotNull final Modifier modifier, @NotNull final VirtualAgentControlDynamicCardFragment data, @NotNull final Function1<? super VirtualAgentControlActionableFragment, Unit> actionClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(actionClick, "actionClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1113892341);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1113892341, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacDynamicCard (VacDynamicCard.kt:42)");
            }
            C18436j.m46020j(false, modifier, null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(112786931, true, new a(data, actionClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 3) & 112) | 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.g4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42456m4.m133680o(modifier, data, actionClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m133680o(Modifier modifier, VirtualAgentControlDynamicCardFragment virtualAgentControlDynamicCardFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133679n(modifier, virtualAgentControlDynamicCardFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133681p(@org.jetbrains.annotations.NotNull final p618te.ChatEGDSSpannableTextFragment r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42456m4.m133681p(te.u, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m133682q(ChatEGDSSpannableTextFragment chatEGDSSpannableTextFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133681p(chatEGDSSpannableTextFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133683r(@org.jetbrains.annotations.NotNull final p618te.ChatEGDSStylizedTextFragment r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42456m4.m133683r(te.d0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m133684s(ChatEGDSStylizedTextFragment chatEGDSStylizedTextFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133683r(chatEGDSStylizedTextFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
