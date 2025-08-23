package jp1;

import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import hp1.EnumC32703h;
import hp1.FormAttributes;
import hp1.SmartFormTrackingData;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import jm1.ValidationResult;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormInput;
import pp1.C60778d;
import xv3.C84060e1;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: SmartFormField.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u001e\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012 \u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00052\b\b\u0002\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0002H\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0017¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010*\u001a\u0004\b-\u0010,R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b/\u00100R/\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\t0\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010:R4\u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010?\u001a\u0004\b@\u0010AR+\u0010F\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\b5\u0010,\"\u0004\bE\u0010\"R\"\u0010M\u001a\u00020G8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\b9\u0010J\"\u0004\bK\u0010LR\"\u0010S\u001a\u00020N8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b@\u0010O\u001a\u0004\b1\u0010P\"\u0004\bQ\u0010RR-\u0010W\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100T\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00128\u0006¢\u0006\f\n\u0004\bU\u0010>\u001a\u0004\bH\u0010VR+\u0010Y\u001a\u00020\r2\u0006\u0010B\u001a\u00020\r8D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010D\u001a\u0004\bU\u0010<\"\u0004\bX\u0010\u001dR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R2\u0010_\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u0010>\u0012\u0004\b^\u0010$\u001a\u0004\bC\u0010VR\u001a\u0010a\u001a\u00020\r8FX\u0087\u0004¢\u0006\f\u0012\u0004\b`\u0010$\u001a\u0004\b=\u0010<¨\u0006b"}, m122960d2 = {"Ljp1/e;", "", "", "inputId", "formFieldName", "", "Lgk/b0$c;", "validations", "Law3/s0;", "", "inputValueFlow", "Lpp1/d;", "smartFormValidationEngine", "", "isFocusable", "Lkotlin/Function2;", "", "onValueChange", "Lkotlin/Function1;", "Lhp1/g;", "trackFormEvent", "isRequiredField", "Lkotlin/Function3;", "Ljm1/b2;", "updateErrorFieldsState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Law3/s0;Lpp1/d;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function3;)V", "fromBookButtonClick", "u", "(Z)V", "w", "(Z)Ljava/util/List;", "error", "q", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "()Ljava/lang/String;", "getFormFieldName", "Ljava/util/List;", "getValidations", "()Ljava/util/List;", "d", "Law3/s0;", "i", "()Law3/s0;", "e", "Lpp1/d;", "getSmartFormValidationEngine", "()Lpp1/d;", PhoneLaunchActivity.TAG, "Z", "n", "()Z", "g", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function3;", "l", "()Lkotlin/jvm/functions/Function3;", "<set-?>", "j", "Ln0/i1;", "r", "errorMessage", "Landroidx/compose/ui/focus/y;", "k", "Landroidx/compose/ui/focus/y;", "()Landroidx/compose/ui/focus/y;", "s", "(Landroidx/compose/ui/focus/y;)V", "focusRequester", "Landroidx/compose/foundation/relocation/b;", "Landroidx/compose/foundation/relocation/b;", "()Landroidx/compose/foundation/relocation/b;", "p", "(Landroidx/compose/foundation/relocation/b;)V", "bringIntoViewRequester", "Lkotlin/coroutines/Continuation;", "m", "()Lkotlin/jvm/functions/Function1;", "scrollToField", "t", "validateOnValueChange", "Lxv3/o0;", "o", "Lxv3/o0;", "debounceScope", "getOnValueChangeListener$annotations", "onValueChangeListener", "getHasError$annotations", "hasError", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp1.e */
/* loaded from: classes18.dex */
public abstract class AbstractC37731e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String inputId;

    /* renamed from: b, reason: from kotlin metadata */
    public final String formFieldName;

    /* renamed from: c, reason: from kotlin metadata */
    public final List<SmartFormInput.Validation> validations;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, List<String>>> inputValueFlow;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C60778d smartFormValidationEngine;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isFocusable;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean isRequiredField;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 errorMessage;

    /* renamed from: k, reason: from kotlin metadata */
    public C3143y focusRequester;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC2306b bringIntoViewRequester;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Function1<Continuation<? super Unit>, Object> scrollToField;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 validateOnValueChange;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 debounceScope;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<String>, Unit> onValueChangeListener;

    /* compiled from: SmartFormField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormField$onValueChangeListener$1$1", m123675f = "SmartFormField.kt", m123676l = {73}, m123677m = "invokeSuspend")
    /* renamed from: jp1.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f144864d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC37731e.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f144864d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f144864d = 1;
                if (C84143y0.m264760b(500L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if (AbstractC37731e.this.m112945m()) {
                AbstractC37731e.m112934v(AbstractC37731e.this, false, 1, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormField.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormField$scrollToField$1", m123675f = "SmartFormField.kt", m123676l = {50}, m123677m = "invokeSuspend")
    /* renamed from: jp1.e$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f144866d;

        public b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AbstractC37731e.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f144866d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC37731e abstractC37731e = AbstractC37731e.this;
                if (abstractC37731e.bringIntoViewRequester != null) {
                    InterfaceC2306b interfaceC2306bM112937d = abstractC37731e.m112937d();
                    this.f144866d = 1;
                    if (InterfaceC2306b.m8646b(interfaceC2306bM112937d, null, this, 1, null) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            AbstractC37731e abstractC37731e2 = AbstractC37731e.this;
            if (abstractC37731e2.focusRequester != null && abstractC37731e2.getIsFocusable()) {
                AbstractC37731e.this.m112939f().m13095g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC37731e(@NotNull String inputId, String str, List<SmartFormInput.Validation> list, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull C60778d smartFormValidationEngine, boolean z14, @NotNull final Function2<? super String, ? super List<String>, Unit> onValueChange, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, boolean z15, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState) {
        Intrinsics.checkNotNullParameter(inputId, "inputId");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(smartFormValidationEngine, "smartFormValidationEngine");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        this.inputId = inputId;
        this.formFieldName = str;
        this.validations = list;
        this.inputValueFlow = inputValueFlow;
        this.smartFormValidationEngine = smartFormValidationEngine;
        this.isFocusable = z14;
        this.trackFormEvent = trackFormEvent;
        this.isRequiredField = z15;
        this.updateErrorFieldsState = updateErrorFieldsState;
        this.errorMessage = C53513x2.m167685f("", null, 2, null);
        this.scrollToField = new b(null);
        this.validateOnValueChange = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.debounceScope = C84107p0.m264714a(C84060e1.m264496c().plus(C84061e2.m264499b(null, 1, null)));
        this.onValueChangeListener = new Function1() { // from class: jp1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC37731e.m112933o(this.f144846d, onValueChange, (List) obj);
            }
        };
    }

    /* renamed from: o */
    public static final Unit m112933o(AbstractC37731e abstractC37731e, Function2 function2, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C84061e2.m264506i(abstractC37731e.debounceScope.getCoroutineContext(), null, 1, null);
        function2.invoke(abstractC37731e.inputId, it);
        C84086k.m264625d(abstractC37731e.debounceScope, null, null, abstractC37731e.new a(null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static /* synthetic */ void m112934v(AbstractC37731e abstractC37731e, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validate");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        abstractC37731e.mo112952u(z14);
    }

    /* renamed from: x */
    public static /* synthetic */ List m112935x(AbstractC37731e abstractC37731e, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateField");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return abstractC37731e.m112953w(z14);
    }

    /* renamed from: b */
    public void mo112930b(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1189729606);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1189729606, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormField.Content (SmartFormField.kt:129)");
        }
        interfaceC3048a.mo12271u(-1853504359);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C2308d.m8649a();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        m112947p((InterfaceC2306b) objMo12199O);
        if (this.isFocusable) {
            interfaceC3048a.mo12271u(-1853500711);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3143y();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            m112950s((C3143y) objMo12199O2);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: c */
    public void mo112936c() {
        m112949r("");
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC2306b m112937d() {
        InterfaceC2306b interfaceC2306b = this.bringIntoViewRequester;
        if (interfaceC2306b != null) {
            return interfaceC2306b;
        }
        Intrinsics.m123828w("bringIntoViewRequester");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: e */
    public final String m112938e() {
        return (String) this.errorMessage.getValue();
    }

    @NotNull
    /* renamed from: f */
    public final C3143y m112939f() {
        C3143y c3143y = this.focusRequester;
        if (c3143y != null) {
            return c3143y;
        }
        Intrinsics.m123828w("focusRequester");
        return null;
    }

    /* renamed from: g */
    public final boolean m112940g() {
        return m112938e().length() > 0;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getInputId() {
        return this.inputId;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC5625s0<Map<String, List<String>>> m112942i() {
        return this.inputValueFlow;
    }

    @NotNull
    /* renamed from: j */
    public final Function1<List<String>, Unit> m112943j() {
        return this.onValueChangeListener;
    }

    @NotNull
    /* renamed from: k */
    public final Function1<Continuation<? super Unit>, Object> m112944k() {
        return this.scrollToField;
    }

    @NotNull
    /* renamed from: l */
    public Function3<String, ValidationError, Boolean, Unit> mo112931l() {
        return this.updateErrorFieldsState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final boolean m112945m() {
        return ((Boolean) this.validateOnValueChange.getValue()).booleanValue();
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsFocusable() {
        return this.isFocusable;
    }

    /* renamed from: p */
    public final void m112947p(@NotNull InterfaceC2306b interfaceC2306b) {
        Intrinsics.checkNotNullParameter(interfaceC2306b, "<set-?>");
        this.bringIntoViewRequester = interfaceC2306b;
    }

    /* renamed from: q */
    public final void m112948q(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        m112949r(error);
    }

    /* renamed from: r */
    public final void m112949r(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage.setValue(str);
    }

    /* renamed from: s */
    public final void m112950s(@NotNull C3143y c3143y) {
        Intrinsics.checkNotNullParameter(c3143y, "<set-?>");
        this.focusRequester = c3143y;
    }

    /* renamed from: t */
    public final void m112951t(boolean z14) {
        this.validateOnValueChange.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public void mo112952u(boolean fromBookButtonClick) {
        if (m112953w(fromBookButtonClick).isEmpty()) {
            mo112931l().invoke(this.inputId, null, Boolean.FALSE);
        } else {
            mo112931l().invoke(this.inputId, new ValidationError(this.inputId, this.scrollToField), Boolean.FALSE);
        }
    }

    @NotNull
    /* renamed from: w */
    public final List<ValidationError> m112953w(boolean fromBookButtonClick) {
        String str;
        List<String> list = this.inputValueFlow.getValue().get(this.inputId);
        if (list == null || (str = (String) CollectionsKt.m123365x0(list, 0)) == null) {
            str = "";
        }
        C60778d c60778d = this.smartFormValidationEngine;
        List<SmartFormInput.Validation> listM123527n = this.validations;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        ValidationResult validationResultM189821a = c60778d.m189821a(listM123527n, str);
        if (!validationResultM189821a.getHasError()) {
            mo112936c();
            return C41063f.m123527n();
        }
        String errorMessage = validationResultM189821a.getErrorMessage();
        if (errorMessage != null) {
            if (errorMessage.length() > 0 && (fromBookButtonClick || m112938e().length() == 0)) {
                this.trackFormEvent.invoke(new SmartFormTrackingData(EnumC32703h.f122979j, C41062e.m123518e(errorMessage), null, new FormAttributes(null, null, this.formFieldName, Boolean.valueOf(this.isRequiredField), null, 19, null), null, null, null, null, null, null, 1012, null));
                m112951t(true);
            }
            m112948q(errorMessage);
        }
        return C41062e.m123518e(new ValidationError(this.inputId, this.scrollToField));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ AbstractC37731e(java.lang.String r12, java.lang.String r13, java.util.List r14, aw3.InterfaceC5625s0 r15, pp1.C60778d r16, boolean r17, kotlin.jvm.functions.Function2 r18, kotlin.jvm.functions.Function1 r19, boolean r20, kotlin.jvm.functions.Function3 r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 2
            if (r1 == 0) goto L7
            r13 = 0
        L7:
            r2 = r13
            r13 = r0 & 32
            r1 = 0
            if (r13 == 0) goto Lf
            r6 = r1
            goto L11
        Lf:
            r6 = r17
        L11:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L23
            r9 = r1
            r0 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            r7 = r18
            r8 = r19
            r10 = r21
            r1 = r12
            goto L31
        L23:
            r9 = r20
            r0 = r11
            r1 = r12
            r3 = r14
            r4 = r15
            r5 = r16
            r7 = r18
            r8 = r19
            r10 = r21
        L31:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jp1.AbstractC37731e.<init>(java.lang.String, java.lang.String, java.util.List, aw3.s0, pp1.d, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function3, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
