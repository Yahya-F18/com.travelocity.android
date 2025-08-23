package y82;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechExperinceDialogTriggerAction;
import p390ku.InsurtechNavigateNextViewAction;
import p390ku.InsurtechPrimaryButtonFragment;
import p390ku.InsurtechUpdateOfferAction;
import p390ku.InsurtechUpdateProductSelectionAction;
import s72.C68042r;
import t21.InsuranceLinkSelected;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;

/* compiled from: InsurtechButton.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aX\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aj\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lku/y0;", "insurtechButtonFragment", "Landroidx/compose/ui/Modifier;", "modifier", "", "isButtonEnabled", "isLarge", "Lkotlin/Function1;", "Lku/p;", "Lkotlin/ParameterName;", "name", "insurtechActionFragment", "", "onInsurtechButtonClicked", "g", "(Lku/y0;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lxb3/k;", "buttonType", "", PillElement.JSON_PROPERTY_LABEL, "Ltz2/v;", "tracking", "d", "(Lxb3/k;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lku/p;Ltz2/v;Lku/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "i", "(Lku/p;Ltz2/v;Lku/y0;)V", "k", "(Lku/p;Lku/y0;Ltz2/v;)V", "Lku/k2;", "it", "j", "(Lku/k2;Ltz2/v;)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.u */
/* loaded from: classes19.dex */
public final class C85068u {
    /* renamed from: d */
    public static final void m267481d(final AbstractC82441k abstractC82441k, final String str, final boolean z14, final Modifier modifier, final InsurtechActionFragment insurtechActionFragment, final InterfaceC74590v interfaceC74590v, final InsurtechButtonFragment insurtechButtonFragment, final Function1<? super InsurtechActionFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        AbstractC82441k abstractC82441k2;
        int i15;
        String str2;
        boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-195409416);
        if ((i14 & 6) == 0) {
            abstractC82441k2 = abstractC82441k;
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC82441k2) ? 4 : 2) | i14;
        } else {
            abstractC82441k2 = abstractC82441k;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i14 & 384) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        } else {
            z15 = z14;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechActionFragment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechButtonFragment) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-195409416, i15, -1, "com.eg.shareduicomponents.insurtech.attach.Button (InsurtechButton.kt:94)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(abstractC82441k2, null, str2, false, z15, false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(966096942);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(insurtechActionFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(insurtechButtonFragment) | ((29360128 & i15) == 8388608);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: y82.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85068u.m267482e(insurtechActionFragment, interfaceC74590v, insurtechButtonFragment, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifier, null, interfaceC3048aMo12172C, (i15 >> 3) & 896, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85068u.m267483f(abstractC82441k, str, z14, modifier, insurtechActionFragment, interfaceC74590v, insurtechButtonFragment, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m267482e(InsurtechActionFragment insurtechActionFragment, InterfaceC74590v interfaceC74590v, InsurtechButtonFragment insurtechButtonFragment, Function1 function1) {
        m267486i(insurtechActionFragment, interfaceC74590v, insurtechButtonFragment);
        function1.invoke(insurtechActionFragment);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m267483f(AbstractC82441k abstractC82441k, String str, boolean z14, Modifier modifier, InsurtechActionFragment insurtechActionFragment, InterfaceC74590v interfaceC74590v, InsurtechButtonFragment insurtechButtonFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267481d(abstractC82441k, str, z14, modifier, insurtechActionFragment, interfaceC74590v, insurtechButtonFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267484g(@org.jetbrains.annotations.NotNull final p390ku.InsurtechButtonFragment r14, androidx.compose.p019ui.Modifier r15, boolean r16, boolean r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p390ku.InsurtechActionFragment, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C85068u.m267484g(ku.y0, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m267485h(InsurtechButtonFragment insurtechButtonFragment, Modifier modifier, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267484g(insurtechButtonFragment, modifier, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m267486i(InsurtechActionFragment insurtechActionFragment, InterfaceC74590v interfaceC74590v, InsurtechButtonFragment insurtechButtonFragment) {
        InsurtechUpdateProductSelectionAction.Analytics analytics;
        InsurtechExperinceDialogTriggerAction insurtechExperinceDialogTriggerAction = insurtechActionFragment.getInsurtechExperinceDialogTriggerAction();
        if (insurtechExperinceDialogTriggerAction != null) {
            InsurtechExperinceDialogTriggerAction.Analytics analytics2 = insurtechExperinceDialogTriggerAction.getAnalytics();
            if (analytics2 != null) {
                C68042r.m213549l(interfaceC74590v, analytics2.getClientSideAnalytics());
            }
            m267487j(insurtechExperinceDialogTriggerAction, interfaceC74590v);
        }
        InsurtechNavigateNextViewAction insurtechNavigateNextViewAction = insurtechActionFragment.getInsurtechNavigateNextViewAction();
        if (insurtechNavigateNextViewAction != null) {
            InsurtechNavigateNextViewAction.Analytics analytics3 = insurtechNavigateNextViewAction.getAnalytics();
            if (analytics3 != null) {
                C68042r.m213549l(interfaceC74590v, analytics3.getClientSideAnalytics());
            }
            List<InsurtechNavigateNextViewAction.EgClickStreamAnalytic> listM131737c = insurtechNavigateNextViewAction.m131737c();
            if (listM131737c != null && !listM131737c.isEmpty()) {
                Iterator<T> it = listM131737c.iterator();
                while (it.hasNext()) {
                    Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(((InsurtechNavigateNextViewAction.EgClickStreamAnalytic) it.next()).getInsurtechClickstreamAnalyticsData(), "Booking Form");
                    InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
                    String strM122968b = pairM136617a.m122968b();
                    if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                        interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
                    }
                }
            }
        }
        InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction = insurtechActionFragment.getInsurtechUpdateProductSelectionAction();
        if (insurtechUpdateProductSelectionAction != null && (analytics = insurtechUpdateProductSelectionAction.getAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, analytics.getClientSideAnalytics());
        }
        m267488k(insurtechActionFragment, insurtechButtonFragment, interfaceC74590v);
    }

    /* renamed from: j */
    public static final void m267487j(InsurtechExperinceDialogTriggerAction insurtechExperinceDialogTriggerAction, InterfaceC74590v interfaceC74590v) {
        List<InsurtechExperinceDialogTriggerAction.EgClickStreamAnalytic> listM132231d = insurtechExperinceDialogTriggerAction.m132231d();
        if (listM132231d == null || listM132231d.isEmpty()) {
            return;
        }
        Iterator<T> it = listM132231d.iterator();
        while (it.hasNext()) {
            Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(((InsurtechExperinceDialogTriggerAction.EgClickStreamAnalytic) it.next()).getInsurtechClickstreamAnalyticsData(), "Booking Form");
            InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
            String strM122968b = pairM136617a.m122968b();
            if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
            }
        }
    }

    /* renamed from: k */
    public static final void m267488k(InsurtechActionFragment insurtechActionFragment, InsurtechButtonFragment insurtechButtonFragment, InterfaceC74590v interfaceC74590v) {
        InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment;
        List<InsurtechUpdateOfferAction.EgClickStreamAnalytic> listM132253b;
        InsurtechUpdateOfferAction insurtechUpdateOfferAction = insurtechActionFragment.getInsurtechUpdateOfferAction();
        if (insurtechUpdateOfferAction == null || (insurtechPrimaryButtonFragment = insurtechButtonFragment.getInsurtechPrimaryButtonFragment()) == null || (listM132253b = insurtechUpdateOfferAction.m132253b()) == null || listM132253b.isEmpty()) {
            return;
        }
        for (InsurtechUpdateOfferAction.EgClickStreamAnalytic egClickStreamAnalytic : listM132253b) {
            if (Intrinsics.m123810e(insurtechPrimaryButtonFragment.getButton().getUiPrimaryButtonFragment().getEgdsElementId(), egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getReferenceId())) {
                Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData(), "Booking Form");
                InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
                String strM122968b = pairM136617a.m122968b();
                if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                    interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
                }
            }
        }
    }
}
