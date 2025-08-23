package lp1;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.composable.C9060w;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37206a1;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp1.C41426f;
import kp1.C41465y0;
import kp1.InterfaceC41421c0;
import ld3.C43635d;
import ld3.EnumC43634c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import rz2.C66903q;
import tz2.AbstractC74583o;
import uo1.C76115c;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: SmartFormCollapsibleModuleFullSheet.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001am\u0010\r\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a_\u0010\u0011\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0085\u0001\u0010\u001c\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010 \u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b \u0010!\u001aY\u0010%\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0002¢\u0006\u0004\b%\u0010&¨\u0006*²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010)\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lkp1/c0;", "sections", "Lkotlin/Function0;", "", "onSaveButtonClick", "", "smartFormSheetToolBarTitle", "updateCtaState", "onCancelButtonClick", "Ljm1/b2;", "validationError", "getBookingIdentifier", "j", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljm1/b2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "isSheetDismissed", "p", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "updateSheetContentHeight", "Landroidx/compose/ui/platform/p2;", "keyboardController", "Ll2/h;", "sheetContentHeight", "x", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/p2;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "scope", "D", "(Landroidx/compose/ui/platform/p2;Lxv3/o0;Lkotlin/jvm/functions/Function0;)V", "isDynamicErrorUpdateEnabled", "Lvj0/d;", "signalProvider", "E", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLvj0/d;Lkotlin/jvm/functions/Function0;)V", "navigationBarHeight", "keyboardHeight", "isSmallScreenDevice", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lp1.t0 */
/* loaded from: classes18.dex */
public final class C44532t0 {

    /* compiled from: SmartFormCollapsibleModuleFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleModuleFullSheetKt$SmartFormCollapsibleModuleFullSheet$1$1", m123675f = "SmartFormCollapsibleModuleFullSheet.kt", m123676l = {76}, m123677m = "invokeSuspend")
    /* renamed from: lp1.t0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178853d;

        /* renamed from: e */
        public final /* synthetic */ ValidationError f178854e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ValidationError validationError, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f178854e = validationError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f178854e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function1<Continuation<? super Unit>, Object> function1M111362a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f178853d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ValidationError validationError = this.f178854e;
                if (validationError != null && (function1M111362a = validationError.m111362a()) != null) {
                    this.f178853d = 1;
                    if (function1M111362a.invoke(this) == objM68194g) {
                        return objM68194g;
                    }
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

    /* compiled from: SmartFormCollapsibleModuleFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp1.t0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC41421c0> f178855d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f178856e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f178857f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f178858g;

        /* renamed from: h */
        public final /* synthetic */ Function0<String> f178859h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f178860i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends InterfaceC41421c0> list, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<String> function04, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f178855d = list;
            this.f178856e = function0;
            this.f178857f = function02;
            this.f178858g = function03;
            this.f178859h = function04;
            this.f178860i = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m140131a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1606026917, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleModuleFullSheet.<anonymous> (SmartFormCollapsibleModuleFullSheet.kt:87)");
            }
            C44532t0.m140120p(this.f178855d, this.f178856e, this.f178857f, this.f178858g, C44532t0.m140115k(this.f178860i), this.f178859h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m140131a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SmartFormCollapsibleModuleFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleModuleFullSheetKt$handleCloseFullSheet$1", m123675f = "SmartFormCollapsibleModuleFullSheet.kt", m123676l = {259}, m123677m = "invokeSuspend")
    /* renamed from: lp1.t0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178861d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3514p2 f178862e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f178863f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC3514p2 interfaceC3514p2, Function0<Unit> function0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f178862e = interfaceC3514p2;
            this.f178863f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f178862e, this.f178863f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f178861d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC3514p2 interfaceC3514p2 = this.f178862e;
                if (interfaceC3514p2 != null) {
                    interfaceC3514p2.mo14995b();
                }
                this.f178861d = 1;
                if (C84143y0.m264760b(500L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f178863f.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m140100A(InterfaceC3514p2 interfaceC3514p2, InterfaceC84103o0 interfaceC84103o0, Function0 function0) {
        m140103D(interfaceC3514p2, interfaceC84103o0, function0);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m140101B(List list, Function0 function0, Function0 function02, Function0 function03, Modifier modifier, Function1 function1, InterfaceC3514p2 interfaceC3514p2, float f14, Function0 function04, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m140128x(list, function0, function02, function03, modifier, function1, interfaceC3514p2, f14, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m140103D(InterfaceC3514p2 interfaceC3514p2, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new c(interfaceC3514p2, function0, null), 3, null);
    }

    /* renamed from: E */
    public static final void m140104E(List<? extends InterfaceC41421c0> list, Function0<Unit> function0, Function0<Unit> function02, boolean z14, InterfaceC77835d interfaceC77835d, Function0<String> function03) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Iterator<T> it4 = ((InterfaceC41421c0) it.next()).validate().iterator();
                while (it4.hasNext()) {
                    arrayList.add((ValidationError) it4.next());
                }
            }
        }
        if (arrayList.isEmpty()) {
            function0.invoke();
            if (z14) {
                interfaceC77835d.publish(new C37206a1("smartform_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 0, function03.invoke(), 1, null)));
            }
            function02.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0150  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m140114j(final java.util.List<? extends kp1.InterfaceC41421c0> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, final java.lang.String r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, jm1.ValidationError r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lp1.C44532t0.m140114j(java.util.List, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, jm1.b2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final boolean m140115k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final void m140116l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final Unit m140117m(InterfaceC53449i1 interfaceC53449i1) {
        m140116l(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m140118n(InterfaceC53449i1 interfaceC53449i1) {
        m140116l(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m140119o(List list, Function0 function0, String str, Function0 function02, Function0 function03, ValidationError validationError, Function0 function04, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m140114j(list, function0, str, function02, function03, validationError, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m140120p(final List<? extends InterfaceC41421c0> list, @NotNull final Function0<Unit> updateCtaState, @NotNull final Function0<Unit> onCancelButtonClick, @NotNull final Function0<Unit> onSaveButtonClick, final boolean z14, @NotNull final Function0<String> getBookingIdentifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        List<? extends InterfaceC41421c0> list2;
        int i15;
        Intrinsics.checkNotNullParameter(updateCtaState, "updateCtaState");
        Intrinsics.checkNotNullParameter(onCancelButtonClick, "onCancelButtonClick");
        Intrinsics.checkNotNullParameter(onSaveButtonClick, "onSaveButtonClick");
        Intrinsics.checkNotNullParameter(getBookingIdentifier, "getBookingIdentifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-727361223);
        if ((i14 & 6) == 0) {
            list2 = list;
            i15 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            list2 = list;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(updateCtaState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCancelButtonClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSaveButtonClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i14 & 196608) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getBookingIdentifier) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-727361223, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleModuleFullSheetContent (SmartFormCollapsibleModuleFullSheet.kt:121)");
            }
            InterfaceC53426d3<C42759h> interfaceC53426d3M130669U = C41465y0.m130669U(interfaceC3048aMo12172C, 0);
            InterfaceC53426d3<C42759h> interfaceC53426d3M130666R = C41465y0.m130666R(interfaceC3048aMo12172C, 0);
            EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(961463825);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(enumC43634cM137068a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(enumC43634cM137068a == EnumC43634c.f174739e || enumC43634cM137068a == EnumC43634c.f174738d), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(961468911);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1M167685f);
                objMo12199O2 = interfaceC53449i1M167685f;
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7348k(C2043r1.m7573h(C41465y0.m130672X(Modifier.INSTANCE, m140122r(interfaceC53449i1), m140121q(interfaceC53426d3M130666R), m140123s(interfaceC53449i12), m140127w(interfaceC53426d3M130669U)), 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O3 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
            InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            if (z14) {
                m140103D(interfaceC3514p2, coroutineScope, onCancelButtonClick);
            }
            interfaceC3048aMo12172C.mo12271u(961494007);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: lp1.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44532t0.m140125u(interfaceC42755d, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m140128x(list2, updateCtaState, onCancelButtonClick, onSaveButtonClick, modifierM6667f, (Function1) objMo12199O4, interfaceC3514p2, m140123s(interfaceC53449i12), getBookingIdentifier, interfaceC3048aMo12172C, ((i15 << 9) & 234881024) | (i15 & 14) | 196608 | (i15 & 112) | (i15 & 896) | (i15 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lp1.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44532t0.m140126v(list, updateCtaState, onCancelButtonClick, onSaveButtonClick, z14, getBookingIdentifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final float m140121q(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* renamed from: r */
    public static final boolean m140122r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final float m140123s(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: t */
    public static final void m140124t(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: u */
    public static final Unit m140125u(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m140124t(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134845f(it.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m140126v(List list, Function0 function0, Function0 function02, Function0 function03, boolean z14, Function0 function04, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m140120p(list, function0, function02, function03, z14, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final float m140127w(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, kotlin.jvm.internal.DefaultConstructorMarker, xb3.c] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* renamed from: x */
    public static final void m140128x(final List<? extends InterfaceC41421c0> list, @NotNull final Function0<Unit> updateCtaState, @NotNull Function0<Unit> function0, @NotNull final Function0<Unit> onSaveButtonClick, @NotNull final Modifier modifier, @NotNull final Function1<? super InterfaceC3348w, Unit> updateSheetContentHeight, InterfaceC3514p2 interfaceC3514p2, final float f14, @NotNull final Function0<String> getBookingIdentifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        ?? r74;
        float f15;
        EnumC82438h enumC82438h;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> onCancelButtonClick = function0;
        final InterfaceC3514p2 interfaceC3514p22 = interfaceC3514p2;
        Intrinsics.checkNotNullParameter(updateCtaState, "updateCtaState");
        Intrinsics.checkNotNullParameter(onCancelButtonClick, "onCancelButtonClick");
        Intrinsics.checkNotNullParameter(onSaveButtonClick, "onSaveButtonClick");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(updateSheetContentHeight, "updateSheetContentHeight");
        Intrinsics.checkNotNullParameter(getBookingIdentifier, "getBookingIdentifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(964284693);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(updateCtaState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onCancelButtonClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onSaveButtonClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(updateSheetContentHeight) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(interfaceC3514p22) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12277w(f14) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(getBookingIdentifier) ? 67108864 : 33554432;
        }
        if ((38347923 & i17) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(964284693, i17, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormContent (SmartFormCollapsibleModuleFullSheet.kt:184)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final boolean zM238275a = C76115c.m238275a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(1956556364);
            boolean z14 = ((29360128 & i17) == 8388608) | ((458752 & i17) == 131072);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lp1.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44532t0.m140129y(f14, updateSheetContentHeight, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifier, (Function1) objMo12199O2);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14150a);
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
            C9060w.m35784b(interfaceC3048aMo12172C, 0);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48152F5(interfaceC3048aMo12172C, i18)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(-832601987);
            if (list != null) {
                for (InterfaceC41421c0 interfaceC41421c0 : list) {
                    interfaceC3048aMo12172C.mo12271u(-832601195);
                    if (!(interfaceC41421c0 instanceof C41426f)) {
                        interfaceC41421c0.mo105511a(Modifier.INSTANCE, interfaceC3048aMo12172C, 6);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier.Companion companion5 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion5, c18518c2.m48152F5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(companion5, 0.0f, 1, null);
            InterfaceC3070c.Companion companion6 = InterfaceC3070c.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(c2044s.mo7548c(modifierM7573h, companion6.m12804g()), "SmartFormCollapsibleCtaSaveButton");
            String strM223057b = C71330i.m223057b(C9031R.string.smartform_collapsible_fullsheet_save_button_text, interfaceC3048aMo12172C, 0);
            EnumC82438h enumC82438h2 = EnumC82438h.f340254h;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(enumC82438h2), null, strM223057b, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(371820616);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list) | ((i17 & 112) == 32) | ((i17 & 7168) == 2048) | interfaceC3048aMo12172C.mo12274v(zM238275a) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | ((234881024 & i17) == 67108864);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                i15 = i17;
                i16 = i19;
                r74 = 0;
                f15 = 0.0f;
                enumC82438h = enumC82438h2;
                Function0 function02 = new Function0() { // from class: lp1.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44532t0.m140130z(list, updateCtaState, onSaveButtonClick, zM238275a, interfaceC77835d, getBookingIdentifier);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function02);
                objMo12199O3 = function02;
            } else {
                i15 = i17;
                i16 = i19;
                r74 = 0;
                f15 = 0.0f;
                enumC82438h = enumC82438h2;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i24 = i15;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion5, c18518c2.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(c2044s.mo7548c(C2043r1.m7573h(companion5, f15, 1, r74), companion6.m12804g()), "SmartFormCollapsibleCtaCancelButton");
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, r74, 2, r74), null, C71330i.m223057b(C9031R.string.smartform_collapsible_fullsheet_cancel_button_text, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(371851148);
            boolean zMo12203Q2 = ((3670016 & i24) == 1048576) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i24 & 896) == 256);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                onCancelButtonClick = function0;
                interfaceC3514p22 = interfaceC3514p2;
                objMo12199O4 = new Function0() { // from class: lp1.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44532t0.m140100A(interfaceC3514p22, coroutineScope, onCancelButtonClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            } else {
                onCancelButtonClick = function0;
                interfaceC3514p22 = interfaceC3514p2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O4, modifierM15206a2, null, interfaceC3048a2, 0, 8);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function03 = onCancelButtonClick;
            final InterfaceC3514p2 interfaceC3514p23 = interfaceC3514p22;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lp1.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44532t0.m140101B(list, updateCtaState, function03, onSaveButtonClick, modifier, updateSheetContentHeight, interfaceC3514p23, f14, getBookingIdentifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m140129y(float f14, Function1 function1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (C42759h.m134761m(f14, C42759h.m134762p(0)) <= 0) {
            function1.invoke(it);
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m140130z(List list, Function0 function0, Function0 function02, boolean z14, InterfaceC77835d interfaceC77835d, Function0 function03) {
        m140104E(list, function0, function02, z14, interfaceC77835d, function03);
        return Unit.f159932a;
    }
}
