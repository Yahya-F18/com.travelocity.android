package ho2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import eo2.C25310c1;
import java.util.Iterator;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p479oj.RewardsTripElementsConciseLobSectionFragment;
import p479oj.RewardsTripElementsSheetFragment;

/* compiled from: TripElementsSection.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Loj/y5$e;", "tripElementsSection", "Landroidx/compose/ui/Modifier;", "modifier", "", "h", "(Loj/y5$e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loj/i5;", "data", "d", "(Loj/i5;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loj/i5$c;", "tripElement", PhoneLaunchActivity.TAG, "(Loj/i5$c;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ho2.h */
/* loaded from: classes2.dex */
public final class C32551h {

    /* compiled from: TripElementsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ho2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RewardsTripElementsConciseLobSectionFragment f122361d;

        /* renamed from: e */
        public final /* synthetic */ boolean f122362e;

        public a(RewardsTripElementsConciseLobSectionFragment rewardsTripElementsConciseLobSectionFragment, boolean z14) {
            this.f122361d = rewardsTripElementsConciseLobSectionFragment;
            this.f122362e = z14;
        }

        /* renamed from: a */
        public final void m96399a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-112901943, i14, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.LobSectionCardV2.<anonymous> (TripElementsSection.kt:70)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48247R4(interfaceC3048a, i15));
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048a, i15));
            RewardsTripElementsConciseLobSectionFragment rewardsTripElementsConciseLobSectionFragment = this.f122361d;
            boolean z14 = this.f122362e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            interfaceC3048a.mo12271u(1372168079);
            C9098x.m35887w(rewardsTripElementsConciseLobSectionFragment.getTitle().getEgdsSpannableText(), FocusableKt.m6657c(C3519q2.m15206a(companion, "conciseLobSectionTitle"), false, null, 3, null), null, null, null, null, null, interfaceC3048a, 48, 124);
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48143E4(interfaceC3048a, i15)), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1372182752);
            Iterator<T> it = rewardsTripElementsConciseLobSectionFragment.m180307b().iterator();
            while (it.hasNext()) {
                C32551h.m96394f((RewardsTripElementsConciseLobSectionFragment.TripElement) it.next(), interfaceC3048a, 0);
                interfaceC3048a.mo12271u(1372187504);
                if (z14) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m96399a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m96392d(final p479oj.RewardsTripElementsConciseLobSectionFragment r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            r0 = r23
            r1 = r26
            r2 = r27
            r3 = 1008576664(0x3c1da898, float:0.009622715)
            r4 = r25
            androidx.compose.runtime.a r7 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r7.mo12203Q(r0)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2f
            r4 = r4 | 48
        L2c:
            r6 = r24
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r24
            boolean r8 = r7.mo12268t(r6)
            if (r8 == 0) goto L3e
            r8 = 32
            goto L40
        L3e:
            r8 = 16
        L40:
            r4 = r4 | r8
        L41:
            r8 = r4 & 19
            r9 = 18
            if (r8 != r9) goto L52
            boolean r8 = r7.mo12229d()
            if (r8 != 0) goto L4e
            goto L52
        L4e:
            r7.mo12256p()
            goto Lc0
        L52:
            if (r5 == 0) goto L58
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            r10 = r5
            goto L59
        L58:
            r10 = r6
        L59:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L65
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.LobSectionCardV2 (TripElementsSection.kt:60)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L65:
            r3 = 0
            j0.e r3 = p331j0.C35855b.m107215b(r7, r3)
            k8.b r3 = r3.getWindowSizeClass()
            k8.c r3 = r3.getWindowWidthSizeClass()
            k8.c r4 = p374k8.C38858c.f150329c
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r4)
            r4 = 1
            r3 = r3 ^ r4
            java.lang.String r5 = "RewardsTripElementsLobSectionCardV2"
            androidx.compose.ui.Modifier r5 = androidx.compose.p019ui.platform.C3519q2.m15206a(r10, r5)
            sb3.b r13 = sb3.EnumC68177b.f272713e
            sb3.c r16 = sb3.EnumC68178c.f272728e
            sb3.d r12 = new sb3.d
            ho2.h$a r6 = new ho2.h$a
            r6.<init>(r0, r3)
            r3 = 54
            r8 = -112901943(0xfffffffff94540c9, float:-6.401228E34)
            v0.a r20 = p658v0.C76975c.m241308e(r8, r4, r6, r7, r3)
            r21 = 2
            r22 = 0
            r18 = 0
            r19 = 0
            r17 = r12
            r17.<init>(r18, r19, r20, r21, r22)
            sb3.a r11 = new sb3.a
            r19 = 108(0x6c, float:1.51E-43)
            r20 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            int r8 = sb3.EGDSCardAttributes.f272704i
            r9 = 4
            r6 = 0
            r4 = r11
            com.expediagroup.egds.components.core.composables.C18436j.m46018h(r4, r5, r6, r7, r8, r9)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lbf
            androidx.compose.runtime.C3049b.m12471R()
        Lbf:
            r6 = r10
        Lc0:
            n0.i2 r3 = r7.mo12181F()
            if (r3 == 0) goto Lce
            ho2.f r4 = new ho2.f
            r4.<init>()
            r3.mo12535a(r4)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ho2.C32551h.m96392d(oj.i5, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m96393e(RewardsTripElementsConciseLobSectionFragment rewardsTripElementsConciseLobSectionFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96392d(rewardsTripElementsConciseLobSectionFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m96394f(final RewardsTripElementsConciseLobSectionFragment.TripElement tripElement, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(509060687);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripElement) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(509060687, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.TripElementV2 (TripElementsSection.kt:105)");
            }
            RewardsTripElementsConciseLobSectionFragment.Icon icon = tripElement.getIcon();
            UIGraphicFragment uIGraphicFragment = icon != null ? icon.getUIGraphicFragment() : null;
            String description = tripElement.getDescription();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "tripElementRow");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, 0.0f, 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i16), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
            interfaceC3048aMo12172C.mo12271u(186617791);
            if (uIGraphicFragment != null) {
                C25310c1.m75098o(uIGraphicFragment, companion, interfaceC3048aMo12172C, 48, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(186623432);
            if (description != null) {
                C18465v0.m46468a(description, new AbstractC52073a.c(null, null, 0, null, 15, null), FocusableKt.m6657c(companion, false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ho2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32551h.m96395g(tripElement, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m96395g(RewardsTripElementsConciseLobSectionFragment.TripElement tripElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m96394f(tripElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m96396h(@NotNull final RewardsTripElementsSheetFragment.TripElementsSection tripElementsSection, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(tripElementsSection, "tripElementsSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-135984132);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripElementsSection) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-135984132, i16, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.TripElementsSection (TripElementsSection.kt:34)");
            }
            if (tripElementsSection.getRewardsTripElementsSectionFragment().getOnRewardsTripElementsLobSection() != null) {
                interfaceC3048aMo12172C.mo12271u(375799892);
                C25310c1.m75104u(tripElementsSection.getRewardsTripElementsSectionFragment().getOnRewardsTripElementsLobSection().getRewardsTripElementsLobSectionFragment(), modifier, interfaceC3048aMo12172C, i16 & 112, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripElementsSection.getRewardsTripElementsSectionFragment().getOnRewardsTripElementsConciseLobSection() != null) {
                interfaceC3048aMo12172C.mo12271u(376181316);
                m96392d(tripElementsSection.getRewardsTripElementsSectionFragment().getOnRewardsTripElementsConciseLobSection().getRewardsTripElementsConciseLobSectionFragment(), modifier, interfaceC3048aMo12172C, i16 & 112, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(376439825);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ho2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32551h.m96397i(tripElementsSection, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m96397i(RewardsTripElementsSheetFragment.TripElementsSection tripElementsSection, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96396h(tripElementsSection, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
