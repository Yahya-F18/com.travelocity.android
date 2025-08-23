package ho2;

import ab3.C0434e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import eo2.C25310c1;
import ge.EgdsHeading;
import jd3.CellBorder;
import jd3.EGDSTableAttributes;
import jd3.EGDSTableBorderStyle;
import jd3.EGDSTableRowStyle;
import jd3.TableDependencySource;
import kotlin.C30514m;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TierProgressionTable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p479oj.RewardsTierProgressionFragment;
import p479oj.RewardsTierTripElementsProgressionSectionFragment;
import p479oj.RewardsTripElementsSheetFragment;
import qq1.C62931l;

/* compiled from: TierProgressionSection.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Loj/y5$d;", "tierProgressionDescriptionSection", "Landroidx/compose/ui/Modifier;", "modifier", "", PhoneLaunchActivity.TAG, "(Loj/y5$d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loj/f5;", "data", "h", "(Loj/f5;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loj/u4;", "tierProgressionTable", "d", "(Loj/u4;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ho2.d */
/* loaded from: classes2.dex */
public final class C32547d {

    /* compiled from: TierProgressionSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ho2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RewardsTierTripElementsProgressionSectionFragment f122350d;

        public a(RewardsTierTripElementsProgressionSectionFragment rewardsTierTripElementsProgressionSectionFragment) {
            this.f122350d = rewardsTierTripElementsProgressionSectionFragment;
        }

        /* renamed from: a */
        public final void m96388a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(753900435, i14, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.TierProgressionTable.<anonymous> (TierProgressionSection.kt:75)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48247R4(interfaceC3048a2, i15));
            RewardsTierTripElementsProgressionSectionFragment rewardsTierTripElementsProgressionSectionFragment = this.f122350d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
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
            interfaceC3048a2.mo12271u(706830158);
            if (rewardsTierTripElementsProgressionSectionFragment.getTitle() != null) {
                C62931l.m195906b(null, new EgdsHeading(rewardsTierTripElementsProgressionSectionFragment.getTitle(), um0.f202306m), null, null, 0, interfaceC3048a2, 0, 29);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48143E4(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(706843197);
            if (rewardsTierTripElementsProgressionSectionFragment.getSubtitle() != null) {
                C18465v0.m46468a(rewardsTierTripElementsProgressionSectionFragment.getSubtitle(), new AbstractC52073a.b(null, null, 0, null, 15, null), FocusableKt.m6657c(companion, false, null, 3, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048a2 = interfaceC3048a;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48239Q4(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            C32547d.m96381d(rewardsTierTripElementsProgressionSectionFragment.getTierProgression().getRewardsTierProgressionFragment(), interfaceC3048a2, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m96388a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m96381d(final RewardsTierProgressionFragment rewardsTierProgressionFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-165809139);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rewardsTierProgressionFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-165809139, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.RewardsTierTable (TierProgressionSection.kt:108)");
            }
            interfaceC3048aMo12172C.mo12271u(-1199993339);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(rewardsTierProgressionFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C30514m().m91054c(rewardsTierProgressionFragment);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            TierProgressionTable tierProgressionTable = (TierProgressionTable) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (tierProgressionTable != null) {
                C0434e.m1258a(tierProgressionTable.m91051b(), new TableDependencySource(new EGDSTableAttributes(new EGDSTableBorderStyle(EGDSTableAttributes.e.f140107d, EGDSTableAttributes.a.f140087d, new CellBorder(C18518c.f60317a.m48422n6(interfaceC3048aMo12172C, C18518c.f60318b), C18516a.f60310a.m47809oo(interfaceC3048aMo12172C, C18516a.f60311b), null)), tierProgressionTable.m91050a(), new EGDSTableRowStyle(null, 1, null), false, 8, null), null, null, null, null, 30, null), null, null, null, interfaceC3048aMo12172C, TableDependencySource.f140146c << 3, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ho2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32547d.m96382e(rewardsTierProgressionFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m96382e(RewardsTierProgressionFragment rewardsTierProgressionFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m96381d(rewardsTierProgressionFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m96383f(@NotNull final RewardsTripElementsSheetFragment.TierProgressionDescriptionSection tierProgressionDescriptionSection, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(tierProgressionDescriptionSection, "tierProgressionDescriptionSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1546660923);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tierProgressionDescriptionSection) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1546660923, i16, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.TierProgressionSection (TierProgressionSection.kt:41)");
            }
            if (tierProgressionDescriptionSection.getRewardsTierProgressionDescriptionSectionFragment().getOnRewardsTierTripElementsProgressionSection() != null) {
                interfaceC3048aMo12172C.mo12271u(-1192731705);
                m96385h(tierProgressionDescriptionSection.getRewardsTierProgressionDescriptionSectionFragment().getOnRewardsTierTripElementsProgressionSection().getRewardsTierTripElementsProgressionSectionFragment(), modifier, interfaceC3048aMo12172C, i16 & 112, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tierProgressionDescriptionSection.getRewardsTierProgressionDescriptionSectionFragment().getOnRewardsTierTripElementDescriptionSection() != null) {
                interfaceC3048aMo12172C.mo12271u(-1192262024);
                C25310c1.m75080A(tierProgressionDescriptionSection.getRewardsTierProgressionDescriptionSectionFragment().getOnRewardsTierTripElementDescriptionSection().getRewardsTierTripElementDescriptionSectionFragment(), modifier, interfaceC3048aMo12172C, i16 & 112, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1191979490);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ho2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32547d.m96384g(tierProgressionDescriptionSection, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m96384g(RewardsTripElementsSheetFragment.TierProgressionDescriptionSection tierProgressionDescriptionSection, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96383f(tierProgressionDescriptionSection, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m96385h(final p479oj.RewardsTierTripElementsProgressionSectionFragment r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            r0 = r23
            r1 = r26
            r2 = r27
            r3 = 2136458466(0x7f57c4e2, float:2.868063E38)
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
            goto Lb9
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
            java.lang.String r6 = "com.eg.shareduicomponents.rewardsactivity.tierprogression.composables.TierProgressionTable (TierProgressionSection.kt:66)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L65:
            java.lang.String r3 = "RewardsTierTableSectionCard"
            androidx.compose.ui.Modifier r3 = androidx.compose.p019ui.platform.C3519q2.m15206a(r10, r3)
            r4 = 5000(0x1388, float:7.006E-42)
            float r4 = (float) r4
            float r4 = p396l2.C42759h.m134762p(r4)
            r5 = 0
            r6 = 0
            r8 = 1
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.C2043r1.m7576k(r3, r6, r4, r8, r5)
            sb3.b r13 = sb3.EnumC68177b.f272713e
            sb3.c r16 = sb3.EnumC68178c.f272728e
            sb3.d r12 = new sb3.d
            ho2.d$a r3 = new ho2.d$a
            r3.<init>(r0)
            r4 = 54
            r6 = 753900435(0x2cef9b93, float:6.8100608E-12)
            v0.a r20 = p658v0.C76975c.m241308e(r6, r8, r3, r7, r4)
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
            if (r3 == 0) goto Lb8
            androidx.compose.runtime.C3049b.m12471R()
        Lb8:
            r6 = r10
        Lb9:
            n0.i2 r3 = r7.mo12181F()
            if (r3 == 0) goto Lc7
            ho2.b r4 = new ho2.b
            r4.<init>()
            r3.mo12535a(r4)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ho2.C32547d.m96385h(oj.f5, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m96386i(RewardsTierTripElementsProgressionSectionFragment rewardsTierTripElementsProgressionSectionFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96385h(rewardsTierTripElementsProgressionSectionFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
