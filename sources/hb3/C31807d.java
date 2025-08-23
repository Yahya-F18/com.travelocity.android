package hb3;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C90423g0;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p165d1.C21067m;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSToolTip.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a2\u0010\u000e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a2\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010#\u001a\u00020 8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0014\u0010&\u001a\u00020\t8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*²\u0006\u000e\u0010'\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010(\u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", PillElement.JSON_PROPERTY_LABEL, "", "visible", "h", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Z)Landroidx/compose/ui/Modifier;", "Lhb3/j;", "position", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhb3/j;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroid/view/View;", "parentView", "Landroidx/compose/ui/layout/w;", "coordinates", "i", "(Landroid/view/View;Landroidx/compose/ui/layout/w;)Lhb3/j;", "Ld1/m;", "size", "", "cornerRadius", "arrowHeightInPx", "Lhb3/h;", "alignment", "Landroidx/compose/ui/graphics/l1;", "j", "(JFFLhb3/h;)Landroidx/compose/ui/graphics/l1;", "Landroidx/compose/ui/graphics/Color;", "k", "(Landroidx/compose/runtime/a;I)J", "tooltipBorderColor", "l", "(Landroidx/compose/runtime/a;I)F", "tooltipBorderWidth", "isAnchorRepositioning", "currentCoordinates", "arrowPositionX", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb3.d */
/* loaded from: classes7.dex */
public final class C31807d {

    /* compiled from: EGDSToolTip.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: hb3.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TooltipPopupPosition f119512d;

        /* renamed from: e */
        public final /* synthetic */ float f119513e;

        /* renamed from: f */
        public final /* synthetic */ float f119514f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f119515g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(TooltipPopupPosition tooltipPopupPosition, float f14, float f15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f119512d = tooltipPopupPosition;
            this.f119513e = f14;
            this.f119514f = f15;
            this.f119515g = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(865726453, i14, -1, "com.expediagroup.egds.components.core.composables.util.TooltipPopup.<anonymous> (EGDSToolTip.kt:163)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            interfaceC3048a.mo12271u(-390134508);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fMo6765w1 = interfaceC42755d.mo6765w1(c18518c.m48377i1(interfaceC3048a, i15));
            interfaceC3048a.mo12262r();
            C31814k c31814k = new C31814k(fMo6765w1, interfaceC42755d.mo6765w1(this.f119514f), this.f119512d.getAlignment());
            Modifier modifierM6777c = C1882e.m6777c(C3091s.m12877b(BorderKt.m6645g(C1998d1.m7350m(Modifier.INSTANCE, this.f119513e, 0.0f, 2, null), C31807d.m94399l(interfaceC3048a, 0), C31807d.m94398k(interfaceC3048a, 0), c31814k), c18518c.m48286W3(interfaceC3048a, i15), c31814k, false, 0L, 0L, 28, null), C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), c31814k);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f119515g;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6777c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolTip.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: hb3.d$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TooltipPopupPosition f119516d;

        /* renamed from: e */
        public final /* synthetic */ float f119517e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f119518f;

        /* renamed from: g */
        public final /* synthetic */ int f119519g;

        /* renamed from: h */
        public final /* synthetic */ int f119520h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(TooltipPopupPosition tooltipPopupPosition, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f119516d = tooltipPopupPosition;
            this.f119517e = f14;
            this.f119518f = function2;
            this.f119519g = i14;
            this.f119520h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31807d.m94388a(this.f119516d, this.f119517e, this.f119518f, interfaceC3048a, C53512x1.m167679a(this.f119519g | 1), this.f119520h);
        }
    }

    /* compiled from: EGDSToolTip.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "position", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: hb3.d$c */
    public static final class c extends Lambda implements Function1<Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53429e1 f119521d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53429e1 interfaceC53429e1) {
            super(1);
            this.f119521d = interfaceC53429e1;
        }

        /* renamed from: a */
        public final void m94400a(float f14) {
            C31807d.m94389b(this.f119521d, f14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m94400a(f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToolTip.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: hb3.d$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f119522a;

        static {
            int[] iArr = new int[EnumC31811h.values().length];
            try {
                iArr[EnumC31811h.f119552e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC31811h.f119551d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f119522a = iArr;
        }
    }

    /* compiled from: EGDSToolTip.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "n", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: hb3.d$e */
    public static final class e extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f119523d;

        /* renamed from: e */
        public final /* synthetic */ String f119524e;

        /* compiled from: EGDSToolTip.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.util.EGDSToolTipKt$attachToolTip$1$1", m123675f = "EGDSToolTip.kt", m123676l = {86}, m123677m = "invokeSuspend")
        /* renamed from: hb3.d$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f119525d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<InterfaceC3348w> f119526e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f119527f;

            /* renamed from: g */
            public final /* synthetic */ View f119528g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<TooltipPopupPosition> f119529h;

            /* compiled from: EGDSToolTip.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "g", "()Landroidx/compose/ui/layout/w;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: hb3.d$e$a$a, reason: collision with other inner class name */
            public static final class C89753a extends Lambda implements Function0<InterfaceC3348w> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53449i1<InterfaceC3348w> f119530d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89753a(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1) {
                    super(0);
                    this.f119530d = interfaceC53449i1;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: g, reason: merged with bridge method [inline-methods] */
                public final InterfaceC3348w invoke() {
                    return e.m94411y(this.f119530d);
                }
            }

            /* compiled from: EGDSToolTip.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Landroidx/compose/ui/layout/w;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.util.EGDSToolTipKt$attachToolTip$1$1$2", m123675f = "EGDSToolTip.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: hb3.d$e$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super InterfaceC3348w>, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f119531d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f119532e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f119532e = interfaceC53449i1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new b(this.f119532e, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC5606j<? super InterfaceC3348w> interfaceC5606j, Continuation<? super Unit> continuation) {
                    return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f119531d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    e.m94408v(this.f119532e, true);
                    return Unit.f159932a;
                }
            }

            /* compiled from: EGDSToolTip.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", "<anonymous>", "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.util.EGDSToolTipKt$attachToolTip$1$1$3", m123675f = "EGDSToolTip.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: hb3.d$e$a$c */
            public static final class c extends SuspendLambda implements Function2<InterfaceC3348w, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f119533d;

                /* renamed from: e */
                public final /* synthetic */ View f119534e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC53449i1<InterfaceC3348w> f119535f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53449i1<TooltipPopupPosition> f119536g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f119537h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(View view, InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1, InterfaceC53449i1<TooltipPopupPosition> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f119534e = view;
                    this.f119535f = interfaceC53449i1;
                    this.f119536g = interfaceC53449i12;
                    this.f119537h = interfaceC53449i13;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new c(this.f119534e, this.f119535f, this.f119536g, this.f119537h, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f119533d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    e.m94410x(this.f119536g, C31807d.m94396i(this.f119534e, e.m94411y(this.f119535f)));
                    e.m94408v(this.f119537h, false);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC3348w interfaceC3348w, Continuation<? super Unit> continuation) {
                    return ((c) create(interfaceC3348w, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, View view, InterfaceC53449i1<TooltipPopupPosition> interfaceC53449i13, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f119526e = interfaceC53449i1;
                this.f119527f = interfaceC53449i12;
                this.f119528g = view;
                this.f119529h = interfaceC53449i13;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f119526e, this.f119527f, this.f119528g, this.f119529h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f119525d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25705r = C5608k.m25705r(C5608k.m25671V(C53493s2.m167632s(new C89753a(this.f119526e)), new b(this.f119527f, null)), 200L);
                    c cVar = new c(this.f119528g, this.f119526e, this.f119529h, this.f119527f, null);
                    this.f119525d = 1;
                    if (C5608k.m25696k(interfaceC5604iM25705r, cVar, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSToolTip.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/animation/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/g;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: hb3.d$e$b */
        public static final class b extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<TooltipPopupPosition> f119538d;

            /* renamed from: e */
            public final /* synthetic */ String f119539e;

            /* compiled from: EGDSToolTip.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: hb3.d$e$b$a */
            public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ String f119540d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(String str) {
                    super(2);
                    this.f119540d = str;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-851803092, i14, -1, "com.expediagroup.egds.components.core.composables.util.attachToolTip.<anonymous>.<anonymous>.<anonymous> (EGDSToolTip.kt:97)");
                    }
                    Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
                    C18465v0.m46468a(this.f119540d, new AbstractC52073a.d(null, null, 0, null, 15, null), modifierM7348k, 0, 0, null, interfaceC3048a, 0, 56);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC53449i1<TooltipPopupPosition> interfaceC53449i1, String str) {
                super(3);
                this.f119538d = interfaceC53449i1;
                this.f119539e = str;
            }

            /* renamed from: a */
            public final void m94415a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1816023388, i14, -1, "com.expediagroup.egds.components.core.composables.util.attachToolTip.<anonymous>.<anonymous> (EGDSToolTip.kt:96)");
                }
                C31807d.m94388a(e.m94409w(this.f119538d), 0.0f, C76975c.m241308e(-851803092, true, new a(this.f119539e), interfaceC3048a, 54), interfaceC3048a, 384, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                m94415a(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSToolTip.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "coordinates", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: hb3.d$e$c */
        public static final class c extends Lambda implements Function1<InterfaceC3348w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<InterfaceC3348w> f119541d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1) {
                super(1);
                this.f119541d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m94416a(@NotNull InterfaceC3348w coordinates) {
                Intrinsics.checkNotNullParameter(coordinates, "coordinates");
                e.m94401C(this.f119541d, coordinates);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
                m94416a(interfaceC3348w);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, String str) {
            super(3);
            this.f119523d = z14;
            this.f119524e = str;
        }

        /* renamed from: C */
        public static final void m94401C(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1, InterfaceC3348w interfaceC3348w) {
            interfaceC53449i1.setValue(interfaceC3348w);
        }

        /* renamed from: r */
        private static final boolean m94407r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: v */
        public static final void m94408v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: w */
        public static final TooltipPopupPosition m94409w(InterfaceC53449i1<TooltipPopupPosition> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: x */
        public static final void m94410x(InterfaceC53449i1<TooltipPopupPosition> interfaceC53449i1, TooltipPopupPosition tooltipPopupPosition) {
            interfaceC53449i1.setValue(tooltipPopupPosition);
        }

        /* renamed from: y */
        public static final InterfaceC3348w m94411y(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m94412n(modifier, interfaceC3048a, num.intValue());
        }

        @NotNull
        /* renamed from: n */
        public final Modifier m94412n(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM14150a;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(889676471);
            if (C3049b.m12463J()) {
                C3049b.m12472S(889676471, i14, -1, "com.expediagroup.egds.components.core.composables.util.attachToolTip.<anonymous> (EGDSToolTip.kt:66)");
            }
            if (this.f119523d) {
                View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
                interfaceC3048a.mo12271u(-712334184);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-712332310);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(new TooltipPopupPosition(0L, null, 0.0f, 7, null), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-712329556);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-712325562);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new c(interfaceC53449i13);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O4);
                C90423g0.m167427g(Unit.f159932a, new a(interfaceC53449i13, interfaceC53449i1, view, interfaceC53449i12, null), interfaceC3048a, 70);
                C1811f.m6367g(!m94407r(interfaceC53449i1), null, C1836s.m6522o(C76914j.m240974n(2000, 0, null, 6, null), 0.0f, 2, null), C1836s.m6524q(C76914j.m240974n(0, 0, null, 6, null), 0.0f, 2, null), null, C76975c.m241308e(-1816023388, true, new b(interfaceC53449i12, this.f119524e), interfaceC3048a, 54), interfaceC3048a, 200064, 18);
            } else {
                modifierM14150a = composed;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94388a(@org.jetbrains.annotations.NotNull hb3.TooltipPopupPosition r23, float r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb3.C31807d.m94388a(hb3.j, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m94389b(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    @NotNull
    /* renamed from: h */
    public static final Modifier m94395h(@NotNull Modifier modifier, @NotNull String label, boolean z14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        return C3093f.m12880c(modifier, null, new e(z14, label), 1, null);
    }

    /* renamed from: i */
    public static final TooltipPopupPosition m94396i(View view, InterfaceC3348w interfaceC3348w) {
        if (interfaceC3348w == null) {
            return new TooltipPopupPosition(0L, null, 0.0f, 7, null);
        }
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        C21063i c21063iM14158c = C3350x.m14158c(interfaceC3348w);
        float fM61933r = c21063iM14158c.m61933r() - rect.top;
        float fM61924i = (rect.bottom - r2) - c21063iM14158c.m61924i();
        float fM61931p = c21063iM14158c.m61931p() - ((c21063iM14158c.m61931p() - c21063iM14158c.m61930o()) / 2);
        float fCenterX = fM61931p - rect.centerX();
        if (fM61933r < fM61924i) {
            return new TooltipPopupPosition(C42766o.m134819a((int) fCenterX, C42769r.m134845f(interfaceC3348w.mo14052b())), EnumC31811h.f119552e, fM61931p, null);
        }
        return new TooltipPopupPosition(C42766o.m134819a((int) fCenterX, -C42769r.m134845f(interfaceC3348w.mo14052b())), EnumC31811h.f119551d, fM61931p, null);
    }

    /* renamed from: j */
    public static final InterfaceC3195l1 m94397j(long j14, float f14, float f15, EnumC31811h enumC31811h) {
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        float fM61968i = C21067m.m61968i(j14);
        float fM61966g = C21067m.m61966g(j14);
        float f16 = 2;
        float f17 = fM61968i / f16;
        interfaceC3195l1M13537a.reset();
        float f18 = f16 * f14;
        interfaceC3195l1M13537a.mo13472j(new C21063i(0.0f, 0.0f, f18, f18), 180.0f, 90.0f, false);
        if (enumC31811h == EnumC31811h.f119552e) {
            interfaceC3195l1M13537a.mo13465b(f17 - f15, 0.0f);
            interfaceC3195l1M13537a.mo13465b(f17, -f15);
            interfaceC3195l1M13537a.mo13465b(f17 + f15, 0.0f);
            interfaceC3195l1M13537a.mo13465b(fM61968i - f14, 0.0f);
        } else {
            interfaceC3195l1M13537a.mo13465b(fM61968i - f14, 0.0f);
        }
        float f19 = fM61968i - f18;
        interfaceC3195l1M13537a.mo13472j(new C21063i(f19, 0.0f, fM61968i, f18), 270.0f, 90.0f, false);
        interfaceC3195l1M13537a.mo13465b(fM61968i, fM61966g - f14);
        float f24 = fM61966g - f18;
        interfaceC3195l1M13537a.mo13472j(new C21063i(f19, f24, fM61968i, fM61966g), 0.0f, 90.0f, false);
        if (enumC31811h == EnumC31811h.f119551d) {
            interfaceC3195l1M13537a.mo13465b(f17 + f15, fM61966g);
            interfaceC3195l1M13537a.mo13465b(f17, fM61966g + f15);
            interfaceC3195l1M13537a.mo13465b(f17 - f15, fM61966g);
            interfaceC3195l1M13537a.mo13465b(f14, fM61966g);
        } else {
            interfaceC3195l1M13537a.mo13465b(f14, fM61966g);
        }
        interfaceC3195l1M13537a.mo13472j(new C21063i(0.0f, f24, f18, fM61966g), 90.0f, 90.0f, false);
        interfaceC3195l1M13537a.mo13465b(0.0f, f14);
        interfaceC3195l1M13537a.close();
        return interfaceC3195l1M13537a;
    }

    @JvmName
    /* renamed from: k */
    public static final long m94398k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1522932362);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1522932362, i14, -1, "com.expediagroup.egds.components.core.composables.util.<get-tooltipBorderColor> (EGDSToolTip.kt:57)");
        }
        long jM47402Zh = C18516a.f60310a.m47402Zh(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47402Zh;
    }

    @JvmName
    /* renamed from: l */
    public static final float m94399l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(629763873);
        if (C3049b.m12463J()) {
            C3049b.m12472S(629763873, i14, -1, "com.expediagroup.egds.components.core.composables.util.<get-tooltipBorderWidth> (EGDSToolTip.kt:58)");
        }
        float fM48396k4 = C18518c.f60317a.m48396k4(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48396k4;
    }
}
