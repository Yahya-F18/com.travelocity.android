package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.C2383g0;
import androidx.compose.foundation.text.C2384g1;
import androidx.compose.foundation.text.C2567j0;
import androidx.compose.foundation.text.C2571k1;
import androidx.compose.foundation.text.C2649x0;
import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.InterfaceC2395i0;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.EnumC3536u2;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.p019ui.platform.InterfaceC3528s2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p166d2.C21158j0;
import p166d2.C21174r0;
import p166d2.InterfaceC21142b1;
import p166d2.InterfaceC21154h0;
import p166d2.TextFieldValue;
import p367k1.C38596b;
import p367k1.InterfaceC38595a;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextLayoutResult;

/* compiled from: TextFieldSelectionManager.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJB\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010!\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\u0006H\u0000¢\u0006\u0004\b)\u0010\nJ\u000f\u0010*\u001a\u00020\bH\u0000¢\u0006\u0004\b*\u0010+J\u001e\u0010-\u001a\u00020\b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\bH\u0000¢\u0006\u0004\b3\u0010+J\u0019\u00105\u001a\u00020\b2\b\b\u0002\u00104\u001a\u00020\u0006H\u0000¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020\bH\u0000¢\u0006\u0004\b6\u0010+J\u000f\u00107\u001a\u00020\bH\u0000¢\u0006\u0004\b7\u0010+J\u000f\u00108\u001a\u00020\bH\u0000¢\u0006\u0004\b8\u0010+J\u001d\u00109\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0006H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0000¢\u0006\u0004\b?\u0010+J\u000f\u0010@\u001a\u00020\bH\u0000¢\u0006\u0004\b@\u0010+J\u000f\u0010A\u001a\u00020\u0006H\u0000¢\u0006\u0004\bA\u0010BR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\"\u0010N\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR.\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010^\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u000e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010m\u001a\u00020f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR$\u0010u\u001a\u0004\u0018\u00010n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010}\u001a\u0004\u0018\u00010v8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R*\u0010\u0085\u0001\u001a\u0004\u0018\u00010~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R,\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R/\u0010\u0091\u0001\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010a\u001a\u0005\b\u008f\u0001\u0010B\"\u0005\b\u0090\u0001\u0010\nR/\u0010\u0095\u0001\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010a\u001a\u0005\b\u0093\u0001\u0010B\"\u0005\b\u0094\u0001\u0010\nR\u001e\u0010\u0097\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010JR\u001b\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0099\u0001R\u001d\u0010\u009b\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u0010JR7\u0010¢\u0001\u001a\u0005\u0018\u00010\u009c\u00012\t\u0010_\u001a\u0005\u0018\u00010\u009c\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u009d\u0001\u0010a\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R9\u0010¦\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010_\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0004\b!\u0010a\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0005\b¥\u0001\u0010.R\u0019\u0010¨\u0001\u001a\u00030\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010§\u0001R\u0018\u0010ª\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010©\u0001R\u001b\u0010\u00ad\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010¬\u0001R\u001e\u0010±\u0001\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0005\b°\u0001\u0010'R\u001f\u0010µ\u0001\u001a\u00030²\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b)\u0010³\u0001\u001a\u0006\b§\u0001\u0010´\u0001R\u0019\u0010¸\u0001\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¶\u0001\u0010·\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¹\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q0;", "", "Landroidx/compose/foundation/text/g1;", "undoManager", "<init>", "(Landroidx/compose/foundation/text/g1;)V", "", "show", "", "m0", "(Z)V", "Ld1/i;", "z", "()Ld1/i;", "Ld2/q0;", "value", "Ld1/g;", "currentPosition", "isStartOfSelection", "isStartHandle", "Landroidx/compose/foundation/text/selection/w;", "adjustment", "isTouchBasedSelection", "Lx1/t0;", "n0", "(Ld2/q0;JZZLandroidx/compose/foundation/text/selection/w;Z)J", "Landroidx/compose/foundation/text/HandleState;", "handleState", "c0", "(Landroidx/compose/foundation/text/HandleState;)V", "Lx1/d;", "annotatedString", "selection", "q", "(Lx1/d;J)Ld2/q0;", "Landroidx/compose/foundation/text/i0;", "Q", "(Z)Landroidx/compose/foundation/text/i0;", "r", "()Landroidx/compose/foundation/text/i0;", "showFloatingToolbar", Defaults.ABLY_VERSION_PARAM, "x", "()V", "position", "t", "(Ld1/g;)V", "range", "g0", "(J)V", "X", "n", "cancelSelection", "o", "T", "s", "U", "G", "(Z)J", "Ll2/d;", "density", "B", "(Ll2/d;)J", "l0", "R", "S", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/g1;", "getUndoManager", "()Landroidx/compose/foundation/text/g1;", "Ld2/h0;", "b", "Ld2/h0;", "J", "()Ld2/h0;", "e0", "(Ld2/h0;)V", "offsetMapping", "Lkotlin/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "K", "()Lkotlin/jvm/functions/Function1;", "f0", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "d", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "L", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "h0", "(Landroidx/compose/foundation/text/LegacyTextFieldState;)V", "state", "<set-?>", "e", "Ln0/i1;", "O", "()Ld2/q0;", "j0", "(Ld2/q0;)V", "Ld2/b1;", PhoneLaunchActivity.TAG, "Ld2/b1;", "P", "()Ld2/b1;", "k0", "(Ld2/b1;)V", "visualTransformation", "Landroidx/compose/ui/platform/a1;", "g", "Landroidx/compose/ui/platform/a1;", "y", "()Landroidx/compose/ui/platform/a1;", "V", "(Landroidx/compose/ui/platform/a1;)V", "clipboardManager", "Landroidx/compose/ui/platform/s2;", "h", "Landroidx/compose/ui/platform/s2;", "getTextToolbar", "()Landroidx/compose/ui/platform/s2;", "i0", "(Landroidx/compose/ui/platform/s2;)V", "textToolbar", "Lk1/a;", "i", "Lk1/a;", "H", "()Lk1/a;", "d0", "(Lk1/a;)V", "hapticFeedBack", "Landroidx/compose/ui/focus/y;", "j", "Landroidx/compose/ui/focus/y;", "F", "()Landroidx/compose/ui/focus/y;", "b0", "(Landroidx/compose/ui/focus/y;)V", "focusRequester", "k", "D", "Z", "editable", "l", "E", "a0", "enabled", "m", "dragBeginPosition", "", "Ljava/lang/Integer;", "dragBeginOffsetInText", "dragTotalDistance", "Landroidx/compose/foundation/text/k;", "p", "C", "()Landroidx/compose/foundation/text/k;", "Y", "(Landroidx/compose/foundation/text/k;)V", "draggingHandle", "A", "()Ld1/g;", "W", "currentDragPosition", "I", "previousRawDragOffset", "Ld2/q0;", "oldValue", "Landroidx/compose/foundation/text/selection/d0;", "Landroidx/compose/foundation/text/selection/d0;", "previousSelectionLayout", "u", "Landroidx/compose/foundation/text/i0;", "M", "touchSelectionObserver", "Landroidx/compose/foundation/text/selection/j;", "Landroidx/compose/foundation/text/selection/j;", "()Landroidx/compose/foundation/text/selection/j;", "mouseSelectionObserver", "N", "()Lx1/d;", "transformedText", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.q0 */
/* loaded from: classes.dex */
public final class C2625q0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final C2384g1 undoManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC21154h0 offsetMapping;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Function1<? super TextFieldValue, Unit> onValueChange;

    /* renamed from: d, reason: from kotlin metadata */
    public LegacyTextFieldState state;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 value;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC21142b1 visualTransformation;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC3438a1 clipboardManager;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC3528s2 textToolbar;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC38595a hapticFeedBack;

    /* renamed from: j, reason: from kotlin metadata */
    public C3143y focusRequester;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 editable;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 enabled;

    /* renamed from: m, reason: from kotlin metadata */
    public long dragBeginPosition;

    /* renamed from: n, reason: from kotlin metadata */
    public Integer dragBeginOffsetInText;

    /* renamed from: o, reason: from kotlin metadata */
    public long dragTotalDistance;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 draggingHandle;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentDragPosition;

    /* renamed from: r, reason: from kotlin metadata */
    public int previousRawDragOffset;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public TextFieldValue oldValue;

    /* renamed from: t, reason: from kotlin metadata */
    public InterfaceC2599d0 previousSelectionLayout;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2395i0 touchSelectionObserver;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2610j mouseSelectionObserver;

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/q0;", "it", "", "invoke", "(Ld2/q0;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.q0$d */
    public static final class d extends Lambda implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public static final d f13536d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$e */
    public static final class e extends Lambda implements Function0<Unit> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2625q0.m10252p(C2625q0.this, false, 1, null);
            C2625q0.this.m10272R();
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$f */
    public static final class f extends Lambda implements Function0<Unit> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2625q0.this.m10299s();
            C2625q0.this.m10272R();
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$g */
    public static final class g extends Lambda implements Function0<Unit> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2625q0.this.m10274T();
            C2625q0.this.m10272R();
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$h */
    public static final class h extends Lambda implements Function0<Unit> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2625q0.this.m10275U();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2625q0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: p */
    public static /* synthetic */ void m10252p(C2625q0 c2625q0, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        c2625q0.m10296o(z14);
    }

    /* renamed from: u */
    public static /* synthetic */ void m10253u(C2625q0 c2625q0, C21061g c21061g, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c21061g = null;
        }
        c2625q0.m10300t(c21061g);
    }

    /* renamed from: w */
    public static /* synthetic */ void m10254w(C2625q0 c2625q0, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        c2625q0.m10301v(z14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public final C21061g m10255A() {
        return (C21061g) this.currentDragPosition.getValue();
    }

    /* renamed from: B */
    public final long m10256B(@NotNull InterfaceC42755d density) {
        int iMo9798b = this.offsetMapping.mo9798b(C81433t0.m257767n(m10269O().getSelection()));
        LegacyTextFieldState legacyTextFieldState = this.state;
        C2649x0 c2649x0M8825j = legacyTextFieldState != null ? legacyTextFieldState.m8825j() : null;
        Intrinsics.m123812g(c2649x0M8825j);
        TextLayoutResult value = c2649x0M8825j.getValue();
        C21063i c21063iM257694e = value.m257694e(C41123b.m123979q(iMo9798b, 0, value.getLayoutInput().getText().length()));
        return C21062h.m61909a(c21063iM257694e.m61930o() + (density.mo6765w1(C2567j0.m9794b()) / 2), c21063iM257694e.m61924i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public final EnumC2569k m10257C() {
        return (EnumC2569k) this.draggingHandle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public final boolean m10258D() {
        return ((Boolean) this.editable.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public final boolean m10259E() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    /* renamed from: F, reason: from getter */
    public final C3143y getFocusRequester() {
        return this.focusRequester;
    }

    /* renamed from: G */
    public final long m10261G(boolean isStartHandle) {
        C2649x0 c2649x0M8825j;
        TextLayoutResult value;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (c2649x0M8825j = legacyTextFieldState.m8825j()) == null || (value = c2649x0M8825j.getValue()) == null) {
            return C21061g.INSTANCE.m61907b();
        }
        C81400d c81400dM10268N = m10268N();
        if (c81400dM10268N == null) {
            return C21061g.INSTANCE.m61907b();
        }
        if (!Intrinsics.m123810e(c81400dM10268N.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), value.getLayoutInput().getText().getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String())) {
            return C21061g.INSTANCE.m61907b();
        }
        long selection = m10269O().getSelection();
        return C2635v0.m10330b(value, this.offsetMapping.mo9798b(isStartHandle ? C81433t0.m257767n(selection) : C81433t0.m257762i(selection)), isStartHandle, C81433t0.m257766m(m10269O().getSelection()));
    }

    /* renamed from: H, reason: from getter */
    public final InterfaceC38595a getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    @NotNull
    /* renamed from: I, reason: from getter */
    public final InterfaceC2610j getMouseSelectionObserver() {
        return this.mouseSelectionObserver;
    }

    @NotNull
    /* renamed from: J, reason: from getter */
    public final InterfaceC21154h0 getOffsetMapping() {
        return this.offsetMapping;
    }

    @NotNull
    /* renamed from: K */
    public final Function1<TextFieldValue, Unit> m10265K() {
        return this.onValueChange;
    }

    /* renamed from: L, reason: from getter */
    public final LegacyTextFieldState getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: M, reason: from getter */
    public final InterfaceC2395i0 getTouchSelectionObserver() {
        return this.touchSelectionObserver;
    }

    /* renamed from: N */
    public final C81400d m10268N() {
        C2383g0 textDelegate;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (textDelegate = legacyTextFieldState.getTextDelegate()) == null) {
            return null;
        }
        return textDelegate.getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: O */
    public final TextFieldValue m10269O() {
        return (TextFieldValue) this.value.getValue();
    }

    @NotNull
    /* renamed from: P, reason: from getter */
    public final InterfaceC21142b1 getVisualTransformation() {
        return this.visualTransformation;
    }

    @NotNull
    /* renamed from: Q */
    public final InterfaceC2395i0 m10271Q(boolean isStartHandle) {
        return new b(isStartHandle);
    }

    /* renamed from: R */
    public final void m10272R() {
        InterfaceC3528s2 interfaceC3528s2;
        InterfaceC3528s2 interfaceC3528s22 = this.textToolbar;
        if ((interfaceC3528s22 != null ? interfaceC3528s22.getStatus() : null) != EnumC3536u2.Shown || (interfaceC3528s2 = this.textToolbar) == null) {
            return;
        }
        interfaceC3528s2.mo15125b();
    }

    /* renamed from: S */
    public final boolean m10273S() {
        return !Intrinsics.m123810e(this.oldValue.m62133h(), m10269O().m62133h());
    }

    /* renamed from: T */
    public final void m10274T() {
        C81400d text;
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 == null || (text = interfaceC3438a1.getText()) == null) {
            return;
        }
        C81400d c81400dM257439q = C21174r0.m62163c(m10269O(), m10269O().m62133h().length()).m257439q(text).m257439q(C21174r0.m62162b(m10269O(), m10269O().m62133h().length()));
        int iM257765l = C81433t0.m257765l(m10269O().getSelection()) + text.length();
        this.onValueChange.invoke(m10297q(c81400dM257439q, C81435u0.m257778b(iM257765l, iM257765l)));
        m10283c0(HandleState.None);
        C2384g1 c2384g1 = this.undoManager;
        if (c2384g1 != null) {
            c2384g1.m8998a();
        }
    }

    /* renamed from: U */
    public final void m10275U() {
        TextFieldValue textFieldValueM10297q = m10297q(m10269O().getText(), C81435u0.m257778b(0, m10269O().m62133h().length()));
        this.onValueChange.invoke(textFieldValueM10297q);
        this.oldValue = TextFieldValue.m62127d(this.oldValue, null, textFieldValueM10297q.getSelection(), null, 5, null);
        m10301v(true);
    }

    /* renamed from: V */
    public final void m10276V(InterfaceC3438a1 interfaceC3438a1) {
        this.clipboardManager = interfaceC3438a1;
    }

    /* renamed from: W */
    public final void m10277W(C21061g c21061g) {
        this.currentDragPosition.setValue(c21061g);
    }

    /* renamed from: X */
    public final void m10278X(long range) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m8804A(range);
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m8812I(C81433t0.INSTANCE.m257772a());
        }
        if (C81433t0.m257761h(range)) {
            return;
        }
        m10302x();
    }

    /* renamed from: Y */
    public final void m10279Y(EnumC2569k enumC2569k) {
        this.draggingHandle.setValue(enumC2569k);
    }

    /* renamed from: Z */
    public final void m10280Z(boolean z14) {
        this.editable.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: a0 */
    public final void m10281a0(boolean z14) {
        this.enabled.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: b0 */
    public final void m10282b0(C3143y c3143y) {
        this.focusRequester = c3143y;
    }

    /* renamed from: c0 */
    public final void m10283c0(HandleState handleState) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.m8819d() == handleState) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                legacyTextFieldState.m8805B(handleState);
            }
        }
    }

    /* renamed from: d0 */
    public final void m10284d0(InterfaceC38595a interfaceC38595a) {
        this.hapticFeedBack = interfaceC38595a;
    }

    /* renamed from: e0 */
    public final void m10285e0(@NotNull InterfaceC21154h0 interfaceC21154h0) {
        this.offsetMapping = interfaceC21154h0;
    }

    /* renamed from: f0 */
    public final void m10286f0(@NotNull Function1<? super TextFieldValue, Unit> function1) {
        this.onValueChange = function1;
    }

    /* renamed from: g0 */
    public final void m10287g0(long range) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m8812I(range);
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m8804A(C81433t0.INSTANCE.m257772a());
        }
        if (C81433t0.m257761h(range)) {
            return;
        }
        m10302x();
    }

    /* renamed from: h0 */
    public final void m10288h0(LegacyTextFieldState legacyTextFieldState) {
        this.state = legacyTextFieldState;
    }

    /* renamed from: i0 */
    public final void m10289i0(InterfaceC3528s2 interfaceC3528s2) {
        this.textToolbar = interfaceC3528s2;
    }

    /* renamed from: j0 */
    public final void m10290j0(@NotNull TextFieldValue textFieldValue) {
        this.value.setValue(textFieldValue);
    }

    /* renamed from: k0 */
    public final void m10291k0(@NotNull InterfaceC21142b1 interfaceC21142b1) {
        this.visualTransformation = interfaceC21142b1;
    }

    /* renamed from: l0 */
    public final void m10292l0() {
        InterfaceC3438a1 interfaceC3438a1;
        if (m10259E()) {
            LegacyTextFieldState legacyTextFieldState = this.state;
            if (legacyTextFieldState == null || legacyTextFieldState.m8840y()) {
                boolean z14 = this.visualTransformation instanceof C21158j0;
                e eVar = (C81433t0.m257761h(m10269O().getSelection()) || z14) ? null : new e();
                f fVar = (C81433t0.m257761h(m10269O().getSelection()) || !m10258D() || z14) ? null : new f();
                g gVar = (m10258D() && (interfaceC3438a1 = this.clipboardManager) != null && interfaceC3438a1.mo14888b()) ? new g() : null;
                h hVar = C81433t0.m257763j(m10269O().getSelection()) != m10269O().m62133h().length() ? new h() : null;
                InterfaceC3528s2 interfaceC3528s2 = this.textToolbar;
                if (interfaceC3528s2 != null) {
                    interfaceC3528s2.mo15124a(m10304z(), eVar, gVar, fVar, hVar);
                }
            }
        }
    }

    /* renamed from: m0 */
    public final void m10293m0(boolean show) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m8814K(show);
        }
        if (show) {
            m10292l0();
        } else {
            m10272R();
        }
    }

    /* renamed from: n */
    public final void m10294n() {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m8804A(C81433t0.INSTANCE.m257772a());
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 == null) {
            return;
        }
        legacyTextFieldState2.m8812I(C81433t0.INSTANCE.m257772a());
    }

    /* renamed from: n0 */
    public final long m10295n0(TextFieldValue value, long currentPosition, boolean isStartOfSelection, boolean isStartHandle, InterfaceC2636w adjustment, boolean isTouchBasedSelection) {
        C2649x0 c2649x0M8825j;
        int i14;
        InterfaceC38595a interfaceC38595a;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (c2649x0M8825j = legacyTextFieldState.m8825j()) == null) {
            return C81433t0.INSTANCE.m257772a();
        }
        long jM257778b = C81435u0.m257778b(this.offsetMapping.mo9798b(C81433t0.m257767n(value.getSelection())), this.offsetMapping.mo9798b(C81433t0.m257762i(value.getSelection())));
        boolean z14 = false;
        int iM10451d = c2649x0M8825j.m10451d(currentPosition, false);
        int iM257767n = (isStartHandle || isStartOfSelection) ? iM10451d : C81433t0.m257767n(jM257778b);
        int iM257762i = (!isStartHandle || isStartOfSelection) ? iM10451d : C81433t0.m257762i(jM257778b);
        InterfaceC2599d0 interfaceC2599d0 = this.previousSelectionLayout;
        if (isStartOfSelection || interfaceC2599d0 == null || (i14 = this.previousRawDragOffset) == -1) {
            i14 = -1;
        }
        InterfaceC2599d0 interfaceC2599d0M10016c = C2603f0.m10016c(c2649x0M8825j.getValue(), iM257767n, iM257762i, i14, jM257778b, isStartOfSelection, isStartHandle);
        if (!interfaceC2599d0M10016c.mo9995e(interfaceC2599d0)) {
            return value.getSelection();
        }
        this.previousSelectionLayout = interfaceC2599d0M10016c;
        this.previousRawDragOffset = iM10451d;
        Selection selectionMo10307a = adjustment.mo10307a(interfaceC2599d0M10016c);
        long jM257778b2 = C81435u0.m257778b(this.offsetMapping.mo9797a(selectionMo10307a.getStart().getOffset()), this.offsetMapping.mo9797a(selectionMo10307a.getEnd().getOffset()));
        if (C81433t0.m257760g(jM257778b2, value.getSelection())) {
            return value.getSelection();
        }
        boolean z15 = C81433t0.m257766m(jM257778b2) != C81433t0.m257766m(value.getSelection()) && C81433t0.m257760g(C81435u0.m257778b(C81433t0.m257762i(jM257778b2), C81433t0.m257767n(jM257778b2)), value.getSelection());
        boolean z16 = C81433t0.m257761h(jM257778b2) && C81433t0.m257761h(value.getSelection());
        if (isTouchBasedSelection && value.m62133h().length() > 0 && !z15 && !z16 && (interfaceC38595a = this.hapticFeedBack) != null) {
            interfaceC38595a.mo115458a(C38596b.INSTANCE.m115462b());
        }
        this.onValueChange.invoke(m10297q(value.getText(), jM257778b2));
        if (!isTouchBasedSelection) {
            m10293m0(!C81433t0.m257761h(jM257778b2));
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m8807D(isTouchBasedSelection);
        }
        LegacyTextFieldState legacyTextFieldState3 = this.state;
        if (legacyTextFieldState3 != null) {
            legacyTextFieldState3.m8816M(!C81433t0.m257761h(jM257778b2) && C2627r0.m10310c(this, true));
        }
        LegacyTextFieldState legacyTextFieldState4 = this.state;
        if (legacyTextFieldState4 != null) {
            legacyTextFieldState4.m8815L(!C81433t0.m257761h(jM257778b2) && C2627r0.m10310c(this, false));
        }
        LegacyTextFieldState legacyTextFieldState5 = this.state;
        if (legacyTextFieldState5 == null) {
            return jM257778b2;
        }
        if (C81433t0.m257761h(jM257778b2) && C2627r0.m10310c(this, true)) {
            z14 = true;
        }
        legacyTextFieldState5.m8813J(z14);
        return jM257778b2;
    }

    /* renamed from: o */
    public final void m10296o(boolean cancelSelection) {
        if (C81433t0.m257761h(m10269O().getSelection())) {
            return;
        }
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 != null) {
            interfaceC3438a1.mo14889c(C21174r0.m62161a(m10269O()));
        }
        if (cancelSelection) {
            int iM257764k = C81433t0.m257764k(m10269O().getSelection());
            this.onValueChange.invoke(m10297q(m10269O().getText(), C81435u0.m257778b(iM257764k, iM257764k)));
            m10283c0(HandleState.None);
        }
    }

    /* renamed from: q */
    public final TextFieldValue m10297q(C81400d annotatedString, long selection) {
        return new TextFieldValue(annotatedString, selection, (C81433t0) null, 4, (DefaultConstructorMarker) null);
    }

    @NotNull
    /* renamed from: r */
    public final InterfaceC2395i0 m10298r() {
        return new a();
    }

    /* renamed from: s */
    public final void m10299s() {
        if (C81433t0.m257761h(m10269O().getSelection())) {
            return;
        }
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 != null) {
            interfaceC3438a1.mo14889c(C21174r0.m62161a(m10269O()));
        }
        C81400d c81400dM257439q = C21174r0.m62163c(m10269O(), m10269O().m62133h().length()).m257439q(C21174r0.m62162b(m10269O(), m10269O().m62133h().length()));
        int iM257765l = C81433t0.m257765l(m10269O().getSelection());
        this.onValueChange.invoke(m10297q(c81400dM257439q, C81435u0.m257778b(iM257765l, iM257765l)));
        m10283c0(HandleState.None);
        C2384g1 c2384g1 = this.undoManager;
        if (c2384g1 != null) {
            c2384g1.m8998a();
        }
    }

    /* renamed from: t */
    public final void m10300t(C21061g position) {
        if (!C81433t0.m257761h(m10269O().getSelection())) {
            LegacyTextFieldState legacyTextFieldState = this.state;
            C2649x0 c2649x0M8825j = legacyTextFieldState != null ? legacyTextFieldState.m8825j() : null;
            this.onValueChange.invoke(TextFieldValue.m62127d(m10269O(), null, C81435u0.m257777a((position == null || c2649x0M8825j == null) ? C81433t0.m257764k(m10269O().getSelection()) : this.offsetMapping.mo9797a(C2649x0.m10447e(c2649x0M8825j, position.getPackedValue(), false, 2, null))), null, 5, null));
        }
        m10283c0((position == null || m10269O().m62133h().length() <= 0) ? HandleState.None : HandleState.Cursor);
        m10293m0(false);
    }

    /* renamed from: v */
    public final void m10301v(boolean showFloatingToolbar) {
        C3143y c3143y;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null && !legacyTextFieldState.m8820e() && (c3143y = this.focusRequester) != null) {
            c3143y.m13095g();
        }
        this.oldValue = m10269O();
        m10293m0(showFloatingToolbar);
        m10283c0(HandleState.Selection);
    }

    /* renamed from: x */
    public final void m10302x() {
        m10293m0(false);
        m10283c0(HandleState.None);
    }

    /* renamed from: y, reason: from getter */
    public final InterfaceC3438a1 getClipboardManager() {
        return this.clipboardManager;
    }

    /* renamed from: z */
    public final C21063i m10304z() {
        float fM61897n;
        InterfaceC3348w interfaceC3348wM8824i;
        TextLayoutResult value;
        C21063i c21063iM257694e;
        InterfaceC3348w interfaceC3348wM8824i2;
        TextLayoutResult value2;
        C21063i c21063iM257694e2;
        InterfaceC3348w interfaceC3348wM8824i3;
        InterfaceC3348w interfaceC3348wM8824i4;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.getIsLayoutResultStale()) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                int iMo9798b = this.offsetMapping.mo9798b(C81433t0.m257767n(m10269O().getSelection()));
                int iMo9798b2 = this.offsetMapping.mo9798b(C81433t0.m257762i(m10269O().getSelection()));
                LegacyTextFieldState legacyTextFieldState2 = this.state;
                long jM61908c = (legacyTextFieldState2 == null || (interfaceC3348wM8824i4 = legacyTextFieldState2.m8824i()) == null) ? C21061g.INSTANCE.m61908c() : interfaceC3348wM8824i4.mo14056l0(m10261G(true));
                LegacyTextFieldState legacyTextFieldState3 = this.state;
                long jM61908c2 = (legacyTextFieldState3 == null || (interfaceC3348wM8824i3 = legacyTextFieldState3.m8824i()) == null) ? C21061g.INSTANCE.m61908c() : interfaceC3348wM8824i3.mo14056l0(m10261G(false));
                LegacyTextFieldState legacyTextFieldState4 = this.state;
                float fM61897n2 = 0.0f;
                if (legacyTextFieldState4 == null || (interfaceC3348wM8824i2 = legacyTextFieldState4.m8824i()) == null) {
                    fM61897n = 0.0f;
                } else {
                    C2649x0 c2649x0M8825j = legacyTextFieldState.m8825j();
                    fM61897n = C21061g.m61897n(interfaceC3348wM8824i2.mo14056l0(C21062h.m61909a(0.0f, (c2649x0M8825j == null || (value2 = c2649x0M8825j.getValue()) == null || (c21063iM257694e2 = value2.m257694e(iMo9798b)) == null) ? 0.0f : c21063iM257694e2.m61933r())));
                }
                LegacyTextFieldState legacyTextFieldState5 = this.state;
                if (legacyTextFieldState5 != null && (interfaceC3348wM8824i = legacyTextFieldState5.m8824i()) != null) {
                    C2649x0 c2649x0M8825j2 = legacyTextFieldState.m8825j();
                    fM61897n2 = C21061g.m61897n(interfaceC3348wM8824i.mo14056l0(C21062h.m61909a(0.0f, (c2649x0M8825j2 == null || (value = c2649x0M8825j2.getValue()) == null || (c21063iM257694e = value.m257694e(iMo9798b2)) == null) ? 0.0f : c21063iM257694e.m61933r())));
                }
                return new C21063i(Math.min(C21061g.m61896m(jM61908c), C21061g.m61896m(jM61908c2)), Math.min(fM61897n, fM61897n2), Math.max(C21061g.m61896m(jM61908c), C21061g.m61896m(jM61908c2)), Math.max(C21061g.m61897n(jM61908c), C21061g.m61897n(jM61908c2)) + (C42759h.m134762p(25) * legacyTextFieldState.getTextDelegate().getDensity().getDensity()));
            }
        }
        return C21063i.INSTANCE.m61942a();
    }

    public C2625q0(C2384g1 c2384g1) {
        this.undoManager = c2384g1;
        this.offsetMapping = C2571k1.m9816d();
        this.onValueChange = d.f13536d;
        this.value = C53513x2.m167685f(new TextFieldValue((String) null, 0L, (C81433t0) null, 7, (DefaultConstructorMarker) null), null, 2, null);
        this.visualTransformation = InterfaceC21142b1.INSTANCE.m62060c();
        Boolean bool = Boolean.TRUE;
        this.editable = C53513x2.m167685f(bool, null, 2, null);
        this.enabled = C53513x2.m167685f(bool, null, 2, null);
        C21061g.Companion companion = C21061g.INSTANCE;
        this.dragBeginPosition = companion.m61908c();
        this.dragTotalDistance = companion.m61908c();
        this.draggingHandle = C53513x2.m167685f(null, null, 2, null);
        this.currentDragPosition = C53513x2.m167685f(null, null, 2, null);
        this.previousRawDragOffset = -1;
        this.oldValue = new TextFieldValue((String) null, 0L, (C81433t0) null, 7, (DefaultConstructorMarker) null);
        this.touchSelectionObserver = new i();
        this.mouseSelectionObserver = new c();
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"androidx/compose/foundation/text/selection/q0$a", "Landroidx/compose/foundation/text/i0;", "Ld1/g;", "point", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "d", "()V", "startPoint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "delta", "b", "onStop", "onCancel", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$a */
    public static final class a implements InterfaceC2395i0 {
        public a() {
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: b */
        public void mo9035b(long delta) {
            C2649x0 c2649x0M8825j;
            InterfaceC38595a hapticFeedBack;
            C2625q0 c2625q0 = C2625q0.this;
            c2625q0.dragTotalDistance = C21061g.m61901r(c2625q0.dragTotalDistance, delta);
            LegacyTextFieldState state = C2625q0.this.getState();
            if (state == null || (c2649x0M8825j = state.m8825j()) == null) {
                return;
            }
            C2625q0 c2625q02 = C2625q0.this;
            c2625q02.m10277W(C21061g.m61887d(C21061g.m61901r(c2625q02.dragBeginPosition, c2625q02.dragTotalDistance)));
            InterfaceC21154h0 offsetMapping = c2625q02.getOffsetMapping();
            C21061g c21061gM10255A = c2625q02.m10255A();
            Intrinsics.m123812g(c21061gM10255A);
            int iMo9797a = offsetMapping.mo9797a(C2649x0.m10447e(c2649x0M8825j, c21061gM10255A.getPackedValue(), false, 2, null));
            long jM257778b = C81435u0.m257778b(iMo9797a, iMo9797a);
            if (C81433t0.m257760g(jM257778b, c2625q02.m10269O().getSelection())) {
                return;
            }
            LegacyTextFieldState state2 = c2625q02.getState();
            if ((state2 == null || state2.m8840y()) && (hapticFeedBack = c2625q02.getHapticFeedBack()) != null) {
                hapticFeedBack.mo115458a(C38596b.INSTANCE.m115462b());
            }
            c2625q02.m10265K().invoke(c2625q02.m10297q(c2625q02.m10269O().getText(), jM257778b));
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: c */
        public void mo9036c(long startPoint) {
            C2649x0 c2649x0M8825j;
            long jM9981a = C2597c0.m9981a(C2625q0.this.m10261G(true));
            LegacyTextFieldState state = C2625q0.this.getState();
            if (state == null || (c2649x0M8825j = state.m8825j()) == null) {
                return;
            }
            long jM10457k = c2649x0M8825j.m10457k(jM9981a);
            C2625q0.this.dragBeginPosition = jM10457k;
            C2625q0.this.m10277W(C21061g.m61887d(jM10457k));
            C2625q0.this.dragTotalDistance = C21061g.INSTANCE.m61908c();
            C2625q0.this.m10279Y(EnumC2569k.Cursor);
            C2625q0.this.m10293m0(false);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: d */
        public void mo9037d() {
            C2625q0.this.m10279Y(null);
            C2625q0.this.m10277W(null);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onStop() {
            C2625q0.this.m10279Y(null);
            C2625q0.this.m10277W(null);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onCancel() {
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: a */
        public void mo9034a(long point) {
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"androidx/compose/foundation/text/selection/q0$b", "Landroidx/compose/foundation/text/i0;", "Ld1/g;", "point", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "d", "()V", "startPoint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "delta", "b", "onStop", "onCancel", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$b */
    public static final class b implements InterfaceC2395i0 {

        /* renamed from: b */
        public final /* synthetic */ boolean f13534b;

        public b(boolean z14) {
            this.f13534b = z14;
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: a */
        public void mo9034a(long point) {
            C2649x0 c2649x0M8825j;
            C2625q0.this.m10279Y(this.f13534b ? EnumC2569k.SelectionStart : EnumC2569k.SelectionEnd);
            long jM9981a = C2597c0.m9981a(C2625q0.this.m10261G(this.f13534b));
            LegacyTextFieldState state = C2625q0.this.getState();
            if (state == null || (c2649x0M8825j = state.m8825j()) == null) {
                return;
            }
            long jM10457k = c2649x0M8825j.m10457k(jM9981a);
            C2625q0.this.dragBeginPosition = jM10457k;
            C2625q0.this.m10277W(C21061g.m61887d(jM10457k));
            C2625q0.this.dragTotalDistance = C21061g.INSTANCE.m61908c();
            C2625q0.this.previousRawDragOffset = -1;
            LegacyTextFieldState state2 = C2625q0.this.getState();
            if (state2 != null) {
                state2.m8807D(true);
            }
            C2625q0.this.m10293m0(false);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: b */
        public void mo9035b(long delta) {
            C2625q0 c2625q0 = C2625q0.this;
            c2625q0.dragTotalDistance = C21061g.m61901r(c2625q0.dragTotalDistance, delta);
            C2625q0 c2625q02 = C2625q0.this;
            c2625q02.m10277W(C21061g.m61887d(C21061g.m61901r(c2625q02.dragBeginPosition, C2625q0.this.dragTotalDistance)));
            C2625q0 c2625q03 = C2625q0.this;
            TextFieldValue textFieldValueM10269O = c2625q03.m10269O();
            C21061g c21061gM10255A = C2625q0.this.m10255A();
            Intrinsics.m123812g(c21061gM10255A);
            c2625q03.m10295n0(textFieldValueM10269O, c21061gM10255A.getPackedValue(), false, this.f13534b, InterfaceC2636w.INSTANCE.m10342l(), true);
            C2625q0.this.m10293m0(false);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: d */
        public void mo9037d() {
            C2625q0.this.m10279Y(null);
            C2625q0.this.m10277W(null);
            C2625q0.this.m10293m0(true);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onStop() {
            C2625q0.this.m10279Y(null);
            C2625q0.this.m10277W(null);
            C2625q0.this.m10293m0(true);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onCancel() {
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: c */
        public void mo9036c(long startPoint) {
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fJ0\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"androidx/compose/foundation/text/selection/q0$c", "Landroidx/compose/foundation/text/selection/j;", "Ld1/g;", "downPosition", "", "e", "(J)Z", "dragPosition", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/text/selection/w;", "adjustment", "d", "(JLandroidx/compose/foundation/text/selection/w;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld2/q0;", "value", "currentPosition", "isStartOfSelection", "", PhoneLaunchActivity.TAG, "(Ld2/q0;JZLandroidx/compose/foundation/text/selection/w;)V", "b", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$c */
    public static final class c implements InterfaceC2610j {
        public c() {
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: a */
        public boolean mo9720a(long dragPosition, @NotNull InterfaceC2636w adjustment) {
            LegacyTextFieldState state;
            if (!C2625q0.this.m10259E() || C2625q0.this.m10269O().m62133h().length() == 0 || (state = C2625q0.this.getState()) == null || state.m8825j() == null) {
                return false;
            }
            m10305f(C2625q0.this.m10269O(), dragPosition, false, adjustment);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: c */
        public boolean mo9722c(long dragPosition) {
            LegacyTextFieldState state;
            if (!C2625q0.this.m10259E() || C2625q0.this.m10269O().m62133h().length() == 0 || (state = C2625q0.this.getState()) == null || state.m8825j() == null) {
                return false;
            }
            m10305f(C2625q0.this.m10269O(), dragPosition, false, InterfaceC2636w.INSTANCE.m10343m());
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: d */
        public boolean mo9723d(long downPosition, @NotNull InterfaceC2636w adjustment) {
            LegacyTextFieldState state;
            if (!C2625q0.this.m10259E() || C2625q0.this.m10269O().m62133h().length() == 0 || (state = C2625q0.this.getState()) == null || state.m8825j() == null) {
                return false;
            }
            C3143y focusRequester = C2625q0.this.getFocusRequester();
            if (focusRequester != null) {
                focusRequester.m13095g();
            }
            C2625q0.this.dragBeginPosition = downPosition;
            C2625q0.this.previousRawDragOffset = -1;
            C2625q0.m10254w(C2625q0.this, false, 1, null);
            m10305f(C2625q0.this.m10269O(), C2625q0.this.dragBeginPosition, true, adjustment);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: e */
        public boolean mo9724e(long downPosition) {
            LegacyTextFieldState state = C2625q0.this.getState();
            if (state == null || state.m8825j() == null || !C2625q0.this.m10259E()) {
                return false;
            }
            C2625q0.this.previousRawDragOffset = -1;
            m10305f(C2625q0.this.m10269O(), downPosition, false, InterfaceC2636w.INSTANCE.m10343m());
            return true;
        }

        /* renamed from: f */
        public final void m10305f(@NotNull TextFieldValue value, long currentPosition, boolean isStartOfSelection, @NotNull InterfaceC2636w adjustment) {
            C2625q0.this.m10283c0(C81433t0.m257761h(C2625q0.this.m10295n0(value, currentPosition, isStartOfSelection, false, adjustment, false)) ? HandleState.Cursor : HandleState.Selection);
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: b */
        public void mo9721b() {
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/text/selection/q0$i", "Landroidx/compose/foundation/text/i0;", "Ld1/g;", "point", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "d", "()V", "startPoint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "delta", "b", "onStop", "onCancel", "e", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q0$i */
    public static final class i implements InterfaceC2395i0 {
        public i() {
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void mo9035b(long r10) {
            /*
                r9 = this;
                androidx.compose.foundation.text.selection.q0 r0 = androidx.compose.foundation.text.selection.C2625q0.this
                boolean r0 = r0.m10259E()
                if (r0 == 0) goto L104
                androidx.compose.foundation.text.selection.q0 r0 = androidx.compose.foundation.text.selection.C2625q0.this
                d2.q0 r0 = r0.m10269O()
                java.lang.String r0 = r0.m62133h()
                int r0 = r0.length()
                if (r0 != 0) goto L19
                return
            L19:
                androidx.compose.foundation.text.selection.q0 r0 = androidx.compose.foundation.text.selection.C2625q0.this
                long r1 = androidx.compose.foundation.text.selection.C2625q0.m10242d(r0)
                long r10 = p165d1.C21061g.m61901r(r1, r10)
                androidx.compose.foundation.text.selection.C2625q0.m10246h(r0, r10)
                androidx.compose.foundation.text.selection.q0 r10 = androidx.compose.foundation.text.selection.C2625q0.this
                androidx.compose.foundation.text.LegacyTextFieldState r10 = r10.getState()
                r11 = 0
                if (r10 == 0) goto Lff
                androidx.compose.foundation.text.x0 r0 = r10.m8825j()
                if (r0 == 0) goto Lff
                androidx.compose.foundation.text.selection.q0 r10 = androidx.compose.foundation.text.selection.C2625q0.this
                long r1 = androidx.compose.foundation.text.selection.C2625q0.m10241c(r10)
                long r3 = androidx.compose.foundation.text.selection.C2625q0.m10242d(r10)
                long r1 = p165d1.C21061g.m61901r(r1, r3)
                d1.g r1 = p165d1.C21061g.m61887d(r1)
                androidx.compose.foundation.text.selection.C2625q0.m10243e(r10, r1)
                java.lang.Integer r1 = androidx.compose.foundation.text.selection.C2625q0.m10240b(r10)
                if (r1 != 0) goto Lb4
                d1.g r1 = r10.m10255A()
                kotlin.jvm.internal.Intrinsics.m123812g(r1)
                long r1 = r1.getPackedValue()
                boolean r1 = r0.m10453g(r1)
                if (r1 != 0) goto Lb4
                d2.h0 r6 = r10.getOffsetMapping()
                long r1 = androidx.compose.foundation.text.selection.C2625q0.m10241c(r10)
                r4 = 2
                r5 = 0
                r3 = 0
                int r1 = androidx.compose.foundation.text.C2649x0.m10447e(r0, r1, r3, r4, r5)
                int r6 = r6.mo9797a(r1)
                d2.h0 r7 = r10.getOffsetMapping()
                d1.g r1 = r10.m10255A()
                kotlin.jvm.internal.Intrinsics.m123812g(r1)
                long r1 = r1.getPackedValue()
                int r0 = androidx.compose.foundation.text.C2649x0.m10447e(r0, r1, r3, r4, r5)
                int r0 = r7.mo9797a(r0)
                if (r6 != r0) goto L95
                androidx.compose.foundation.text.selection.w$a r0 = androidx.compose.foundation.text.selection.InterfaceC2636w.INSTANCE
                androidx.compose.foundation.text.selection.w r0 = r0.m10343m()
            L93:
                r7 = r0
                goto L9c
            L95:
                androidx.compose.foundation.text.selection.w$a r0 = androidx.compose.foundation.text.selection.InterfaceC2636w.INSTANCE
                androidx.compose.foundation.text.selection.w r0 = r0.m10345o()
                goto L93
            L9c:
                d2.q0 r2 = r10.m10269O()
                d1.g r0 = r10.m10255A()
                kotlin.jvm.internal.Intrinsics.m123812g(r0)
                long r3 = r0.getPackedValue()
                r6 = 0
                r8 = 1
                r5 = 0
                r1 = r10
                long r0 = androidx.compose.foundation.text.selection.C2625q0.m10251m(r1, r2, r3, r5, r6, r7, r8)
                goto Lfc
            Lb4:
                r1 = r10
                java.lang.Integer r10 = androidx.compose.foundation.text.selection.C2625q0.m10240b(r1)
                if (r10 == 0) goto Lc0
                int r10 = r10.intValue()
                goto Lc8
            Lc0:
                long r2 = androidx.compose.foundation.text.selection.C2625q0.m10241c(r1)
                int r10 = r0.m10451d(r2, r11)
            Lc8:
                d1.g r2 = r1.m10255A()
                kotlin.jvm.internal.Intrinsics.m123812g(r2)
                long r2 = r2.getPackedValue()
                int r0 = r0.m10451d(r2, r11)
                java.lang.Integer r2 = androidx.compose.foundation.text.selection.C2625q0.m10240b(r1)
                if (r2 != 0) goto Le0
                if (r10 != r0) goto Le0
                goto L104
            Le0:
                d2.q0 r2 = r1.m10269O()
                d1.g r10 = r1.m10255A()
                kotlin.jvm.internal.Intrinsics.m123812g(r10)
                long r3 = r10.getPackedValue()
                androidx.compose.foundation.text.selection.w$a r10 = androidx.compose.foundation.text.selection.InterfaceC2636w.INSTANCE
                androidx.compose.foundation.text.selection.w r7 = r10.m10345o()
                r8 = 1
                r5 = 0
                r6 = 0
                long r0 = androidx.compose.foundation.text.selection.C2625q0.m10251m(r1, r2, r3, r5, r6, r7, r8)
            Lfc:
                p724x1.C81433t0.m257755b(r0)
            Lff:
                androidx.compose.foundation.text.selection.q0 r9 = androidx.compose.foundation.text.selection.C2625q0.this
                androidx.compose.foundation.text.selection.C2625q0.m10250l(r9, r11)
            L104:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2625q0.i.mo9035b(long):void");
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: c */
        public void mo9036c(long startPoint) {
            long j14;
            C2649x0 c2649x0M8825j;
            C2649x0 c2649x0M8825j2;
            if (C2625q0.this.m10259E() && C2625q0.this.m10257C() == null) {
                C2625q0.this.m10279Y(EnumC2569k.SelectionEnd);
                C2625q0.this.previousRawDragOffset = -1;
                C2625q0.this.m10272R();
                LegacyTextFieldState state = C2625q0.this.getState();
                if (state == null || (c2649x0M8825j2 = state.m8825j()) == null || !c2649x0M8825j2.m10453g(startPoint)) {
                    j14 = startPoint;
                    LegacyTextFieldState state2 = C2625q0.this.getState();
                    if (state2 != null && (c2649x0M8825j = state2.m8825j()) != null) {
                        C2625q0 c2625q0 = C2625q0.this;
                        int iMo9797a = c2625q0.getOffsetMapping().mo9797a(C2649x0.m10447e(c2649x0M8825j, j14, false, 2, null));
                        TextFieldValue textFieldValueM10297q = c2625q0.m10297q(c2625q0.m10269O().getText(), C81435u0.m257778b(iMo9797a, iMo9797a));
                        c2625q0.m10301v(false);
                        InterfaceC38595a hapticFeedBack = c2625q0.getHapticFeedBack();
                        if (hapticFeedBack != null) {
                            hapticFeedBack.mo115458a(C38596b.INSTANCE.m115462b());
                        }
                        c2625q0.m10265K().invoke(textFieldValueM10297q);
                    }
                } else {
                    if (C2625q0.this.m10269O().m62133h().length() == 0) {
                        return;
                    }
                    C2625q0.this.m10301v(false);
                    C2625q0 c2625q02 = C2625q0.this;
                    j14 = startPoint;
                    C2625q0.this.dragBeginOffsetInText = Integer.valueOf(C81433t0.m257767n(c2625q02.m10295n0(TextFieldValue.m62127d(c2625q02.m10269O(), null, C81433t0.INSTANCE.m257772a(), null, 5, null), startPoint, true, false, InterfaceC2636w.INSTANCE.m10345o(), true)));
                }
                C2625q0.this.m10283c0(HandleState.None);
                C2625q0.this.dragBeginPosition = j14;
                C2625q0 c2625q03 = C2625q0.this;
                c2625q03.m10277W(C21061g.m61887d(c2625q03.dragBeginPosition));
                C2625q0.this.dragTotalDistance = C21061g.INSTANCE.m61908c();
            }
        }

        /* renamed from: e */
        public final void m10306e() {
            C2625q0.this.m10279Y(null);
            C2625q0.this.m10277W(null);
            C2625q0.this.m10293m0(true);
            C2625q0.this.dragBeginOffsetInText = null;
            boolean zM257761h = C81433t0.m257761h(C2625q0.this.m10269O().getSelection());
            C2625q0.this.m10283c0(zM257761h ? HandleState.Cursor : HandleState.Selection);
            LegacyTextFieldState state = C2625q0.this.getState();
            if (state != null) {
                state.m8816M(!zM257761h && C2627r0.m10310c(C2625q0.this, true));
            }
            LegacyTextFieldState state2 = C2625q0.this.getState();
            if (state2 != null) {
                state2.m8815L(!zM257761h && C2627r0.m10310c(C2625q0.this, false));
            }
            LegacyTextFieldState state3 = C2625q0.this.getState();
            if (state3 == null) {
                return;
            }
            state3.m8813J(zM257761h && C2627r0.m10310c(C2625q0.this, true));
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onCancel() {
            m10306e();
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onStop() {
            m10306e();
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: d */
        public void mo9037d() {
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: a */
        public void mo9034a(long point) {
        }
    }

    public /* synthetic */ C2625q0(C2384g1 c2384g1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c2384g1);
    }
}
