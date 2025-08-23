package ln1;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import ge.EgdsBulletedList;
import ge.EgdsNestedLevelOneList;
import ge.EgdsNestedLevelOneStandardListItem;
import ge.EgdsOrderedList;
import ge.EgdsTextStandardListItem;
import ge.EgdsUnorderedList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37237i0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p180dh.ImportantInfoCollapsibleFullSheetContentFragment;
import p396l2.C42773v;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import za3.C87006f;

/* compiled from: LegalCollapsibleModuleFullSheet.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onCancelButtonClick", "Ldh/g;", "importantInfoCollapsibleFullSheetContent", "q", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ldh/g;Landroidx/compose/runtime/a;II)V", "Ldh/g$a;", "u", "(Landroidx/compose/ui/Modifier;Ldh/g$a;Landroidx/compose/runtime/a;II)V", "o", "(Ldh/g$a;Landroidx/compose/runtime/a;I)V", "", "html", "j", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ln1.f0 */
/* loaded from: classes18.dex */
public final class C44403f0 {

    /* compiled from: LegalCollapsibleModuleFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ln1.f0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f178229d;

        /* renamed from: e */
        public final /* synthetic */ ImportantInfoCollapsibleFullSheetContentFragment f178230e;

        public a(Modifier modifier, ImportantInfoCollapsibleFullSheetContentFragment importantInfoCollapsibleFullSheetContentFragment) {
            this.f178229d = modifier;
            this.f178230e = importantInfoCollapsibleFullSheetContentFragment;
        }

        /* renamed from: a */
        public final void m139808a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1682334553, i14, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleModuleFullSheet.<anonymous> (LegalCollapsibleModuleFullSheet.kt:48)");
            }
            C44403f0.m139805u(this.f178229d, this.f178230e.getContent(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m139808a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m139794j(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(983578299);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(983578299, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.HtmlContentSection (LegalCollapsibleModuleFullSheet.kt:122)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            final SpannableStringBuilder spannableStringBuilderM111390b = C37237i0.m111390b(str, resources);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "LegalCollapsibleModuleFullSheetContent");
            interfaceC3048aMo12172C.mo12271u(-1383239462);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(spannableStringBuilderM111390b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ln1.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44403f0.m139795k(spannableStringBuilderM111390b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            String string = context.getString(C9031R.string.bulleted_icon);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int i16 = AbstractC52073a.c.f208127f;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(string, cVar, null, 0, 0, null, interfaceC3048a2, i16 << 3, 60);
            final float fM134866h = C42773v.m134866h(new AbstractC52073a.c(null, null, 0, null, 15, null).mo163777b(interfaceC3048a2, i16));
            Modifier modifierM7352o = C1998d1.m7352o(companion, C18518c.f60317a.m48136D5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048a2.mo12271u(-1331984096);
            boolean zMo12277w = interfaceC3048a2.mo12277w(fM134866h);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12277w || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ln1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44403f0.m139796l(fM134866h, (Context) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1331963677);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(spannableStringBuilderM111390b);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ln1.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44403f0.m139797m(spannableStringBuilderM111390b, (EGDSTextView) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C3593e.m15452a(function1, modifierM7352o, (Function1) objMo12199O3, interfaceC3048a2, 0, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44403f0.m139798n(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m139795k(SpannableStringBuilder spannableStringBuilder, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, spannableStringBuilder.toString());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final EGDSTextView m139796l(float f14, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EGDSTextView eGDSTextView = new EGDSTextView(context, null, 0, 6, null);
        eGDSTextView.setTextSize(f14);
        eGDSTextView.setTextColor(eGDSTextView.getResources().getColor(new AbstractC52073a.c(null, null, 0, null, 15, null).getTheme().getColor(), context.getTheme()));
        eGDSTextView.setTypefaceByWeight(new AbstractC52073a.c(null, null, 0, null, 15, null).getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String().m31074s());
        eGDSTextView.setLineHeight((int) eGDSTextView.getResources().getDimension(C18515R.dimen.font__line_height__300__spacious));
        return eGDSTextView;
    }

    /* renamed from: m */
    public static final Unit m139797m(SpannableStringBuilder spannableStringBuilder, EGDSTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(spannableStringBuilder);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m139798n(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139794j(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m139799o(@NotNull final ImportantInfoCollapsibleFullSheetContentFragment.Content importantInfoCollapsibleFullSheetContent, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList arrayList;
        List<EgdsUnorderedList.ListItem> listM88383c;
        List<EgdsOrderedList.ListItem> listM87297a;
        EgdsNestedLevelOneList egdsNestedLevelOneList;
        List<EgdsBulletedList.ListItem> listM87755d;
        Intrinsics.checkNotNullParameter(importantInfoCollapsibleFullSheetContent, "importantInfoCollapsibleFullSheetContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-403187176);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(importantInfoCollapsibleFullSheetContent) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-403187176, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.ImportantInfoList (LegalCollapsibleModuleFullSheet.kt:85)");
            }
            EgdsBulletedList egdsBulletedList = importantInfoCollapsibleFullSheetContent.getEgdsBulletedList();
            if (egdsBulletedList == null || (listM87755d = egdsBulletedList.m87755d()) == null) {
                EgdsOrderedList egdsOrderedList = importantInfoCollapsibleFullSheetContent.getEgdsOrderedList();
                if (egdsOrderedList == null || (listM87297a = egdsOrderedList.m87297a()) == null) {
                    EgdsUnorderedList egdsUnorderedList = importantInfoCollapsibleFullSheetContent.getEgdsUnorderedList();
                    if (egdsUnorderedList == null || (listM88383c = egdsUnorderedList.m88383c()) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        Iterator<T> it = listM88383c.iterator();
                        while (it.hasNext()) {
                            EgdsTextStandardListItem egdsTextStandardListItem = ((EgdsUnorderedList.ListItem) it.next()).getEgdsTextStandardListItem();
                            if (egdsTextStandardListItem != null) {
                                arrayList.add(egdsTextStandardListItem);
                            }
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                    Iterator<T> it4 = listM87297a.iterator();
                    while (it4.hasNext()) {
                        EgdsTextStandardListItem egdsTextStandardListItem2 = ((EgdsOrderedList.ListItem) it4.next()).getEgdsTextStandardListItem();
                        if (egdsTextStandardListItem2 != null) {
                            arrayList.add(egdsTextStandardListItem2);
                        }
                    }
                }
            } else {
                arrayList = new ArrayList();
                Iterator<T> it5 = listM87755d.iterator();
                while (it5.hasNext()) {
                    EgdsTextStandardListItem egdsTextStandardListItem3 = ((EgdsBulletedList.ListItem) it5.next()).getEgdsTextStandardListItem();
                    if (egdsTextStandardListItem3 != null) {
                        arrayList.add(egdsTextStandardListItem3);
                    }
                }
            }
            if (arrayList != null) {
                Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), false, null, 3, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(-2120314793);
                int i16 = 0;
                for (Object obj : arrayList) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    EgdsTextStandardListItem egdsTextStandardListItem4 = (EgdsTextStandardListItem) obj;
                    interfaceC3048aMo12172C.mo12271u(-2120311924);
                    interfaceC3048aMo12172C.mo12271u(-2120311334);
                    if (i16 > 0) {
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48165H2(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m139794j(egdsTextStandardListItem4.getText(), interfaceC3048aMo12172C, 0);
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    EgdsTextStandardListItem.NestedLevelOneList nestedLevelOneList = egdsTextStandardListItem4.getNestedLevelOneList();
                    List<EgdsNestedLevelOneList.Item> listM88136a = (nestedLevelOneList == null || (egdsNestedLevelOneList = nestedLevelOneList.getEgdsNestedLevelOneList()) == null) ? null : egdsNestedLevelOneList.m88136a();
                    interfaceC3048aMo12172C.mo12271u(244460932);
                    if (listM88136a != null) {
                        Iterator<T> it6 = listM88136a.iterator();
                        while (it6.hasNext()) {
                            EgdsNestedLevelOneStandardListItem egdsNestedLevelOneStandardListItem = ((EgdsNestedLevelOneList.Item) it6.next()).getEgdsNestedLevelOneStandardListItem();
                            interfaceC3048aMo12172C.mo12271u(244463293);
                            if (egdsNestedLevelOneStandardListItem != null) {
                                m139794j(egdsNestedLevelOneStandardListItem.getText(), interfaceC3048aMo12172C, 0);
                                Unit unit = Unit.f159932a;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                        }
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit3 = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i17;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                Unit unit4 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C44403f0.m139800p(importantInfoCollapsibleFullSheetContent, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m139800p(ImportantInfoCollapsibleFullSheetContentFragment.Content content, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139799o(content, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m139801q(Modifier modifier, @NotNull final Function0<Unit> onCancelButtonClick, @NotNull final ImportantInfoCollapsibleFullSheetContentFragment importantInfoCollapsibleFullSheetContent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(onCancelButtonClick, "onCancelButtonClick");
        Intrinsics.checkNotNullParameter(importantInfoCollapsibleFullSheetContent, "importantInfoCollapsibleFullSheetContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-279151616);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCancelButtonClick) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(importantInfoCollapsibleFullSheetContent) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-279151616, i16, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleModuleFullSheet (LegalCollapsibleModuleFullSheet.kt:36)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(modifier3, 0.0f, 1, null), "LegalCollapsibleModuleFullSheet");
            String toolbarTitle = importantInfoCollapsibleFullSheetContent.getToolbarTitle();
            String strM223057b = C71330i.m223057b(C9031R.string.sheet_close_button_content_desc, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-319934792);
            int i18 = i16 & 112;
            boolean z14 = i18 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ln1.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44403f0.m139802r(onCancelButtonClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e(toolbarTitle, (Function0) objMo12199O, strM223057b, null, null, null, false, C76975c.m241308e(-1682334553, true, new a(modifier3, importantInfoCollapsibleFullSheetContent), interfaceC3048aMo12172C, 54), 56, null);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(-319917264);
            boolean z15 = i18 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ln1.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44403f0.m139803s(onCancelButtonClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(modifierM15206a, enumC54971t, (Function0) objMo12199O2, eVar, true, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 221232, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44403f0.m139804t(modifier3, onCancelButtonClick, importantInfoCollapsibleFullSheetContent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m139802r(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m139803s(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m139804t(Modifier modifier, Function0 function0, ImportantInfoCollapsibleFullSheetContentFragment importantInfoCollapsibleFullSheetContentFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139801q(modifier, function0, importantInfoCollapsibleFullSheetContentFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m139805u(final Modifier modifier, final ImportantInfoCollapsibleFullSheetContentFragment.Content content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-318798785);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-318798785, i16, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleModuleFullSheetContent (LegalCollapsibleModuleFullSheet.kt:68)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7348k(modifier, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1518920144);
            if (content != null) {
                m139799o(content, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ln1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44403f0.m139806v(modifier, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m139806v(Modifier modifier, ImportantInfoCollapsibleFullSheetContentFragment.Content content, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139805u(modifier, content, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
