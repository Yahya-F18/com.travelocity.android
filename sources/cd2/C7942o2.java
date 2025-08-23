package cd2;

import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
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
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lp0;
import md0.vr0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.ProductCardSheetListContent;
import p497oy.ShoppingProductCardSheet;
import p497oy.ShoppingProductCardSheetListBodySection;
import p658v0.C76975c;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import za3.C87005e;

/* compiled from: ShoppingJoinListContainerInteractions.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\u001aO\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0018\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001d\u001a\u00020\n2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aC\u0010 \u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b \u0010!\u001a\u0019\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\"¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"", "actionId", "Lcd2/k;", "card", "", "isVisible", "isMapCard", "Lxv3/o0;", "scope", "Lkotlin/Function0;", "", "onClose", "B", "(Ljava/lang/String;Lcd2/k;ZZLxv3/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Loy/c1$m0;", "overlay", "Loy/c1$l;", "content", "Lcq1/j;", "bottomSheetDialogHelper", Defaults.ABLY_VERSION_PARAM, "(Loy/c1$m0;Loy/c1$l;ZLxv3/o0;Lcq1/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Loy/za;", "contentData", "J", "(Lkotlin/jvm/functions/Function0;Loy/za;Landroidx/compose/runtime/a;I)V", "", "Loy/za$a;", "body", "R", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "toolbarTitle", "N", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lxv3/o0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "X", "()Ljava/util/Map;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.o2 */
/* loaded from: classes19.dex */
public final class C7942o2 {

    /* compiled from: ShoppingJoinListContainerInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinListContainerInteractionsKt$ShoppingJoinListOverlays$bottomSheetDialogClickHandler$1$1$1", m123675f = "ShoppingJoinListContainerInteractions.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cd2.o2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40766d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f40767e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f40768f;

        /* renamed from: g */
        public final /* synthetic */ ProductCardSheetListContent f40769g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f40770h;

        /* compiled from: ShoppingJoinListContainerInteractions.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cd2.o2$a$a, reason: collision with other inner class name */
        public static final class C89355a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f40771d;

            /* renamed from: e */
            public final /* synthetic */ ProductCardSheetListContent f40772e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f40773f;

            /* compiled from: ShoppingJoinListContainerInteractions.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: cd2.o2$a$a$a, reason: collision with other inner class name */
            public static final class C89356a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ ProductCardSheetListContent f40774d;

                public C89356a(ProductCardSheetListContent productCardSheetListContent) {
                    this.f40774d = productCardSheetListContent;
                }

                /* renamed from: a */
                public final void m32655a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1298511175, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinListOverlays.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShoppingJoinListContainerInteractions.kt:125)");
                    }
                    C7942o2.m32621R(this.f40774d.m184571a(), interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m32655a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public C89355a(Function0<Unit> function0, ProductCardSheetListContent productCardSheetListContent, InterfaceC84103o0 interfaceC84103o0) {
                this.f40771d = function0;
                this.f40772e = productCardSheetListContent;
                this.f40773f = interfaceC84103o0;
            }

            /* renamed from: a */
            public final void m32654a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-362034060, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinListOverlays.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShoppingJoinListContainerInteractions.kt:120)");
                }
                C7942o2.m32617N(this.f40771d, this.f40772e.getTitle(), this.f40773f, C76975c.m241308e(-1298511175, true, new C89356a(this.f40772e), interfaceC3048a, 54), interfaceC3048a, 3072, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m32654a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20475j c20475j, Function0<Unit> function0, ProductCardSheetListContent productCardSheetListContent, InterfaceC84103o0 interfaceC84103o0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40767e = c20475j;
            this.f40768f = function0;
            this.f40769g = productCardSheetListContent;
            this.f40770h = interfaceC84103o0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f40767e, this.f40768f, this.f40769g, this.f40770h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40766d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C20475j.m59705i(this.f40767e, new BottomSheetDialogData(null, C76975c.m241306c(-362034060, true, new C89355a(this.f40768f, this.f40769g, this.f40770h)), 0, 5, null), false, false, 6, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingJoinListContainerInteractions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.o2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductCardSheetListContent f40775d;

        public b(ProductCardSheetListContent productCardSheetListContent) {
            this.f40775d = productCardSheetListContent;
        }

        /* renamed from: a */
        public final void m32656a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1880065325, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinOverlayCenteredSheet.<anonymous> (ShoppingJoinListContainerInteractions.kt:167)");
            }
            C7942o2.m32621R(this.f40775d.m184571a(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m32656a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingJoinListContainerInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinListContainerInteractionsKt$ShoppingScalingBottomSheet$2$1", m123675f = "ShoppingJoinListContainerInteractions.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cd2.o2$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40776d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f40777e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f40778f;

        /* compiled from: ShoppingJoinListContainerInteractions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinListContainerInteractionsKt$ShoppingScalingBottomSheet$2$1$1", m123675f = "ShoppingJoinListContainerInteractions.kt", m123676l = {235}, m123677m = "invokeSuspend")
        /* renamed from: cd2.o2$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f40779d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f40780e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40780e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40780e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f40779d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f40780e;
                    this.f40779d = 1;
                    if (c2738f2.m10814n(this) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f40777e = interfaceC84103o0;
            this.f40778f = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f40777e, this.f40778f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40776d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f40777e, null, null, new a(this.f40778f, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingJoinListContainerInteractions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.o2$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f40781d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f40781d = function2;
        }

        /* renamed from: a */
        public final void m32657a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-665822138, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.ShoppingScalingBottomSheet.<anonymous> (ShoppingJoinListContainerInteractions.kt:244)");
            }
            this.f40781d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m32657a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingJoinListContainerInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinListContainerInteractionsKt$ShoppingScalingContents$2$1$1", m123675f = "ShoppingJoinListContainerInteractions.kt", m123676l = {193}, m123677m = "invokeSuspend")
    /* renamed from: cd2.o2$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40782d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f40783e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f40784f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<Boolean> interfaceC53449i1, C3143y c3143y, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f40783e = interfaceC53449i1;
            this.f40784f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f40783e, this.f40784f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f40782d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f40783e.getValue().booleanValue()) {
                    this.f40782d = 1;
                    if (C84143y0.m264760b(1000L, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f40784f.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingJoinListContainerInteractions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.o2$f */
    public /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40785a;

        static {
            int[] iArr = new int[lp0.values().length];
            try {
                iArr[lp0.f195140g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lp0.f195141h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40785a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m32604A(LodgingCard.Overlay overlay, LodgingCard.Content content, boolean z14, InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32649v(overlay, content, z14, interfaceC84103o0, c20475j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32605B(@org.jetbrains.annotations.NotNull final java.lang.String r18, final cd2.LodgingCardData r19, boolean r20, boolean r21, xv3.InterfaceC84103o0 r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd2.C7942o2.m32605B(java.lang.String, cd2.k, boolean, boolean, xv3.o0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m32606C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m32607D(LodgingCard.Overlay overlay, Function0 function0, InterfaceC74590v interfaceC74590v, boolean z14) {
        ShoppingProductCardSheet.CloseAnalytics closeAnalytics;
        ShoppingProductCardSheet shoppingProductCardSheet = overlay.getProductCardOverLay().getOverlay().getShoppingProductCardSheet();
        if (shoppingProductCardSheet != null && (closeAnalytics = shoppingProductCardSheet.getCloseAnalytics()) != null) {
            interfaceC74590v.trackEvent(closeAnalytics.getReferrerId(), closeAnalytics.getLinkName(), vr0.f205000g.toString(), z14 ? m32627X() : C41077t.m123590j());
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m32608E(String str, LodgingCardData lodgingCardData, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32605B(str, lodgingCardData, z14, z15, interfaceC84103o0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m32609F(String str, LodgingCardData lodgingCardData, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32605B(str, lodgingCardData, z14, z15, interfaceC84103o0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m32610G(String str, LodgingCardData lodgingCardData, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32605B(str, lodgingCardData, z14, z15, interfaceC84103o0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m32611H(String str, LodgingCardData lodgingCardData, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32605B(str, lodgingCardData, z14, z15, interfaceC84103o0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m32612I(String str, LodgingCardData lodgingCardData, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32605B(str, lodgingCardData, z14, z15, interfaceC84103o0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m32613J(final Function0<Unit> function0, final ProductCardSheetListContent productCardSheetListContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-54912633);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productCardSheetListContent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-54912633, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.ShoppingJoinOverlayCenteredSheet (ShoppingJoinListContainerInteractions.kt:156)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(C3519q2.m15206a(Modifier.INSTANCE, "HotelCardCenterSheetDisclaimerTag"), 0.0f, 1, null);
            String strValueOf = String.valueOf(productCardSheetListContent.getTitle());
            interfaceC3048aMo12172C.mo12271u(-1581740270);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: cd2.w1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7942o2.m32614K(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e(strValueOf, (Function0) objMo12199O, null, null, null, null, true, C76975c.m241308e(1880065325, true, new b(productCardSheetListContent), interfaceC3048aMo12172C, 54), 60, null);
            EnumC7989c enumC7989c = EnumC7989c.f41017g;
            interfaceC3048aMo12172C.mo12271u(-1581745806);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: cd2.x1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7942o2.m32615L(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87005e.m273033a(eVar, modifierM7569d, false, enumC7989c, (Function0) objMo12199O2, interfaceC3048aMo12172C, AbstractC7990d.e.f41035o | 3120, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cd2.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7942o2.m32616M(function0, productCardSheetListContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m32614K(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m32615L(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m32616M(Function0 function0, ProductCardSheetListContent productCardSheetListContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32613J(function0, productCardSheetListContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d0  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32617N(kotlin.jvm.functions.Function0<kotlin.Unit> r26, java.lang.String r27, xv3.InterfaceC84103o0 r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd2.C7942o2.m32617N(kotlin.jvm.functions.Function0, java.lang.String, xv3.o0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m32618O() {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m32619P(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m32620Q(Function0 function0, String str, InterfaceC84103o0 interfaceC84103o0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m32617N(function0, str, interfaceC84103o0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m32621R(final List<ProductCardSheetListContent.Body> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1860190118);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1860190118, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.ShoppingScalingContents (ShoppingJoinListContainerInteractions.kt:178)");
            }
            if (list == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cd2.c2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C7942o2.m32622S(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "HotelCardDisclaimerContentTestTag"), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            interfaceC3048aMo12172C.mo12271u(-2143773756);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2143771959);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-2143769777);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new e(interfaceC53449i12, c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-2143764245);
            for (ProductCardSheetListContent.Body body : list) {
                interfaceC3048aMo12172C.mo12271u(-2143761186);
                int i16 = 0;
                for (Object obj : body.getShoppingProductCardSheetListBodySection().getItems().m184014a()) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    ShoppingProductCardSheetListBodySection.ListItem listItem = (ShoppingProductCardSheetListBodySection.ListItem) obj;
                    if (i16 == 0) {
                        interfaceC3048aMo12172C.mo12271u(-951755125);
                        Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, c3143y), true, null, 2, null);
                        interfaceC3048aMo12172C.mo12271u(1354778557);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: cd2.d2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C7942o2.m32623T(interfaceC53449i12, (InterfaceC3348w) obj2);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC53449i1 = interfaceC53449i12;
                        C18465v0.m46468a(listItem.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3343t0.m14150a(modifierM6657c, (Function1) objMo12199O4), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC53449i1 = interfaceC53449i12;
                        interfaceC3048aMo12172C.mo12271u(-951295860);
                        C18465v0.m46468a(listItem.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    i16 = i17;
                    interfaceC53449i12 = interfaceC53449i1;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: cd2.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C7942o2.m32624U(list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m32622S(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32621R(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m32623T(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m32624U(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32621R(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: X */
    public static final Map<String, String> m32627X() {
        return C41077t.m123594n(TuplesKt.m122991a("userInterface", "{\"componentId\": \"lodging-card-on-map\" , \"componentName\": \"Lodging card on map\"}"), TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0123  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32649v(final p497oy.LodgingCard.Overlay r17, final p497oy.LodgingCard.Content r18, boolean r19, xv3.InterfaceC84103o0 r20, final kotlin.C20475j r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd2.C7942o2.m32649v(oy.c1$m0, oy.c1$l, boolean, xv3.o0, cq1.j, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m32650w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m32651x(LodgingCard.Overlay overlay, LodgingCard.Content content, boolean z14, InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32649v(overlay, content, z14, interfaceC84103o0, c20475j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m32652y(LodgingCard.Overlay overlay, LodgingCard.Content content, boolean z14, InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32649v(overlay, content, z14, interfaceC84103o0, c20475j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m32653z(InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, Function0 function0, ProductCardSheetListContent productCardSheetListContent) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c20475j, function0, productCardSheetListContent, interfaceC84103o0, null), 3, null);
        return Unit.f159932a;
    }
}
