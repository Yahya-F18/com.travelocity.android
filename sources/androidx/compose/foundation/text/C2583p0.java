package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.C2625q0;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3256f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21154h0;
import p166d2.TextFieldValue;

/* compiled from: TextFieldKeyInput.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001al\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "state", "Landroidx/compose/foundation/text/selection/q0;", "manager", "Ld2/q0;", "value", "Lkotlin/Function1;", "", "onValueChange", "", "editable", "singleLine", "Ld2/h0;", "offsetMapping", "Landroidx/compose/foundation/text/g1;", "undoManager", "Ld2/r;", "imeAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/q0;Ld2/q0;Lkotlin/jvm/functions/Function1;ZZLd2/h0;Landroidx/compose/foundation/text/g1;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.p0 */
/* loaded from: classes.dex */
public final class C2583p0 {

    /* compiled from: TextFieldKeyInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.p0$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ LegacyTextFieldState f13214d;

        /* renamed from: e */
        public final /* synthetic */ C2625q0 f13215e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f13216f;

        /* renamed from: g */
        public final /* synthetic */ boolean f13217g;

        /* renamed from: h */
        public final /* synthetic */ boolean f13218h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC21154h0 f13219i;

        /* renamed from: j */
        public final /* synthetic */ C2384g1 f13220j;

        /* renamed from: k */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f13221k;

        /* renamed from: l */
        public final /* synthetic */ int f13222l;

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.p0$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89132a extends FunctionReferenceImpl implements Function1<C3253c, Boolean> {
            public C89132a(Object obj) {
                super(1, obj, C2581o0.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
                return m9900r(c3253c.getNativeKeyEvent());
            }

            @NotNull
            /* renamed from: r */
            public final Boolean m9900r(@NotNull KeyEvent keyEvent) {
                return Boolean.valueOf(((C2581o0) this.receiver).m9885l(keyEvent));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(LegacyTextFieldState legacyTextFieldState, C2625q0 c2625q0, TextFieldValue textFieldValue, boolean z14, boolean z15, InterfaceC21154h0 interfaceC21154h0, C2384g1 c2384g1, Function1<? super TextFieldValue, Unit> function1, int i14) {
            super(3);
            this.f13214d = legacyTextFieldState;
            this.f13215e = c2625q0;
            this.f13216f = textFieldValue;
            this.f13217g = z14;
            this.f13218h = z15;
            this.f13219i = interfaceC21154h0;
            this.f13220j = c2384g1;
            this.f13221k = function1;
            this.f13222l = i14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m9899a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(851809892);
            if (C3049b.m12463J()) {
                C3049b.m12472S(851809892, i14, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:245)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new TextPreparedSelectionState();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) objMo12199O;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C2566j();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C2581o0 c2581o0 = new C2581o0(this.f13214d, this.f13215e, this.f13216f, this.f13217g, this.f13218h, textPreparedSelectionState, this.f13219i, this.f13220j, (C2566j) objMo12199O2, null, this.f13221k, this.f13222l, 512, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c2581o0);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C89132a(c2581o0);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Modifier modifierM13829a = C3256f.m13829a(companion2, (Function1) ((KFunction) objMo12199O3));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM13829a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m9899a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m9898a(@NotNull Modifier modifier, @NotNull LegacyTextFieldState legacyTextFieldState, @NotNull C2625q0 c2625q0, @NotNull TextFieldValue textFieldValue, @NotNull Function1<? super TextFieldValue, Unit> function1, boolean z14, boolean z15, @NotNull InterfaceC21154h0 interfaceC21154h0, @NotNull C2384g1 c2384g1, int i14) {
        return C3093f.m12880c(modifier, null, new a(legacyTextFieldState, c2625q0, textFieldValue, z14, z15, interfaceC21154h0, c2384g1, function1, i14), 1, null);
    }
}
