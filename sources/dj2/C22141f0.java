package dj2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2809s0;
import androidx.compose.material.C2813t;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.AndroidPopup_androidKt;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18441l0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import cz.ReviewHeader;
import dj2.C22141f0;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kb2.TripsViewData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import pc3.EnumC59867a;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsInlineActionToast;
import s30.TripsToast;
import sb3.AbstractC68185j;
import sb3.EnumC68186k;
import sb3.EnumC68193r;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyUtils.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000f\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aT\u0010\u0018\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\rH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aT\u0010\u001a\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\rH\u0001¢\u0006\u0004\b\u001a\u0010\u0019\u001a7\u0010\"\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001b2\b\b\u0002\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b\"\u0010#\u001a?\u0010(\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0001¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"", "title", "rating", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "", "ratingPercentage", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "t", "(Landroidx/compose/runtime/a;I)V", "Lcz/t$g;", "link", "Lkotlin/Function1;", "onClick", "l", "(Lcz/t$g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "Lkotlin/Function0;", "dismiss", "Lkotlin/ParameterName;", "name", "url", "launchUrl", "o", "(Ljava/lang/String;Lcz/t$g;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "r", "Ln0/i1;", "", "showLoading", "Lkb2/k2;", "tripsViewData", "Landroidx/compose/ui/Modifier;", "modifier", "x", "(Ln0/i1;Ln0/i1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ls30/zn;", "tripsToast", "onDismiss", "onActionPerformed", "B", "(Landroidx/compose/ui/Modifier;Ls30/zn;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.f0 */
/* loaded from: classes2.dex */
public final class C22141f0 {

    /* compiled from: PropertyUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.f0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f76468d;

        /* renamed from: e */
        public final /* synthetic */ ReviewHeader.ReviewDisclaimerUrl f76469e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f76470f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f76471g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.f76468d = str;
            this.f76469e = reviewDisclaimerUrl;
            this.f76470f = function0;
            this.f76471g = function1;
        }

        /* renamed from: a */
        public final void m64849a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1749946577, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.DisclaimerPopup.<anonymous> (PropertyUtils.kt:128)");
            }
            C22141f0.m64840r(this.f76468d, this.f76469e, this.f76470f, this.f76471g, interfaceC3048a, ReviewHeader.ReviewDisclaimerUrl.f72421c << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64849a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dj2.f0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f76472d;

        /* renamed from: e */
        public final /* synthetic */ String f76473e;

        /* renamed from: f */
        public final /* synthetic */ ReviewHeader.ReviewDisclaimerUrl f76474f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f76475g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<Unit> function0, String str, ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl, Function1<? super String, Unit> function1) {
            this.f76472d = function0;
            this.f76473e = str;
            this.f76474f = reviewDisclaimerUrl;
            this.f76475g = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m64851h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m64852g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-583892212, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.DisclaimerPopupCardContent.<anonymous> (PropertyUtils.kt:147)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            final Function0<Unit> function0 = this.f76472d;
            String str = this.f76473e;
            ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl = this.f76474f;
            Function1<String, Unit> function1 = this.f76475g;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 4, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (str == null) {
                str = "";
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "disclaimerTextTestTag"), 0, 0, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            C22141f0.m64834l(reviewDisclaimerUrl, function1, interfaceC3048a, ReviewHeader.ReviewDisclaimerUrl.f72421c);
            interfaceC3048a.mo12244l();
            int i16 = C18515R.drawable.icon__close;
            EnumC59867a enumC59867a = EnumC59867a.f237975f;
            int i17 = C18515R.color.card__icon__fill_color;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7557A(companion, c18518c.m48279V4(interfaceC3048a, i15)), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), "disclaimerCloseIconTestTag");
            interfaceC3048a.mo12271u(-515695484);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dj2.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22141f0.b.m64851h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18470y.m46500a(i16, enumC59867a, C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null), "Close", Integer.valueOf(i17), interfaceC3048a, 3120, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64852g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertyUtilsKt$PropertySaveUnSaveToTripToast$1$1$1$1", m123675f = "PropertyUtils.kt", m123676l = {222}, m123677m = "invokeSuspend")
    /* renamed from: dj2.f0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76476d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f76477e;

        /* renamed from: f */
        public final /* synthetic */ TripsToast f76478f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f76479g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f76480h;

        /* compiled from: PropertyUtils.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dj2.f0$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f76481a;

            static {
                int[] iArr = new int[EnumC2754i3.values().length];
                try {
                    iArr[EnumC2754i3.Dismissed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2754i3.ActionPerformed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f76481a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2749h3 c2749h3, TripsToast tripsToast, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f76477e = c2749h3;
            this.f76478f = tripsToast;
            this.f76479g = function0;
            this.f76480h = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f76477e, this.f76478f, this.f76479g, this.f76480h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsInlineActionToast.Button button;
            TripsButton tripsButton;
            TripsButtonFields tripsButtonFields;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f76476d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f76477e;
                String primary = this.f76478f.getPrimary();
                TripsInlineActionToast tripsInlineActionToast = this.f76478f.getTripsInlineActionToast();
                String primary2 = (tripsInlineActionToast == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (tripsButtonFields = tripsButton.getTripsButtonFields()) == null) ? null : tripsButtonFields.getPrimary();
                EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
                this.f76476d = 1;
                obj = c2749h3.m10862d(primary, primary2, enumC2739f3, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            int i15 = a.f76481a[((EnumC2754i3) obj).ordinal()];
            if (i15 == 1) {
                this.f76479g.invoke();
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f76480h.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m64820A(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64846x(interfaceC53449i1, interfaceC53449i12, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m64821B(Modifier modifier, final TripsToast tripsToast, @NotNull final Function0<Unit> onDismiss, @NotNull final Function0<Unit> onActionPerformed, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Object cVar;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onActionPerformed, "onActionPerformed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-689238020);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripsToast) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onActionPerformed) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-689238020, i18, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertySaveUnSaveToTripToast (PropertyUtils.kt:210)");
            }
            interfaceC3048aMo12172C.mo12271u(-899656130);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            Modifier modifierM15206a = C3519q2.m15206a(modifier5, "TripSaveToastTestTag");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18467w0.m46480b(null, c2749h3, EnumC68193r.f272843e, interfaceC3048aMo12172C, 432, 1);
            interfaceC3048aMo12172C.mo12271u(976179899);
            if (tripsToast == null) {
                modifier3 = modifier5;
            } else {
                interfaceC3048aMo12172C.mo12271u(2061739249);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsToast) | ((i18 & 896) == 256) | ((i18 & 7168) == 2048);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    modifier3 = modifier5;
                    cVar = new c(c2749h3, tripsToast, onDismiss, onActionPerformed, null);
                    interfaceC3048aMo12172C.mo12187I(cVar);
                } else {
                    cVar = objMo12199O3;
                    modifier3 = modifier5;
                }
                interfaceC3048aMo12172C.mo12262r();
                C84086k.m264625d(coroutineScope, null, null, (Function2) cVar, 3, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22141f0.m64822C(modifier4, tripsToast, onDismiss, onActionPerformed, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m64822C(Modifier modifier, TripsToast tripsToast, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64821B(modifier, tripsToast, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64834l(final cz.ReviewHeader.ReviewDisclaimerUrl r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj2.C22141f0.m64834l(cz.t$g, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: m */
    public static final Unit m64835m(Function1 function1, ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl) {
        function1.invoke(reviewDisclaimerUrl.getLink().getUri().getValue());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m64836n(ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64834l(reviewDisclaimerUrl, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m64837o(final String str, final ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl, @NotNull final Function0<Unit> dismiss, @NotNull final Function1<? super String, Unit> launchUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-707629556);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(reviewDisclaimerUrl) : interfaceC3048aMo12172C.mo12203Q(reviewDisclaimerUrl) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismiss) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-707629556, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.DisclaimerPopup (PropertyUtils.kt:115)");
            }
            C3640n c3640n = new C3640n(true, false, false, false, 14, (DefaultConstructorMarker) null);
            interfaceC3048aMo12172C.mo12271u(1052032454);
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fMo6765w1 = interfaceC42755d.mo6765w1(c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1052036077);
            InterfaceC42755d interfaceC42755d2 = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            float fMo6765w12 = interfaceC42755d2.mo6765w1(c18518c.m48474u2(interfaceC3048aMo12172C, i16)) + interfaceC42755d2.mo6765w1(c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12262r();
            long jM134819a = C42766o.m134819a((int) fMo6765w1, (int) fMo6765w12);
            interfaceC3048aMo12172C.mo12271u(1052041469);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dj2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22141f0.m64838p(dismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AndroidPopup_androidKt.m15493c(null, jM134819a, (Function0) objMo12199O, c3640n, C76975c.m241308e(-1749946577, true, new a(str, reviewDisclaimerUrl, dismiss, launchUrl), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 27648, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22141f0.m64839q(str, reviewDisclaimerUrl, dismiss, launchUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m64838p(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m64839q(String str, ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64837o(str, reviewDisclaimerUrl, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m64840r(final String str, final ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl, @NotNull final Function0<Unit> dismiss, @NotNull final Function1<? super String, Unit> launchUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1424424169);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(reviewDisclaimerUrl) : interfaceC3048aMo12172C.mo12203Q(reviewDisclaimerUrl) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismiss) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1424424169, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.DisclaimerPopupCardContent (PropertyUtils.kt:138)");
            }
            C2813t.m11183a(C2043r1.m7572g(C3519q2.m15206a(Modifier.INSTANCE, "disclaimerCardContentTestTag"), 0.75f), C2329e.m8720d(C18518c.f60317a.m48115B0(interfaceC3048aMo12172C, C18518c.f60318b)), C18516a.f60310a.m47206S3(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, C18526k.f60332a.m48612e(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), C76975c.m241308e(-583892212, true, new b(dismiss, str, reviewDisclaimerUrl, launchUrl), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22141f0.m64841s(str, reviewDisclaimerUrl, dismiss, launchUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m64841s(String str, ReviewHeader.ReviewDisclaimerUrl reviewDisclaimerUrl, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64840r(str, reviewDisclaimerUrl, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m64842t(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1736236100);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1736236100, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.HorizontalRowDivider (PropertyUtils.kt:74)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2809s0.m11172a(C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i15), 5, null), "reviewListItemDividerTestTag"), Color.INSTANCE.m13135e(), C42759h.m134762p(1), 0.0f, interfaceC3048aMo12172C, 432, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22141f0.m64843u(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m64843u(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64842t(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m64844v(@NotNull final String title, @NotNull final String rating, final String str, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(rating, "rating");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1884237365);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(rating) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1884237365, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ProgressIndicator (PropertyUtils.kt:58)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            int i18 = i16 << 3;
            C18441l0.m46064a(C3519q2.m15206a(companion, "ProgressIndicatorTestTag"), title, rating, i14 / 100.0f, EnumC68186k.f272787g, title + ", " + str, interfaceC3048aMo12172C, (i18 & 896) | (i18 & 112) | 24582, 0);
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22141f0.m64845w(title, rating, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m64845w(String str, String str2, String str3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64844v(str, str2, str3, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m64846x(@NotNull final InterfaceC53449i1<Boolean> showLoading, @NotNull final InterfaceC53449i1<TripsViewData> tripsViewData, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-179714828);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(showLoading) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(tripsViewData) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-179714828, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertyLoadingAndToastContainer (PropertyUtils.kt:186)");
            }
            interfaceC3048aMo12172C.mo12271u(1785802053);
            if (showLoading.getValue().booleanValue()) {
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(modifier4, "TripSaveLoadingTestTag"), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            final TripsViewData value = tripsViewData.getValue();
            if (value == null) {
                modifier2 = modifier4;
            } else {
                TripsToast toast = value.getToast();
                interfaceC3048aMo12172C.mo12271u(-1057795640);
                int i18 = i16 & 112;
                boolean z14 = i18 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: dj2.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22141f0.m64847y(tripsViewData);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1057794548);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(value) | (i18 == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: dj2.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22141f0.m64848z(value, tripsViewData);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier4;
                m64821B(modifier2, toast, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i16 >> 6) & 14, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22141f0.m64820A(showLoading, tripsViewData, modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m64847y(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m64848z(TripsViewData tripsViewData, InterfaceC53449i1 interfaceC53449i1) {
        Function0<Unit> function0M116740c = tripsViewData.m116740c();
        if (function0M116740c != null) {
            function0M116740c.invoke();
        }
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }
}
