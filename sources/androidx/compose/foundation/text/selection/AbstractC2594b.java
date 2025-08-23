package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.C2368b0;
import androidx.compose.foundation.text.C2371c0;
import androidx.compose.foundation.text.selection.AbstractC2594b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p166d2.InterfaceC21154h0;
import p307i2.EnumC33518i;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextLayoutResult;

/* compiled from: TextPreparedSelection.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000e\n\u0002\b\u0005\b \u0018\u0000 e*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0001%B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010\u0001\u001a\u00020'2\u0006\u0010$\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0001\u0010(J\u001f\u0010+\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00028\u0000¢\u0006\u0004\b-\u0010\u0010J\r\u0010.\u001a\u00028\u0000¢\u0006\u0004\b.\u0010\u0010J\r\u0010/\u001a\u00028\u0000¢\u0006\u0004\b/\u0010\u0010J\r\u00100\u001a\u00028\u0000¢\u0006\u0004\b0\u0010\u0010J&\u00104\u001a\u00028\u00002\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'01¢\u0006\u0002\b2¢\u0006\u0004\b4\u00105J&\u00106\u001a\u00028\u00002\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'01¢\u0006\u0002\b2¢\u0006\u0004\b6\u00105J\r\u00107\u001a\u00020\u0017¢\u0006\u0004\b7\u0010!J\r\u00108\u001a\u00020\u0017¢\u0006\u0004\b8\u0010!J\r\u00109\u001a\u00028\u0000¢\u0006\u0004\b9\u0010\u0010J\r\u0010:\u001a\u00028\u0000¢\u0006\u0004\b:\u0010\u0010J\r\u0010;\u001a\u00028\u0000¢\u0006\u0004\b;\u0010\u0010J\r\u0010<\u001a\u00028\u0000¢\u0006\u0004\b<\u0010\u0010J\u000f\u0010=\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b?\u0010>J\r\u0010@\u001a\u00028\u0000¢\u0006\u0004\b@\u0010\u0010J\r\u0010A\u001a\u00028\u0000¢\u0006\u0004\bA\u0010\u0010J\r\u0010B\u001a\u00028\u0000¢\u0006\u0004\bB\u0010\u0010J\r\u0010C\u001a\u00028\u0000¢\u0006\u0004\bC\u0010\u0010J\u000f\u0010D\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bD\u0010>J\r\u0010E\u001a\u00028\u0000¢\u0006\u0004\bE\u0010\u0010J\u000f\u0010F\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bF\u0010>J\r\u0010G\u001a\u00028\u0000¢\u0006\u0004\bG\u0010\u0010J\r\u0010H\u001a\u00028\u0000¢\u0006\u0004\bH\u0010\u0010J\r\u0010I\u001a\u00028\u0000¢\u0006\u0004\bI\u0010\u0010J\r\u0010J\u001a\u00028\u0000¢\u0006\u0004\bJ\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010K\u001a\u0004\bL\u0010MR\u001d\u0010\u0006\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\bN\u0010OR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b6\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR(\u0010]\u001a\u00020\u00058\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bF\u0010<\u001a\u0004\bZ\u0010O\"\u0004\b[\u0010\\R\"\u0010`\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010K\u001a\u0004\bV\u0010M\"\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006f"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/b;", "T", "", "Lx1/d;", "originalText", "Lx1/t0;", "originalSelection", "Lx1/o0;", "layoutResult", "Ld2/h0;", "offsetMapping", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "state", "<init>", "(Lx1/d;JLx1/o0;Ld2/h0;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "()Landroidx/compose/foundation/text/selection/b;", "C", "E", "H", "", "x", "()Z", "", "currentOffset", "n", "(Lx1/o0;I)I", "r", "j", "g", "linesAmount", "y", "V", "()I", "X", "W", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)I", "", "(I)V", "start", "end", "U", "(II)V", "R", "d", "A", "I", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "or", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/selection/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "q", "l", "L", "K", "B", "J", "m", "()Ljava/lang/Integer;", "t", "G", "D", "Q", "z", "i", "P", PhoneLaunchActivity.TAG, "M", "N", "O", "S", "Lx1/d;", "getOriginalText", "()Lx1/d;", "getOriginalSelection-d9O1mEE", "()J", "Lx1/o0;", "getLayoutResult", "()Lx1/o0;", "Ld2/h0;", "p", "()Ld2/h0;", "e", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "u", "setSelection-5zc-tL8", "(J)V", "selection", "setAnnotatedString", "(Lx1/d;)V", "annotatedString", "", "w", "()Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "h", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.b */
/* loaded from: classes.dex */
public abstract class AbstractC2594b<T extends AbstractC2594b<T>> {

    /* renamed from: i */
    public static final int f13321i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C81400d originalText;

    /* renamed from: b, reason: from kotlin metadata */
    public final long originalSelection;

    /* renamed from: c, reason: from kotlin metadata */
    public final TextLayoutResult layoutResult;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21154h0 offsetMapping;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextPreparedSelectionState state;

    /* renamed from: f, reason: from kotlin metadata */
    public long selection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public C81400d annotatedString;

    public /* synthetic */ AbstractC2594b(C81400d c81400d, long j14, TextLayoutResult textLayoutResult, InterfaceC21154h0 interfaceC21154h0, TextPreparedSelectionState textPreparedSelectionState, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, j14, textLayoutResult, interfaceC21154h0, textPreparedSelectionState);
    }

    /* renamed from: h */
    public static /* synthetic */ int m9930h(AbstractC2594b abstractC2594b, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i15 & 1) != 0) {
            i14 = abstractC2594b.m9956W();
        }
        return abstractC2594b.m9964g(textLayoutResult, i14);
    }

    /* renamed from: k */
    public static /* synthetic */ int m9931k(AbstractC2594b abstractC2594b, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i15 & 1) != 0) {
            i14 = abstractC2594b.m9957X();
        }
        return abstractC2594b.m9966j(textLayoutResult, i14);
    }

    /* renamed from: o */
    public static /* synthetic */ int m9932o(AbstractC2594b abstractC2594b, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i15 & 1) != 0) {
            i14 = abstractC2594b.m9955V();
        }
        return abstractC2594b.m9969n(textLayoutResult, i14);
    }

    /* renamed from: s */
    public static /* synthetic */ int m9933s(AbstractC2594b abstractC2594b, TextLayoutResult textLayoutResult, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i15 & 1) != 0) {
            i14 = abstractC2594b.m9955V();
        }
        return abstractC2594b.m9972r(textLayoutResult, i14);
    }

    @NotNull
    /* renamed from: A */
    public final T m9934A() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (m9977x()) {
                m9939F();
            } else {
                m9936C();
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: B */
    public final T m9935B() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (m9977x()) {
                m9941H();
            } else {
                m9938E();
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* renamed from: C */
    public final T m9936C() {
        int iM9967l;
        getState().m9919b();
        if (m9976w().length() > 0 && (iM9967l = m9967l()) != -1) {
            m9953T(iM9967l);
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: D */
    public final T m9937D() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            int iM8906a = C2368b0.m8906a(m9976w(), C81433t0.m257764k(this.selection));
            if (iM8906a == C81433t0.m257764k(this.selection) && iM8906a != m9976w().length()) {
                iM8906a = C2368b0.m8906a(m9976w(), iM8906a + 1);
            }
            m9953T(iM8906a);
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* renamed from: E */
    public final T m9938E() {
        Integer numM9968m;
        getState().m9919b();
        if (m9976w().length() > 0 && (numM9968m = m9968m()) != null) {
            m9953T(numM9968m.intValue());
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* renamed from: F */
    public final T m9939F() {
        int iM9971q;
        getState().m9919b();
        if (m9976w().length() > 0 && (iM9971q = m9971q()) != -1) {
            m9953T(iM9971q);
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: G */
    public final T m9940G() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            int iM8907b = C2368b0.m8907b(m9976w(), C81433t0.m257765l(this.selection));
            if (iM8907b == C81433t0.m257765l(this.selection) && iM8907b != 0) {
                iM8907b = C2368b0.m8907b(m9976w(), iM8907b - 1);
            }
            m9953T(iM8907b);
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* renamed from: H */
    public final T m9941H() {
        Integer numM9973t;
        getState().m9919b();
        if (m9976w().length() > 0 && (numM9973t = m9973t()) != null) {
            m9953T(numM9973t.intValue());
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: I */
    public final T m9942I() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (m9977x()) {
                m9936C();
            } else {
                m9939F();
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: J */
    public final T m9943J() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (m9977x()) {
                m9938E();
            } else {
                m9941H();
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: K */
    public final T m9944K() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            m9953T(m9976w().length());
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: L */
    public final T m9945L() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            m9953T(0);
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: M */
    public final T m9946M() {
        Integer numM9963f;
        getState().m9919b();
        if (m9976w().length() > 0 && (numM9963f = m9963f()) != null) {
            m9953T(numM9963f.intValue());
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: N */
    public final T m9947N() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (m9977x()) {
                m9949P();
            } else {
                m9946M();
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: O */
    public final T m9948O() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (m9977x()) {
                m9946M();
            } else {
                m9949P();
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: P */
    public final T m9949P() {
        Integer numM9965i;
        getState().m9919b();
        if (m9976w().length() > 0 && (numM9965i = m9965i()) != null) {
            m9953T(numM9965i.intValue());
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: Q */
    public final T m9950Q() {
        TextLayoutResult textLayoutResult;
        if (m9976w().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            m9953T(m9978y(textLayoutResult, -1));
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: R */
    public final T m9951R() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            m9954U(0, m9976w().length());
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: S */
    public final T m9952S() {
        if (m9976w().length() > 0) {
            this.selection = C81435u0.m257778b(C81433t0.m257767n(this.originalSelection), C81433t0.m257762i(this.selection));
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* renamed from: T */
    public final void m9953T(int offset) {
        m9954U(offset, offset);
    }

    /* renamed from: U */
    public final void m9954U(int start, int end) {
        this.selection = C81435u0.m257778b(start, end);
    }

    /* renamed from: V */
    public final int m9955V() {
        return this.offsetMapping.mo9798b(C81433t0.m257762i(this.selection));
    }

    /* renamed from: W */
    public final int m9956W() {
        return this.offsetMapping.mo9798b(C81433t0.m257764k(this.selection));
    }

    /* renamed from: X */
    public final int m9957X() {
        return this.offsetMapping.mo9798b(C81433t0.m257765l(this.selection));
    }

    /* renamed from: a */
    public final int m9958a(int offset) {
        return C41123b.m123974l(offset, m9976w().length() - 1);
    }

    @NotNull
    /* renamed from: b */
    public final T m9959b(@NotNull Function1<? super T, Unit> or4) {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (C81433t0.m257761h(this.selection)) {
                Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseLeftOr$lambda$4");
                or4.invoke(this);
            } else if (m9977x()) {
                m9953T(C81433t0.m257765l(this.selection));
            } else {
                m9953T(C81433t0.m257764k(this.selection));
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: c */
    public final T m9960c(@NotNull Function1<? super T, Unit> or4) {
        getState().m9919b();
        if (m9976w().length() > 0) {
            if (C81433t0.m257761h(this.selection)) {
                Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseRightOr$lambda$5");
                or4.invoke(this);
            } else if (m9977x()) {
                m9953T(C81433t0.m257764k(this.selection));
            } else {
                m9953T(C81433t0.m257765l(this.selection));
            }
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: d */
    public final T m9961d() {
        getState().m9919b();
        if (m9976w().length() > 0) {
            m9953T(C81433t0.m257762i(this.selection));
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C81400d getAnnotatedString() {
        return this.annotatedString;
    }

    /* renamed from: f */
    public final Integer m9963f() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m9930h(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* renamed from: g */
    public final int m9964g(TextLayoutResult textLayoutResult, int i14) {
        return this.offsetMapping.mo9797a(textLayoutResult.m257704o(textLayoutResult.m257705q(i14), true));
    }

    /* renamed from: i */
    public final Integer m9965i() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m9931k(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* renamed from: j */
    public final int m9966j(TextLayoutResult textLayoutResult, int i14) {
        return this.offsetMapping.mo9797a(textLayoutResult.m257709u(textLayoutResult.m257705q(i14)));
    }

    /* renamed from: l */
    public final int m9967l() {
        return C2371c0.m8938a(this.annotatedString.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), C81433t0.m257762i(this.selection));
    }

    /* renamed from: m */
    public final Integer m9968m() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m9932o(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* renamed from: n */
    public final int m9969n(TextLayoutResult textLayoutResult, int i14) {
        while (i14 < this.originalText.length()) {
            long jM257689C = textLayoutResult.m257689C(m9958a(i14));
            if (C81433t0.m257762i(jM257689C) > i14) {
                return this.offsetMapping.mo9797a(C81433t0.m257762i(jM257689C));
            }
            i14++;
        }
        return this.originalText.length();
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final InterfaceC21154h0 getOffsetMapping() {
        return this.offsetMapping;
    }

    /* renamed from: q */
    public final int m9971q() {
        return C2371c0.m8939b(this.annotatedString.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), C81433t0.m257762i(this.selection));
    }

    /* renamed from: r */
    public final int m9972r(TextLayoutResult textLayoutResult, int i14) {
        while (i14 > 0) {
            long jM257689C = textLayoutResult.m257689C(m9958a(i14));
            if (C81433t0.m257767n(jM257689C) < i14) {
                return this.offsetMapping.mo9797a(C81433t0.m257767n(jM257689C));
            }
            i14--;
        }
        return 0;
    }

    /* renamed from: t */
    public final Integer m9973t() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(m9933s(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* renamed from: u, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final TextPreparedSelectionState getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: w */
    public final String m9976w() {
        return this.annotatedString.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
    }

    /* renamed from: x */
    public final boolean m9977x() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.m257713y(m9955V()) : null) != EnumC33518i.Rtl;
    }

    /* renamed from: y */
    public final int m9978y(TextLayoutResult textLayoutResult, int i14) {
        int iM9955V = m9955V();
        if (this.state.getCachedX() == null) {
            this.state.m9920c(Float.valueOf(textLayoutResult.m257694e(iM9955V).m61930o()));
        }
        int iM257705q = textLayoutResult.m257705q(iM9955V) + i14;
        if (iM257705q < 0) {
            return 0;
        }
        if (iM257705q >= textLayoutResult.m257703n()) {
            return m9976w().length();
        }
        float fM257702m = textLayoutResult.m257702m(iM257705q) - 1;
        Float cachedX = this.state.getCachedX();
        Intrinsics.m123812g(cachedX);
        float fFloatValue = cachedX.floatValue();
        if ((m9977x() && fFloatValue >= textLayoutResult.m257708t(iM257705q)) || (!m9977x() && fFloatValue <= textLayoutResult.m257707s(iM257705q))) {
            return textLayoutResult.m257704o(iM257705q, true);
        }
        return this.offsetMapping.mo9797a(textLayoutResult.m257712x(C21062h.m61909a(cachedX.floatValue(), fM257702m)));
    }

    @NotNull
    /* renamed from: z */
    public final T m9979z() {
        TextLayoutResult textLayoutResult;
        if (m9976w().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            m9953T(m9978y(textLayoutResult, 1));
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public AbstractC2594b(C81400d c81400d, long j14, TextLayoutResult textLayoutResult, InterfaceC21154h0 interfaceC21154h0, TextPreparedSelectionState textPreparedSelectionState) {
        this.originalText = c81400d;
        this.originalSelection = j14;
        this.layoutResult = textLayoutResult;
        this.offsetMapping = interfaceC21154h0;
        this.state = textPreparedSelectionState;
        this.selection = j14;
        this.annotatedString = c81400d;
    }
}
