package rx1;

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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBasicLocalizedText;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerStepInputFragment;
import s72.C68042r;
import sb3.Option;
import tz2.InterfaceC74590v;

/* compiled from: DealsTravelChildrenStepInput.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\u001aS\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a[\u0010\u0018\u001a\u00020\n2\u001a\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f`\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000ej\b\u0012\u0004\u0012\u00020\u0012`\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0085\u0001\u0010\u001e\u001a\u00020\n2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000ej\b\u0012\u0004\u0012\u00020\u0012`\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u001a\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f`\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u001b\u001a\u00020\u00002\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u000ej\b\u0012\u0004\u0012\u00020\u001c`\u0010H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010!\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00042\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00142\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0014H\u0000¢\u0006\u0004\b!\u0010\"\u001a3\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0014H\u0002¢\u0006\u0004\b#\u0010$\u001a1\u0010%\u001a\u00020\n2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lq10/d0;", "children", "Landroidx/compose/ui/Modifier;", "modifier", "", "minChildrenLimit", "maxChildrenLimit", "", "incrementEnabledUntilMax", "Lkotlin/Function1;", "", "onChildrenChange", "h", "(Lq10/d0;Landroidx/compose/ui/Modifier;IIZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ljava/util/ArrayList;", "Lsb3/t;", "Lkotlin/collections/ArrayList;", "selectedAges", "Lq10/d0$b;", "ageTemplate", "", "Lq10/d0$a;", "childrenAgesList", "ages", "m", "(Ljava/util/ArrayList;Lq10/d0$b;Ljava/util/List;Ljava/util/ArrayList;)V", UrlParamsAndKeys.optionsParam, "eGDSTravelerChildrenFragment", "", "selectedAgesError", "e", "(Ljava/util/ArrayList;Ljava/util/List;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lq10/d0;Ljava/util/ArrayList;Landroidx/compose/runtime/a;I)V", "value", "k", "(Lq10/d0;ILjava/util/List;Ljava/util/List;)Lq10/d0;", "l", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "n", "(Ljava/util/ArrayList;Lq10/d0$b;)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rx1.h */
/* loaded from: classes18.dex */
public final class C66723h {
    /* renamed from: e */
    public static final void m209347e(final ArrayList<EGDSTravelerChildrenFragment.AgeTemplate> arrayList, final List<Option> list, final ArrayList<Option> arrayList2, final Function1<? super EGDSTravelerChildrenFragment, Unit> function1, final EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, final ArrayList<String> arrayList3, InterfaceC3048a interfaceC3048a, final int i14) {
        final Function1<? super EGDSTravelerChildrenFragment, Unit> function12;
        final EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment2;
        Object obj;
        Modifier.Companion companion;
        EGDSTravelerChildAgeSelectFragment.LabelTemplate labelTemplate;
        EgdsBasicLocalizedText egdsBasicLocalizedText;
        String template;
        final ArrayList<Option> arrayList4 = arrayList2;
        final ArrayList<String> arrayList5 = arrayList3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2023572500);
        int i15 = 2;
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(arrayList) ? 4 : 2) | i14 : i14;
        List<Option> list2 = list;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(arrayList4) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function12 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i14 & 24576) == 0) {
            eGDSTravelerChildrenFragment2 = eGDSTravelerChildrenFragment;
            i16 |= interfaceC3048aMo12172C.mo12268t(eGDSTravelerChildrenFragment2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            eGDSTravelerChildrenFragment2 = eGDSTravelerChildrenFragment;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(arrayList5) ? 131072 : 65536;
        }
        int i17 = i16;
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2023572500, i17, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.traveler.stepInput.ChildAgeGrid (DealsTravelChildrenStepInput.kt:160)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            interfaceC3048aMo12172C.mo12271u(-1044313598);
            final int i18 = 0;
            for (Object obj2 : arrayList) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    C41063f.m123537x();
                }
                EGDSTravelerChildrenFragment.AgeTemplate ageTemplate = (EGDSTravelerChildrenFragment.AgeTemplate) obj2;
                interfaceC3048aMo12172C.mo12271u(-906841209);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion4.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, i15, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ageTemplate.getEGDSTravelerChildAgeSelectFragment();
                String strM130407J = (eGDSTravelerChildAgeSelectFragment == null || (labelTemplate = eGDSTravelerChildAgeSelectFragment.getLabelTemplate()) == null || (egdsBasicLocalizedText = labelTemplate.getEgdsBasicLocalizedText()) == null || (template = egdsBasicLocalizedText.getTemplate()) == null) ? "" : StringsKt.m130301U(template, "{childNumber}", false, i15, null) ? C41405k.m130407J(template, "${childNumber}", String.valueOf(i19), false, 4, null) : C41405k.m130407J(template, "${infantNumber}", String.valueOf(i19), false, 4, null);
                Option option = arrayList4.get(i18);
                Option option2 = Intrinsics.m123810e(option != null ? option.getLabel() : null, "-1") ? null : arrayList4.get(i18);
                String str = arrayList5.get(i18);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                String str2 = str;
                Modifier.Companion companion5 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion5, "DealsTravelerChildrenSelectInput");
                interfaceC3048aMo12172C.mo12271u(-906816231);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(arrayList4) | interfaceC3048aMo12172C.mo12283y(i18) | interfaceC3048aMo12172C.mo12203Q(arrayList5) | ((i17 & 7168) == 2048) | ((i17 & 57344) == 16384);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                    companion = companion5;
                    obj = new Function1() { // from class: rx1.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return C66723h.m209348f(arrayList4, i18, arrayList5, function12, eGDSTravelerChildrenFragment2, (Option) obj3);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(obj);
                } else {
                    obj = objMo12199O2;
                    companion = companion5;
                }
                interfaceC3048aMo12172C.mo12262r();
                int i24 = i17;
                C75354a.m236218b(list2, option2, (Function1) obj, interfaceC53449i1, modifierM15206a, null, strM130407J, null, null, true, str2, false, false, null, interfaceC3048aMo12172C, ((i17 >> 3) & 14) | 805334016, 0, 14752);
                interfaceC3048aMo12172C.mo12271u(-1044266953);
                if (i18 != C41063f.m123529p(arrayList)) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                list2 = list;
                function12 = function1;
                eGDSTravelerChildrenFragment2 = eGDSTravelerChildrenFragment;
                i17 = i24;
                i15 = 2;
                i18 = i19;
                arrayList4 = arrayList2;
                arrayList5 = arrayList3;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rx1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C66723h.m209349g(arrayList, list, arrayList2, function1, eGDSTravelerChildrenFragment, arrayList3, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m209348f(ArrayList arrayList, int i14, ArrayList arrayList2, Function1 function1, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        arrayList.set(i14, option);
        arrayList2.set(i14, "");
        function1.invoke(m209353k(eGDSTravelerChildrenFragment, arrayList.size(), arrayList2, arrayList));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m209349g(ArrayList arrayList, List list, ArrayList arrayList2, Function1 function1, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, ArrayList arrayList3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m209347e(arrayList, list, arrayList2, function1, eGDSTravelerChildrenFragment, arrayList3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0105  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209350h(@org.jetbrains.annotations.NotNull final q10.EGDSTravelerChildrenFragment r35, androidx.compose.p019ui.Modifier r36, int r37, int r38, boolean r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super q10.EGDSTravelerChildrenFragment, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rx1.C66723h.m209350h(q10.d0, androidx.compose.ui.Modifier, int, int, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m209351i(Ref.IntRef intRef, InterfaceC74590v interfaceC74590v, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, ArrayList arrayList, EGDSTravelerChildrenFragment.AgeTemplate ageTemplate, ArrayList arrayList2, ArrayList arrayList3, Function1 function1, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, int i14, int i15) {
        if (intRef.f160326d == i15) {
            return Unit.f159932a;
        }
        intRef.f160326d = i15;
        if (i15 > i14) {
            C68042r.m213549l(interfaceC74590v, eGDSTravelerStepInputFragment.getIncreaseAnalytics().getClientSideAnalytics());
            arrayList.add(new Option("-1", "default"));
            arrayList3.add(ageTemplate);
            arrayList2.add("");
        } else {
            C68042r.m213549l(interfaceC74590v, eGDSTravelerStepInputFragment.getDecreaseAnalytics().getClientSideAnalytics());
            C41068k.m123554O(arrayList3);
            C41068k.m123554O(arrayList);
            C41068k.m123554O(arrayList2);
        }
        function1.invoke(m209353k(eGDSTravelerChildrenFragment, i15, arrayList2, arrayList));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m209352j(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, Modifier modifier, int i14, int i15, boolean z14, Function1 function1, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m209350h(eGDSTravelerChildrenFragment, modifier, i14, i15, z14, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: k */
    public static final EGDSTravelerChildrenFragment m209353k(@NotNull EGDSTravelerChildrenFragment children, int i14, @NotNull List<String> selectedAgesError, @NotNull List<Option> selectedAges) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(selectedAgesError, "selectedAgesError");
        Intrinsics.checkNotNullParameter(selectedAges, "selectedAges");
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = children.getCount().getEGDSTravelerStepInputFragment();
        List<EGDSTravelerChildrenFragment.Age> listM209354l = m209354l(selectedAges, selectedAgesError);
        String decreaseText = eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getDecreaseText() : null;
        String increaseText = eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getIncreaseText() : null;
        String key = eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getKey() : null;
        String label = eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getLabel() : null;
        Intrinsics.m123812g(label);
        return new EGDSTravelerChildrenFragment(children.getAgeTemplate(), listM209354l, new EGDSTravelerChildrenFragment.Count("", new EGDSTravelerStepInputFragment(eGDSTravelerStepInputFragment.getDecreaseAnalytics(), decreaseText, eGDSTravelerStepInputFragment.getDecreaseTextTemplate(), eGDSTravelerStepInputFragment.getEgdsElementId(), eGDSTravelerStepInputFragment.getIncreaseAnalytics(), increaseText, eGDSTravelerStepInputFragment.getIncreaseTextTemplate(), key, label, eGDSTravelerStepInputFragment.getMax(), eGDSTravelerStepInputFragment.getMin(), eGDSTravelerStepInputFragment.getStep(), eGDSTravelerStepInputFragment.getSubLabel(), i14)));
    }

    /* renamed from: l */
    public static final List<EGDSTravelerChildrenFragment.Age> m209354l(List<Option> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Option option = (Option) obj;
            if (option != null) {
                arrayList.add(new EGDSTravelerChildrenFragment.Age("", new EGDSTravelerChildAgeSelectFragment(false, list2.get(i14), "", C41063f.m123521h(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment(option.getLabel(), Boolean.TRUE, option.getIdentifier(), null))), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", null))));
            }
            i14 = i15;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209355m(java.util.ArrayList<sb3.Option> r4, q10.EGDSTravelerChildrenFragment.AgeTemplate r5, java.util.List<q10.EGDSTravelerChildrenFragment.Age> r6, java.util.ArrayList<q10.EGDSTravelerChildrenFragment.AgeTemplate> r7) {
        /*
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L6:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r6.next()
            q10.d0$a r0 = (q10.EGDSTravelerChildrenFragment.Age) r0
            q10.z r0 = r0.getEGDSTravelerChildAgeSelectFragment()
            if (r0 == 0) goto L5f
            java.util.List r0 = r0.m192924e()
            if (r0 == 0) goto L5f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L24:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L46
            java.lang.Object r1 = r0.next()
            r2 = r1
            q10.z$b r2 = (q10.EGDSTravelerChildAgeSelectFragment.Option) r2
            q10.f r2 = r2.getEGDSBasicOptionFragment()
            if (r2 == 0) goto L42
            java.lang.Boolean r2 = r2.getSelected()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
            goto L43
        L42:
            r2 = 0
        L43:
            if (r2 == 0) goto L24
            goto L47
        L46:
            r1 = 0
        L47:
            q10.z$b r1 = (q10.EGDSTravelerChildAgeSelectFragment.Option) r1
            if (r1 == 0) goto L5f
            q10.f r0 = r1.getEGDSBasicOptionFragment()
            if (r0 == 0) goto L5f
            sb3.t r1 = new sb3.t
            java.lang.String r2 = r0.getLabel()
            java.lang.String r0 = r0.getValue()
            r1.<init>(r2, r0)
            goto L68
        L5f:
            sb3.t r1 = new sb3.t
            java.lang.String r0 = "-1"
            java.lang.String r2 = "default"
            r1.<init>(r0, r2)
        L68:
            r4.add(r1)
            if (r5 == 0) goto L6
            r7.add(r5)
            goto L6
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rx1.C66723h.m209355m(java.util.ArrayList, q10.d0$b, java.util.List, java.util.ArrayList):void");
    }

    /* renamed from: n */
    public static final void m209356n(ArrayList<Option> arrayList, EGDSTravelerChildrenFragment.AgeTemplate ageTemplate) {
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        if (!arrayList.isEmpty() || ageTemplate == null || (eGDSTravelerChildAgeSelectFragment = ageTemplate.getEGDSTravelerChildAgeSelectFragment()) == null || (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) == null) {
            return;
        }
        for (EGDSTravelerChildAgeSelectFragment.Option option : listM192924e) {
            EGDSBasicOptionFragment eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment();
            String label = eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getLabel() : null;
            EGDSBasicOptionFragment eGDSBasicOptionFragment2 = option.getEGDSBasicOptionFragment();
            String[] strArr = {label, eGDSBasicOptionFragment2 != null ? eGDSBasicOptionFragment2.getValue() : null};
            int i14 = 0;
            while (true) {
                if (i14 >= 2) {
                    List listM123231T = ArraysKt___ArraysKt.m123231T(strArr);
                    arrayList.add(new Option((String) listM123231T.get(0), (String) listM123231T.get(1)));
                    break;
                } else if (strArr[i14] != null) {
                    i14++;
                }
            }
        }
    }
}
