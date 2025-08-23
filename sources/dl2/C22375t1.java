package dl2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import dl2.C22375t1;
import du3.C23268a;
import fl2.AdditionalInformationPopoverData;
import fl2.C27505b;
import fl2.C27511h;
import ke.Mark;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md0.tn3;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p587rx.AdditionalInformationPopover;
import p587rx.PriceLineText;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qr1.C62963h;
import s72.C68031g;
import s72.C68037m;
import s72.C68038n;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: PriceLineText.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrx/mc;", "data", "Ldl2/t;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "", "j", "(Lrx/mc;Ldl2/t;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Llq/fi;", "graphicFragment", "o", "(Llq/fi;Ldl2/t;Landroidx/compose/runtime/a;I)V", "Lfl2/a;", "additionalInformationPopover", "l", "(Lfl2/a;Landroidx/compose/runtime/a;I)V", "additionalInfoPopover", "Ln0/i1;", "", "enablePopover", "g", "(Lfl2/a;Ln0/i1;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dl2.t1 */
/* loaded from: classes2.dex */
public final class C22375t1 {

    /* compiled from: PriceLineText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dl2.t1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AdditionalInformationPopoverData f77338d;

        public a(AdditionalInformationPopoverData additionalInformationPopoverData) {
            this.f77338d = additionalInformationPopoverData;
        }

        /* renamed from: a */
        public final void m65477a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-446961700, i14, -1, "com.eg.shareduicomponents.pricedetails.AdditionalInfoBottomSheet.<anonymous> (PriceLineText.kt:183)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Additional Popover View");
            AdditionalInformationPopoverData additionalInformationPopoverData = this.f77338d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C27511h.m81845c(additionalInformationPopoverData, null, interfaceC3048a, 0, 2);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m65477a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceLineText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.pricedetails.PriceLineTextKt$AdditionalInfoBottomSheet$3$1", m123675f = "PriceLineText.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dl2.t1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77339d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f77340e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f77341f;

        /* compiled from: PriceLineText.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dl2.t1$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f77342a;

            static {
                int[] iArr = new int[EnumC2743g2.values().length];
                try {
                    iArr[EnumC2743g2.Hidden.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f77342a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f77340e = c2738f2;
            this.f77341f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f77340e, this.f77341f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f77339d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (a.f77342a[this.f77340e.m10805e().ordinal()] == 1) {
                this.f77341f.setValue(Boxing.m123669a(false));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceLineText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dl2.t1$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f77343d;

        /* renamed from: e */
        public final /* synthetic */ PriceLineText f77344e;

        /* renamed from: f */
        public final /* synthetic */ PriceDetailsLineElementStyle f77345f;

        public c(Modifier modifier, PriceLineText priceLineText, PriceDetailsLineElementStyle priceDetailsLineElementStyle) {
            this.f77343d = modifier;
            this.f77344e = priceLineText;
            this.f77345f = priceDetailsLineElementStyle;
        }

        /* renamed from: h */
        public static final Unit m65479h(PriceLineText priceLineText, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241640h0(semantics, true);
            C77035t.m241632d0(semantics, priceLineText.getPrimary());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m65480g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            AdditionalInformationPopover additionalInformationPopover;
            AdditionalInformationPopoverData additionalInformationPopoverDataM81836b;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1820076583, i14, -1, "com.eg.shareduicomponents.pricedetails.PriceLineText.<anonymous>.<anonymous> (PriceLineText.kt:69)");
            }
            Modifier modifierMo7513c = FlowRow.mo7513c(C3519q2.m15206a(this.f77343d, "PriceLineText"), InterfaceC3070c.INSTANCE.m12806i());
            interfaceC3048a.mo12271u(824089311);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f77344e);
            final PriceLineText priceLineText = this.f77344e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dl2.u1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22375t1.c.m65479h(priceLineText, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            AdditionalInformationPopoverData additionalInformationPopoverDataM81835a = null;
            Modifier modifierM241498f = C77028m.m241498f(modifierMo7513c, false, (Function1) objMo12199O, 1, null);
            String primary = this.f77344e.getPrimary();
            AbstractC22351l2 textStyle = this.f77345f.getTextStyle();
            tn3 weight = this.f77344e.getWeight();
            EnumC52076d enumC52076dM213519a = weight != null ? C68038n.m213519a(weight) : null;
            sn3 theme = this.f77344e.getTheme();
            C18465v0.m46468a(primary, textStyle.mo65348a(enumC52076dM213519a, theme != null ? C68037m.m213518a(theme) : null), modifierM241498f, 0, 0, null, interfaceC3048a, AbstractC52073a.f208120e << 3, 56);
            PriceLineText.AdditionalInformation additionalInformation = this.f77344e.getAdditionalInformation();
            if (additionalInformation == null || (additionalInformationPopoverDataM81836b = C27505b.m81836b(additionalInformation)) == null) {
                PriceLineText.AdditionalInfo additionalInfo = this.f77344e.getAdditionalInfo();
                if (additionalInfo != null && (additionalInformationPopover = additionalInfo.getAdditionalInformationPopover()) != null) {
                    additionalInformationPopoverDataM81835a = C27505b.m81835a(additionalInformationPopover);
                }
            } else {
                additionalInformationPopoverDataM81835a = additionalInformationPopoverDataM81836b;
            }
            if (additionalInformationPopoverDataM81835a != null) {
                C22375t1.m65472l(additionalInformationPopoverDataM81835a, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m65480g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceLineText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl2.t1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AdditionalInformationPopoverData f77346d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f77347e;

        public d(AdditionalInformationPopoverData additionalInformationPopoverData, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f77346d = additionalInformationPopoverData;
            this.f77347e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m65481a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1391856105, i14, -1, "com.eg.shareduicomponents.pricedetails.PriceLineTextAdditionalInfoPopover.<anonymous> (PriceLineText.kt:160)");
            }
            C22375t1.m65467g(this.f77346d, this.f77347e, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m65481a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m65467g(@NotNull final AdditionalInformationPopoverData additionalInfoPopover, @NotNull final InterfaceC53449i1<Boolean> enablePopover, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(additionalInfoPopover, "additionalInfoPopover");
        Intrinsics.checkNotNullParameter(enablePopover, "enablePopover");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(464372513);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(additionalInfoPopover) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enablePopover) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(464372513, i16, -1, "com.eg.shareduicomponents.pricedetails.AdditionalInfoBottomSheet (PriceLineText.kt:172)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            boolean z14 = c2738f2M10779j.m10812l() || c2738f2M10779j.m10808h() == enumC2743g2;
            interfaceC3048aMo12172C.mo12271u(-1102390251);
            int i17 = i16 & 112;
            boolean z15 = i17 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dl2.p1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22375t1.m65468h(enablePopover);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(z14, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0);
            C87004d.m273023d(new AbstractC7990d.a(null, null, true, C76975c.m241308e(-446961700, true, new a(additionalInfoPopover), interfaceC3048aMo12172C, 54), 3, null), null, c2738f2M10779j, false, null, interfaceC3048aMo12172C, AbstractC7990d.a.f41025f | (C2738f2.f14586e << 6), 26);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048aMo12172C.mo12271u(-1102374865);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | (i17 == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(c2738f2M10779j, enablePopover, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl2.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22375t1.m65469i(additionalInfoPopover, enablePopover, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m65468h(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m65469i(AdditionalInformationPopoverData additionalInformationPopoverData, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65467g(additionalInformationPopoverData, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65470j(@org.jetbrains.annotations.NotNull final p587rx.PriceLineText r17, @org.jetbrains.annotations.NotNull final dl2.PriceDetailsLineElementStyle r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.C22375t1.m65470j(rx.mc, dl2.t, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m65471k(PriceLineText priceLineText, PriceDetailsLineElementStyle priceDetailsLineElementStyle, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65470j(priceLineText, priceDetailsLineElementStyle, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m65472l(@NotNull final AdditionalInformationPopoverData additionalInformationPopover, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(additionalInformationPopover, "additionalInformationPopover");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1377076809);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(additionalInformationPopover) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1377076809, i15, -1, "com.eg.shareduicomponents.pricedetails.PriceLineTextAdditionalInfoPopover (PriceLineText.kt:130)");
            }
            interfaceC3048aMo12172C.mo12271u(587023005);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            Unit unit = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(587026029);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(587028665);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: dl2.n1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22375t1.m65474n(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O2, 7, null), "AdditionalInfoPopover");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            Icon icon = additionalInformationPopover.getIcon();
            interfaceC3048aMo12172C.mo12271u(-1510654726);
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12271u(-1510653382);
                AbstractC31158c abstractC31158cM223049c = numM195972m != null ? C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0) : null;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1510652039);
                if (abstractC31158cM223049c != null) {
                    C18470y.m46501b(abstractC31158cM223049c, C68031g.m213507b(icon.getSize()), C3519q2.m15206a(companion2, "Additional Popover Icon"), icon.getDescription(), null, interfaceC3048aMo12172C, 384, 16);
                }
                interfaceC3048aMo12172C.mo12262r();
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1510655591);
            if (unit == null) {
                C18470y.m46500a(C18515R.drawable.icon__info_outline, EnumC59867a.f237975f, C3519q2.m15206a(companion2, "Fallback Icon"), "Info_icon", null, interfaceC3048aMo12172C, 3504, 16);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241308e(1391856105, true, new d(additionalInformationPopover, interfaceC53449i1), interfaceC3048aMo12172C, 54), 0, 5, null), false, false, 6, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl2.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22375t1.m65473m(additionalInformationPopover, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m65473m(AdditionalInformationPopoverData additionalInformationPopoverData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65472l(additionalInformationPopoverData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m65474n(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m65475o(@NotNull final UIGraphicFragment graphicFragment, @NotNull final PriceDetailsLineElementStyle style, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Mark mark;
        EnumC59867a iconSize;
        Icon icon;
        Icon icon2;
        Icon icon3;
        Intrinsics.checkNotNullParameter(graphicFragment, "graphicFragment");
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1016864248);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(graphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(style) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1016864248, i15, -1, "com.eg.shareduicomponents.pricedetails.PriceLineTextIcon (PriceLineText.kt:95)");
            }
            UIGraphicFragment.OnIcon onIcon = graphicFragment.getOnIcon();
            String token = (onIcon == null || (icon3 = onIcon.getIcon()) == null) ? null : icon3.getToken();
            interfaceC3048aMo12172C.mo12271u(1044870236);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1044871077);
            if (numM195972m != null) {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                UIGraphicFragment.OnIcon onIcon2 = graphicFragment.getOnIcon();
                if (((onIcon2 == null || (icon2 = onIcon2.getIcon()) == null) ? null : icon2.getSize()) != null) {
                    UIGraphicFragment.OnIcon onIcon3 = graphicFragment.getOnIcon();
                    iconSize = C68031g.m213507b((onIcon3 == null || (icon = onIcon3.getIcon()) == null) ? null : icon.getSize());
                } else {
                    iconSize = style.getIconSize();
                }
                C18470y.m46501b(abstractC31158cM223049c, iconSize, C3519q2.m15206a(Modifier.INSTANCE, token), null, null, interfaceC3048aMo12172C, 0, 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            UIGraphicFragment.OnMark onMark = graphicFragment.getOnMark();
            String token2 = (onMark == null || (mark = onMark.getMark()) == null) ? null : mark.getToken();
            interfaceC3048aMo12172C.mo12271u(1044884060);
            Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1044884675);
            if (numM195972m2 != null) {
                C18430g0.m45932a(numM195972m2.intValue(), C3519q2.m15206a(Modifier.INSTANCE, token2), null, interfaceC3048aMo12172C, 0, 4);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            UIGraphicFragment.OnIllustration onIllustration = graphicFragment.getOnIllustration();
            String id4 = onIllustration != null ? onIllustration.getId() : null;
            interfaceC3048aMo12172C.mo12271u(1044890940);
            Integer numM195972m3 = id4 == null ? null : C62963h.m195972m(id4, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m3 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Local(numM195972m3.intValue(), false, 2, null), C3519q2.m15206a(Modifier.INSTANCE, id4), null, null, null, null, null, 0, false, null, null, null, null, interfaceC3048a2, 0, 0, 8188);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl2.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22375t1.m65476p(graphicFragment, style, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m65476p(UIGraphicFragment uIGraphicFragment, PriceDetailsLineElementStyle priceDetailsLineElementStyle, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65475o(uIGraphicFragment, priceDetailsLineElementStyle, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
