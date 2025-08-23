package wn1;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md0.UISignalPayloadSharedInput;
import md0.m82;
import org.jetbrains.annotations.NotNull;
import p671vh.NewMessageModuleQuery;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yo1.C85796a;

/* compiled from: MessageModuleViewModel.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\u00062\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJm\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\n0\t2\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n0\tH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001d\u0010\u0003R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u0003\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u0010\u0003\u001a\u0004\b3\u00104\"\u0004\b5\u00106R6\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\n0\t8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b>\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R6\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n0\t8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b?\u00109\u0012\u0004\bB\u0010\u0003\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R(\u0010I\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bH\u0010\u0003\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\bR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00040J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR \u0010S\u001a\b\u0012\u0004\u0012\u00020\u00040N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0T0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010LR&\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0T0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010P\u001a\u0004\bX\u0010RR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00040J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010LR \u0010^\u001a\b\u0012\u0004\u0012\u00020\u00040N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010P\u001a\u0004\b]\u0010RR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00040J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010LR \u0010c\u001a\b\u0012\u0004\u0012\u00020\u00040N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\ba\u0010P\u001a\u0004\bb\u0010R¨\u0006d"}, m122960d2 = {"Lwn1/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "shouldRetry", "", "I3", "(Z)V", "Lma/w0;", "", "Lmd0/fr4;", "serverSignalsPayload", "shouldShowFallbackForFailure", "q3", "(Lma/w0;Z)V", "", "checkoutSessionId", "Lmd0/u40;", "contextInput", "Lmd0/m82;", "mmLocation", "Lmd0/df1;", "dynamicData", "messageNames", "z3", "(Ljava/lang/String;Lmd0/u40;Lmd0/m82;Lma/w0;Lma/w0;Lma/w0;)V", "G3", "F3", "H3", "La03/n;", "Lvh/b$b;", "d", "La03/n;", "sharedUIQueryViewModel", "e", "Ljava/lang/String;", "r3", "()Ljava/lang/String;", "A3", "(Ljava/lang/String;)V", "getCheckoutSessionId$annotations", PhoneLaunchActivity.TAG, "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "B3", "(Lmd0/u40;)V", "getContextInput$annotations", "g", "Lmd0/m82;", "v3", "()Lmd0/m82;", "E3", "(Lmd0/m82;)V", "getMmLocation$annotations", "h", "Lma/w0;", "s3", "()Lma/w0;", "C3", "(Lma/w0;)V", "getDynamicData$annotations", "i", "u3", "D3", "getMessageNames$annotations", "j", "Z", "getShouldInitialise", "()Z", "setShouldInitialise", "getShouldInitialise$annotations", "shouldInitialise", "Law3/e0;", "k", "Law3/e0;", "_shouldRetryInitialization", "Law3/s0;", "l", "Law3/s0;", "w3", "()Law3/s0;", "shouldRetryInitialization", "Luz2/d;", "m", "_messageModuleUiStateFlow", "n", "t3", "messageModuleUiStateFlow", "o", "_shouldShowMessageBanner", "p", "y3", "shouldShowMessageBanner", "q", "_shouldShowFallback", "r", "x3", "shouldShowFallback", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wn1.a */
/* loaded from: classes18.dex */
public final class C80072a extends AbstractC4086d1 {

    /* renamed from: s */
    public static final int f330775s = 8;

    /* renamed from: e, reason: from kotlin metadata */
    public String checkoutSessionId;

    /* renamed from: f, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: g, reason: from kotlin metadata */
    public m82 mmLocation;

    /* renamed from: h, reason: from kotlin metadata */
    public AbstractC46506w0<? extends List<GraphQLPairInput>> dynamicData;

    /* renamed from: i, reason: from kotlin metadata */
    public AbstractC46506w0<? extends List<String>> messageNames;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _shouldRetryInitialization;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> shouldRetryInitialization;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<NewMessageModuleQuery.Data>> _messageModuleUiStateFlow;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<NewMessageModuleQuery.Data>> messageModuleUiStateFlow;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _shouldShowMessageBanner;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> shouldShowMessageBanner;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _shouldShowFallback;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> shouldShowFallback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC0087n<NewMessageModuleQuery.Data> sharedUIQueryViewModel = C66892f0.m209688m(null, false, false, 7, null);

    /* renamed from: j, reason: from kotlin metadata */
    public boolean shouldInitialise = true;

    /* compiled from: MessageModuleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.MessageModuleViewModel$1", m123675f = "MessageModuleViewModel.kt", m123676l = {59}, m123677m = "invokeSuspend")
    /* renamed from: wn1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330791d;

        /* compiled from: MessageModuleViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wn1.a$a$a, reason: collision with other inner class name */
        public static final class C90292a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C80072a f330793d;

            public C90292a(C80072a c80072a) {
                this.f330793d = c80072a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<NewMessageModuleQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f330793d.m252898I3(false);
                }
                this.f330793d._messageModuleUiStateFlow.mo25601h(abstractC76863d);
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C80072a.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f330791d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C80072a.this.sharedUIQueryViewModel.getState();
                C90292a c90292a = new C90292a(C80072a.this);
                this.f330791d = 1;
                if (state.collect(c90292a, this) == objM68194g) {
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

    /* compiled from: MessageModuleViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wn1.a$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f330794a;

        static {
            int[] iArr = new int[m82.values().length];
            try {
                iArr[m82.f195605z.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m82.f195602w.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m82.f195601v.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f330794a = iArr;
        }
    }

    public C80072a() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.TRUE);
        this._shouldRetryInitialization = interfaceC5597e0M25784a;
        this.shouldRetryInitialization = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC76863d<NewMessageModuleQuery.Data>> interfaceC5597e0M25784a2 = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._messageModuleUiStateFlow = interfaceC5597e0M25784a2;
        this.messageModuleUiStateFlow = C5608k.m25678b(interfaceC5597e0M25784a2);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this._shouldShowMessageBanner = interfaceC5597e0M25784a3;
        this.shouldShowMessageBanner = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a4 = C5629u0.m25784a(bool);
        this._shouldShowFallback = interfaceC5597e0M25784a4;
        this.shouldShowFallback = C5608k.m25678b(interfaceC5597e0M25784a4);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: A3 */
    public final void m252890A3(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkoutSessionId = str;
    }

    /* renamed from: B3 */
    public final void m252891B3(@NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "<set-?>");
        this.contextInput = contextInput;
    }

    /* renamed from: C3 */
    public final void m252892C3(@NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> abstractC46506w0) {
        Intrinsics.checkNotNullParameter(abstractC46506w0, "<set-?>");
        this.dynamicData = abstractC46506w0;
    }

    /* renamed from: D3 */
    public final void m252893D3(@NotNull AbstractC46506w0<? extends List<String>> abstractC46506w0) {
        Intrinsics.checkNotNullParameter(abstractC46506w0, "<set-?>");
        this.messageNames = abstractC46506w0;
    }

    /* renamed from: E3 */
    public final void m252894E3(@NotNull m82 m82Var) {
        Intrinsics.checkNotNullParameter(m82Var, "<set-?>");
        this.mmLocation = m82Var;
    }

    /* renamed from: F3 */
    public final void m252895F3() {
        this._shouldShowMessageBanner.setValue(Boolean.FALSE);
    }

    /* renamed from: G3 */
    public final void m252896G3() {
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._shouldShowMessageBanner;
        Boolean bool = Boolean.TRUE;
        interfaceC5597e0.setValue(bool);
        this._shouldShowFallback.setValue(bool);
        this._messageModuleUiStateFlow.setValue(new AbstractC76863d.Error(null, new Throwable("FallbackErrorComponentToBeDisplayed"), null, C41077t.m123590j(), 4, null));
    }

    /* renamed from: H3 */
    public final void m252897H3() {
        AbstractC76863d<NewMessageModuleQuery.Data> success;
        int i14 = b.f330794a[m252904v3().ordinal()];
        if (i14 == 1) {
            success = new AbstractC76863d.Success(C85796a.f353853a.m269396c(), false, null, null, 14, null);
        } else if (i14 == 2) {
            success = new AbstractC76863d.Success(C85796a.f353853a.m269395b(), false, null, null, 14, null);
        } else if (i14 != 3) {
            success = new AbstractC76863d.Error<>(null, new Throwable(""), null, C41077t.m123590j(), 4, null);
        } else {
            success = new AbstractC76863d.Success(C85796a.f353853a.m269394a(), false, null, null, 14, null);
        }
        this._messageModuleUiStateFlow.mo25601h(success);
    }

    /* renamed from: I3 */
    public final void m252898I3(boolean shouldRetry) {
        this._shouldRetryInitialization.setValue(Boolean.valueOf(shouldRetry));
    }

    @NotNull
    public final ContextInput getContextInput() {
        ContextInput contextInput = this.contextInput;
        if (contextInput != null) {
            return contextInput;
        }
        Intrinsics.m123828w("contextInput");
        return null;
    }

    /* renamed from: q3 */
    public final void m252899q3(@NotNull AbstractC46506w0<? extends List<UISignalPayloadSharedInput>> serverSignalsPayload, boolean shouldShowFallbackForFailure) {
        Intrinsics.checkNotNullParameter(serverSignalsPayload, "serverSignalsPayload");
        this._shouldShowMessageBanner.setValue(Boolean.TRUE);
        this._shouldShowFallback.setValue(Boolean.valueOf(shouldShowFallbackForFailure));
        this.sharedUIQueryViewModel.mo242w(new NewMessageModuleQuery(getContextInput(), m252901s3(), m252904v3(), m252900r3(), AbstractC46506w0.INSTANCE.m146517a(), serverSignalsPayload, m252903u3()), EnumC81214a.f335354d, EnumC76865f.f311913e, true, null);
    }

    @NotNull
    /* renamed from: r3 */
    public final String m252900r3() {
        String str = this.checkoutSessionId;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("checkoutSessionId");
        return null;
    }

    @NotNull
    /* renamed from: s3 */
    public final AbstractC46506w0<List<GraphQLPairInput>> m252901s3() {
        AbstractC46506w0 abstractC46506w0 = this.dynamicData;
        if (abstractC46506w0 != null) {
            return abstractC46506w0;
        }
        Intrinsics.m123828w("dynamicData");
        return null;
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC76863d<NewMessageModuleQuery.Data>> m252902t3() {
        return this.messageModuleUiStateFlow;
    }

    @NotNull
    /* renamed from: u3 */
    public final AbstractC46506w0<List<String>> m252903u3() {
        AbstractC46506w0 abstractC46506w0 = this.messageNames;
        if (abstractC46506w0 != null) {
            return abstractC46506w0;
        }
        Intrinsics.m123828w("messageNames");
        return null;
    }

    @NotNull
    /* renamed from: v3 */
    public final m82 m252904v3() {
        m82 m82Var = this.mmLocation;
        if (m82Var != null) {
            return m82Var;
        }
        Intrinsics.m123828w("mmLocation");
        return null;
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC5625s0<Boolean> m252905w3() {
        return this.shouldRetryInitialization;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5625s0<Boolean> m252906x3() {
        return this.shouldShowFallback;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<Boolean> m252907y3() {
        return this.shouldShowMessageBanner;
    }

    /* renamed from: z3 */
    public final void m252908z3(@NotNull String checkoutSessionId, @NotNull ContextInput contextInput, @NotNull m82 mmLocation, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> dynamicData, @NotNull AbstractC46506w0<? extends List<UISignalPayloadSharedInput>> serverSignalsPayload, @NotNull AbstractC46506w0<? extends List<String>> messageNames) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(mmLocation, "mmLocation");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(serverSignalsPayload, "serverSignalsPayload");
        Intrinsics.checkNotNullParameter(messageNames, "messageNames");
        if (this.shouldInitialise) {
            this._shouldShowMessageBanner.setValue(Boolean.TRUE);
            m252890A3(checkoutSessionId);
            m252891B3(contextInput);
            m252894E3(mmLocation);
            m252892C3(dynamicData);
            m252893D3(messageNames);
            m252899q3(serverSignalsPayload, mmLocation == m82.f195580F);
            this.shouldInitialise = false;
        }
    }
}
