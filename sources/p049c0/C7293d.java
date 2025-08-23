package p049c0;

import androidx.compose.foundation.text.C2368b0;
import androidx.compose.foundation.text.C2371c0;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p165d1.C21062h;
import p165d1.C21063i;
import p307i2.EnumC33518i;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextLayoutResult;
import p760y0.AbstractC84454k;

/* compiled from: TextPreparedSelection.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 P2\u00020\u0001:\u0001FB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001e\u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0082\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010 \u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0082\u0010¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010!\u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000e*\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u001b\u0010$\u001a\u00020\u000e*\u00020\u00042\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u001fJ\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010\u0011J\r\u0010&\u001a\u00020\u0000¢\u0006\u0004\b&\u0010\u0017J\r\u0010'\u001a\u00020\u0000¢\u0006\u0004\b'\u0010\u0017J\r\u0010(\u001a\u00020\u0000¢\u0006\u0004\b(\u0010\u0017J\r\u0010)\u001a\u00020\u0000¢\u0006\u0004\b)\u0010\u0017J\r\u0010*\u001a\u00020\u0000¢\u0006\u0004\b*\u0010\u0017J\r\u0010+\u001a\u00020\u0000¢\u0006\u0004\b+\u0010\u0017J&\u0010/\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130,¢\u0006\u0002\b-¢\u0006\u0004\b/\u00100J&\u00101\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130,¢\u0006\u0002\b-¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\u000e¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000e¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\u0000¢\u0006\u0004\b5\u0010\u0017J\r\u00106\u001a\u00020\u0000¢\u0006\u0004\b6\u0010\u0017J\r\u00107\u001a\u00020\u0000¢\u0006\u0004\b7\u0010\u0017J\r\u00108\u001a\u00020\u0000¢\u0006\u0004\b8\u0010\u0017J\r\u00109\u001a\u00020\u000e¢\u0006\u0004\b9\u00103J\r\u0010:\u001a\u00020\u000e¢\u0006\u0004\b:\u00103J\r\u0010;\u001a\u00020\u0000¢\u0006\u0004\b;\u0010\u0017J\r\u0010<\u001a\u00020\u0000¢\u0006\u0004\b<\u0010\u0017J\r\u0010=\u001a\u00020\u0000¢\u0006\u0004\b=\u0010\u0017J\r\u0010>\u001a\u00020\u0000¢\u0006\u0004\b>\u0010\u0017J\r\u0010?\u001a\u00020\u000e¢\u0006\u0004\b?\u00103J\r\u0010@\u001a\u00020\u0000¢\u0006\u0004\b@\u0010\u0017J\r\u0010A\u001a\u00020\u000e¢\u0006\u0004\bA\u00103J\r\u0010B\u001a\u00020\u0000¢\u0006\u0004\bB\u0010\u0017J\r\u0010C\u001a\u00020\u0000¢\u0006\u0004\bC\u0010\u0017J\r\u0010D\u001a\u00020\u0000¢\u0006\u0004\bD\u0010\u0017J\r\u0010E\u001a\u00020\u0000¢\u0006\u0004\bE\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010MR\u0017\u0010R\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b/\u0010O\u001a\u0004\bP\u0010QR(\u0010X\u001a\u00020S8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b1\u0010;\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, m122960d2 = {"Lc0/d;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "state", "Lx1/o0;", "textLayoutResult", "", "isFromSoftKeyboard", "", "visibleTextLayoutHeight", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "textPreparedSelectionState", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Lx1/o0;ZFLandroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;)V", "", "pagesAmount", "A", "(I)I", "offset", "", "X", "(I)V", "I", "()Lc0/d;", "F", "H", "K", "y", "()Z", "currentOffset", "r", "(Lx1/o0;I)I", "u", "n", "k", "linesAmount", "z", "e", "U", "C", "V", "h", "D", "L", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "or", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;)Lc0/d;", "g", "t", "()I", "p", "O", "N", "E", "M", "q", "w", "J", "G", "T", "B", "m", "S", "j", "P", "Q", "R", "W", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "b", "Lx1/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "Lb0/d;", "Lb0/d;", "i", "()Lb0/d;", "initialValue", "Lx1/t0;", "x", "()J", "setSelection-5zc-tL8", "(J)V", "selection", "", "Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c0.d */
/* loaded from: classes.dex */
public final class C7293d {

    /* renamed from: j */
    public static final int f37864j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TransformedTextFieldState state;

    /* renamed from: b, reason: from kotlin metadata */
    public final TextLayoutResult textLayoutResult;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isFromSoftKeyboard;

    /* renamed from: d, reason: from kotlin metadata */
    public final float visibleTextLayoutHeight;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextFieldPreparedSelectionState textPreparedSelectionState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C5808d initialValue;

    /* renamed from: g, reason: from kotlin metadata */
    public long selection;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String text;

    public C7293d(@NotNull TransformedTextFieldState transformedTextFieldState, TextLayoutResult textLayoutResult, boolean z14, float f14, @NotNull TextFieldPreparedSelectionState textFieldPreparedSelectionState) {
        this.state = transformedTextFieldState;
        this.textLayoutResult = textLayoutResult;
        this.isFromSoftKeyboard = z14;
        this.visibleTextLayoutHeight = f14;
        this.textPreparedSelectionState = textFieldPreparedSelectionState;
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            C5808d c5808dM9143l = transformedTextFieldState.m9143l();
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            this.initialValue = c5808dM9143l;
            this.selection = c5808dM9143l.getSelection();
            this.text = c5808dM9143l.toString();
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }

    /* renamed from: l */
    public static /* synthetic */ int m30715l(C7293d c7293d, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = C81433t0.m257764k(c7293d.selection);
        }
        return c7293d.m30749k(textLayoutResult, i14);
    }

    /* renamed from: o */
    public static /* synthetic */ int m30716o(C7293d c7293d, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = C81433t0.m257765l(c7293d.selection);
        }
        return c7293d.m30751n(textLayoutResult, i14);
    }

    /* renamed from: s */
    public static /* synthetic */ int m30717s(C7293d c7293d, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = C81433t0.m257762i(c7293d.selection);
        }
        return c7293d.m30754r(textLayoutResult, i14);
    }

    /* renamed from: v */
    public static /* synthetic */ int m30718v(C7293d c7293d, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = C81433t0.m257762i(c7293d.selection);
        }
        return c7293d.m30756u(textLayoutResult, i14);
    }

    /* renamed from: A */
    public final int m30719A(int pagesAmount) {
        int iM257762i = C81433t0.m257762i(this.initialValue.getSelection());
        if (this.textLayoutResult == null || Float.isNaN(this.visibleTextLayoutHeight)) {
            return iM257762i;
        }
        C21063i c21063iM61916A = this.textLayoutResult.m257694e(iM257762i).m61916A(0.0f, this.visibleTextLayoutHeight * pagesAmount);
        float fM257702m = this.textLayoutResult.m257702m(this.textLayoutResult.m257706r(c21063iM61916A.m61933r()));
        return Math.abs(c21063iM61916A.m61933r() - fM257702m) > Math.abs(c21063iM61916A.m61924i() - fM257702m) ? this.textLayoutResult.m257712x(c21063iM61916A.m61935t()) : this.textLayoutResult.m257712x(c21063iM61916A.m61926k());
    }

    @NotNull
    /* renamed from: B */
    public final C7293d m30720B() {
        if (this.textLayoutResult != null && this.text.length() > 0) {
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            Intrinsics.m123812g(textLayoutResult);
            m30742X(m30760z(textLayoutResult, 1));
        }
        return this;
    }

    @NotNull
    /* renamed from: C */
    public final C7293d m30721C() {
        if (this.text.length() > 0) {
            m30742X(m30719A(1));
        }
        return this;
    }

    @NotNull
    /* renamed from: D */
    public final C7293d m30722D() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (m30759y()) {
                m30727I();
                return this;
            }
            m30724F();
        }
        return this;
    }

    @NotNull
    /* renamed from: E */
    public final C7293d m30723E() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (m30759y()) {
                m30729K();
                return this;
            }
            m30726H();
        }
        return this;
    }

    /* renamed from: F */
    public final C7293d m30724F() {
        int iM257762i;
        int iM30767a;
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0 && (iM30767a = C7296g.m30767a(this.text, (iM257762i = C81433t0.m257762i(this.selection)), true, this.state)) != iM257762i) {
            m30742X(iM30767a);
        }
        return this;
    }

    @NotNull
    /* renamed from: G */
    public final C7293d m30725G() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            int iM8906a = C2368b0.m8906a(this.text, C81433t0.m257764k(this.selection));
            if (iM8906a == C81433t0.m257764k(this.selection) && iM8906a != this.text.length()) {
                iM8906a = C2368b0.m8906a(this.text, iM8906a + 1);
            }
            m30742X(iM8906a);
        }
        return this;
    }

    /* renamed from: H */
    public final C7293d m30726H() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            m30742X(m30753q());
        }
        return this;
    }

    /* renamed from: I */
    public final C7293d m30727I() {
        int iM257762i;
        int iM30767a;
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0 && (iM30767a = C7296g.m30767a(this.text, (iM257762i = C81433t0.m257762i(this.selection)), false, this.state)) != iM257762i) {
            m30742X(iM30767a);
        }
        return this;
    }

    @NotNull
    /* renamed from: J */
    public final C7293d m30728J() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            int iM8907b = C2368b0.m8907b(this.text, C81433t0.m257765l(this.selection));
            if (iM8907b == C81433t0.m257765l(this.selection) && iM8907b != 0) {
                iM8907b = C2368b0.m8907b(this.text, iM8907b - 1);
            }
            m30742X(iM8907b);
        }
        return this;
    }

    /* renamed from: K */
    public final C7293d m30729K() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            m30742X(m30757w());
        }
        return this;
    }

    @NotNull
    /* renamed from: L */
    public final C7293d m30730L() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (m30759y()) {
                m30724F();
                return this;
            }
            m30727I();
        }
        return this;
    }

    @NotNull
    /* renamed from: M */
    public final C7293d m30731M() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (m30759y()) {
                m30726H();
                return this;
            }
            m30729K();
        }
        return this;
    }

    @NotNull
    /* renamed from: N */
    public final C7293d m30732N() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            m30742X(this.text.length());
        }
        return this;
    }

    @NotNull
    /* renamed from: O */
    public final C7293d m30733O() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            m30742X(0);
        }
        return this;
    }

    @NotNull
    /* renamed from: P */
    public final C7293d m30734P() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            m30742X(m30748j());
        }
        return this;
    }

    @NotNull
    /* renamed from: Q */
    public final C7293d m30735Q() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (m30759y()) {
                m30737S();
                return this;
            }
            m30734P();
        }
        return this;
    }

    @NotNull
    /* renamed from: R */
    public final C7293d m30736R() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (m30759y()) {
                m30734P();
                return this;
            }
            m30737S();
        }
        return this;
    }

    @NotNull
    /* renamed from: S */
    public final C7293d m30737S() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            m30742X(m30750m());
        }
        return this;
    }

    @NotNull
    /* renamed from: T */
    public final C7293d m30738T() {
        if (this.textLayoutResult != null && this.text.length() > 0) {
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            Intrinsics.m123812g(textLayoutResult);
            m30742X(m30760z(textLayoutResult, -1));
        }
        return this;
    }

    @NotNull
    /* renamed from: U */
    public final C7293d m30739U() {
        if (this.text.length() > 0) {
            m30742X(m30719A(-1));
        }
        return this;
    }

    @NotNull
    /* renamed from: V */
    public final C7293d m30740V() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            this.selection = C81435u0.m257778b(0, this.text.length());
        }
        return this;
    }

    @NotNull
    /* renamed from: W */
    public final C7293d m30741W() {
        if (this.text.length() > 0) {
            this.selection = C81435u0.m257778b(C81433t0.m257767n(this.initialValue.getSelection()), C81433t0.m257762i(this.selection));
        }
        return this;
    }

    /* renamed from: X */
    public final void m30742X(int offset) {
        this.selection = C81435u0.m257778b(offset, offset);
    }

    /* renamed from: e */
    public final int m30743e(int offset) {
        return C41123b.m123974l(offset, this.text.length() - 1);
    }

    @NotNull
    /* renamed from: f */
    public final C7293d m30744f(@NotNull Function1<? super C7293d, Unit> or4) {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (C81433t0.m257761h(this.selection)) {
                or4.invoke(this);
                return this;
            }
            if (m30759y()) {
                m30742X(C81433t0.m257765l(this.selection));
                return this;
            }
            m30742X(C81433t0.m257764k(this.selection));
        }
        return this;
    }

    @NotNull
    /* renamed from: g */
    public final C7293d m30745g(@NotNull Function1<? super C7293d, Unit> or4) {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            if (C81433t0.m257761h(this.selection)) {
                or4.invoke(this);
                return this;
            }
            if (m30759y()) {
                m30742X(C81433t0.m257764k(this.selection));
                return this;
            }
            m30742X(C81433t0.m257765l(this.selection));
        }
        return this;
    }

    @NotNull
    /* renamed from: h */
    public final C7293d m30746h() {
        this.textPreparedSelectionState.m9629b();
        if (this.text.length() > 0) {
            m30742X(C81433t0.m257762i(this.selection));
        }
        return this;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final C5808d getInitialValue() {
        return this.initialValue;
    }

    /* renamed from: j */
    public final int m30748j() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return textLayoutResult != null ? m30715l(this, textLayoutResult, 0, 1, null) : this.text.length();
    }

    /* renamed from: k */
    public final int m30749k(TextLayoutResult textLayoutResult, int i14) {
        return textLayoutResult.m257704o(textLayoutResult.m257705q(i14), true);
    }

    /* renamed from: m */
    public final int m30750m() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        if (textLayoutResult != null) {
            return m30716o(this, textLayoutResult, 0, 1, null);
        }
        return 0;
    }

    /* renamed from: n */
    public final int m30751n(TextLayoutResult textLayoutResult, int i14) {
        return textLayoutResult.m257709u(textLayoutResult.m257705q(i14));
    }

    /* renamed from: p */
    public final int m30752p() {
        return C2371c0.m8938a(this.text, C81433t0.m257762i(this.selection));
    }

    /* renamed from: q */
    public final int m30753q() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return textLayoutResult != null ? m30717s(this, textLayoutResult, 0, 1, null) : this.text.length();
    }

    /* renamed from: r */
    public final int m30754r(TextLayoutResult textLayoutResult, int i14) {
        while (i14 < this.initialValue.length()) {
            long jM257689C = textLayoutResult.m257689C(m30743e(i14));
            if (C81433t0.m257762i(jM257689C) > i14) {
                return C81433t0.m257762i(jM257689C);
            }
            i14++;
        }
        return this.initialValue.length();
    }

    /* renamed from: t */
    public final int m30755t() {
        return C2371c0.m8939b(this.text, C81433t0.m257762i(this.selection));
    }

    /* renamed from: u */
    public final int m30756u(TextLayoutResult textLayoutResult, int i14) {
        while (i14 > 0) {
            long jM257689C = textLayoutResult.m257689C(m30743e(i14));
            if (C81433t0.m257767n(jM257689C) < i14) {
                return C81433t0.m257767n(jM257689C);
            }
            i14--;
        }
        return 0;
    }

    /* renamed from: w */
    public final int m30757w() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        if (textLayoutResult != null) {
            return m30718v(this, textLayoutResult, 0, 1, null);
        }
        return 0;
    }

    /* renamed from: x, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    /* renamed from: y */
    public final boolean m30759y() {
        EnumC33518i enumC33518iM257713y;
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return textLayoutResult == null || (enumC33518iM257713y = textLayoutResult.m257713y(C81433t0.m257762i(this.selection))) == null || enumC33518iM257713y == EnumC33518i.Ltr;
    }

    /* renamed from: z */
    public final int m30760z(TextLayoutResult textLayoutResult, int i14) {
        int iM257762i = C81433t0.m257762i(this.selection);
        if (Float.isNaN(this.textPreparedSelectionState.getCachedX())) {
            this.textPreparedSelectionState.m9630c(textLayoutResult.m257694e(iM257762i).m61930o());
        }
        int iM257705q = textLayoutResult.m257705q(iM257762i) + i14;
        if (iM257705q < 0) {
            return 0;
        }
        if (iM257705q >= textLayoutResult.m257703n()) {
            return this.text.length();
        }
        float fM257702m = textLayoutResult.m257702m(iM257705q) - 1;
        float cachedX = this.textPreparedSelectionState.getCachedX();
        return ((!m30759y() || cachedX < textLayoutResult.m257708t(iM257705q)) && (m30759y() || cachedX > textLayoutResult.m257707s(iM257705q))) ? textLayoutResult.m257712x(C21062h.m61909a(cachedX, fM257702m)) : textLayoutResult.m257704o(iM257705q, true);
    }
}
