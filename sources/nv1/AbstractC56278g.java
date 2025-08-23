package nv1;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import cu1.InterfaceC20688b;
import du3.C23268a;
import fu1.InterfaceC28018a;
import fu1.InterfaceC28019b;
import iu1.ModuleState;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nt1.InterfaceC56023b;
import org.jetbrains.annotations.NotNull;
import ou1.InterfaceC58394b;
import pt1.InterfaceC60963f;
import pt1.InterfaceC60964g;
import pt1.InterfaceC60970m;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FormViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\r2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u0010038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u0002080/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u000208038\u0006¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u00107R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010@\u001a\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lnv1/g;", "TFormData", "Lnv1/d;", "Lnt1/b;", "handlersFactory", "Lou1/b;", "initialUiState", "Lpt1/g;", "inputListener", "<init>", "(Lnt1/b;Lou1/b;Lpt1/g;)V", "Lfu1/b;", "event", "", "s", "(Lfu1/b;)V", "Lcu1/b;", "navigationEvent", "P3", "(Lcu1/b;)V", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "id", "value", "H3", "(Ljava/lang/String;Ljava/lang/String;)V", "", "R3", "()Z", "Q3", "()V", "O3", "", "I3", "()Ljava/lang/Integer;", "k", "Lpt1/g;", "Law3/e0;", "l", "Law3/e0;", "_uiState", "Law3/s0;", "m", "Law3/s0;", "M3", "()Law3/s0;", "uiState", "Law3/d0;", "n", "Law3/d0;", "_navigationEvent", "Law3/i0;", "o", "Law3/i0;", "getNavigationEvent", "()Law3/i0;", "Lfu1/a;", "p", "_screenEvent", "q", "L3", "screenEvent", "Lpt1/m;", "r", "Lkotlin/Lazy;", "N3", "()Lpt1/m;", "visibilityHandler", "Lpt1/f;", "K3", "()Lpt1/f;", "formValidationHandler", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nv1.g */
/* loaded from: classes18.dex */
public abstract class AbstractC56278g<TFormData> extends C56275d {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC60964g inputListener;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InterfaceC58394b> _uiState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InterfaceC58394b> uiState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC20688b> _navigationEvent;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<InterfaceC20688b> navigationEvent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC28018a> _screenEvent;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<InterfaceC28018a> screenEvent;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy visibilityHandler;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy formValidationHandler;

    /* compiled from: FormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.common.FormViewModel$navigateToScreen$1", m123675f = "FormViewModel.kt", m123676l = {72}, m123677m = "invokeSuspend")
    /* renamed from: nv1.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223193d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC56278g<TFormData> f223194e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC20688b f223195f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC56278g<TFormData> abstractC56278g, InterfaceC20688b interfaceC20688b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f223194e = abstractC56278g;
            this.f223195f = interfaceC20688b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f223194e, this.f223195f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f223193d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = this.f223194e._navigationEvent;
                InterfaceC20688b interfaceC20688b = this.f223195f;
                this.f223193d = 1;
                if (interfaceC5595d0.emit(interfaceC20688b, this) == objM68194g) {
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

    /* compiled from: FormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.common.FormViewModel$scrollToFirstInvalidField$1", m123675f = "FormViewModel.kt", m123676l = {101}, m123677m = "invokeSuspend")
    /* renamed from: nv1.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f223196d;

        /* renamed from: e */
        public int f223197e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC56278g<TFormData> f223198f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC56278g<TFormData> abstractC56278g, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f223198f = abstractC56278g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f223198f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f223197e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Integer numM175389I3 = this.f223198f.m175389I3();
                if (numM175389I3 != null) {
                    AbstractC56278g<TFormData> abstractC56278g = this.f223198f;
                    int iIntValue = numM175389I3.intValue();
                    InterfaceC5595d0 interfaceC5595d0 = abstractC56278g._screenEvent;
                    InterfaceC28018a.ScrollToField scrollToField = new InterfaceC28018a.ScrollToField(iIntValue);
                    this.f223196d = numM175389I3;
                    this.f223197e = 1;
                    if (interfaceC5595d0.emit(scrollToField, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC56278g(@NotNull final InterfaceC56023b handlersFactory, InterfaceC58394b interfaceC58394b, @NotNull InterfaceC60964g inputListener) {
        super(handlersFactory, interfaceC58394b != null ? interfaceC58394b.getInactivityAndTimeout() : null, null, 4, null);
        Intrinsics.checkNotNullParameter(handlersFactory, "handlersFactory");
        Intrinsics.checkNotNullParameter(inputListener, "inputListener");
        this.inputListener = inputListener;
        InterfaceC5597e0<InterfaceC58394b> interfaceC5597e0M25784a = C5629u0.m25784a(interfaceC58394b);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5595d0<InterfaceC20688b> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._navigationEvent = interfaceC5595d0M25715b;
        this.navigationEvent = interfaceC5595d0M25715b;
        InterfaceC5595d0<InterfaceC28018a> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._screenEvent = interfaceC5595d0M25715b2;
        this.screenEvent = C5608k.m25676a(interfaceC5595d0M25715b2);
        this.visibilityHandler = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: nv1.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC56278g.m175387S3(handlersFactory);
            }
        });
        this.formValidationHandler = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: nv1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC56278g.m175386J3(handlersFactory);
            }
        });
        m175394O3();
    }

    /* renamed from: J3 */
    public static final InterfaceC60963f m175386J3(InterfaceC56023b interfaceC56023b) {
        return interfaceC56023b.mo174818d();
    }

    /* renamed from: S3 */
    public static final InterfaceC60970m m175387S3(InterfaceC56023b interfaceC56023b) {
        return interfaceC56023b.mo174816b();
    }

    /* renamed from: H3 */
    public final void m175388H3(@NotNull String id4, @NotNull String value) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC60970m interfaceC60970mM175393N3 = m175393N3();
        InterfaceC58394b value2 = this.uiState.getValue();
        interfaceC60970mM175393N3.mo190405a(id4, value, value2 != null ? value2.mo106252e() : null);
    }

    /* renamed from: I3 */
    public final Integer m175389I3() {
        List<ModuleState> listM123527n;
        InterfaceC60963f interfaceC60963fM175390K3 = m175390K3();
        InterfaceC58394b value = this.uiState.getValue();
        if (value == null || (listM123527n = value.mo106252e()) == null) {
            listM123527n = C41063f.m123527n();
        }
        return interfaceC60963fM175390K3.mo190413a(listM123527n);
    }

    /* renamed from: K3 */
    public final InterfaceC60963f m175390K3() {
        return (InterfaceC60963f) this.formValidationHandler.getValue();
    }

    @NotNull
    /* renamed from: L3 */
    public final InterfaceC5605i0<InterfaceC28018a> m175391L3() {
        return this.screenEvent;
    }

    @NotNull
    /* renamed from: M3 */
    public final InterfaceC5625s0<InterfaceC58394b> m175392M3() {
        return this.uiState;
    }

    /* renamed from: N3 */
    public final InterfaceC60970m m175393N3() {
        return (InterfaceC60970m) this.visibilityHandler.getValue();
    }

    /* renamed from: O3 */
    public final void m175394O3() {
        InterfaceC60970m interfaceC60970mM175393N3 = m175393N3();
        InterfaceC58394b value = this.uiState.getValue();
        interfaceC60970mM175393N3.mo190406b(value != null ? value.mo106252e() : null);
    }

    /* renamed from: P3 */
    public final void m175395P3(@NotNull InterfaceC20688b navigationEvent) {
        Intrinsics.checkNotNullParameter(navigationEvent, "navigationEvent");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(this, navigationEvent, null), 3, null);
    }

    /* renamed from: Q3 */
    public final void m175396Q3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(this, null), 3, null);
    }

    /* renamed from: R3 */
    public final boolean m175397R3() {
        List<ModuleState> listM123527n;
        InterfaceC60963f interfaceC60963fM175390K3 = m175390K3();
        InterfaceC58394b value = this.uiState.getValue();
        if (value == null || (listM123527n = value.mo106252e()) == null) {
            listM123527n = C41063f.m123527n();
        }
        return interfaceC60963fM175390K3.mo190414b(listM123527n);
    }

    @NotNull
    public final InterfaceC5605i0<InterfaceC20688b> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // nv1.C56275d, ov1.InterfaceC58411a
    /* renamed from: s */
    public void mo167032s(@NotNull InterfaceC28019b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof InterfaceC28019b.OnValueChange)) {
            super.mo167032s(event);
        } else {
            InterfaceC28019b.OnValueChange onValueChange = (InterfaceC28019b.OnValueChange) event;
            m175388H3(onValueChange.getId(), onValueChange.getValue());
        }
    }
}
