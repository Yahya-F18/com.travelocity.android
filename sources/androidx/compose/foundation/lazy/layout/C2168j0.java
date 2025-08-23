package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.semantics.ScrollAxisRange;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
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
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p501p1.C59271h1;
import p501p1.InterfaceC59268g1;
import p659v1.C77017b;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LazyLayoutSemantics.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010-\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0014\u00103\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/j0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/g1;", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/s;", "itemProviderLambda", "Landroidx/compose/foundation/lazy/layout/h0;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "userScrollEnabled", "reverseScrolling", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/h0;Landroidx/compose/foundation/gestures/c0;ZZ)V", "", "L1", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "M1", "()V", "d", "Lkotlin/jvm/functions/Function0;", "e", "Landroidx/compose/foundation/lazy/layout/h0;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/gestures/c0;", "g", "Z", "h", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "i", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "scrollAxisRange", "Lkotlin/Function1;", "", "", "j", "Lkotlin/jvm/functions/Function1;", "indexForKeyMapping", "k", "scrollToIndexAction", "K1", "()Z", "isVertical", "getShouldAutoInvalidate", "shouldAutoInvalidate", "Lv1/b;", "J1", "()Lv1/b;", "collectionInfo", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.j0 */
/* loaded from: classes.dex */
public final class C2168j0 extends Modifier.AbstractC3066a implements InterfaceC59268g1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function0<? extends InterfaceC2185s> itemProviderLambda;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC2164h0 state;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public EnumC1906c0 orientation;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean userScrollEnabled;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean reverseScrolling;

    /* renamed from: i, reason: from kotlin metadata */
    public ScrollAxisRange scrollAxisRange;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Object, Integer> indexForKeyMapping = new b();

    /* renamed from: k, reason: from kotlin metadata */
    public Function1<? super Integer, Boolean> scrollToIndexAction;

    /* compiled from: LazyLayoutSemantics.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.j0$a */
    public static final class a extends Lambda implements Function0<Float> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(C2168j0.this.state.getViewport() - C2168j0.this.state.mo7757a());
        }
    }

    /* compiled from: LazyLayoutSemantics.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "needle", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.layout.j0$b */
    public static final class b extends Lambda implements Function1<Object, Integer> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull Object obj) {
            InterfaceC2185s interfaceC2185s = (InterfaceC2185s) C2168j0.this.itemProviderLambda.invoke();
            int itemCount = interfaceC2185s.getItemCount();
            int i14 = 0;
            while (true) {
                if (i14 >= itemCount) {
                    i14 = -1;
                    break;
                }
                if (Intrinsics.m123810e(interfaceC2185s.mo7894c(i14), obj)) {
                    break;
                }
                i14++;
            }
            return Integer.valueOf(i14);
        }
    }

    /* compiled from: LazyLayoutSemantics.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.j0$c */
    public static final class c extends Lambda implements Function0<Float> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C2168j0.this.state.mo7759c());
        }
    }

    /* compiled from: LazyLayoutSemantics.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.j0$d */
    public static final class d extends Lambda implements Function0<Float> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C2168j0.this.state.mo7760d());
        }
    }

    /* compiled from: LazyLayoutSemantics.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.layout.j0$e */
    public static final class e extends Lambda implements Function1<Integer, Boolean> {

        /* compiled from: LazyLayoutSemantics.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", m123675f = "LazyLayoutSemantics.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.lazy.layout.j0$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f10844d;

            /* renamed from: e */
            public final /* synthetic */ C2168j0 f10845e;

            /* renamed from: f */
            public final /* synthetic */ int f10846f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2168j0 c2168j0, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10845e = c2168j0;
                this.f10846f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f10845e, this.f10846f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f10844d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2164h0 interfaceC2164h0 = this.f10845e.state;
                    int i15 = this.f10846f;
                    this.f10844d = 1;
                    if (interfaceC2164h0.mo7758b(i15, this) == objM68194g) {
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

        public e() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m8092a(int i14) {
            InterfaceC2185s interfaceC2185s = (InterfaceC2185s) C2168j0.this.itemProviderLambda.invoke();
            if (i14 >= 0 && i14 < interfaceC2185s.getItemCount()) {
                C84086k.m264625d(C2168j0.this.getCoroutineScope(), null, null, new a(C2168j0.this, i14, null), 3, null);
                return Boolean.TRUE;
            }
            throw new IllegalArgumentException(("Can't scroll to index " + i14 + ", it is out of bounds [0, " + interfaceC2185s.getItemCount() + ')').toString());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return m8092a(num.intValue());
        }
    }

    public C2168j0(@NotNull Function0<? extends InterfaceC2185s> function0, @NotNull InterfaceC2164h0 interfaceC2164h0, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15) {
        this.itemProviderLambda = function0;
        this.state = interfaceC2164h0;
        this.orientation = enumC1906c0;
        this.userScrollEnabled = z14;
        this.reverseScrolling = z15;
        m8090M1();
    }

    /* renamed from: K1 */
    private final boolean m8087K1() {
        return this.orientation == EnumC1906c0.Vertical;
    }

    /* renamed from: J1 */
    public final C77017b m8088J1() {
        return this.state.mo7761e();
    }

    /* renamed from: L1 */
    public final void m8089L1(@NotNull Function0<? extends InterfaceC2185s> itemProviderLambda, @NotNull InterfaceC2164h0 state, @NotNull EnumC1906c0 orientation, boolean userScrollEnabled, boolean reverseScrolling) {
        this.itemProviderLambda = itemProviderLambda;
        this.state = state;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            C59271h1.m185274b(this);
        }
        if (this.userScrollEnabled == userScrollEnabled && this.reverseScrolling == reverseScrolling) {
            return;
        }
        this.userScrollEnabled = userScrollEnabled;
        this.reverseScrolling = reverseScrolling;
        m8090M1();
        C59271h1.m185274b(this);
    }

    /* renamed from: M1 */
    public final void m8090M1() {
        this.scrollAxisRange = new ScrollAxisRange(new c(), new d(), this.reverseScrolling);
        this.scrollToIndexAction = this.userScrollEnabled ? new e() : null;
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        C77035t.m241598D0(interfaceC77038w, true);
        C77035t.m241669w(interfaceC77038w, this.indexForKeyMapping);
        if (m8087K1()) {
            ScrollAxisRange scrollAxisRange = this.scrollAxisRange;
            if (scrollAxisRange == null) {
                Intrinsics.m123828w("scrollAxisRange");
                scrollAxisRange = null;
            }
            C77035t.m241602F0(interfaceC77038w, scrollAxisRange);
        } else {
            ScrollAxisRange scrollAxisRange2 = this.scrollAxisRange;
            if (scrollAxisRange2 == null) {
                Intrinsics.m123828w("scrollAxisRange");
                scrollAxisRange2 = null;
            }
            C77035t.m241642i0(interfaceC77038w, scrollAxisRange2);
        }
        Function1<? super Integer, Boolean> function1 = this.scrollToIndexAction;
        if (function1 != null) {
            C77035t.m241623Y(interfaceC77038w, null, function1, 1, null);
        }
        C77035t.m241661s(interfaceC77038w, null, new a(), 1, null);
        C77035t.m241626a0(interfaceC77038w, m8088J1());
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return false;
    }
}
