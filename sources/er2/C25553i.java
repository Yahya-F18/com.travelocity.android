package er2;

import android.content.Context;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import er2.C25553i;
import fr2.AttachMarketingCoachMarkContent;
import gr2.C30612a;
import ke.UiPrimaryButton;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p396l2.C42759h;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AttachMarketingCoachMark.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a~\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042Q\u0010\f\u001aM\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\n0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lfr2/a;", "data", "Ler2/j;", "coachMarkPosition", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlin/Function0;", "", "onDismiss", "content", "h", "(Landroidx/compose/ui/Modifier;Lfr2/a;Ler2/j;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;II)V", "Lkotlin/Pair;", "Ll2/h;", "s", "(Ler2/j;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "", "downArrow", "enableAnimation", "Landroidx/compose/ui/graphics/Color;", "colorOverride", "o", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/a;II)V", "onDismissRequest", "j", "(Landroidx/compose/ui/Modifier;Lfr2/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: er2.i */
/* loaded from: classes2.dex */
public final class C25553i {

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.preapply.coachmark.compose.AttachMarketingCoachMarkKt$AttachMarketingCoachMark$1$1", m123675f = "AttachMarketingCoachMark.kt", m123676l = {SuggestionResultType.FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: er2.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92172d;

        /* renamed from: e */
        public /* synthetic */ Object f92173e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f92174f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f92174f = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final Unit m75825n(InterfaceC53449i1 interfaceC53449i1, C21061g c21061g) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f92174f, continuation);
            aVar.f92173e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f92172d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f92173e;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f92174f;
                Function1 function1 = new Function1() { // from class: er2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C25553i.a.m75825n(interfaceC53449i1, (C21061g) obj2);
                    }
                };
                this.f92172d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, function1, this, 7, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er2.i$b */
    public static final class b implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC25554j f92175d;

        /* compiled from: AttachMarketingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: er2.i$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f92176a;

            static {
                int[] iArr = new int[EnumC25554j.values().length];
                try {
                    iArr[EnumC25554j.f92202d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC25554j.f92203e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC25554j.f92204f.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC25554j.f92205g.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f92176a = iArr;
            }
        }

        public b(EnumC25554j enumC25554j) {
            this.f92175d = enumC25554j;
        }

        /* renamed from: a */
        public final void m75826a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            EnumC25554j enumC25554j = this.f92175d;
            int[] iArr = a.f92176a;
            int i14 = iArr[enumC25554j.ordinal()];
            if (i14 == 1 || i14 == 2) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            } else {
                if (i14 != 3 && i14 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }
            int i15 = iArr[this.f92175d.ordinal()];
            if (i15 != 1) {
                if (i15 != 2) {
                    if (i15 != 3) {
                        if (i15 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                return;
            }
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m75826a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er2.i$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f92177d;

        public c(C3662g c3662g) {
            this.f92177d = c3662g;
        }

        /* renamed from: a */
        public final void m75827a(C3660f c3660f) {
            Intrinsics.checkNotNullParameter(c3660f, "<this>");
            InterfaceC3661f0.a.m15662a(c3660f.getTop(), this.f92177d.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m75827a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er2.i$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f92178d;

        public d(C3662g c3662g) {
            this.f92178d = c3662g;
        }

        /* renamed from: a */
        public final void m75828a(C3660f c3660f) {
            Intrinsics.checkNotNullParameter(c3660f, "<this>");
            InterfaceC3661f0.a.m15662a(c3660f.getBottom(), this.f92178d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m75828a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.preapply.coachmark.compose.AttachMarketingCoachMarkKt$AttachMarketingCoachMark$2$1$4$1", m123675f = "AttachMarketingCoachMark.kt", m123676l = {163}, m123677m = "invokeSuspend")
    /* renamed from: er2.i$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92179d;

        /* renamed from: e */
        public /* synthetic */ Object f92180e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f92181f;

        /* compiled from: AttachMarketingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: er2.i$e$a */
        public static final class a implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f92182d;

            public a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f92182d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m75829a(long j14) {
                this.f92182d.setValue(Boolean.FALSE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m75829a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f92181f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f92181f, continuation);
            eVar.f92180e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f92179d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f92180e;
                a aVar = new a(this.f92181f);
                this.f92179d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, aVar, this, 7, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er2.i$f */
    public static final class f implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f92183d;

        /* renamed from: e */
        public final /* synthetic */ Context f92184e;

        public f(InterfaceC53449i1<Boolean> interfaceC53449i1, Context context) {
            this.f92183d = interfaceC53449i1;
            this.f92184e = context;
        }

        /* renamed from: a */
        public final void m75830a() {
            this.f92183d.setValue(Boolean.FALSE);
            C30612a.m91416b(this.f92184e);
            C30612a.m91419e(this.f92184e);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m75830a();
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er2.i$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final g f92185d = new g();

        /* renamed from: a */
        public final void m75831a(C3660f c3660f) {
            Intrinsics.checkNotNullParameter(c3660f, "<this>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m75831a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er2.i$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f92186d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C3673l0 c3673l0) {
            super(1);
            this.f92186d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f92186d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: er2.i$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f92187d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f92188e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f92189f;

        /* renamed from: g */
        public final /* synthetic */ EnumC25554j f92190g;

        /* renamed from: h */
        public final /* synthetic */ Function5 f92191h;

        /* renamed from: i */
        public final /* synthetic */ AttachMarketingCoachMarkContent f92192i;

        /* renamed from: j */
        public final /* synthetic */ Context f92193j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1 f92194k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, EnumC25554j enumC25554j, Function5 function5, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, Context context, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f92188e = constraintLayoutScope;
            this.f92189f = function0;
            this.f92190g = enumC25554j;
            this.f92191h = function5;
            this.f92192i = attachMarketingCoachMarkContent;
            this.f92193j = context;
            this.f92194k = interfaceC53449i1;
            this.f92187d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Function1<? super C3660f, Unit> function1;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f92188e.getHelpersHashCode();
            this.f92188e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f92188e;
            interfaceC3048a.mo12271u(999504290);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-799040049);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = g.f92185d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EnumC25554j enumC25554j = this.f92190g;
            interfaceC3048a.mo12271u(-799037155);
            if (enumC25554j != EnumC25554j.f92202d && enumC25554j != EnumC25554j.f92203e && enumC25554j != EnumC25554j.f92204f && enumC25554j != EnumC25554j.f92205g) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-799028266);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f92190g);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new b(this.f92190g);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O2);
            Pair pairM75823s = C25553i.m75823s(this.f92190g, interfaceC3048a, 0);
            float fM134769v = ((C42759h) pairM75823s.m122967a()).m134769v();
            float fM134769v2 = ((C42759h) pairM75823s.m122968b()).m134769v();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM15580o, fM134769v, c18518c.m48461s5(interfaceC3048a, i15), fM134769v2, c18518c.m48461s5(interfaceC3048a, i15));
            int i16 = k.f92201a[this.f92190g.ordinal()];
            if (i16 == 1 || i16 == 2) {
                interfaceC3048a.mo12271u(1001406542);
                interfaceC3048a.mo12271u(-798979412);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new c(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                function1 = (Function1) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 3 && i16 != 4) {
                    interfaceC3048a.mo12271u(-798983906);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1001609282);
                interfaceC3048a.mo12271u(-798972872);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new d(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                function1 = (Function1) objMo12199O4;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
            }
            Function1<? super C3660f, Unit> function12 = function1;
            interfaceC3048a.mo12262r();
            EnumC25554j enumC25554j2 = this.f92190g;
            C25553i.m75819o(modifierM7351n, enumC25554j2 == EnumC25554j.f92204f || enumC25554j2 == EnumC25554j.f92205g, false, null, interfaceC3048a, 0, 12);
            Function5 function5 = this.f92191h;
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15584b, function12);
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(-798951886);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new e(this.f92194k, null);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM144485d = C45869m0.m144485d(modifierM15580o2, unit, (Function2) objMo12199O5);
            AttachMarketingCoachMarkContent attachMarketingCoachMarkContent = this.f92192i;
            interfaceC3048a.mo12271u(-798945137);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f92193j);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O6 == companion2.m12453a()) {
                objMo12199O6 = new f(this.f92194k, this.f92193j);
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            function5.invoke(modifierM144485d, attachMarketingCoachMarkContent, (Function0) objMo12199O6, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (this.f92188e.getHelpersHashCode() != helpersHashCode) {
                this.f92189f.invoke();
            }
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.preapply.coachmark.compose.AttachMarketingCoachMarkKt$TriangleArrow$1$1", m123675f = "AttachMarketingCoachMark.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: er2.i$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92195d;

        /* renamed from: e */
        public /* synthetic */ Object f92196e;

        /* renamed from: f */
        public final /* synthetic */ boolean f92197f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f92198g;

        /* compiled from: AttachMarketingCoachMark.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.preapply.coachmark.compose.AttachMarketingCoachMarkKt$TriangleArrow$1$1$1", m123675f = "AttachMarketingCoachMark.kt", m123676l = {217, 218}, m123677m = "invokeSuspend")
        /* renamed from: er2.i$j$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f92199d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f92200e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76878a<Float, C76926m> c76878a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f92200e = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f92200e, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
            
                if (kotlin.C76878a.m240813g(r3, r4, r5, null, null, r11, 12, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r11.f92199d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r12)
                    goto L4e
                L12:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L1a:
                    kotlin.ResultKt.m122984b(r12)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r12)
                    r11.f92199d = r3
                    r3 = 700(0x2bc, double:3.46E-321)
                    java.lang.Object r12 = xv3.C84143y0.m264760b(r3, r11)
                    if (r12 != r0) goto L2c
                    goto L4d
                L2c:
                    v.a<java.lang.Float, v.m> r3 = r11.f92200e
                    r12 = 0
                    java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r12)
                    r12 = 100
                    v.d0 r1 = kotlin.C76927m0.m241043e()
                    r5 = 200(0xc8, float:2.8E-43)
                    v.y1 r5 = kotlin.C76914j.m240973m(r5, r12, r1)
                    r11.f92199d = r2
                    r6 = 0
                    r7 = 0
                    r9 = 12
                    r10 = 0
                    r8 = r11
                    java.lang.Object r11 = kotlin.C76878a.m240813g(r3, r4, r5, r6, r7, r8, r9, r10)
                    if (r11 != r0) goto L4e
                L4d:
                    return r0
                L4e:
                    kotlin.Unit r11 = kotlin.Unit.f159932a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: er2.C25553i.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z14, C76878a<Float, C76926m> c76878a, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f92197f = z14;
            this.f92198g = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f92197f, this.f92198g, continuation);
            jVar.f92196e = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92195d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f92196e;
            if (this.f92197f) {
                C84086k.m264625d(interfaceC84103o0, null, null, new a(this.f92198g, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachMarketingCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er2.i$k */
    public /* synthetic */ class k {

        /* renamed from: a */
        public static final /* synthetic */ int[] f92201a;

        static {
            int[] iArr = new int[EnumC25554j.values().length];
            try {
                iArr[EnumC25554j.f92202d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25554j.f92203e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25554j.f92204f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC25554j.f92205g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f92201a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x029c  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75812h(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final fr2.AttachMarketingCoachMarkContent r19, er2.EnumC25554j r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function5<? super androidx.compose.p019ui.Modifier, ? super fr2.AttachMarketingCoachMarkContent, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: er2.C25553i.m75812h(androidx.compose.ui.Modifier, fr2.a, er2.j, kotlin.jvm.functions.Function5, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m75813i(Modifier modifier, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, EnumC25554j enumC25554j, Function5 function5, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75812h(modifier, attachMarketingCoachMarkContent, enumC25554j, function5, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02f0  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75814j(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r40, @org.jetbrains.annotations.NotNull final fr2.AttachMarketingCoachMarkContent r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: er2.C25553i.m75814j(androidx.compose.ui.Modifier, fr2.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m75815k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m75816l(AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, Function0 function0) {
        UiPrimaryButton button = attachMarketingCoachMarkContent.getButton();
        if ((button != null ? button.getPrimary() : null) == null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m75817m(Function0 function0, InterfaceC74590v interfaceC74590v, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, attachMarketingCoachMarkContent.getCloseAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m75818n(Modifier modifier, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75814j(modifier, attachMarketingCoachMarkContent, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0175  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75819o(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r22, boolean r23, boolean r24, androidx.compose.p019ui.graphics.Color r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: er2.C25553i.m75819o(androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.graphics.Color, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m75820p(boolean z14, boolean z15, float f14, C76878a c76878a, long j14, InterfaceC26244f Canvas) {
        InterfaceC3195l1 interfaceC3195l1M13537a;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        if (z14) {
            interfaceC3195l1M13537a = C3213q.m13537a();
            interfaceC3195l1M13537a.mo13464a(C21067m.m61968i(Canvas.mo77893d()) / 2.0f, C21067m.m61966g(Canvas.mo77893d()));
            interfaceC3195l1M13537a.mo13465b(C21067m.m61968i(Canvas.mo77893d()), 0.0f);
            interfaceC3195l1M13537a.mo13465b(0.0f, 0.0f);
            interfaceC3195l1M13537a.close();
        } else {
            interfaceC3195l1M13537a = C3213q.m13537a();
            interfaceC3195l1M13537a.mo13464a(C21067m.m61968i(Canvas.mo77893d()) / 2.0f, 0.0f);
            interfaceC3195l1M13537a.mo13465b(C21067m.m61968i(Canvas.mo77893d()), C21067m.m61966g(Canvas.mo77893d()));
            interfaceC3195l1M13537a.mo13465b(0.0f, C21067m.m61966g(Canvas.mo77893d()));
            interfaceC3195l1M13537a.close();
        }
        if (z15) {
            float fFloatValue = f14 * ((Number) c76878a.m240822n()).floatValue();
            Canvas.getDrawContext().getTransform().mo77868b(0.0f, fFloatValue);
            try {
                InterfaceC26244f.m77891r1(Canvas, interfaceC3195l1M13537a, j14, 0.0f, null, null, 0, 60, null);
            } finally {
                Canvas.getDrawContext().getTransform().mo77868b(-0.0f, -fFloatValue);
            }
        } else {
            InterfaceC26244f.m77891r1(Canvas, interfaceC3195l1M13537a, j14, 0.0f, null, null, 0, 60, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m75821q(Modifier modifier, boolean z14, boolean z15, Color color, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75819o(modifier, z14, z15, color, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Pair<C42759h, C42759h> m75823s(EnumC25554j enumC25554j, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48120B5;
        float fM48501x5;
        interfaceC3048a.mo12271u(-1645383382);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1645383382, i14, -1, "com.eg.shareduicomponents.sortandfilter.preapply.coachmark.compose.getPaddingValues (AttachMarketingCoachMark.kt:183)");
        }
        if (enumC25554j == EnumC25554j.f92202d || enumC25554j == EnumC25554j.f92204f) {
            interfaceC3048a.mo12271u(-1420727272);
            fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1420685608);
            fM48120B5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (enumC25554j == EnumC25554j.f92203e || enumC25554j == EnumC25554j.f92205g) {
            interfaceC3048a.mo12271u(-1420506025);
            fM48501x5 = C18518c.f60317a.m48501x5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1420463400);
            fM48501x5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        Pair<C42759h, C42759h> pair = new Pair<>(C42759h.m134760k(fM48120B5), C42759h.m134760k(fM48501x5));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }
}
