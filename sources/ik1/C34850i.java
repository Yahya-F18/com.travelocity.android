package ik1;

import ak1.C1245a;
import ak1.InterfaceC1248d;
import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import aw3.InterfaceC5625s0;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import fk1.C27398j;
import fk1.C27426x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.C36723b4;
import kotlin.C36792h1;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.EnumC36992z0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import mj1.C52323j;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateButton;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCoachMark;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesShowCollectionItemFormAction;
import p378kc.AffiliatesStripeSuccessResponse;
import p378kc.AffiliatesToast;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import s72.C68036l;
import sb3.EnumC68193r;
import uk1.C75878a;
import uk1.InterfaceC75880c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: AddCollectionView.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lkc/iq;", "data", "Ljj1/b4;", "viewModel", "Lkotlin/Function0;", "", "onCoachMarkSeen", "i", "(Lkc/iq;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkc/iq$b;", "addToCollectionButton", "l", "(Landroidx/compose/ui/Modifier;Ljj1/b4;Lkc/iq$b;Landroidx/compose/runtime/a;I)V", "o", "(Ljj1/b4;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ik1.i */
/* loaded from: classes18.dex */
public final class C34850i {

    /* compiled from: AddCollectionView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.i$a */
    public static final class a implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f132591d;

        public a(C3662g c3662g) {
            this.f132591d = c3662g;
        }

        /* renamed from: a */
        public final void m104237a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f132591d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f132591d.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m104237a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AddCollectionView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.i$b */
    public static final class b implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36723b4 f132592d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f132593e;

        public b(C36723b4 c36723b4, Function0<Unit> function0) {
            this.f132592d = c36723b4;
            this.f132593e = function0;
        }

        /* renamed from: a */
        public final void m104238a() {
            this.f132592d.m109798p4();
            this.f132593e.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m104238a();
            return Unit.f159932a;
        }
    }

    /* compiled from: AddCollectionView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.i$c */
    public static final class c implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f132594d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f132595e;

        /* renamed from: f */
        public final /* synthetic */ long f132596f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f132597g;

        /* compiled from: AddCollectionView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.creatorToolbox.AddCollectionViewKt$AddCollectionView$1$1$1$3$1$1", m123675f = "AddCollectionView.kt", m123676l = {89}, m123677m = "invokeSuspend")
        /* renamed from: ik1.i$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f132598d;

            /* renamed from: e */
            public final /* synthetic */ long f132599e;

            /* renamed from: f */
            public final /* synthetic */ C36723b4 f132600f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, C36723b4 c36723b4, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f132599e = j14;
                this.f132600f = c36723b4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f132599e, this.f132600f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f132598d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    long jM123970h = C41123b.m123970h(this.f132599e, 1000L);
                    this.f132598d = 1;
                    if (C84143y0.m264760b(jM123970h, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f132600f.m109798p4();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public c(Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, long j14, C36723b4 c36723b4) {
            this.f132594d = function0;
            this.f132595e = interfaceC84103o0;
            this.f132596f = j14;
            this.f132597g = c36723b4;
        }

        /* renamed from: a */
        public final void m104239a(InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f132594d.invoke();
            C84086k.m264625d(this.f132595e, null, null, new a(this.f132596f, this.f132597g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m104239a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AddCollectionView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.i$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final d f132601d = new d();

        /* renamed from: a */
        public final void m104240a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m104240a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ik1.i$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f132602d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C3673l0 c3673l0) {
            super(1);
            this.f132602d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f132602d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ik1.i$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f132603d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f132604e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f132605f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesStripeSuccessResponse f132606g;

        /* renamed from: h */
        public final /* synthetic */ C36723b4 f132607h;

        /* renamed from: i */
        public final /* synthetic */ AffiliatesStripeSuccessResponse.AddToCollectionButton f132608i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f132609j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f132610k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, C36723b4 c36723b4, AffiliatesStripeSuccessResponse.AddToCollectionButton addToCollectionButton, Function0 function02, InterfaceC84103o0 interfaceC84103o0) {
            super(2);
            this.f132604e = constraintLayoutScope;
            this.f132605f = function0;
            this.f132606g = affiliatesStripeSuccessResponse;
            this.f132607h = c36723b4;
            this.f132608i = addToCollectionButton;
            this.f132609j = function02;
            this.f132610k = interfaceC84103o0;
            this.f132603d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AffiliatesButton affiliatesButton;
            AffiliatesButton.Button button;
            UiPrimaryButton uiPrimaryButton;
            AffiliatesCoachMark.OnAffiliatesSpannableText onAffiliatesSpannableText;
            List<AffiliatesCoachMark.InlineContent> listM118112a;
            AffiliatesCoachMark.InlineContent inlineContent;
            AffiliatesCoachMark.OnAffiliatesSpannableTextItem onAffiliatesSpannableTextItem;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f132604e.getHelpersHashCode();
            this.f132604e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f132604e;
            interfaceC3048a.mo12271u(-1972300185);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            AffiliatesStripeSuccessResponse.AddToCollectionCoachMark addToCollectionCoachMark = this.f132606g.getAddToCollectionCoachMark();
            interfaceC3048a.mo12271u(-1449093652);
            if (addToCollectionCoachMark != null) {
                interfaceC3048a.mo12271u(-1449092085);
                if (this.f132607h.m109776S3() == EnumC36992z0.f141965h) {
                    AffiliatesCoachMark affiliatesCoachMark = addToCollectionCoachMark.getAffiliatesCoachMark();
                    String heading = affiliatesCoachMark.getHeading();
                    if (heading == null) {
                        heading = "";
                    }
                    AffiliatesCoachMark.Instruction instruction = (AffiliatesCoachMark.Instruction) CollectionsKt.firstOrNull(addToCollectionCoachMark.getAffiliatesCoachMark().m118105d());
                    String primary = null;
                    String text = (instruction == null || (onAffiliatesSpannableText = instruction.getOnAffiliatesSpannableText()) == null || (listM118112a = onAffiliatesSpannableText.m118112a()) == null || (inlineContent = (AffiliatesCoachMark.InlineContent) CollectionsKt.firstOrNull(listM118112a)) == null || (onAffiliatesSpannableTextItem = inlineContent.getOnAffiliatesSpannableTextItem()) == null) ? null : onAffiliatesSpannableTextItem.getText();
                    AffiliatesCoachMark.DismissButton dismissButton = affiliatesCoachMark.getDismissButton();
                    if (dismissButton != null && (affiliatesButton = dismissButton.getAffiliatesButton()) != null && (button = affiliatesButton.getButton()) != null && (uiPrimaryButton = button.getUiPrimaryButton()) != null) {
                        primary = uiPrimaryButton.getPrimary();
                    }
                    long autoDismissAfterSecs = affiliatesCoachMark.getAutoDismissAfterSecs() * 1000;
                    if (text != null && text.length() > 0 && primary != null && primary.length() > 0) {
                        Modifier.Companion companion = Modifier.INSTANCE;
                        interfaceC3048a.mo12271u(148070359);
                        boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new a(c3662gM15583a);
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O);
                        C18518c c18518c = C18518c.f60317a;
                        int i15 = C18518c.f60318b;
                        Modifier modifierM7643d = C2066z0.m7643d(modifierM15580o, C42759h.m134762p(-C42759h.m134762p(c18518c.m48516z4(interfaceC3048a, i15) - c18518c.m48396k4(interfaceC3048a, i15))), c18518c.m48191K4(interfaceC3048a, i15));
                        interfaceC3048a.mo12271u(148084176);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f132607h) | interfaceC3048a.mo12268t(this.f132609j);
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new b(this.f132607h, this.f132609j);
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        Modifier modifierM8471d = C2258n.m8471d(modifierM7643d, false, null, null, (Function0) objMo12199O2, 7, null);
                        interfaceC3048a.mo12271u(148090879);
                        boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f132609j) | interfaceC3048a.mo12203Q(this.f132610k) | interfaceC3048a.mo12286z(autoDismissAfterSecs) | interfaceC3048a.mo12203Q(this.f132607h);
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            Object cVar = new c(this.f132609j, this.f132610k, autoDismissAfterSecs, this.f132607h);
                            interfaceC3048a.mo12187I(cVar);
                            objMo12199O3 = cVar;
                        }
                        interfaceC3048a.mo12262r();
                        C27398j.m81592g(C3343t0.m14150a(modifierM8471d, (Function1) objMo12199O3), this.f132607h, heading, text, primary, true, this.f132609j, null, interfaceC3048a, 196608, 128);
                    }
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1449013090);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = d.f132601d;
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C34850i.m104228l(C3519q2.m15206a(constraintLayoutScope.m15580o(companion2, c3662gM15583a, (Function1) objMo12199O4), "affiliatesButtonTag"), this.f132607h, this.f132608i, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (this.f132604e.getHelpersHashCode() != helpersHashCode) {
                this.f132605f.invoke();
            }
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ik1/i$g", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ik1.i$g */
    public static final class g implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84103o0 f132611a;

        public g(InterfaceC84103o0 interfaceC84103o0) {
            this.f132611a = interfaceC84103o0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C84107p0.m264717d(this.f132611a, null, 1, null);
        }
    }

    /* compiled from: AddCollectionView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.creatorToolbox.AddCollectionViewKt$ShowAddToCollectionContainer$1$1", m123675f = "AddCollectionView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ik1.i$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132612d;

        /* renamed from: e */
        public final /* synthetic */ Object f132613e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f132614f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<AffiliatesToast> f132615g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Object obj, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<AffiliatesToast> interfaceC53449i12, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f132613e = obj;
            this.f132614f = interfaceC53449i1;
            this.f132615g = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f132613e, this.f132614f, this.f132615g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f132612d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f132613e != null) {
                this.f132614f.setValue(Boxing.m123669a(true));
                this.f132615g.setValue(null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AddCollectionView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.creatorToolbox.AddCollectionViewKt$ShowAddToCollectionContainer$2$1", m123675f = "AddCollectionView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ik1.i$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132616d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<AffiliatesToast> f132617e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f132618f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f132619g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC53449i1<AffiliatesToast> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, C36723b4 c36723b4, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f132617e = interfaceC53449i1;
            this.f132618f = interfaceC53449i12;
            this.f132619g = c36723b4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f132617e, this.f132618f, this.f132619g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f132616d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f132617e.getValue() == null && !this.f132618f.getValue().booleanValue()) {
                this.f132619g.m109792j4(null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: i */
    public static final void m104225i(@NotNull AffiliatesStripeSuccessResponse data, @NotNull C36723b4 viewModel, @NotNull Function0<Unit> onCoachMarkSeen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse;
        final Function0<Unit> function0;
        final C36723b4 c36723b4;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onCoachMarkSeen, "onCoachMarkSeen");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(506446800);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCoachMarkSeen) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            affiliatesStripeSuccessResponse = data;
            function0 = onCoachMarkSeen;
            c36723b4 = viewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(506446800, i15, -1, "com.eg.shareduicomponents.affiliate.creatorToolbox.AddCollectionView (AddCollectionView.kt:52)");
            }
            AffiliatesStripeSuccessResponse.AddToCollectionButton addToCollectionButton = data.getAddToCollectionButton();
            if (addToCollectionButton == null) {
                affiliatesStripeSuccessResponse = data;
                function0 = onCoachMarkSeen;
                c36723b4 = viewModel;
            } else {
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(c53498u);
                    objMo12199O = c53498u;
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                interfaceC3048aMo12172C.mo12197N(-270267587);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new C3673l0();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12221Z();
                C3673l0 c3673l0 = (C3673l0) objMo12199O2;
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new ConstraintLayoutScope();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12221Z();
                ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12221Z();
                Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
                InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
                Function0<Unit> function0M122968b = pairM15574j.m122968b();
                Modifier modifierM241498f = C77028m.m241498f(companion2, false, new e(c3673l0), 1, null);
                f fVar = new f(constraintLayoutScope, 0, function0M122968b, data, viewModel, addToCollectionButton, onCoachMarkSeen, coroutineScope);
                affiliatesStripeSuccessResponse = data;
                function0 = onCoachMarkSeen;
                c36723b4 = viewModel;
                C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, fVar), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12221Z();
                if (c36723b4.m109776S3() != EnumC36992z0.f141965h) {
                    C84107p0.m264717d(coroutineScope, null, 1, null);
                }
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-45421082);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: ik1.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34850i.m104227k(coroutineScope, (C53423d0) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167423c(unit, (Function1) objMo12199O5, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ik1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34850i.m104226j(affiliatesStripeSuccessResponse, c36723b4, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m104226j(AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse, C36723b4 c36723b4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104225i(affiliatesStripeSuccessResponse, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final InterfaceC53418c0 m104227k(InterfaceC84103o0 interfaceC84103o0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new g(interfaceC84103o0);
    }

    /* renamed from: l */
    public static final void m104228l(final Modifier modifier, final C36723b4 c36723b4, final AffiliatesStripeSuccessResponse.AddToCollectionButton addToCollectionButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UiSecondaryButton.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(61088652);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(addToCollectionButton) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(61088652, i15, -1, "com.eg.shareduicomponents.affiliate.creatorToolbox.AddCollectionViewButton (AddCollectionView.kt:122)");
            }
            final InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a(null, interfaceC3048aMo12172C, 0, 1);
            final AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction = addToCollectionButton.getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesShowCollectionItemFormAction();
            final ArrayList arrayList = new ArrayList();
            if (affiliatesShowCollectionItemFormAction != null) {
                arrayList.clear();
                List<AffiliatesShowCollectionItemFormAction.Analytic> listM116996a = affiliatesShowCollectionItemFormAction.m116996a();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM116996a, 10));
                Iterator<T> it = listM116996a.iterator();
                while (it.hasNext()) {
                    AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent = ((AffiliatesShowCollectionItemFormAction.Analytic) it.next()).getAffiliatesImpressionAnalyticEvent();
                    arrayList2.add(affiliatesImpressionAnalyticEvent != null ? Boolean.valueOf(arrayList.add(C57833a.m180932i(affiliatesImpressionAnalyticEvent))) : null);
                }
                interfaceC75880cM237693a.mo237696a(arrayList);
            }
            UiSecondaryButton uiSecondaryButton = addToCollectionButton.getAffiliatesButton().getButton().getUiSecondaryButton();
            String token = (uiSecondaryButton == null || (icon = uiSecondaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            if (token != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(modifier, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b)), "creatorToolboxAddCollectionViewButton");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                AbstractC82441k.Overlay overlay = new AbstractC82441k.Overlay(EnumC82438h.f340255i);
                Context applicationContext = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(overlay, new AbstractC82436f.IconOnly(C68036l.m213517a(applicationContext, C36792h1.m110213u(token, interfaceC3048aMo12172C, 0)), null, 2, null), null, false, false, false, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(-1534604948);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesShowCollectionItemFormAction) | interfaceC3048aMo12172C.mo12203Q(arrayList) | interfaceC3048aMo12172C.mo12203Q(interfaceC75880cM237693a) | interfaceC3048aMo12172C.mo12203Q(c36723b4);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ik1.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34850i.m104229m(affiliatesShowCollectionItemFormAction, c36723b4, arrayList, interfaceC75880cM237693a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ik1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34850i.m104230n(modifier, c36723b4, addToCollectionButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m104229m(AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction, C36723b4 c36723b4, List list, InterfaceC75880c interfaceC75880c) {
        if (affiliatesShowCollectionItemFormAction != null) {
            list.clear();
            List<AffiliatesShowCollectionItemFormAction.Analytic> listM116996a = affiliatesShowCollectionItemFormAction.m116996a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM116996a, 10));
            Iterator<T> it = listM116996a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesShowCollectionItemFormAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                arrayList.add(affiliatesInteractionAnalyticEvent != null ? Boolean.valueOf(list.add(C57833a.m180933j(affiliatesInteractionAnalyticEvent))) : null);
            }
            interfaceC75880c.mo237696a(list);
        }
        c36723b4.m109811y4(EnumC36992z0.f141966i);
        c36723b4.m109792j4(new Object());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m104230n(Modifier modifier, C36723b4 c36723b4, AffiliatesStripeSuccessResponse.AddToCollectionButton addToCollectionButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104228l(modifier, c36723b4, addToCollectionButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m104231o(@NotNull final C36723b4 viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2046021965);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2046021965, i15, -1, "com.eg.shareduicomponents.affiliate.creatorToolbox.ShowAddToCollectionContainer (AddCollectionView.kt:176)");
            }
            final InterfaceC1248d<String> interfaceC1248dM3799a = C1245a.m3799a(interfaceC3048aMo12172C, 0);
            Object value = C77246a.m242495c(viewModel.m109767J3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(-812889399);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-812886537);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-812883565);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(value);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new h(value, interfaceC53449i12, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            Object value2 = interfaceC53449i1.getValue();
            Object value3 = interfaceC53449i12.getValue();
            interfaceC3048aMo12172C.mo12271u(-812875956);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new i(interfaceC53449i1, interfaceC53449i12, viewModel, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167426f(value2, value3, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-812871548);
            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                InterfaceC5625s0<String> interfaceC5625s0M109768K3 = viewModel.m109768K3();
                interfaceC3048aMo12172C.mo12271u(-812869167);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: ik1.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34850i.m104232p(interfaceC53449i1, interfaceC53449i12, (AffiliatesToast) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C52323j.m164552j(interfaceC5625s0M109768K3, (Function1) objMo12199O5, interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            final AffiliatesToast affiliatesToast = (AffiliatesToast) interfaceC53449i1.getValue();
            if (affiliatesToast != null) {
                EnumC68193r enumC68193r = EnumC68193r.f272843e;
                interfaceC3048aMo12172C.mo12271u(-847924849);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(affiliatesToast) | interfaceC3048aMo12172C.mo12203Q(interfaceC1248dM3799a);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: ik1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34850i.m104233q(affiliatesToast, interfaceC53449i1, interfaceC1248dM3799a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                Function0 function0 = (Function0) objMo12199O6;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-847914652);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: ik1.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34850i.m104234r(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27426x.m81660c(affiliatesToast, enumC68193r, null, function0, (Function0) objMo12199O7, interfaceC3048aMo12172C, 24624, 4);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ik1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34850i.m104235s(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m104232p(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AffiliatesToast affiliatesToast) {
        interfaceC53449i1.setValue(affiliatesToast);
        interfaceC53449i12.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m104233q(AffiliatesToast affiliatesToast, InterfaceC53449i1 interfaceC53449i1, InterfaceC1248d interfaceC1248d) {
        AffiliateButton affiliateButton;
        AffiliateButton.Action action;
        AffiliatesButtonAction affiliatesButtonAction;
        AffiliatesNavigateAction affiliatesNavigateAction;
        AffiliatesToast.Button button = affiliatesToast.getButton();
        if (button != null && (affiliateButton = button.getAffiliateButton()) != null && (action = affiliateButton.getAction()) != null && (affiliatesButtonAction = action.getAffiliatesButtonAction()) != null && (affiliatesNavigateAction = affiliatesButtonAction.getAffiliatesNavigateAction()) != null) {
            interfaceC1248d.mo3800a(affiliatesNavigateAction.getDestination());
        }
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m104234r(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m104235s(C36723b4 c36723b4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104231o(c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
