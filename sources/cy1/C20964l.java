package cy1;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3747q;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import by1.DealsTrackingToggleData;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import cy1.C20964l;
import du3.C23268a;
import ey1.C26107c;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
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
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59868b;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68032h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTrackingToggle.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aW\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcy1/n;", "uiModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onDisplayToast", "Lby1/d;", "onToggleRedirection", "Lkotlin/Function0;", "onToggleOperationComplete", "l", "(Lcy1/n;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lby1/c;", "data", "onToggleSwitch", "p", "(Lby1/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "r", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lsb3/b;", "background", "Lsb3/c;", "border", "content", "j", "(Lsb3/b;Lsb3/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "t", "(Lby1/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cy1.l */
/* loaded from: classes18.dex */
public final class C20964l {

    /* compiled from: DealsTrackingToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy1.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f72226d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f72226d = function2;
        }

        /* renamed from: a */
        public final void m61390a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1085269653, i14, -1, "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingEGDSCardContainer.<anonymous> (DealsTrackingToggle.kt:175)");
            }
            this.f72226d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m61390a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DealsTrackingToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleKt$DealsTrackingToggle$1$1", m123675f = "DealsTrackingToggle.kt", m123676l = {56}, m123677m = "invokeSuspend")
    /* renamed from: cy1.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72227d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f72228e;

        /* renamed from: f */
        public final /* synthetic */ C20966n f72229f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f72230g;

        /* compiled from: DealsTrackingToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleKt$DealsTrackingToggle$1$1$1", m123675f = "DealsTrackingToggle.kt", m123676l = {57}, m123677m = "invokeSuspend")
        /* renamed from: cy1.l$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f72231d;

            /* renamed from: e */
            public final /* synthetic */ C20966n f72232e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f72233f;

            /* compiled from: DealsTrackingToggle.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: cy1.l$b$a$a, reason: collision with other inner class name */
            public static final class C89618a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function0<Unit> f72234d;

                public C89618a(Function0<Unit> function0) {
                    this.f72234d = function0;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(NotifyToggleOperation notifyToggleOperation, Continuation<? super Unit> continuation) {
                    this.f72234d.invoke();
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C20966n c20966n, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f72232e = c20966n;
                this.f72233f = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f72232e, this.f72233f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f72231d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5605i0<NotifyToggleOperation> interfaceC5605i0M61409o = this.f72232e.m61409o();
                    C89618a c89618a = new C89618a(this.f72233f);
                    this.f72231d = 1;
                    if (interfaceC5605i0M61409o.collect(c89618a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC4126q abstractC4126q, C20966n c20966n, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f72228e = abstractC4126q;
            this.f72229f = c20966n;
            this.f72230g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f72228e, this.f72229f, this.f72230g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f72227d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q abstractC4126q = this.f72228e;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                a aVar = new a(this.f72229f, this.f72230g, null);
                this.f72227d = 1;
                if (C4124p0.m18741a(abstractC4126q, bVar, aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsTrackingToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleKt$DealsTrackingToggleLoaded$1$1", m123675f = "DealsTrackingToggle.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cy1.l$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72235d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f72236e;

        /* renamed from: f */
        public final /* synthetic */ DealsTrackingToggleData f72237f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74590v interfaceC74590v, DealsTrackingToggleData dealsTrackingToggleData, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f72236e = interfaceC74590v;
            this.f72237f = dealsTrackingToggleData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f72236e, this.f72237f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f72235d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C26107c.m77408c(this.f72236e, this.f72237f.m30495i());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsTrackingToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cy1.l$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DealsTrackingToggleData f72238d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f72239e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f72240f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(DealsTrackingToggleData dealsTrackingToggleData, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.f72238d = dealsTrackingToggleData;
            this.f72239e = function0;
            this.f72240f = function1;
        }

        /* renamed from: h */
        public static final Unit m61393h(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241675z(clearAndSetSemantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m61394g(InterfaceC3048a interfaceC3048a, int i14) {
            UIGraphicFragment.OnIcon onIcon;
            Icon icon;
            UIGraphicFragment.OnIcon onIcon2;
            Icon icon2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-654062966, i14, -1, "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleLoaded.<anonymous> (DealsTrackingToggle.kt:108)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48120B5(interfaceC3048a, i15), C42759h.m134762p(c18518c.m48112A5(interfaceC3048a, i15) + c18518c.m48120B5(interfaceC3048a, i15)));
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048a, i15));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            DealsTrackingToggleData dealsTrackingToggleData = this.f72238d;
            Function0<Unit> function0 = this.f72239e;
            Function1<String, Unit> function1 = this.f72240f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            UIGraphicFragment toggleIcon = dealsTrackingToggleData.getToggleIcon();
            EnumC59868b enumC59868bM213510a = C68032h.m213510a((toggleIcon == null || (onIcon2 = toggleIcon.getOnIcon()) == null || (icon2 = onIcon2.getIcon()) == null) ? null : icon2.getSpotLight());
            if (enumC59868bM213510a == null) {
                enumC59868bM213510a = EnumC59868b.f237984f;
            }
            EnumC59868b enumC59868b = enumC59868bM213510a;
            UIGraphicFragment toggleIcon2 = dealsTrackingToggleData.getToggleIcon();
            String token = (toggleIcon2 == null || (onIcon = toggleIcon2.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a.mo12271u(-1643288024);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048a, 0, 1) : null;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1643286994);
            if (numM195972m != null) {
                EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes = new EGDSIconSpotlightAttributes(numM195972m.intValue(), dealsTrackingToggleData.getIsEnabled(), null, enumC59868b, 4, null);
                Modifier modifierM15206a = C3519q2.m15206a(companion, "DealsTrackingToggleIcon");
                interfaceC3048a.mo12271u(1605286951);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cy1.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C20964l.d.m61393h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18472z.m46564b(eGDSIconSpotlightAttributes, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            C20964l.m61385t(dealsTrackingToggleData, null, function0, interfaceC3048a, 0, 2);
            String toastMessage = dealsTrackingToggleData.getToastMessage();
            if (toastMessage != null) {
                function1.invoke(toastMessage);
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m61394g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m61375j(final EnumC68177b enumC68177b, final EnumC68178c enumC68178c, final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1921912953);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC68177b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC68178c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1921912953, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingEGDSCardContainer (DealsTrackingToggle.kt:169)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1085269653, true, new a(function2), interfaceC3048aMo12172C, 54), 2, null), enumC68177b, null, null, enumC68178c, false, false, 108, null), C3519q2.m15206a(modifier, "DealsTrackingCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cy1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20964l.m61376k(enumC68177b, enumC68178c, modifier, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m61376k(EnumC68177b enumC68177b, EnumC68178c enumC68178c, Modifier modifier, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61375j(enumC68177b, enumC68178c, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m61377l(@org.jetbrains.annotations.NotNull final cy1.C20966n r18, androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super by1.EnumC7207d, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cy1.C20964l.m61377l(cy1.n, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m61378m(C20966n c20966n, final Context context) {
        c20966n.m61416v(new Function0() { // from class: cy1.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C20964l.m61379n(context));
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final boolean m61379n(Context context) {
        return C3747q.m16418c(context).m16421a();
    }

    /* renamed from: o */
    public static final Unit m61380o(C20966n c20966n, Modifier modifier, Function1 function1, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m61377l(c20966n, modifier, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m61381p(@NotNull final DealsTrackingToggleData data, Modifier modifier, @NotNull final Function0<Unit> onToggleSwitch, @NotNull final Function1<? super String, Unit> onDisplayToast, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onToggleSwitch, "onToggleSwitch");
        Intrinsics.checkNotNullParameter(onDisplayToast, "onDisplayToast");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-676056072);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onToggleSwitch) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDisplayToast) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-676056072, i16, -1, "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleLoaded (DealsTrackingToggle.kt:96)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1952005566);
            int i18 = i16 & 14;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | (i18 == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(tracking, data, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(data, (Function2) objMo12199O, interfaceC3048aMo12172C, i18);
            m61375j(EnumC68177b.f272714f, EnumC68178c.f272727d, modifier3, C76975c.m241308e(-654062966, true, new d(data, onToggleSwitch, onDisplayToast), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 << 3) & 896) | 3126);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cy1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20964l.m61382q(data, modifier2, onToggleSwitch, onDisplayToast, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m61382q(DealsTrackingToggleData dealsTrackingToggleData, Modifier modifier, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m61381p(dealsTrackingToggleData, modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m61383r(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1670310256);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1670310256, i16, -1, "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleLoading (DealsTrackingToggle.kt:140)");
            }
            m61375j(EnumC68177b.f272713e, EnumC68178c.f272728e, modifier2, C20953a.f72188a.m61360a(), interfaceC3048aMo12172C, ((i16 << 6) & 896) | 3126);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cy1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20964l.m61384s(modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m61384s(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m61383r(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m61385t(final by1.DealsTrackingToggleData r17, androidx.compose.p019ui.Modifier r18, final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cy1.C20964l.m61385t(by1.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m61386u(DealsTrackingToggleData dealsTrackingToggleData, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, dealsTrackingToggleData.getIsChecked() ? dealsTrackingToggleData.getCheckedAccessibilityLabel() : dealsTrackingToggleData.getUncheckedAccessibilityLabel());
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m61387v(InterfaceC74590v interfaceC74590v, DealsTrackingToggleData dealsTrackingToggleData, Function0 function0, boolean z14) {
        C26107c.m77409d(interfaceC74590v, dealsTrackingToggleData.getActionAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m61388w(DealsTrackingToggleData dealsTrackingToggleData, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m61385t(dealsTrackingToggleData, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
