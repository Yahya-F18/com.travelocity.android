package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.foundation.text.input.internal.AbstractC2485o2;
import androidx.compose.foundation.text.selection.C2597c0;
import androidx.compose.foundation.text.selection.C2625q0;
import androidx.compose.foundation.text.selection.C2627r0;
import androidx.compose.foundation.text.selection.EnumC2593a0;
import androidx.compose.foundation.text.selection.InterfaceC2618n;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3256f;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3485j3;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p165d1.C21063i;
import p166d2.C21149f;
import p166d2.C21165n;
import p166d2.C21173r;
import p166d2.C21176s0;
import p166d2.C21187y;
import p166d2.C21188y0;
import p166d2.CommitTextCommand;
import p166d2.ImeOptions;
import p166d2.InterfaceC21142b1;
import p166d2.InterfaceC21154h0;
import p166d2.TextFieldValue;
import p166d2.TransformedText;
import p226f1.InterfaceC26244f;
import p307i2.EnumC33518i;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;
import p760y0.AbstractC84454k;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84103o0;

/* compiled from: CoreTextField.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001aæ\u0001\u0010!\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00112)\b\u0002\u0010 \u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b!\u0010\"\u001a-\u0010&\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cH\u0003¢\u0006\u0004\b&\u0010'\u001a#\u0010*\u001a\u00020\u0005*\u00020\u00052\u0006\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+\u001a'\u0010/\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u00100\u001a7\u00105\u001a\u00020\u00032\u0006\u00102\u001a\u0002012\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b7\u00108\u001a4\u0010=\u001a\u00020\u0003*\u0002092\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0080@¢\u0006\u0004\b=\u0010>\u001a\u001f\u0010@\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#2\u0006\u0010?\u001a\u00020\u0011H\u0003¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010B\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\bB\u0010C\u001a'\u0010D\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\bD\u0010E¨\u0006G²\u0006\f\u0010F\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, m122960d2 = {"Ld2/q0;", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Ld2/b1;", "visualTransformation", "Lx1/o0;", "onTextLayout", "La0/l;", "interactionSource", "Landroidx/compose/ui/graphics/b0;", "cursorBrush", "", "softWrap", "", "maxLines", "minLines", "Ld2/s;", "imeOptions", "Landroidx/compose/foundation/text/v;", "keyboardActions", "enabled", "readOnly", "Lkotlin/Function0;", "Lkotlin/ParameterName;", "name", "innerTextField", "decorationBox", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/q0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lx1/v0;Ld2/b1;Lkotlin/jvm/functions/Function1;La0/l;Landroidx/compose/ui/graphics/b0;ZIILd2/s;Landroidx/compose/foundation/text/v;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/text/selection/q0;", "manager", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/q0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "state", "p", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/q0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/focus/y;", "focusRequester", "allowKeyboard", "r", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/ui/focus/y;Z)V", "Ld2/s0;", "textInputService", "Ld2/h0;", "offsetMapping", "q", "(Ld2/s0;Landroidx/compose/foundation/text/LegacyTextFieldState;Ld2/q0;Ld2/s;Ld2/h0;)V", "n", "(Landroidx/compose/foundation/text/LegacyTextFieldState;)V", "Landroidx/compose/foundation/relocation/b;", "Landroidx/compose/foundation/text/g0;", "textDelegate", "textLayoutResult", "m", "(Landroidx/compose/foundation/relocation/b;Ld2/q0;Landroidx/compose/foundation/text/g0;Lx1/o0;Ld2/h0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "d", "(Landroidx/compose/foundation/text/selection/q0;ZLandroidx/compose/runtime/a;I)V", "e", "(Landroidx/compose/foundation/text/selection/q0;Landroidx/compose/runtime/a;I)V", "o", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Ld2/q0;Ld2/h0;)V", "writeable", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class CoreTextFieldKt {

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1", m123675f = "CoreTextField.kt", m123676l = {357}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$b */
    public static final class C2336b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11838d;

        /* renamed from: e */
        public final /* synthetic */ LegacyTextFieldState f11839e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f11840f;

        /* renamed from: g */
        public final /* synthetic */ C21176s0 f11841g;

        /* renamed from: h */
        public final /* synthetic */ C2625q0 f11842h;

        /* renamed from: i */
        public final /* synthetic */ ImeOptions f11843i;

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$b$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f11844d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53426d3<Boolean> interfaceC53426d3) {
                super(0);
                this.f11844d = interfaceC53426d3;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(CoreTextFieldKt.m8763b(this.f11844d));
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "writeable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$b$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ LegacyTextFieldState f11845d;

            /* renamed from: e */
            public final /* synthetic */ C21176s0 f11846e;

            /* renamed from: f */
            public final /* synthetic */ C2625q0 f11847f;

            /* renamed from: g */
            public final /* synthetic */ ImeOptions f11848g;

            public b(LegacyTextFieldState legacyTextFieldState, C21176s0 c21176s0, C2625q0 c2625q0, ImeOptions imeOptions) {
                this.f11845d = legacyTextFieldState;
                this.f11846e = c21176s0;
                this.f11847f = c2625q0;
                this.f11848g = imeOptions;
            }

            /* renamed from: a */
            public final Object m8783a(boolean z14, @NotNull Continuation<? super Unit> continuation) {
                if (z14 && this.f11845d.m8820e()) {
                    CoreTextFieldKt.m8778q(this.f11846e, this.f11845d, this.f11847f.m10269O(), this.f11848g, this.f11847f.getOffsetMapping());
                } else {
                    CoreTextFieldKt.m8775n(this.f11845d);
                }
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m8783a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2336b(LegacyTextFieldState legacyTextFieldState, InterfaceC53426d3<Boolean> interfaceC53426d3, C21176s0 c21176s0, C2625q0 c2625q0, ImeOptions imeOptions, Continuation<? super C2336b> continuation) {
            super(2, continuation);
            this.f11839e = legacyTextFieldState;
            this.f11840f = interfaceC53426d3;
            this.f11841g = c21176s0;
            this.f11842h = c2625q0;
            this.f11843i = imeOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C2336b(this.f11839e, this.f11840f, this.f11841g, this.f11842h, this.f11843i, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11838d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new a(this.f11840f));
                    b bVar = new b(this.f11839e, this.f11841g, this.f11842h, this.f11843i);
                    this.f11838d = 1;
                    if (interfaceC5604iM167632s.collect(bVar, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                CoreTextFieldKt.m8775n(this.f11839e);
                this = Unit.f159932a;
                return this;
            } catch (Throwable th4) {
                CoreTextFieldKt.m8775n(this.f11839e);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C2336b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$c */
    public static final class C2337c extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C2625q0 f11849d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/text/CoreTextFieldKt$c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$c$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C2625q0 f11850a;

            public a(C2625q0 c2625q0) {
                this.f11850a = c2625q0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f11850a.m10272R();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2337c(C2625q0 c2625q0) {
            super(1);
            this.f11849d = c2625q0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new a(this.f11849d);
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$e */
    public static final class C2339e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f11855d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f11856e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f11857f;

        /* renamed from: g */
        public final /* synthetic */ TextStyle f11858g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC21142b1 f11859h;

        /* renamed from: i */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f11860i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f11861j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3154b0 f11862k;

        /* renamed from: l */
        public final /* synthetic */ boolean f11863l;

        /* renamed from: m */
        public final /* synthetic */ int f11864m;

        /* renamed from: n */
        public final /* synthetic */ int f11865n;

        /* renamed from: o */
        public final /* synthetic */ ImeOptions f11866o;

        /* renamed from: p */
        public final /* synthetic */ C2644v f11867p;

        /* renamed from: q */
        public final /* synthetic */ boolean f11868q;

        /* renamed from: r */
        public final /* synthetic */ boolean f11869r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Function2<? super InterfaceC3048a, ? super Integer, Unit>, InterfaceC3048a, Integer, Unit> f11870s;

        /* renamed from: t */
        public final /* synthetic */ int f11871t;

        /* renamed from: u */
        public final /* synthetic */ int f11872u;

        /* renamed from: v */
        public final /* synthetic */ int f11873v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2339e(TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, Modifier modifier, TextStyle textStyle, InterfaceC21142b1 interfaceC21142b1, Function1<? super TextLayoutResult, Unit> function12, InterfaceC0016l interfaceC0016l, AbstractC3154b0 abstractC3154b0, boolean z14, int i14, int i15, ImeOptions imeOptions, C2644v c2644v, boolean z15, boolean z16, Function3<? super Function2<? super InterfaceC3048a, ? super Integer, Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i16, int i17, int i18) {
            super(2);
            this.f11855d = textFieldValue;
            this.f11856e = function1;
            this.f11857f = modifier;
            this.f11858g = textStyle;
            this.f11859h = interfaceC21142b1;
            this.f11860i = function12;
            this.f11861j = interfaceC0016l;
            this.f11862k = abstractC3154b0;
            this.f11863l = z14;
            this.f11864m = i14;
            this.f11865n = i15;
            this.f11866o = imeOptions;
            this.f11867p = c2644v;
            this.f11868q = z15;
            this.f11869r = z16;
            this.f11870s = function3;
            this.f11871t = i16;
            this.f11872u = i17;
            this.f11873v = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            CoreTextFieldKt.m8762a(this.f11855d, this.f11856e, this.f11857f, this.f11858g, this.f11859h, this.f11860i, this.f11861j, this.f11862k, this.f11863l, this.f11864m, this.f11865n, this.f11866o, this.f11867p, this.f11868q, this.f11869r, this.f11870s, interfaceC3048a, C53512x1.m167679a(this.f11871t | 1), C53512x1.m167679a(this.f11872u), this.f11873v);
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$f */
    public static final class C2340f extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11874d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2340f(LegacyTextFieldState legacyTextFieldState) {
            super(1);
            this.f11874d = legacyTextFieldState;
        }

        /* renamed from: a */
        public final void m8786a(@NotNull InterfaceC3348w interfaceC3348w) {
            C2649x0 c2649x0M8825j = this.f11874d.m8825j();
            if (c2649x0M8825j == null) {
                return;
            }
            c2649x0M8825j.m10454h(interfaceC3348w);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m8786a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$g */
    public static final class C2341g extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11875d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f11876e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC21154h0 f11877f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2341g(LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, InterfaceC21154h0 interfaceC21154h0) {
            super(1);
            this.f11875d = legacyTextFieldState;
            this.f11876e = textFieldValue;
            this.f11877f = interfaceC21154h0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) throws Throwable {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) throws Throwable {
            C2649x0 c2649x0M8825j = this.f11875d.m8825j();
            if (c2649x0M8825j != null) {
                TextFieldValue textFieldValue = this.f11876e;
                LegacyTextFieldState legacyTextFieldState = this.f11875d;
                InterfaceC21154h0 interfaceC21154h0 = this.f11877f;
                C2570k0.INSTANCE.m9801b(interfaceC26244f.getDrawContext().mo77857b(), textFieldValue, legacyTextFieldState.m8832q(), legacyTextFieldState.m8818c(), interfaceC21154h0, c2649x0M8825j.getValue(), legacyTextFieldState.getHighlightPaint(), legacyTextFieldState.getSelectionBackgroundColor());
            }
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$h */
    public static final class C2342h extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11878d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11879e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11880f;

        /* renamed from: g */
        public final /* synthetic */ C21176s0 f11881g;

        /* renamed from: h */
        public final /* synthetic */ TextFieldValue f11882h;

        /* renamed from: i */
        public final /* synthetic */ ImeOptions f11883i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC21154h0 f11884j;

        /* renamed from: k */
        public final /* synthetic */ C2625q0 f11885k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC84103o0 f11886l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC2306b f11887m;

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", m123675f = "CoreTextField.kt", m123676l = {340}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$h$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f11888d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f11889e;

            /* renamed from: f */
            public final /* synthetic */ TextFieldValue f11890f;

            /* renamed from: g */
            public final /* synthetic */ LegacyTextFieldState f11891g;

            /* renamed from: h */
            public final /* synthetic */ C2649x0 f11892h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC21154h0 f11893i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2306b interfaceC2306b, TextFieldValue textFieldValue, LegacyTextFieldState legacyTextFieldState, C2649x0 c2649x0, InterfaceC21154h0 interfaceC21154h0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11889e = interfaceC2306b;
                this.f11890f = textFieldValue;
                this.f11891g = legacyTextFieldState;
                this.f11892h = c2649x0;
                this.f11893i = interfaceC21154h0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f11889e, this.f11890f, this.f11891g, this.f11892h, this.f11893i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f11888d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2306b interfaceC2306b = this.f11889e;
                    TextFieldValue textFieldValue = this.f11890f;
                    C2383g0 textDelegate = this.f11891g.getTextDelegate();
                    TextLayoutResult value = this.f11892h.getValue();
                    InterfaceC21154h0 interfaceC21154h0 = this.f11893i;
                    this.f11888d = 1;
                    if (CoreTextFieldKt.m8774m(interfaceC2306b, textFieldValue, textDelegate, value, interfaceC21154h0, this) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2342h(LegacyTextFieldState legacyTextFieldState, boolean z14, boolean z15, C21176s0 c21176s0, TextFieldValue textFieldValue, ImeOptions imeOptions, InterfaceC21154h0 interfaceC21154h0, C2625q0 c2625q0, InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b) {
            super(1);
            this.f11878d = legacyTextFieldState;
            this.f11879e = z14;
            this.f11880f = z15;
            this.f11881g = c21176s0;
            this.f11882h = textFieldValue;
            this.f11883i = imeOptions;
            this.f11884j = interfaceC21154h0;
            this.f11885k = c2625q0;
            this.f11886l = interfaceC84103o0;
            this.f11887m = interfaceC2306b;
        }

        /* renamed from: a */
        public final void m8787a(@NotNull InterfaceC3114f0 interfaceC3114f0) {
            C2649x0 c2649x0M8825j;
            if (this.f11878d.m8820e() == interfaceC3114f0.mo12972a()) {
                return;
            }
            this.f11878d.m8806C(interfaceC3114f0.mo12972a());
            if (this.f11878d.m8820e() && this.f11879e && !this.f11880f) {
                CoreTextFieldKt.m8778q(this.f11881g, this.f11878d, this.f11882h, this.f11883i, this.f11884j);
            } else {
                CoreTextFieldKt.m8775n(this.f11878d);
            }
            if (interfaceC3114f0.mo12972a() && (c2649x0M8825j = this.f11878d.m8825j()) != null) {
                C84086k.m264625d(this.f11886l, null, null, new a(this.f11887m, this.f11882h, this.f11878d, c2649x0M8825j, this.f11884j, null), 3, null);
            }
            if (interfaceC3114f0.mo12972a()) {
                return;
            }
            C2625q0.m10253u(this.f11885k, null, 1, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m8787a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$i */
    public static final class C2343i extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11894d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11895e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3485j3 f11896f;

        /* renamed from: g */
        public final /* synthetic */ C2625q0 f11897g;

        /* renamed from: h */
        public final /* synthetic */ TextFieldValue f11898h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC21154h0 f11899i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2343i(LegacyTextFieldState legacyTextFieldState, boolean z14, InterfaceC3485j3 interfaceC3485j3, C2625q0 c2625q0, TextFieldValue textFieldValue, InterfaceC21154h0 interfaceC21154h0) {
            super(1);
            this.f11894d = legacyTextFieldState;
            this.f11895e = z14;
            this.f11896f = interfaceC3485j3;
            this.f11897g = c2625q0;
            this.f11898h = textFieldValue;
            this.f11899i = interfaceC21154h0;
        }

        /* renamed from: a */
        public final void m8788a(@NotNull InterfaceC3348w interfaceC3348w) {
            this.f11894d.m8809F(interfaceC3348w);
            C2649x0 c2649x0M8825j = this.f11894d.m8825j();
            if (c2649x0M8825j != null) {
                c2649x0M8825j.m10455i(interfaceC3348w);
            }
            if (this.f11895e) {
                if (this.f11894d.m8819d() == HandleState.Selection) {
                    if (this.f11894d.m8834s() && this.f11896f.mo15097a()) {
                        this.f11897g.m10292l0();
                    } else {
                        this.f11897g.m10272R();
                    }
                    this.f11894d.m8816M(C2627r0.m10310c(this.f11897g, true));
                    this.f11894d.m8815L(C2627r0.m10310c(this.f11897g, false));
                    this.f11894d.m8813J(C81433t0.m257761h(this.f11898h.getSelection()));
                } else if (this.f11894d.m8819d() == HandleState.Cursor) {
                    this.f11894d.m8813J(C2627r0.m10310c(this.f11897g, true));
                }
                CoreTextFieldKt.m8776o(this.f11894d, this.f11898h, this.f11899i);
                C2649x0 c2649x0M8825j2 = this.f11894d.m8825j();
                if (c2649x0M8825j2 != null) {
                    LegacyTextFieldState legacyTextFieldState = this.f11894d;
                    TextFieldValue textFieldValue = this.f11898h;
                    InterfaceC21154h0 interfaceC21154h0 = this.f11899i;
                    C21188y0 inputSession = legacyTextFieldState.getInputSession();
                    if (inputSession == null || !legacyTextFieldState.m8820e()) {
                        return;
                    }
                    C2570k0.INSTANCE.m9810k(inputSession, textFieldValue, interfaceC21154h0, c2649x0M8825j2);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m8788a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$j */
    public static final class C2344j extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11900d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2344j(LegacyTextFieldState legacyTextFieldState) {
            super(1);
            this.f11900d = legacyTextFieldState;
        }

        /* renamed from: a */
        public final void m8789a(boolean z14) {
            this.f11900d.m8807D(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m8789a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "offset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$k */
    public static final class C2345k extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11901d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f11902e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11903f;

        /* renamed from: g */
        public final /* synthetic */ boolean f11904g;

        /* renamed from: h */
        public final /* synthetic */ C2625q0 f11905h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC21154h0 f11906i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2345k(LegacyTextFieldState legacyTextFieldState, C3143y c3143y, boolean z14, boolean z15, C2625q0 c2625q0, InterfaceC21154h0 interfaceC21154h0) {
            super(1);
            this.f11901d = legacyTextFieldState;
            this.f11902e = c3143y;
            this.f11903f = z14;
            this.f11904g = z15;
            this.f11905h = c2625q0;
            this.f11906i = interfaceC21154h0;
        }

        /* renamed from: a */
        public final void m8790a(long j14) {
            CoreTextFieldKt.m8779r(this.f11901d, this.f11902e, !this.f11903f);
            if (this.f11901d.m8820e() && this.f11904g) {
                if (this.f11901d.m8819d() == HandleState.Selection) {
                    this.f11905h.m10300t(C21061g.m61887d(j14));
                    return;
                }
                C2649x0 c2649x0M8825j = this.f11901d.m8825j();
                if (c2649x0M8825j != null) {
                    LegacyTextFieldState legacyTextFieldState = this.f11901d;
                    C2570k0.INSTANCE.m9809j(j14, c2649x0M8825j, legacyTextFieldState.getProcessor(), this.f11906i, legacyTextFieldState.m8828m());
                    if (legacyTextFieldState.getTextDelegate().getText().length() > 0) {
                        legacyTextFieldState.m8805B(HandleState.Cursor);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m8790a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/t0;", "g", "()Landroidx/compose/foundation/text/t0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$l */
    public static final class C2346l extends Lambda implements Function0<C2641t0> {

        /* renamed from: d */
        public final /* synthetic */ EnumC1906c0 f11907d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2346l(EnumC1906c0 enumC1906c0) {
            super(0);
            this.f11907d = enumC1906c0;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2641t0 invoke() {
            return new C2641t0(this.f11907d, 0.0f, 2, null);
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m */
    public static final class C2347m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TransformedText f11908d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldValue f11909e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11910f;

        /* renamed from: g */
        public final /* synthetic */ boolean f11911g;

        /* renamed from: h */
        public final /* synthetic */ boolean f11912h;

        /* renamed from: i */
        public final /* synthetic */ ImeOptions f11913i;

        /* renamed from: j */
        public final /* synthetic */ LegacyTextFieldState f11914j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC21154h0 f11915k;

        /* renamed from: l */
        public final /* synthetic */ C2625q0 f11916l;

        /* renamed from: m */
        public final /* synthetic */ C3143y f11917m;

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2625q0 f11918d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2625q0 c2625q0) {
                super(0);
                this.f11918d = c2625q0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f11918d.m10274T();
                return Boolean.TRUE;
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$b */
        public static final class b extends Lambda implements Function1<List<TextLayoutResult>, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ LegacyTextFieldState f11919d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(LegacyTextFieldState legacyTextFieldState) {
                super(1);
                this.f11919d = legacyTextFieldState;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull List<TextLayoutResult> list) {
                boolean z14;
                if (this.f11919d.m8825j() != null) {
                    C2649x0 c2649x0M8825j = this.f11919d.m8825j();
                    Intrinsics.m123812g(c2649x0M8825j);
                    list.add(c2649x0M8825j.getValue());
                    z14 = true;
                } else {
                    z14 = false;
                }
                return Boolean.valueOf(z14);
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$c */
        public static final class c extends Lambda implements Function1<C81400d, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ LegacyTextFieldState f11920d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC77038w f11921e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(LegacyTextFieldState legacyTextFieldState, InterfaceC77038w interfaceC77038w) {
                super(1);
                this.f11920d = legacyTextFieldState;
                this.f11921e = interfaceC77038w;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull C81400d c81400d) {
                Unit unit;
                C21188y0 inputSession = this.f11920d.getInputSession();
                if (inputSession != null) {
                    LegacyTextFieldState legacyTextFieldState = this.f11920d;
                    C2570k0.INSTANCE.m9806g(C41063f.m123530q(new C21149f(), new CommitTextCommand(c81400d, 1)), legacyTextFieldState.getProcessor(), legacyTextFieldState.m8828m(), inputSession);
                    unit = Unit.f159932a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.f11920d.m8828m().invoke(new TextFieldValue(c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), C81435u0.m257777a(c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length()), (C81433t0) null, 4, (DefaultConstructorMarker) null));
                }
                return Boolean.TRUE;
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$d */
        public static final class d extends Lambda implements Function1<C81400d, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ boolean f11922d;

            /* renamed from: e */
            public final /* synthetic */ boolean f11923e;

            /* renamed from: f */
            public final /* synthetic */ LegacyTextFieldState f11924f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC77038w f11925g;

            /* renamed from: h */
            public final /* synthetic */ TextFieldValue f11926h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(boolean z14, boolean z15, LegacyTextFieldState legacyTextFieldState, InterfaceC77038w interfaceC77038w, TextFieldValue textFieldValue) {
                super(1);
                this.f11922d = z14;
                this.f11923e = z15;
                this.f11924f = legacyTextFieldState;
                this.f11925g = interfaceC77038w;
                this.f11926h = textFieldValue;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull C81400d c81400d) {
                Unit unit;
                if (this.f11922d || !this.f11923e) {
                    return Boolean.FALSE;
                }
                C21188y0 inputSession = this.f11924f.getInputSession();
                if (inputSession != null) {
                    LegacyTextFieldState legacyTextFieldState = this.f11924f;
                    C2570k0.INSTANCE.m9806g(C41063f.m123530q(new C21165n(), new CommitTextCommand(c81400d, 1)), legacyTextFieldState.getProcessor(), legacyTextFieldState.m8828m(), inputSession);
                    unit = Unit.f159932a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    TextFieldValue textFieldValue = this.f11926h;
                    this.f11924f.m8828m().invoke(new TextFieldValue(StringsKt.m130290N0(textFieldValue.m62133h(), C81433t0.m257767n(textFieldValue.getSelection()), C81433t0.m257762i(textFieldValue.getSelection()), c81400d).toString(), C81435u0.m257777a(C81433t0.m257767n(textFieldValue.getSelection()) + c81400d.length()), (C81433t0) null, 4, (DefaultConstructorMarker) null));
                }
                return Boolean.TRUE;
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "selectionStart", "selectionEnd", "", "relativeToOriginalText", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIZ)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$e */
        public static final class e extends Lambda implements Function3<Integer, Integer, Boolean, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC21154h0 f11927d;

            /* renamed from: e */
            public final /* synthetic */ boolean f11928e;

            /* renamed from: f */
            public final /* synthetic */ TextFieldValue f11929f;

            /* renamed from: g */
            public final /* synthetic */ C2625q0 f11930g;

            /* renamed from: h */
            public final /* synthetic */ LegacyTextFieldState f11931h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(InterfaceC21154h0 interfaceC21154h0, boolean z14, TextFieldValue textFieldValue, C2625q0 c2625q0, LegacyTextFieldState legacyTextFieldState) {
                super(3);
                this.f11927d = interfaceC21154h0;
                this.f11928e = z14;
                this.f11929f = textFieldValue;
                this.f11930g = c2625q0;
                this.f11931h = legacyTextFieldState;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m8795a(int i14, int i15, boolean z14) {
                if (!z14) {
                    i14 = this.f11927d.mo9797a(i14);
                }
                if (!z14) {
                    i15 = this.f11927d.mo9797a(i15);
                }
                boolean z15 = false;
                if (this.f11928e && (i14 != C81433t0.m257767n(this.f11929f.getSelection()) || i15 != C81433t0.m257762i(this.f11929f.getSelection()))) {
                    if (Math.min(i14, i15) < 0 || Math.max(i14, i15) > this.f11929f.getText().length()) {
                        this.f11930g.m10302x();
                    } else {
                        if (z14 || i14 == i15) {
                            this.f11930g.m10302x();
                        } else {
                            C2625q0.m10254w(this.f11930g, false, 1, null);
                        }
                        this.f11931h.m8828m().invoke(new TextFieldValue(this.f11929f.getText(), C81435u0.m257778b(i14, i15), (C81433t0) null, 4, (DefaultConstructorMarker) null));
                        z15 = true;
                    }
                }
                return Boolean.valueOf(z15);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                return m8795a(num.intValue(), num2.intValue(), bool.booleanValue());
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$f */
        public static final class f extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ LegacyTextFieldState f11932d;

            /* renamed from: e */
            public final /* synthetic */ ImeOptions f11933e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(LegacyTextFieldState legacyTextFieldState, ImeOptions imeOptions) {
                super(0);
                this.f11932d = legacyTextFieldState;
                this.f11933e = imeOptions;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f11932d.m8827l().invoke(C21173r.m62145j(this.f11933e.getImeAction()));
                return Boolean.TRUE;
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$g */
        public static final class g extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ LegacyTextFieldState f11934d;

            /* renamed from: e */
            public final /* synthetic */ C3143y f11935e;

            /* renamed from: f */
            public final /* synthetic */ boolean f11936f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(LegacyTextFieldState legacyTextFieldState, C3143y c3143y, boolean z14) {
                super(0);
                this.f11934d = legacyTextFieldState;
                this.f11935e = c3143y;
                this.f11936f = z14;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                CoreTextFieldKt.m8779r(this.f11934d, this.f11935e, !this.f11936f);
                return Boolean.TRUE;
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$h */
        public static final class h extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2625q0 f11937d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(C2625q0 c2625q0) {
                super(0);
                this.f11937d = c2625q0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                C2625q0.m10254w(this.f11937d, false, 1, null);
                return Boolean.TRUE;
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$i */
        public static final class i extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2625q0 f11938d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(C2625q0 c2625q0) {
                super(0);
                this.f11938d = c2625q0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                C2625q0.m10252p(this.f11938d, false, 1, null);
                return Boolean.TRUE;
            }
        }

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$m$j */
        public static final class j extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2625q0 f11939d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(C2625q0 c2625q0) {
                super(0);
                this.f11939d = c2625q0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f11939d.m10299s();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2347m(TransformedText transformedText, TextFieldValue textFieldValue, boolean z14, boolean z15, boolean z16, ImeOptions imeOptions, LegacyTextFieldState legacyTextFieldState, InterfaceC21154h0 interfaceC21154h0, C2625q0 c2625q0, C3143y c3143y) {
            super(1);
            this.f11908d = transformedText;
            this.f11909e = textFieldValue;
            this.f11910f = z14;
            this.f11911g = z15;
            this.f11912h = z16;
            this.f11913i = imeOptions;
            this.f11914j = legacyTextFieldState;
            this.f11915k = interfaceC21154h0;
            this.f11916l = c2625q0;
            this.f11917m = c3143y;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241638g0(interfaceC77038w, this.f11908d.getText());
            C77035t.m241674y0(interfaceC77038w, this.f11909e.getSelection());
            if (!this.f11910f) {
                C77035t.m241647l(interfaceC77038w);
            }
            if (this.f11911g) {
                C77035t.m241613O(interfaceC77038w);
            }
            boolean z14 = this.f11910f && !this.f11912h;
            C77035t.m241636f0(interfaceC77038w, z14);
            C77035t.m241665u(interfaceC77038w, null, new b(this.f11914j), 1, null);
            if (z14) {
                C77035t.m241672x0(interfaceC77038w, null, new c(this.f11914j, interfaceC77038w), 1, null);
                C77035t.m241673y(interfaceC77038w, null, new d(this.f11912h, this.f11910f, this.f11914j, interfaceC77038w, this.f11909e), 1, null);
            }
            C77035t.m241660r0(interfaceC77038w, null, new e(this.f11915k, this.f11910f, this.f11909e, this.f11916l, this.f11914j), 1, null);
            C77035t.m241597D(interfaceC77038w, this.f11913i.getImeAction(), null, new f(this.f11914j, this.f11913i), 2, null);
            C77035t.m241593B(interfaceC77038w, null, new g(this.f11914j, this.f11917m, this.f11912h), 1, null);
            C77035t.m241601F(interfaceC77038w, null, new h(this.f11916l), 1, null);
            if (!C81433t0.m257761h(this.f11909e.getSelection()) && !this.f11911g) {
                C77035t.m241639h(interfaceC77038w, null, new i(this.f11916l), 1, null);
                if (this.f11910f && !this.f11912h) {
                    C77035t.m241643j(interfaceC77038w, null, new j(this.f11916l), 1, null);
                }
            }
            if (!this.f11910f || this.f11912h) {
                return;
            }
            C77035t.m241615Q(interfaceC77038w, null, new a(this.f11916l), 1, null);
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$n */
    public static final class C2348n extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11940d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f11941e;

        /* renamed from: f */
        public final /* synthetic */ ImeOptions f11942f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC2485o2 f11943g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2348n(LegacyTextFieldState legacyTextFieldState, C3143y c3143y, ImeOptions imeOptions, AbstractC2485o2 abstractC2485o2) {
            super(0);
            this.f11940d = legacyTextFieldState;
            this.f11941e = c3143y;
            this.f11942f = imeOptions;
            this.f11943g = abstractC2485o2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            if (!this.f11940d.m8820e()) {
                this.f11941e.m13095g();
            }
            int keyboardType = this.f11942f.getKeyboardType();
            C21187y.Companion companion = C21187y.INSTANCE;
            if (!C21187y.m62255n(keyboardType, companion.m62264f()) && !C21187y.m62255n(this.f11942f.getKeyboardType(), companion.m62263e())) {
                this.f11943g.mo9176k();
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$o */
    public static final class C2349o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f11944d;

        /* renamed from: e */
        public final /* synthetic */ C2625q0 f11945e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f11946f;

        /* renamed from: g */
        public final /* synthetic */ int f11947g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2349o(Modifier modifier, C2625q0 c2625q0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f11944d = modifier;
            this.f11945e = c2625q0;
            this.f11946f = function2;
            this.f11947g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            CoreTextFieldKt.m8764c(this.f11944d, this.f11945e, this.f11946f, interfaceC3048a, C53512x1.m167679a(this.f11947g | 1));
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$p */
    public static final class C2350p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2625q0 f11948d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11949e;

        /* renamed from: f */
        public final /* synthetic */ int f11950f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2350p(C2625q0 c2625q0, boolean z14, int i14) {
            super(2);
            this.f11948d = c2625q0;
            this.f11949e = z14;
            this.f11950f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            CoreTextFieldKt.m8765d(this.f11948d, this.f11949e, interfaceC3048a, C53512x1.m167679a(this.f11950f | 1));
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$q */
    public static final class C2351q implements InterfaceC2618n {

        /* renamed from: d */
        public final /* synthetic */ long f11951d;

        public C2351q(long j14) {
            this.f11951d = j14;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2618n
        /* renamed from: a */
        public final long mo8796a() {
            return this.f11951d;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1", m123675f = "CoreTextField.kt", m123676l = {1198}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$r */
    public static final class C2352r extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11952d;

        /* renamed from: e */
        public /* synthetic */ Object f11953e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2395i0 f11954f;

        /* renamed from: g */
        public final /* synthetic */ C2625q0 f11955g;

        /* compiled from: CoreTextField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", m123675f = "CoreTextField.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$r$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f11956d;

            /* renamed from: e */
            public /* synthetic */ Object f11957e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f11958f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC2395i0 f11959g;

            /* renamed from: h */
            public final /* synthetic */ C2625q0 f11960h;

            /* compiled from: CoreTextField.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", m123675f = "CoreTextField.kt", m123676l = {1202}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$r$a$a, reason: collision with other inner class name */
            public static final class C89110a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f11961d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC45853e0 f11962e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC2395i0 f11963f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89110a(InterfaceC45853e0 interfaceC45853e0, InterfaceC2395i0 interfaceC2395i0, Continuation<? super C89110a> continuation) {
                    super(2, continuation);
                    this.f11962e = interfaceC45853e0;
                    this.f11963f = interfaceC2395i0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89110a(this.f11962e, this.f11963f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f11961d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC45853e0 interfaceC45853e0 = this.f11962e;
                        InterfaceC2395i0 interfaceC2395i0 = this.f11963f;
                        this.f11961d = 1;
                        if (C2652z.m10471c(interfaceC45853e0, interfaceC2395i0, this) == objM68194g) {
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
                    return ((C89110a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: CoreTextField.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", m123675f = "CoreTextField.kt", m123676l = {1205}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$r$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f11964d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC45853e0 f11965e;

                /* renamed from: f */
                public final /* synthetic */ C2625q0 f11966f;

                /* compiled from: CoreTextField.kt */
                @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$r$a$b$a, reason: collision with other inner class name */
                public static final class C89111a extends Lambda implements Function1<C21061g, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ C2625q0 f11967d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89111a(C2625q0 c2625q0) {
                        super(1);
                        this.f11967d = c2625q0;
                    }

                    /* renamed from: a */
                    public final void m8797a(long j14) {
                        this.f11967d.m10292l0();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                        m8797a(c21061g.getPackedValue());
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(InterfaceC45853e0 interfaceC45853e0, C2625q0 c2625q0, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f11965e = interfaceC45853e0;
                    this.f11966f = c2625q0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new b(this.f11965e, this.f11966f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f11964d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC45853e0 interfaceC45853e0 = this.f11965e;
                        C89111a c89111a = new C89111a(this.f11966f);
                        this.f11964d = 1;
                        if (C1934q0.m7069j(interfaceC45853e0, null, null, null, c89111a, this, 7, null) == objM68194g) {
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC45853e0 interfaceC45853e0, InterfaceC2395i0 interfaceC2395i0, C2625q0 c2625q0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11958f = interfaceC45853e0;
                this.f11959g = interfaceC2395i0;
                this.f11960h = c2625q0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f11958f, this.f11959g, this.f11960h, continuation);
                aVar.f11957e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f11956d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f11957e;
                EnumC84111q0 enumC84111q0 = EnumC84111q0.f346806g;
                C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new C89110a(this.f11958f, this.f11959g, null), 1, null);
                C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new b(this.f11958f, this.f11960h, null), 1, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2352r(InterfaceC2395i0 interfaceC2395i0, C2625q0 c2625q0, Continuation<? super C2352r> continuation) {
            super(2, continuation);
            this.f11954f = interfaceC2395i0;
            this.f11955g = c2625q0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2352r c2352r = new C2352r(this.f11954f, this.f11955g, continuation);
            c2352r.f11953e = obj;
            return c2352r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11952d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a((InterfaceC45853e0) this.f11953e, this.f11954f, this.f11955g, null);
                this.f11952d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((C2352r) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$s */
    public static final class C2353s extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f11968d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2353s(long j14) {
            super(1);
            this.f11968d = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            interfaceC77038w.mo241479b(C2597c0.m9984d(), new SelectionHandleInfo(EnumC2569k.Cursor, this.f11968d, EnumC2593a0.Middle, true, null));
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$t */
    public static final class C2354t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2625q0 f11969d;

        /* renamed from: e */
        public final /* synthetic */ int f11970e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2354t(C2625q0 c2625q0, int i14) {
            super(2);
            this.f11969d = c2625q0;
            this.f11970e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            CoreTextFieldKt.m8766e(this.f11969d, interfaceC3048a, C53512x1.m167679a(this.f11970e | 1));
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "keyEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$u */
    public static final class C2355u extends Lambda implements Function1<C3253c, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11971d;

        /* renamed from: e */
        public final /* synthetic */ C2625q0 f11972e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2355u(LegacyTextFieldState legacyTextFieldState, C2625q0 c2625q0) {
            super(1);
            this.f11971d = legacyTextFieldState;
            this.f11972e = c2625q0;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m8798a(@NotNull KeyEvent keyEvent) {
            boolean z14;
            if (this.f11971d.m8819d() == HandleState.Selection && C2582p.m9896a(keyEvent)) {
                z14 = true;
                C2625q0.m10253u(this.f11972e, null, 1, null);
            } else {
                z14 = false;
            }
            return Boolean.valueOf(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
            return m8798a(c3253c.getNativeKeyEvent());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0962  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x09be  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0a13  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:488:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8762a(@org.jetbrains.annotations.NotNull final p166d2.TextFieldValue r47, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r48, androidx.compose.p019ui.Modifier r49, p724x1.TextStyle r50, p166d2.InterfaceC21142b1 r51, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r52, p002a0.InterfaceC0016l r53, androidx.compose.p019ui.graphics.AbstractC3154b0 r54, boolean r55, int r56, int r57, p166d2.ImeOptions r58, androidx.compose.foundation.text.C2644v r59, boolean r60, boolean r61, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r62, androidx.compose.runtime.InterfaceC3048a r63, int r64, int r65, int r66) {
        /*
            Method dump skipped, instructions count: 2641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt.m8762a(d2.q0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, x1.v0, d2.b1, kotlin.jvm.functions.Function1, a0.l, androidx.compose.ui.graphics.b0, boolean, int, int, d2.s, androidx.compose.foundation.text.v, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b */
    public static final boolean m8763b(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: c */
    public static final void m8764c(Modifier modifier, C2625q0 c2625q0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-20551815);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c2625q0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-20551815, i15, -1, "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:801)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), true);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C2385h.m9010c(c2625q0, function2, interfaceC3048aMo12172C, (i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2349o(modifier, c2625q0, function2, i14));
        }
    }

    /* renamed from: d */
    public static final void m8765d(C2625q0 c2625q0, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        C2649x0 c2649x0M8825j;
        TextLayoutResult value;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(626339208);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c2625q0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(626339208, i15, -1, "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1146)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1286242594);
                LegacyTextFieldState state = c2625q0.getState();
                TextLayoutResult textLayoutResult = null;
                if (state != null && (c2649x0M8825j = state.m8825j()) != null && (value = c2649x0M8825j.getValue()) != null) {
                    LegacyTextFieldState state2 = c2625q0.getState();
                    if (!(state2 != null ? state2.getIsLayoutResultStale() : true)) {
                        textLayoutResult = value;
                    }
                }
                if (textLayoutResult == null) {
                    interfaceC3048aMo12172C.mo12271u(-1285984396);
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1285984395);
                    if (C81433t0.m257761h(c2625q0.m10269O().getSelection())) {
                        interfaceC3048aMo12172C.mo12271u(-1679637798);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1680616096);
                        int iMo9798b = c2625q0.getOffsetMapping().mo9798b(C81433t0.m257767n(c2625q0.m10269O().getSelection()));
                        int iMo9798b2 = c2625q0.getOffsetMapping().mo9798b(C81433t0.m257762i(c2625q0.m10269O().getSelection()));
                        EnumC33518i enumC33518iM257692c = textLayoutResult.m257692c(iMo9798b);
                        EnumC33518i enumC33518iM257692c2 = textLayoutResult.m257692c(Math.max(iMo9798b2 - 1, 0));
                        LegacyTextFieldState state3 = c2625q0.getState();
                        if (state3 == null || !state3.m8836u()) {
                            interfaceC3048aMo12172C.mo12271u(-1679975078);
                            interfaceC3048aMo12172C.mo12262r();
                        } else {
                            interfaceC3048aMo12172C.mo12271u(-1680216289);
                            C2627r0.m10308a(true, enumC33518iM257692c, c2625q0, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 6);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                        LegacyTextFieldState state4 = c2625q0.getState();
                        if (state4 == null || !state4.m8835t()) {
                            interfaceC3048aMo12172C.mo12271u(-1679655654);
                            interfaceC3048aMo12172C.mo12262r();
                        } else {
                            interfaceC3048aMo12172C.mo12271u(-1679895904);
                            C2627r0.m10308a(false, enumC33518iM257692c2, c2625q0, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 6);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    LegacyTextFieldState state5 = c2625q0.getState();
                    if (state5 != null) {
                        if (c2625q0.m10273S()) {
                            state5.m8814K(false);
                        }
                        if (state5.m8820e()) {
                            if (state5.m8834s()) {
                                c2625q0.m10292l0();
                            } else {
                                c2625q0.m10272R();
                            }
                        }
                        Unit unit = Unit.f159932a;
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(651305535);
                interfaceC3048aMo12172C.mo12262r();
                c2625q0.m10272R();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2350p(c2625q0, z14, i14));
        }
    }

    /* renamed from: e */
    public static final void m8766e(@NotNull C2625q0 c2625q0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        C81400d c81400dM10268N;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1436003720);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c2625q0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1436003720, i15, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1189)");
            }
            LegacyTextFieldState state = c2625q0.getState();
            if (state == null || !state.m8833r() || (c81400dM10268N = c2625q0.m10268N()) == null || c81400dM10268N.length() <= 0) {
                interfaceC3048aMo12172C.mo12271u(-284257090);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-285446808);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c2625q0);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = c2625q0.m10298r();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                InterfaceC2395i0 interfaceC2395i0 = (InterfaceC2395i0) objMo12199O;
                long jM10256B = c2625q0.m10256B((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g()));
                boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM10256B);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12286z || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C2351q(jM10256B);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                InterfaceC2618n interfaceC2618n = (InterfaceC2618n) objMo12199O2;
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC2395i0) | interfaceC3048aMo12172C.mo12203Q(c2625q0);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new C2352r(interfaceC2395i0, c2625q0, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Modifier modifierM144485d = C45869m0.m144485d(companion, interfaceC2395i0, (Function2) objMo12199O3);
                boolean zMo12286z2 = interfaceC3048aMo12172C.mo12286z(jM10256B);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12286z2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new C2353s(jM10256B);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                C2364a.m8847a(interfaceC2618n, C77028m.m241498f(modifierM144485d, false, (Function1) objMo12199O4, 1, null), 0L, interfaceC3048aMo12172C, 0, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2354t(c2625q0, i14));
        }
    }

    /* renamed from: m */
    public static final Object m8774m(@NotNull InterfaceC2306b interfaceC2306b, @NotNull TextFieldValue textFieldValue, @NotNull C2383g0 c2383g0, @NotNull TextLayoutResult textLayoutResult, @NotNull InterfaceC21154h0 interfaceC21154h0, @NotNull Continuation<? super Unit> continuation) {
        int iMo9798b = interfaceC21154h0.mo9798b(C81433t0.m257764k(textFieldValue.getSelection()));
        Object objMo8647a = interfaceC2306b.mo8647a(iMo9798b < textLayoutResult.getLayoutInput().getText().length() ? textLayoutResult.m257693d(iMo9798b) : iMo9798b != 0 ? textLayoutResult.m257693d(iMo9798b - 1) : new C21063i(0.0f, 0.0f, 1.0f, C42769r.m134845f(C2573l0.m9826b(c2383g0.getStyle(), c2383g0.getDensity(), c2383g0.getFontFamilyResolver(), null, 0, 24, null))), continuation);
        return objMo8647a == C23268a.m68194g() ? objMo8647a : Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m8775n(LegacyTextFieldState legacyTextFieldState) {
        C21188y0 inputSession = legacyTextFieldState.getInputSession();
        if (inputSession != null) {
            C2570k0.INSTANCE.m9805f(inputSession, legacyTextFieldState.getProcessor(), legacyTextFieldState.m8828m());
        }
        legacyTextFieldState.m8808E(null);
    }

    /* renamed from: o */
    public static final void m8776o(LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, InterfaceC21154h0 interfaceC21154h0) {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            C2649x0 c2649x0M8825j = legacyTextFieldState.m8825j();
            if (c2649x0M8825j == null) {
                return;
            }
            C21188y0 inputSession = legacyTextFieldState.getInputSession();
            if (inputSession == null) {
                return;
            }
            InterfaceC3348w interfaceC3348wM8824i = legacyTextFieldState.m8824i();
            if (interfaceC3348wM8824i == null) {
                return;
            }
            C2570k0.INSTANCE.m9804e(textFieldValue, legacyTextFieldState.getTextDelegate(), c2649x0M8825j.getValue(), interfaceC3348wM8824i, inputSession, legacyTextFieldState.m8820e(), interfaceC21154h0);
            Unit unit = Unit.f159932a;
        } finally {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        }
    }

    /* renamed from: p */
    public static final Modifier m8777p(Modifier modifier, LegacyTextFieldState legacyTextFieldState, C2625q0 c2625q0) {
        return C3256f.m13830b(modifier, new C2355u(legacyTextFieldState, c2625q0));
    }

    /* renamed from: q */
    public static final void m8778q(C21176s0 c21176s0, LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, InterfaceC21154h0 interfaceC21154h0) {
        legacyTextFieldState.m8808E(C2570k0.INSTANCE.m9807h(c21176s0, textFieldValue, legacyTextFieldState.getProcessor(), imeOptions, legacyTextFieldState.m8828m(), legacyTextFieldState.m8827l()));
        m8776o(legacyTextFieldState, textFieldValue, interfaceC21154h0);
    }

    /* renamed from: r */
    public static final void m8779r(LegacyTextFieldState legacyTextFieldState, C3143y c3143y, boolean z14) {
        InterfaceC3514p2 keyboardController;
        if (!legacyTextFieldState.m8820e()) {
            c3143y.m13095g();
        } else {
            if (!z14 || (keyboardController = legacyTextFieldState.getKeyboardController()) == null) {
                return;
            }
            keyboardController.mo14994a();
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$d */
    public static final class C2338d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f11851d;

        /* renamed from: e */
        public final /* synthetic */ C21176s0 f11852e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f11853f;

        /* renamed from: g */
        public final /* synthetic */ ImeOptions f11854g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2338d(LegacyTextFieldState legacyTextFieldState, C21176s0 c21176s0, TextFieldValue textFieldValue, ImeOptions imeOptions) {
            super(1);
            this.f11851d = legacyTextFieldState;
            this.f11852e = c21176s0;
            this.f11853f = textFieldValue;
            this.f11854g = imeOptions;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            if (this.f11851d.m8820e()) {
                LegacyTextFieldState legacyTextFieldState = this.f11851d;
                legacyTextFieldState.m8808E(C2570k0.INSTANCE.m9808i(this.f11852e, this.f11853f, legacyTextFieldState.getProcessor(), this.f11854g, this.f11851d.m8828m(), this.f11851d.m8827l()));
            }
            return new a();
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/text/CoreTextFieldKt$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$d$a */
        public static final class a implements InterfaceC53418c0 {
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
            }
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$a */
    public static final class C2335a extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final C2335a f11837d = new C2335a();

        public C2335a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m8782a(textLayoutResult);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8782a(@NotNull TextLayoutResult textLayoutResult) {
        }
    }
}
