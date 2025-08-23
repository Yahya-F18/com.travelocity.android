package c92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.EnumC43315f;
import l92.EnumC43316g;
import md3.AbstractC52073a;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechExperienceDialogTrigger;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p390ku.InsurtechDialog;
import p390ku.InsurtechResidencyModuleFragment;
import p390ku.UpfunnelInsurtechSpannableText;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p92.C59781c;
import q92.C62137j;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: InsurtechCompactResidency.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\r\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a{\u0010\u0015\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a=\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00192\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001f\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010!\u001a\u00020\f2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006&²\u0006\u000e\u0010$\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020#8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/o6;", "insurtechResidencyModuleFragment", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Lku/h1;", "insurtechDialog", "", "isRadioGroupLoading", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "", "g", "(Lku/o6;Lp92/c;Lku/h1;ZLjava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "dialogTriggerModifier", "isBigBatchEnabled", "clickStreamList", "Lnu/b0;", "insurtechExperienceDialogTrigger", "e", "(Lku/o6;Landroidx/compose/ui/Modifier;Lku/h1;Lp92/c;ZLjava/util/ArrayList;Ljava/util/ArrayList;Lnu/b0;Landroidx/compose/runtime/a;I)V", "Lge/p6;", "plaintext", "Lkotlin/Pair;", "n", "(Lku/o6;Lge/p6;Lnu/b0;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "headingModifier", "Lmd3/a;", "headingEGDSTextStyle", "l", "(Lge/p6;Landroidx/compose/ui/Modifier;Lmd3/a;Lku/o6;Landroidx/compose/runtime/a;I)V", "o", "(Ljava/util/ArrayList;Lku/h1;Lku/o6;)V", "Ll2/h;", "boxHeight", "boxWidth", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.p */
/* loaded from: classes19.dex */
public final class C7724p {
    /* renamed from: e */
    public static final void m31944e(final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, final Modifier modifier, final InsurtechDialog insurtechDialog, final C59781c c59781c, final boolean z14, final ArrayList<InsurtechClickstreamAnalyticsData> arrayList, final ArrayList<InsurtechClickstreamAnalyticsData> arrayList2, final InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C59781c c59781c2;
        ArrayList<InsurtechClickstreamAnalyticsData> arrayList3;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InsurtechResidencyModuleFragment.ToolTip toolTip;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2033133716);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechResidencyModuleFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechDialog) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            c59781c2 = c59781c;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59781c2) ? 2048 : 1024;
        } else {
            c59781c2 = c59781c;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(arrayList) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            arrayList3 = arrayList2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(arrayList3) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            arrayList3 = arrayList2;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechExperienceDialogTrigger) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2033133716, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ExperienceTrigger (InsurtechCompactResidency.kt:141)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "CheckoutCompactResidencyBottomSheet"), C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger2 = (insurtechResidencyModuleFragment == null || (toolTip = insurtechResidencyModuleFragment.getToolTip()) == null) ? null : toolTip.getInsurtechExperienceDialogTrigger();
            interfaceC3048aMo12172C.mo12271u(-1845006307);
            if (insurtechExperienceDialogTrigger2 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 57344;
            } else {
                EnumC81214a enumC81214a = EnumC81214a.f335355e;
                EnumC76865f enumC76865f = EnumC76865f.f311914f;
                EnumC43315f enumC43315f = z14 ? null : EnumC43315f.f173181d;
                EnumC43316g enumC43316g = z14 ? EnumC43316g.f173189e : EnumC43316g.f173188d;
                interfaceC3048aMo12172C.mo12271u(-1844985952);
                C20475j c20475j = new C20475j();
                int i17 = C20475j.f70343e;
                c20475j.m59707d(interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
                i16 = 57344;
                C62137j.m193553m(c59781c2, null, modifier, insurtechExperienceDialogTrigger2, insurtechDialog, enumC81214a, enumC76865f, null, enumC43315f, null, enumC43316g, null, c20475j, !z14, arrayList == null ? arrayList3 : arrayList, interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 1769472 | ((i15 << 3) & 896) | ((i15 << 6) & 57344), i17 << 6, 2690);
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1844979108);
            if (insurtechExperienceDialogTrigger == null) {
                interfaceC3048a3 = interfaceC3048a2;
            } else {
                interfaceC3048a3 = interfaceC3048a2;
                C62137j.m193553m(c59781c, null, companion, insurtechExperienceDialogTrigger, insurtechDialog, EnumC81214a.f335355e, EnumC76865f.f311914f, null, null, null, EnumC43316g.f173189e, null, null, false, arrayList == null ? arrayList2 : arrayList, interfaceC3048a3, ((i15 >> 9) & 14) | 1769856 | ((i15 << 6) & i16), 6, 15234);
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7724p.m31945f(insurtechResidencyModuleFragment, modifier, insurtechDialog, c59781c, z14, arrayList, arrayList2, insurtechExperienceDialogTrigger, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m31945f(InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, Modifier modifier, InsurtechDialog insurtechDialog, C59781c c59781c, boolean z14, ArrayList arrayList, ArrayList arrayList2, InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31944e(insurtechResidencyModuleFragment, modifier, insurtechDialog, c59781c, z14, arrayList, arrayList2, insurtechExperienceDialogTrigger, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019f  */
    /* JADX WARN: Type inference failed for: r2v35, types: [androidx.compose.ui.Modifier] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31946g(final p390ku.InsurtechResidencyModuleFragment r34, p92.C59781c r35, p390ku.InsurtechDialog r36, boolean r37, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1131
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7724p.m31946g(ku.o6, p92.c, ku.h1, boolean, java.util.ArrayList, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m31947h(InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, C59781c c59781c, InsurtechDialog insurtechDialog, boolean z14, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31946g(insurtechResidencyModuleFragment, c59781c, insurtechDialog, z14, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m31948i(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: j */
    public static final void m31949j(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: k */
    public static final Unit m31950k(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w boxCoordinates) {
        Intrinsics.checkNotNullParameter(boxCoordinates, "boxCoordinates");
        m31948i(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134845f(boxCoordinates.mo14052b())));
        m31949j(interfaceC53449i12, interfaceC42755d.mo6764w(C42769r.m134846g(boxCoordinates.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m31951l(final EgdsPlainText egdsPlainText, final Modifier modifier, final AbstractC52073a abstractC52073a, final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1871621817);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsPlainText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechResidencyModuleFragment) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1871621817, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyView (InsurtechCompactResidency.kt:208)");
            }
            interfaceC3048aMo12172C.mo12271u(126759698);
            if (egdsPlainText != null) {
                C18465v0.m46468a(egdsPlainText.getText(), abstractC52073a, C3519q2.m15206a(modifier, "CheckoutCompactHeading"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | ((i16 >> 3) & 112), 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String heading = insurtechResidencyModuleFragment != null ? insurtechResidencyModuleFragment.getHeading() : null;
            if (heading != null) {
                C18465v0.m46468a(heading, abstractC52073a, C3519q2.m15206a(modifier, "CheckoutCompactHeading"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | ((i16 >> 3) & 112), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7724p.m31952m(egdsPlainText, modifier, abstractC52073a, insurtechResidencyModuleFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m31952m(EgdsPlainText egdsPlainText, Modifier modifier, AbstractC52073a abstractC52073a, InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31951l(egdsPlainText, modifier, abstractC52073a, insurtechResidencyModuleFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Pair<InsurtechExperienceDialogTrigger, EgdsPlainText> m31953n(InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, EgdsPlainText egdsPlainText, InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InterfaceC3048a interfaceC3048a, int i14) {
        List<InsurtechResidencyModuleFragment.Content> listM132382a;
        List<UpfunnelInsurtechSpannableText.Content> listM132098a;
        interfaceC3048a.mo12271u(-1696036915);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1696036915, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.getDataForView (InsurtechCompactResidency.kt:184)");
        }
        if (insurtechResidencyModuleFragment != null && (listM132382a = insurtechResidencyModuleFragment.m132382a()) != null) {
            Iterator<T> it = listM132382a.iterator();
            while (it.hasNext()) {
                UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText = ((InsurtechResidencyModuleFragment.Content) it.next()).getInsurtechTextWrapperElement().getUpfunnelInsurtechSpannableText();
                if (upfunnelInsurtechSpannableText != null && (listM132098a = upfunnelInsurtechSpannableText.m132098a()) != null) {
                    for (UpfunnelInsurtechSpannableText.Content content : listM132098a) {
                        EgdsPlainText egdsPlainText2 = content.getEgdsPlainText();
                        if (egdsPlainText2 != null) {
                            egdsPlainText = egdsPlainText2;
                        }
                        InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger2 = content.getInsurtechExperienceDialogTrigger();
                        if (insurtechExperienceDialogTrigger2 != null) {
                            insurtechExperienceDialogTrigger = insurtechExperienceDialogTrigger2;
                        }
                    }
                }
            }
        }
        Pair<InsurtechExperienceDialogTrigger, EgdsPlainText> pair = new Pair<>(insurtechExperienceDialogTrigger, egdsPlainText);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: o */
    public static final void m31954o(ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InsurtechDialog insurtechDialog, InsurtechResidencyModuleFragment insurtechResidencyModuleFragment) {
        List<InsurtechResidencyModuleFragment.EgClickstreamAnalytic> listM132383b;
        if (!arrayList.isEmpty() || insurtechDialog == null || insurtechResidencyModuleFragment == null || (listM132383b = insurtechResidencyModuleFragment.m132383b()) == null) {
            return;
        }
        for (InsurtechResidencyModuleFragment.EgClickstreamAnalytic egClickstreamAnalytic : listM132383b) {
            if (Intrinsics.m123810e(egClickstreamAnalytic.getInsurtechClickstreamAnalyticsData().getReferenceId(), insurtechDialog.getDialogId()) && Intrinsics.m123810e(egClickstreamAnalytic.getInsurtechClickstreamAnalyticsData().getEventName(), "insurance_link.selected")) {
                arrayList.add(egClickstreamAnalytic.getInsurtechClickstreamAnalyticsData());
            }
        }
    }
}
