package c92;

import ad3.EGDSRadioButtonAttributes;
import android.annotation.SuppressLint;
import androidx.compose.foundation.C1882e;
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
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5625s0;
import b92.InsurtechOptInRadioState;
import c92.C7732q2;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18443m0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18468x;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import du3.C23268a;
import ge.EgdsRadioButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37246k1;
import k92.C38978a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import o92.InsurtechUpdateProductSelectionData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechElement;
import p390ku.InsurtechPricePresentation;
import p390ku.InsurtechPriceRadioButton;
import p390ku.InsurtechRadioGroup;
import p390ku.InsurtechRadioGroupWrapper;
import p390ku.InsurtechSection;
import p390ku.InsurtechUpdateOfferAction;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p92.C59781c;
import rz2.C66903q;
import tz2.AbstractC74583o;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechOptIn.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u001aU\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aM\u0010\u0017\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001aG\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\"\u0010#\u001a?\u0010$\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010!\u001a\u00020\u0007H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010&\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0007H\u0003¢\u0006\u0004\b&\u0010'¨\u0006)²\u0006\u000e\u0010\u001e\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/m7;", "insurtechSection", "Lkotlin/Function0;", "Lb92/c;", "insurtechOptInRadioState", "Lkotlin/Function3;", "", "Lku/e6;", "", "", "handleInsuranceOptIn", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "Lo92/a;", "insurtechUpdateActionData", "n", "(Lku/m7;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/relocation/b;Lo92/a;Landroidx/compose/runtime/a;I)V", "Ltz2/o;", "experimentProvider", "Landroidx/compose/ui/Modifier;", "k", "(Ltz2/o;Landroidx/compose/foundation/relocation/b;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "radioGroupWrapper", "B", "(Lkotlin/jvm/functions/Function0;Lku/e6;Lo92/a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "value", "r", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "boxWidth", "boxHeight", "y", "(FFLandroidx/compose/runtime/a;I)V", "insurtechRadioGroupWrapper", "t", "(Lku/e6;Lb92/c;Lkotlin/jvm/functions/Function3;Lo92/a;Landroidx/compose/runtime/a;I)V", "l", "(Lo92/a;Lkotlin/jvm/functions/Function3;Lku/e6;Landroidx/compose/runtime/a;I)V", "p", "(Lku/e6;Landroidx/compose/runtime/a;I)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.q2 */
/* loaded from: classes19.dex */
public final class C7732q2 {

    /* compiled from: InsurtechOptIn.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechOptInKt$HandleLauncheEffectForAddProtection$1$1", m123675f = "InsurtechOptIn.kt", m123676l = {275}, m123677m = "invokeSuspend")
    /* renamed from: c92.q2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39721d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechUpdateProductSelectionData f39722e;

        /* renamed from: f */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f39723f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechRadioGroupWrapper f39724g;

        /* compiled from: InsurtechOptIn.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lku/kb;", "action", "", "<anonymous>", "(Lku/kb;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechOptInKt$HandleLauncheEffectForAddProtection$1$1$1$1", m123675f = "InsurtechOptIn.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: c92.q2$a$a, reason: collision with other inner class name */
        public static final class C89351a extends SuspendLambda implements Function2<InsurtechUpdateOfferAction, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f39725d;

            /* renamed from: e */
            public /* synthetic */ Object f39726e;

            /* renamed from: f */
            public final /* synthetic */ C59781c f39727f;

            /* renamed from: g */
            public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f39728g;

            /* renamed from: h */
            public final /* synthetic */ InsurtechRadioGroupWrapper f39729h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89351a(C59781c c59781c, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Continuation<? super C89351a> continuation) {
                super(2, continuation);
                this.f39727f = c59781c;
                this.f39728g = function3;
                this.f39729h = insurtechRadioGroupWrapper;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89351a c89351a = new C89351a(this.f39727f, this.f39728g, this.f39729h, continuation);
                c89351a.f39726e = obj;
                return c89351a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f39725d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InsurtechUpdateOfferAction insurtechUpdateOfferAction = (InsurtechUpdateOfferAction) this.f39726e;
                if (insurtechUpdateOfferAction != null) {
                    C59781c c59781c = this.f39727f;
                    Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f39728g;
                    InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = this.f39729h;
                    if (c59781c.get_addProtection()) {
                        function3.invoke(String.valueOf(insurtechUpdateOfferAction.getInsuranceOfferToken()), insurtechRadioGroupWrapper, Boxing.m123672d(0));
                        c59781c.m186890F3(false);
                    }
                    c59781c.m186892H3(null);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InsurtechUpdateOfferAction insurtechUpdateOfferAction, Continuation<? super Unit> continuation) {
                return ((C89351a) create(insurtechUpdateOfferAction, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39722e = insurtechUpdateProductSelectionData;
            this.f39723f = function3;
            this.f39724g = insurtechRadioGroupWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39722e, this.f39723f, this.f39724g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f39721d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C59781c insurtechUpdateProductSelectionViewModel = this.f39722e.getInsurtechUpdateProductSelectionViewModel();
                if (insurtechUpdateProductSelectionViewModel != null) {
                    Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f39723f;
                    InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = this.f39724g;
                    InterfaceC5625s0<InsurtechUpdateOfferAction> interfaceC5625s0M186902t3 = insurtechUpdateProductSelectionViewModel.m186902t3();
                    C89351a c89351a = new C89351a(insurtechUpdateProductSelectionViewModel, function3, insurtechRadioGroupWrapper, null);
                    this.f39721d = 1;
                    if (C5608k.m25696k(interfaceC5625s0M186902t3, c89351a, this) == objM68194g) {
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

    /* compiled from: InsurtechOptIn.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechOptInKt$RadioButtonSection$1$1", m123675f = "InsurtechOptIn.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: c92.q2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39730d;

        /* renamed from: e */
        public /* synthetic */ Object f39731e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f39732f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechOptInRadioState f39733g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f39734h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, InsurtechOptInRadioState insurtechOptInRadioState, InterfaceC53434f1 interfaceC53434f1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39732f = interfaceC77835d;
            this.f39733g = insurtechOptInRadioState;
            this.f39734h = interfaceC53434f1;
        }

        /* renamed from: n */
        public static final Unit m32092n(InsurtechOptInRadioState insurtechOptInRadioState, InterfaceC53434f1 interfaceC53434f1, C37246k1 c37246k1) {
            if (Intrinsics.m123810e(c37246k1.getTopic(), "insurance")) {
                C7732q2.m32085v(interfaceC53434f1, insurtechOptInRadioState.getSelectedRadioIndex());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f39732f, this.f39733g, this.f39734h, continuation);
            bVar.f39731e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f39730d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f39731e;
            InterfaceC77835d interfaceC77835d = this.f39732f;
            final InsurtechOptInRadioState insurtechOptInRadioState = this.f39733g;
            final InterfaceC53434f1 interfaceC53434f1 = this.f39734h;
            Function1 function1 = new Function1() { // from class: c92.r2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C7732q2.b.m32092n(insurtechOptInRadioState, interfaceC53434f1, (C37246k1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37246k1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m32055A(float f14, float f15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32088y(f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m32056B(final Function0<InsurtechOptInRadioState> function0, final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, final InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, final Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData2;
        Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1074774033);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            insurtechUpdateProductSelectionData2 = insurtechUpdateProductSelectionData;
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData2) ? 256 : 128;
        } else {
            insurtechUpdateProductSelectionData2 = insurtechUpdateProductSelectionData;
        }
        if ((i14 & 3072) == 0) {
            function32 = function3;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 2048 : 1024;
        } else {
            function32 = function3;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1074774033, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.RadioGroupWrapper (InsurtechOptIn.kt:139)");
            }
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(2061550385);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2061552113);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InsurtechOptInRadioState insurtechOptInRadioStateInvoke = function0.invoke();
            String errorMessage = insurtechOptInRadioStateInvoke.getErrorMessage();
            interfaceC3048aMo12172C.mo12271u(2061556108);
            if (errorMessage != null) {
                m32081r(errorMessage, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            int i16 = i15;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, companion2, 1.0f, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1538417779);
            float fM48603k = insurtechOptInRadioStateInvoke.getIsRadioGroupLoading() ? C18525j.f60330a.m48603k(interfaceC3048aMo12172C, C18525j.f60331b) : 1.0f;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12816a = C3073a.m12816a(modifierM7538e, fM48603k);
            interfaceC3048aMo12172C.mo12271u(-1538410766);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC42755d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: c92.h2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7732q2.m32057C(interfaceC42755d, interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM12816a, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14150a);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i17 = i16 >> 3;
            int i18 = i17 & 14;
            m32083t(insurtechRadioGroupWrapper, insurtechOptInRadioStateInvoke, function32, insurtechUpdateProductSelectionData2, interfaceC3048aMo12172C, (i17 & 910) | ((i16 << 3) & 7168));
            interfaceC3048aMo12172C.mo12271u(529049363);
            if (insurtechOptInRadioStateInvoke.getIsRadioGroupLoading()) {
                m32088y(m32061G(interfaceC53449i12), m32059E(interfaceC53449i1), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            m32079p(insurtechRadioGroupWrapper, interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.i2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7732q2.m32058D(function0, insurtechRadioGroupWrapper, insurtechUpdateProductSelectionData, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m32057C(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w boxCoordinates) {
        Intrinsics.checkNotNullParameter(boxCoordinates, "boxCoordinates");
        m32060F(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134845f(boxCoordinates.mo14052b())));
        m32062H(interfaceC53449i12, interfaceC42755d.mo6764w(C42769r.m134846g(boxCoordinates.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m32058D(Function0 function0, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32056B(function0, insurtechRadioGroupWrapper, insurtechUpdateProductSelectionData, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final float m32059E(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: F */
    public static final void m32060F(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: G */
    public static final float m32061G(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: H */
    public static final void m32062H(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: k */
    public static final Modifier m32074k(AbstractC74583o abstractC74583o, InterfaceC2306b interfaceC2306b, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM15206a;
        interfaceC3048a.mo12271u(991117705);
        if (C3049b.m12463J()) {
            C3049b.m12472S(991117705, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ColumBackgroundModifier (InsurtechOptIn.kt:101)");
        }
        if (!C38978a.m116449e(abstractC74583o)) {
            interfaceC3048a.mo12271u(-314313544);
            Modifier modifierM8650b = C2308d.m8650b(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47232T3(interfaceC3048a, C18516a.f60311b), null, 2, null), interfaceC2306b);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(modifierM8650b, c18518c.m48247R4(interfaceC3048a, i15), c18518c.m48247R4(interfaceC3048a, i15)), "InsurtechOptIn");
            interfaceC3048a.mo12262r();
        } else if (C38978a.m116447c(abstractC74583o)) {
            interfaceC3048a.mo12271u(-313918604);
            modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(C2308d.m8650b(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47544f(interfaceC3048a, C18516a.f60311b), null, 2, null), interfaceC2306b), C18518c.f60317a.m48247R4(interfaceC3048a, C18518c.f60318b)), "InsurtechOptInBlueBackground");
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-313641867);
            Modifier modifierM8650b2 = C2308d.m8650b(Modifier.INSTANCE, interfaceC2306b);
            C18518c c18518c2 = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM8650b2, c18518c2.m48144E5(interfaceC3048a, i16), c18518c2.m48144E5(interfaceC3048a, i16), c18518c2.m48144E5(interfaceC3048a, i16), 0.0f, 8, null), "InsurtechOptIn");
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15206a;
    }

    /* renamed from: l */
    public static final void m32075l(final InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, final Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1028059190);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1028059190, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.HandleLauncheEffectForAddProtection (InsurtechOptIn.kt:271)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1122841037);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData) | interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(insurtechUpdateProductSelectionData, function3, insurtechRadioGroupWrapper, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7732q2.m32076m(insurtechUpdateProductSelectionData, function3, insurtechRadioGroupWrapper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m32076m(InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32075l(insurtechUpdateProductSelectionData, function3, insurtechRadioGroupWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m32077n(@NotNull final InsurtechSection insurtechSection, @NotNull final Function0<InsurtechOptInRadioState> insurtechOptInRadioState, @NotNull final Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> handleInsuranceOptIn, @NotNull final InterfaceC2306b bringIntoViewRequester, @NotNull final InsurtechUpdateProductSelectionData insurtechUpdateActionData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechRadioGroupWrapper insurtechRadioGroupWrapper;
        Object next;
        InsurtechElement insurtechElement;
        Intrinsics.checkNotNullParameter(insurtechSection, "insurtechSection");
        Intrinsics.checkNotNullParameter(insurtechOptInRadioState, "insurtechOptInRadioState");
        Intrinsics.checkNotNullParameter(handleInsuranceOptIn, "handleInsuranceOptIn");
        Intrinsics.checkNotNullParameter(bringIntoViewRequester, "bringIntoViewRequester");
        Intrinsics.checkNotNullParameter(insurtechUpdateActionData, "insurtechUpdateActionData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(946672998);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechOptInRadioState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleInsuranceOptIn) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bringIntoViewRequester) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechUpdateActionData) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(946672998, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechOptIn (InsurtechOptIn.kt:67)");
            }
            int i16 = i15 >> 6;
            Modifier modifierM32074k = m32074k((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()), bringIntoViewRequester, interfaceC3048aMo12172C, AbstractC74583o.$stable | (i16 & 112));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM32074k);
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
            Iterator<T> it = insurtechSection.m132307b().iterator();
            while (true) {
                insurtechRadioGroupWrapper = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((InsurtechSection.Element) next).getInsurtechElement().getInsurtechRadioGroupWrapper() != null) {
                        break;
                    }
                }
            }
            InsurtechSection.Element element = (InsurtechSection.Element) next;
            if (element != null && (insurtechElement = element.getInsurtechElement()) != null) {
                insurtechRadioGroupWrapper = insurtechElement.getInsurtechRadioGroupWrapper();
            }
            InsurtechRadioGroupWrapper insurtechRadioGroupWrapper2 = insurtechRadioGroupWrapper;
            interfaceC3048aMo12172C.mo12271u(1223701486);
            if (insurtechRadioGroupWrapper2 != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "InsurtechOptInHeading");
                String label = insurtechRadioGroupWrapper2.getLabel();
                Boolean required = insurtechRadioGroupWrapper2.getRequired();
                C18468x.m46495a(label, modifierM15206a, null, required != null ? required.booleanValue() : true, interfaceC3048aMo12172C, 48, 4);
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                m32056B(insurtechOptInRadioState, insurtechRadioGroupWrapper2, insurtechUpdateActionData, handleInsuranceOptIn, interfaceC3048aMo12172C, (i16 & 896) | ((i15 >> 3) & 14) | ((i15 << 3) & 7168));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7732q2.m32078o(insurtechSection, insurtechOptInRadioState, handleInsuranceOptIn, bringIntoViewRequester, insurtechUpdateActionData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m32078o(InsurtechSection insurtechSection, Function0 function0, Function3 function3, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32077n(insurtechSection, function0, function3, interfaceC2306b, insurtechUpdateProductSelectionData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m32079p(final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechPriceRadioButton.Price price;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-399466998);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-399466998, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.PriceDetailsSection (InsurtechOptIn.kt:294)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(488280760);
            Iterator<T> it = insurtechRadioGroupWrapper.getInsurtechRadioGroup().getInsurtechRadioGroup().m131693a().iterator();
            while (it.hasNext()) {
                InsurtechPriceRadioButton insurtechPriceRadioButton = ((InsurtechRadioGroup.Option) it.next()).getInsurtechRadioButton().getInsurtechPriceRadioButton();
                InsurtechPricePresentation insurtechPricePresentation = (insurtechPriceRadioButton == null || (price = insurtechPriceRadioButton.getPrice()) == null) ? null : price.getInsurtechPricePresentation();
                interfaceC3048aMo12172C.mo12271u(488285954);
                if (insurtechPricePresentation != null) {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18465v0.m46468a(insurtechPricePresentation.getText(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion3, "InsurtechPrice"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 384, 56);
                    C18465v0.m46468a(insurtechPricePresentation.getSubstring(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(c2044s.mo7548c(companion3, InterfaceC3070c.INSTANCE.m12807j()), "InsurtechPriceMessage"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7732q2.m32080q(insurtechRadioGroupWrapper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m32080q(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32079p(insurtechRadioGroupWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m32081r(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1245498622);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1245498622, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.RadioButtonError (InsurtechOptIn.kt:183)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.b(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "RadioButtonError"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.o2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7732q2.m32082s(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m32082s(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32081r(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: t */
    public static final void m32083t(final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, final InsurtechOptInRadioState insurtechOptInRadioState, final Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, final InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, InterfaceC3048a interfaceC3048a, final int i14) {
        InsurtechPriceRadioButton.Item item;
        EgdsRadioButton egdsRadioButton;
        InsurtechPriceRadioButton.Item item2;
        EgdsRadioButton egdsRadioButton2;
        InsurtechPriceRadioButton.Item item3;
        EgdsRadioButton egdsRadioButton3;
        InsurtechPriceRadioButton.Item item4;
        EgdsRadioButton egdsRadioButton4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(73811919);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(insurtechOptInRadioState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(73811919, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.RadioButtonSection (InsurtechOptIn.kt:211)");
            }
            int selectedRadioIndex = insurtechOptInRadioState.getSelectedRadioIndex();
            interfaceC3048aMo12172C.mo12271u(-967397445);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(selectedRadioIndex);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53473n2.m167575a(insurtechOptInRadioState.getSelectedRadioIndex());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-967390456);
            int i16 = i15 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12268t(interfaceC53434f1) | (i16 == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            String str = null;
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(interfaceC77835d, insurtechOptInRadioState, interfaceC53434f1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-967378762);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(insurtechRadioGroupWrapper);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (InsurtechRadioGroup.Option option : insurtechRadioGroupWrapper.getInsurtechRadioGroup().getInsurtechRadioGroup().m131693a()) {
                    InsurtechPriceRadioButton insurtechPriceRadioButton = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
                    String label = (insurtechPriceRadioButton == null || (item4 = insurtechPriceRadioButton.getItem()) == null || (egdsRadioButton4 = item4.getEgdsRadioButton()) == null) ? str : egdsRadioButton4.getLabel();
                    if (label == null) {
                        label = "";
                    }
                    InsurtechPriceRadioButton insurtechPriceRadioButton2 = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
                    String description = (insurtechPriceRadioButton2 == null || (item3 = insurtechPriceRadioButton2.getItem()) == null || (egdsRadioButton3 = item3.getEgdsRadioButton()) == null) ? str : egdsRadioButton3.getDescription();
                    InsurtechPriceRadioButton insurtechPriceRadioButton3 = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
                    arrayList.add(new EGDSRadioButtonAttributes(label, (String) null, description, (insurtechPriceRadioButton3 == null || (item2 = insurtechPriceRadioButton3.getItem()) == null || (egdsRadioButton2 = item2.getEgdsRadioButton()) == null) ? true : !egdsRadioButton2.getDisabled(), 2, (DefaultConstructorMarker) null));
                    InsurtechPriceRadioButton insurtechPriceRadioButton4 = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
                    String value = (insurtechPriceRadioButton4 == null || (item = insurtechPriceRadioButton4.getItem()) == null || (egdsRadioButton = item.getEgdsRadioButton()) == null) ? null : egdsRadioButton.getValue();
                    if (value == null) {
                        value = "";
                    }
                    arrayList2.add(value);
                    str = null;
                }
                Pair pair = new Pair(arrayList, arrayList2);
                interfaceC3048aMo12172C.mo12187I(pair);
                objMo12199O3 = pair;
            }
            Pair pair2 = (Pair) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            List list = (List) pair2.m122967a();
            final List list2 = (List) pair2.m122968b();
            m32075l(insurtechUpdateProductSelectionData, function3, insurtechRadioGroupWrapper, interfaceC3048aMo12172C, ((i15 >> 9) & 14) | ((i15 >> 3) & 112) | ((i15 << 6) & 896));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InsurtechRadioButtonSection");
            int iM32084u = m32084u(interfaceC53434f1);
            interfaceC3048aMo12172C.mo12271u(-967332868);
            boolean zMo12203Q2 = (i16 == 32) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(list2) | interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: c92.j2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7732q2.m32086w(insurtechOptInRadioState, function3, list2, insurtechRadioGroupWrapper, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18443m0.m46089c(list, iM32084u, (Function1) objMo12199O4, modifierM15206a, null, interfaceC3048aMo12172C, 3072, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7732q2.m32087x(insurtechRadioGroupWrapper, insurtechOptInRadioState, function3, insurtechUpdateProductSelectionData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final int m32084u(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: v */
    public static final void m32085v(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: w */
    public static final Unit m32086w(InsurtechOptInRadioState insurtechOptInRadioState, Function3 function3, List list, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14) {
        if (i14 != insurtechOptInRadioState.getSelectedRadioIndex()) {
            function3.invoke(list.get(i14), insurtechRadioGroupWrapper, Integer.valueOf(i14));
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m32087x(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechOptInRadioState insurtechOptInRadioState, Function3 function3, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32083t(insurtechRadioGroupWrapper, insurtechOptInRadioState, function3, insurtechUpdateProductSelectionData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m32088y(final float f14, final float f15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-239919766);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-239919766, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.RadioGroupScrim (InsurtechOptIn.kt:194)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7589x(C3519q2.m15206a(Modifier.INSTANCE, "RadioGroupScrimComponent"), f14, f15), Color.INSTANCE.m13137g(), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(1276422917);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: c92.l2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7732q2.m32089z();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM6778d, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.m2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7732q2.m32055A(f14, f15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m32089z() {
        return Unit.f159932a;
    }
}
