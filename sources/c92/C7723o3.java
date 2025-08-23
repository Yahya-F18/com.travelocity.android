package c92;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5595d0;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsBasicOption;
import java.util.List;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechBasicSelectButton;
import p390ku.InsurtechBasicSelectGroup;
import p390ku.InsurtechResidencySelectGroupTemplate;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import p658v0.C76975c;
import p92.C59781c;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: ResidencyBottomSheetView.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a1\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/b7;", "insurtechResidencySelectGroupTemplate", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Lkotlin/Function0;", "", "onClick", "j", "(Lku/b7;Lp92/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lku/b7$a;", "data", "", "Lku/p;", "actionList", "Ltz2/v;", "tracking", "e", "(Lku/b7$a;Ljava/util/List;Lp92/c;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;I)V", "", PillElement.JSON_PROPERTY_LABEL, "l", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "selectedIndexValue", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.o3 */
/* loaded from: classes19.dex */
public final class C7723o3 {

    /* compiled from: ResidencyBottomSheetView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.o3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f39641d;

        public a(String str) {
            this.f39641d = str;
        }

        /* renamed from: a */
        public final void m31939a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1600765421, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyActionListItem.<anonymous>.<anonymous> (ResidencyBottomSheetView.kt:144)");
            }
            C7723o3.m31936l(this.f39641d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m31939a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m31929e(final InsurtechResidencySelectGroupTemplate.Residency residency, final List<InsurtechActionFragment> list, final C59781c c59781c, final Function0<Unit> function0, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        Function0<Unit> function02;
        final InterfaceC53449i1 interfaceC53449i1;
        InsurtechBasicSelectButton.Item item;
        EgdsBasicOption egdsBasicOption;
        Boolean selected;
        InsurtechBasicSelectButton.Item item2;
        EgdsBasicOption egdsBasicOption2;
        List<InsurtechActionFragment> list2 = list;
        C59781c c59781c2 = c59781c;
        Object obj = interfaceC74590v;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(392966837);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(residency) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59781c2) ? 256 : 128;
        }
        int i16 = 2048;
        if ((i14 & 3072) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(obj) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i15;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(392966837, i17, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyActionListItem (ResidencyBottomSheetView.kt:95)");
            }
            interfaceC3048aMo12172C.mo12271u(-287627329);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            String str = null;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(-1, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InsurtechBasicSelectGroup insurtechBasicSelectGroup = residency.getInsurtechBasicSelectGroup();
            List<InsurtechBasicSelectGroup.OptionResidency> listM132042b = insurtechBasicSelectGroup != null ? insurtechBasicSelectGroup.m132042b() : null;
            if (listM132042b != null) {
                final int i18 = 0;
                for (Object obj2 : listM132042b) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    InsurtechBasicSelectGroup.OptionResidency optionResidency = (InsurtechBasicSelectGroup.OptionResidency) obj2;
                    InsurtechBasicSelectButton insurtechBasicSelectButton = optionResidency.getInsurtechBasicSelectButton();
                    String label = (insurtechBasicSelectButton == null || (item2 = insurtechBasicSelectButton.getItem()) == null || (egdsBasicOption2 = item2.getEgdsBasicOption()) == null) ? str : egdsBasicOption2.getLabel();
                    if (c59781c2 != null) {
                        if (c59781c2.getActionData() == null) {
                            InsurtechBasicSelectButton insurtechBasicSelectButton2 = optionResidency.getInsurtechBasicSelectButton();
                            if (insurtechBasicSelectButton2 != null && (item = insurtechBasicSelectButton2.getItem()) != null && (egdsBasicOption = item.getEgdsBasicOption()) != null && (selected = egdsBasicOption.getSelected()) != null && selected.booleanValue()) {
                                m31933i(interfaceC53449i12, i18);
                            }
                        } else {
                            m31933i(interfaceC53449i12, CollectionsKt.m123369z0(list2, c59781c2.getActionData()));
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(m31932h(interfaceC53449i12) == i18);
                    interfaceC3048aMo12172C.mo12271u(1435658096);
                    boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i18) | interfaceC3048aMo12172C.mo12203Q(c59781c2) | ((i17 & 7168) == i16) | interfaceC3048aMo12172C.mo12203Q(list2) | interfaceC3048aMo12172C.mo12203Q(obj);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12283y || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        interfaceC53449i1 = interfaceC53449i12;
                        final List<InsurtechActionFragment> list3 = list2;
                        final C59781c c59781c3 = c59781c2;
                        final Function0<Unit> function03 = function02;
                        Function0 function04 = new Function0() { // from class: c92.k3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C7723o3.m31930f(i18, c59781c3, function03, list3, interfaceC53449i1, interfaceC74590v);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(function04);
                        objMo12199O2 = function04;
                    } else {
                        interfaceC53449i1 = interfaceC53449i12;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18429g.m45916c(null, boolValueOf, false, false, false, (Function0) objMo12199O2, C76975c.m241308e(1600765421, true, new a(label), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 29);
                    c59781c2 = c59781c;
                    function02 = function0;
                    i16 = i16;
                    i17 = i17;
                    str = null;
                    interfaceC53449i12 = interfaceC53449i1;
                    i18 = i19;
                    list2 = list;
                    obj = interfaceC74590v;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.l3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C7723o3.m31931g(residency, list, c59781c, function0, interfaceC74590v, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m31930f(int i14, C59781c c59781c, Function0 function0, List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        InterfaceC5595d0 interfaceC5595d0M186899q3;
        UpfunnelInsurtechSetResidencyAction.Analytics analytics;
        if (i14 != m31932h(interfaceC53449i1)) {
            m31933i(interfaceC53449i1, i14);
            if (c59781c != null) {
                c59781c.m186896L3(i14);
            }
            function0.invoke();
            UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = ((InsurtechActionFragment) list.get(i14)).getUpfunnelInsurtechSetResidencyAction();
            if (upfunnelInsurtechSetResidencyAction != null && (analytics = upfunnelInsurtechSetResidencyAction.getAnalytics()) != null) {
                C68042r.m213549l(interfaceC74590v, analytics.getClientSideAnalytics());
            }
            if (c59781c != null && (interfaceC5595d0M186899q3 = c59781c.m186899q3()) != null) {
                interfaceC5595d0M186899q3.mo25601h(list.get(i14));
            }
            if (c59781c != null) {
                c59781c.m186889E3((InsurtechActionFragment) list.get(i14));
            }
            if (c59781c != null) {
                c59781c.m186895K3(true);
            }
        } else {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m31931g(InsurtechResidencySelectGroupTemplate.Residency residency, List list, C59781c c59781c, Function0 function0, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31929e(residency, list, c59781c, function0, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final int m31932h(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: i */
    public static final void m31933i(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0251  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31934j(@org.jetbrains.annotations.NotNull final p390ku.InsurtechResidencySelectGroupTemplate r22, p92.C59781c r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7723o3.m31934j(ku.b7, p92.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m31935k(InsurtechResidencySelectGroupTemplate insurtechResidencySelectGroupTemplate, C59781c c59781c, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31934j(insurtechResidencySelectGroupTemplate, c59781c, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m31936l(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1408052914);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1408052914, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.SelectionItem (ResidencyBottomSheetView.kt:150)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "ResidencyBottomSheetViewSelection");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1066952955);
            if (str == null) {
                str2 = str;
            } else {
                str2 = str;
                C18465v0.m46468a(str2, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.m3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7723o3.m31937m(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m31937m(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31936l(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
