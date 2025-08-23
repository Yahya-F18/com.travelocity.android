package vp1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsPlainText;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p497oy.AdditionalFeesRow;
import p497oy.AdditionalFeesSection;
import p497oy.AdditionalFeesSectionContent;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: AdditionalFees.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "Loy/f;", "sectionList", "Lkotlin/Function0;", "", "onDismissRequest", "i", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "g", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Loy/d;", "rowData", "l", "(Loy/d;Landroidx/compose/runtime/a;I)V", "Lge/p6;", "textData", "n", "(Lge/p6;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vp1.g */
/* loaded from: classes18.dex */
public final class C78193g {

    /* compiled from: AdditionalFees.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.additionalFees.AdditionalFeesKt$AdditionalFeesDialog$1$1", m123675f = "AdditionalFees.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vp1.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f320265d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f320266e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f320267f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f320266e = c2738f2;
            this.f320267f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f320266e, this.f320267f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f320265d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f320266e.m10805e() == EnumC2743g2.Hidden) {
                this.f320267f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AdditionalFees.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vp1.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AdditionalFeesSection> f320268d;

        public b(List<AdditionalFeesSection> list) {
            this.f320268d = list;
        }

        /* renamed from: a */
        public final void m245602a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1954314247, i14, -1, "com.eg.shareduicomponents.common.additionalFees.AdditionalFeesDialog.<anonymous> (AdditionalFees.kt:54)");
            }
            C78193g.m245592g(this.f320268d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m245602a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m245592g(@NotNull final List<AdditionalFeesSection> sectionList, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        Modifier.Companion companion;
        Iterator it;
        C2008g c2008g;
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(sectionList, "sectionList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1662044143);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(sectionList) ? 4 : 2) | i14 : i14;
        if ((i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1662044143, i17, -1, "com.eg.shareduicomponents.common.additionalFees.AdditionalFees (AdditionalFees.kt:70)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            int i18 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(1968729794);
            Iterator it4 = sectionList.iterator();
            while (it4.hasNext()) {
                AdditionalFeesSection additionalFeesSection = (AdditionalFeesSection) it4.next();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                C2008g c2008g2 = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g2.m7427h();
                InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(mVarM7427h, companion5.m12808k(), interfaceC3048aMo12172C, i18);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i18);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
                InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion6.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion6.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion6.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion6.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion6.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                String title = additionalFeesSection.getTitle();
                interfaceC3048aMo12172C.mo12271u(-2100988928);
                if (title == null) {
                    it = it4;
                    c2008g = c2008g2;
                    companion = companion4;
                } else {
                    companion = companion4;
                    it = it4;
                    c2008g = c2008g2;
                    C18400a1.m45686b(title, AbstractC52077e.h.f208223b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.h.f208232k << 3, 252);
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                List<AdditionalFeesSection.Content> listM183310a = additionalFeesSection.m183310a();
                interfaceC3048aMo12172C.mo12271u(-2100979388);
                if (listM183310a == null) {
                    i15 = 0;
                } else {
                    InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), companion5.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                    Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion6.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
                    interfaceC3048aMo12172C.mo12271u(950769300);
                    for (AdditionalFeesSection.Content content : listM183310a) {
                        interfaceC3048aMo12172C.mo12271u(950772374);
                        AdditionalFeesSectionContent additionalFeesSectionContent = content.getAdditionalFeesSectionContent();
                        AdditionalFeesRow additionalFeesRow = additionalFeesSectionContent.getAdditionalFeesRow();
                        interfaceC3048aMo12172C.mo12271u(950774159);
                        if (additionalFeesRow == null) {
                            i16 = 0;
                        } else {
                            i16 = 0;
                            m245597l(additionalFeesRow, interfaceC3048aMo12172C, 0);
                            Unit unit2 = Unit.f159932a;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        EgdsPlainText egdsPlainText = additionalFeesSectionContent.getEgdsPlainText();
                        interfaceC3048aMo12172C.mo12271u(950779226);
                        if (egdsPlainText != null) {
                            m245599n(egdsPlainText, interfaceC3048aMo12172C, i16);
                            Unit unit3 = Unit.f159932a;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    i15 = 0;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                i18 = i15;
                it4 = it;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vp1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78193g.m245593h(sectionList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m245593h(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m245592g(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m245594i(@NotNull final List<AdditionalFeesSection> sectionList, @NotNull final Function0<Unit> onDismissRequest, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(sectionList, "sectionList");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-449929547);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sectionList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissRequest) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-449929547, i16, -1, "com.eg.shareduicomponents.common.additionalFees.AdditionalFeesDialog (AdditionalFees.kt:35)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, true, interfaceC3048aMo12172C, 3078, 6);
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048aMo12172C.mo12271u(352300074);
            int i17 = i16 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | (i17 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c2738f2M10779j, onDismissRequest, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "bottom sheet dialog");
                interfaceC3048aMo12172C.mo12271u(352316621);
                boolean z14 = i17 == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: vp1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C78193g.m245595j(onDismissRequest);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273024e(new AbstractC7990d.b((Function0) objMo12199O2, null, true, C76975c.m241308e(-1954314247, true, new b(sectionList), interfaceC3048aMo12172C, 54), 2, null), modifierM15206a, c2738f2M10779j, true, false, false, null, interfaceC3048aMo12172C, 224304 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 64);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vp1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78193g.m245596k(sectionList, onDismissRequest, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m245595j(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m245596k(List list, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245594i(list, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m245597l(final AdditionalFeesRow additionalFeesRow, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-257234461);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(additionalFeesRow) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-257234461, i15, -1, "com.eg.shareduicomponents.common.additionalFees.AdditionalFeesRow (AdditionalFees.kt:112)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, companion2.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            String name = additionalFeesRow.getName();
            if (name == null) {
                name = "";
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier modifierMo7513c = c2038p1.mo7513c(companion, companion2.m12806i());
            int i16 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(name, cVar, modifierMo7513c, 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            String value = additionalFeesRow.getValue();
            if (value == null) {
                value = "";
            }
            C18465v0.m46468a(value, new AbstractC52073a.c(null, null, 0, null, 15, null), c2038p1.mo7513c(companion, companion2.m12806i()), 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vp1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78193g.m245598m(additionalFeesRow, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m245598m(AdditionalFeesRow additionalFeesRow, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245597l(additionalFeesRow, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m245599n(final EgdsPlainText egdsPlainText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1628952666);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsPlainText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1628952666, i15, -1, "com.eg.shareduicomponents.common.additionalFees.AdditionalFeesText (AdditionalFees.kt:137)");
            }
            final String accessibility = egdsPlainText.getAccessibility();
            String text = egdsPlainText.getText();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(245533068);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility) | interfaceC3048aMo12172C.mo12203Q(egdsPlainText);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vp1.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78193g.m245600o(accessibility, egdsPlainText, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(text, cVar, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vp1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78193g.m245601p(egdsPlainText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m245600o(String str, EgdsPlainText egdsPlainText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = egdsPlainText.getText();
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m245601p(EgdsPlainText egdsPlainText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245599n(egdsPlainText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
