package ly2;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly2.C45678h;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p166d2.TextFieldValue;
import p226f1.InterfaceC26244f;
import p396l2.C42759h;
import p658v0.C76975c;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import re.VirtualAgentControlChatbotPopupItemFragment;

/* compiled from: BexAI.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aX\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "Ld2/q0;", "input", "", "Lwb/o1$a;", "popupItems", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "onClick", "g", "(Landroidx/compose/ui/Modifier;Ln0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/h;", "offsetX", "offsetY", "shadowRadius", "n", "(Landroidx/compose/ui/Modifier;JFFF)Landroidx/compose/ui/Modifier;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "nameSelector", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly2.h */
/* loaded from: classes2.dex */
public final class C45678h {

    /* renamed from: a */
    @NotNull
    public static final Function1<VirtualAgentControlChatbotPopupQuery.Child, String> f183446a = new Function1() { // from class: ly2.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C45678h.m143929m((VirtualAgentControlChatbotPopupQuery.Child) obj);
        }
    };

    /* compiled from: BexAI.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ly2.h$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<List<VirtualAgentControlChatbotPopupQuery.Child>> f183447d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f183448e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f183449f;

        /* compiled from: BexAI.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ly2.h$a$a, reason: collision with other inner class name */
        public static final class C89949a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<List<VirtualAgentControlChatbotPopupQuery.Child>> f183450d;

            /* renamed from: e */
            public final /* synthetic */ Function1<TextFieldValue, Unit> f183451e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f183452f;

            /* JADX WARN: Multi-variable type inference failed */
            public C89949a(InterfaceC53449i1<List<VirtualAgentControlChatbotPopupQuery.Child>> interfaceC53449i1, Function1<? super TextFieldValue, Unit> function1, InterfaceC53449i1<TextFieldValue> interfaceC53449i12) {
                this.f183450d = interfaceC53449i1;
                this.f183451e = function1;
                this.f183452f = interfaceC53449i12;
            }

            /* renamed from: h */
            public static final Unit m143935h(Function1 function1, InterfaceC53449i1 interfaceC53449i1, VirtualAgentControlChatbotPopupQuery.Child child, InterfaceC53449i1 interfaceC53449i12) {
                function1.invoke(C45684n.m143945b(interfaceC53449i1, C45678h.m143928l().invoke(child)));
                interfaceC53449i12.setValue(C41063f.m123527n());
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m143936g(InterfaceC3048a interfaceC3048a, int i14) {
                VirtualAgentControlChatbotPopupItemFragment.Avatar avatar;
                VirtualAgentControlChatbotPopupItemFragment.Avatar avatar2;
                VirtualAgentControlChatbotPopupItemFragment.Image image;
                VirtualAgentControlChatbotPopupItemFragment.SecondaryText secondaryText;
                VirtualAgentControlChatbotPopupItemFragment.PrimaryText primaryText;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1775361466, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.bexai.BexAI.<anonymous>.<anonymous> (BexAI.kt:68)");
                }
                int i15 = 0;
                Modifier modifierM6667f = ScrollKt.m6667f(Modifier.INSTANCE, ScrollKt.m6664c(0, interfaceC3048a2, 0, 1), false, null, false, 14, null);
                final InterfaceC53449i1<List<VirtualAgentControlChatbotPopupQuery.Child>> interfaceC53449i1 = this.f183450d;
                final Function1<TextFieldValue, Unit> function1 = this.f183451e;
                final InterfaceC53449i1<TextFieldValue> interfaceC53449i12 = this.f183452f;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM6667f);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a2.mo12271u(1203260682);
                List<VirtualAgentControlChatbotPopupQuery.Child> value = interfaceC53449i1.getValue();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(value, 10));
                for (Object obj : value) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        C41063f.m123537x();
                    }
                    final VirtualAgentControlChatbotPopupQuery.Child child = (VirtualAgentControlChatbotPopupQuery.Child) obj;
                    VirtualAgentControlChatbotPopupItemFragment virtualAgentControlChatbotPopupItemFragment = child.getVirtualAgentControlChatbotPopupItemFragment();
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    interfaceC3048a2.mo12271u(1825564048);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12268t(interfaceC53449i12) | interfaceC3048a2.mo12268t(child) | interfaceC3048a2.mo12268t(interfaceC53449i1);
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: ly2.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C45678h.a.C89949a.m143935h(function1, interfaceC53449i12, child, interfaceC53449i1);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM8471d = C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O, 7, null);
                    String text = null;
                    String text2 = (virtualAgentControlChatbotPopupItemFragment == null || (primaryText = virtualAgentControlChatbotPopupItemFragment.getPrimaryText()) == null) ? null : primaryText.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    String text3 = (virtualAgentControlChatbotPopupItemFragment == null || (secondaryText = virtualAgentControlChatbotPopupItemFragment.getSecondaryText()) == null) ? null : secondaryText.getText();
                    String url = (virtualAgentControlChatbotPopupItemFragment == null || (avatar2 = virtualAgentControlChatbotPopupItemFragment.getAvatar()) == null || (image = avatar2.getImage()) == null) ? null : image.getUrl();
                    if (virtualAgentControlChatbotPopupItemFragment != null && (avatar = virtualAgentControlChatbotPopupItemFragment.getAvatar()) != null) {
                        text = avatar.getText();
                    }
                    C45681k.m143941e(modifierM8471d, text2, text3, url, text, interfaceC3048a2, 0, 0);
                    arrayList.add(Unit.f159932a);
                    interfaceC3048a2 = interfaceC3048a;
                    i15 = i16;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m143936g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<List<VirtualAgentControlChatbotPopupQuery.Child>> interfaceC53449i1, Function1<? super TextFieldValue, Unit> function1, InterfaceC53449i1<TextFieldValue> interfaceC53449i12) {
            this.f183447d = interfaceC53449i1;
            this.f183448e = function1;
            this.f183449f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m143933a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(809869399, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.bexai.BexAI.<anonymous> (BexAI.kt:56)");
            }
            C2813t.m11183a(C3091s.m12877b(C45678h.m143931o(Modifier.INSTANCE, 0L, 0.0f, C42759h.m134762p(-4), C42759h.m134762p(4), 3, null), C42759h.m134762p(2), null, false, 0L, 0L, 30, null), C2329e.m8720d(C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b)), C18516a.f60310a.m47200Rn(interfaceC3048a, C18516a.f60311b), 0L, null, 0.0f, C76975c.m241308e(1775361466, true, new C89949a(this.f183447d, this.f183448e, this.f183449f), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m143933a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143923g(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<p166d2.TextFieldValue> r17, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ly2.C45678h.m143923g(androidx.compose.ui.Modifier, n0.i1, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final String m143924h(VirtualAgentControlChatbotPopupQuery.Child it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f183446a.invoke(it);
    }

    /* renamed from: k */
    public static final Unit m143927k(Modifier modifier, InterfaceC53449i1 interfaceC53449i1, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143923g(modifier, interfaceC53449i1, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: l */
    public static final Function1<VirtualAgentControlChatbotPopupQuery.Child, String> m143928l() {
        return f183446a;
    }

    /* renamed from: m */
    public static final String m143929m(VirtualAgentControlChatbotPopupQuery.Child child) {
        VirtualAgentControlChatbotPopupItemFragment.PrimaryText primaryText;
        VirtualAgentControlChatbotPopupItemFragment virtualAgentControlChatbotPopupItemFragment = child.getVirtualAgentControlChatbotPopupItemFragment();
        String text = (virtualAgentControlChatbotPopupItemFragment == null || (primaryText = virtualAgentControlChatbotPopupItemFragment.getPrimaryText()) == null) ? null : primaryText.getText();
        return text == null ? "" : text;
    }

    @NotNull
    /* renamed from: n */
    public static final Modifier m143930n(@NotNull Modifier shadowTop, final long j14, final float f14, final float f15, final float f16) {
        Intrinsics.checkNotNullParameter(shadowTop, "$this$shadowTop");
        return shadowTop.then(C3082j.m12847b(shadowTop, new Function1() { // from class: ly2.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45678h.m143932p(f16, j14, f14, f15, (InterfaceC26244f) obj);
            }
        }));
    }

    /* renamed from: o */
    public static /* synthetic */ Modifier m143931o(Modifier modifier, long j14, float f14, float f15, float f16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = ColorKt.Color(521146384);
        }
        long j15 = j14;
        if ((i14 & 2) != 0) {
            f14 = C42759h.m134762p(0);
        }
        float f17 = f14;
        if ((i14 & 4) != 0) {
            f15 = C42759h.m134762p(0);
        }
        float f18 = f15;
        if ((i14 & 8) != 0) {
            f16 = C42759h.m134762p(0);
        }
        return m143930n(modifier, j15, f17, f18, f16);
    }

    /* renamed from: p */
    public static final Unit m143932p(float f14, long j14, float f15, float f16, InterfaceC26244f drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        InterfaceC3162d0 interfaceC3162d0Mo77857b = drawBehind.getDrawContext().mo77857b();
        InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
        Paint internalPaint = interfaceC3187j1M13418a.getInternalPaint();
        if (!C42759h.m134764r(f14, C42759h.m134762p(0))) {
            internalPaint.setMaskFilter(new BlurMaskFilter(drawBehind.mo6765w1(f14), BlurMaskFilter.Blur.NORMAL));
        }
        internalPaint.setColor(ColorKt.m279789toArgb8_81llA(Color.m13120n(j14, 0.1f, 0.0f, 0.0f, 0.0f, 14, null)));
        interfaceC3162d0Mo77857b.mo13205l(drawBehind.mo6765w1(f15), drawBehind.mo6765w1(f16), C21067m.m61968i(drawBehind.mo77893d()) + drawBehind.mo6765w1(f15), C21067m.m61966g(drawBehind.mo77893d()) + drawBehind.mo6765w1(f16), interfaceC3187j1M13418a);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final int m143925i(int i14) {
        return i14;
    }

    /* renamed from: j */
    public static final int m143926j(int i14) {
        return i14;
    }
}
