package androidx.compose.material3;

import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextFieldDefaults.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\\\b\u0007\u0018\u00002\u00020\u0001Bß\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\u0006\u0010)\u001a\u00020\u0002\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\u0006\u0010+\u001a\u00020\u0002\u0012\u0006\u0010,\u001a\u00020\u0002\u0012\u0006\u0010-\u001a\u00020\u0002\u0012\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010;R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;R\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\bC\u0010;R\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R\u001d\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bF\u00109\u001a\u0004\bG\u0010;R\u001d\u0010\n\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bH\u00109\u001a\u0004\bI\u0010;R\u001d\u0010\u000b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bJ\u00109\u001a\u0004\bK\u0010;R\u001d\u0010\f\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bL\u00109\u001a\u0004\bM\u0010;R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001d\u0010\u000f\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bR\u00109\u001a\u0004\bS\u0010;R\u001d\u0010\u0010\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bT\u00109\u001a\u0004\bU\u0010;R\u001d\u0010\u0011\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bV\u00109\u001a\u0004\bW\u0010;R\u001d\u0010\u0012\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bX\u00109\u001a\u0004\bY\u0010;R\u001d\u0010\u0013\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bZ\u00109\u001a\u0004\b[\u0010;R\u001d\u0010\u0014\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\\\u00109\u001a\u0004\b]\u0010;R\u001d\u0010\u0015\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b^\u00109\u001a\u0004\b_\u0010;R\u001d\u0010\u0016\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b`\u00109\u001a\u0004\ba\u0010;R\u001d\u0010\u0017\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bb\u00109\u001a\u0004\bc\u0010;R\u001d\u0010\u0018\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bd\u00109\u001a\u0004\be\u0010;R\u001d\u0010\u0019\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bf\u00109\u001a\u0004\bg\u0010;R\u001d\u0010\u001a\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bh\u00109\u001a\u0004\bi\u0010;R\u001d\u0010\u001b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bj\u00109\u001a\u0004\bk\u0010;R\u001d\u0010\u001c\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bl\u00109\u001a\u0004\bm\u0010;R\u001d\u0010\u001d\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bn\u00109\u001a\u0004\bo\u0010;R\u001d\u0010\u001e\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bp\u00109\u001a\u0004\bq\u0010;R\u001d\u0010\u001f\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\br\u00109\u001a\u0004\bs\u0010;R\u001d\u0010 \u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bt\u00109\u001a\u0004\bu\u0010;R\u001d\u0010!\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bv\u00109\u001a\u0004\bw\u0010;R\u001d\u0010\"\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bx\u00109\u001a\u0004\by\u0010;R\u001d\u0010#\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bz\u00109\u001a\u0004\b{\u0010;R\u001d\u0010$\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b|\u00109\u001a\u0004\b}\u0010;R\u001d\u0010%\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b~\u00109\u001a\u0004\b\u007f\u0010;R\u001f\u0010&\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0080\u0001\u00109\u001a\u0005\b\u0081\u0001\u0010;R\u001e\u0010'\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0004\b9\u00109\u001a\u0005\b\u0082\u0001\u0010;R\u001f\u0010(\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0083\u0001\u00109\u001a\u0005\b\u0084\u0001\u0010;R\u001f\u0010)\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0085\u0001\u00109\u001a\u0005\b\u0086\u0001\u0010;R\u001f\u0010*\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0087\u0001\u00109\u001a\u0005\b\u0088\u0001\u0010;R\u001f\u0010+\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0089\u0001\u00109\u001a\u0005\b\u008a\u0001\u0010;R\u001f\u0010,\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u008b\u0001\u00109\u001a\u0005\b\u008c\u0001\u0010;R\u001f\u0010-\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u008d\u0001\u00109\u001a\u0005\b\u008e\u0001\u0010;R\u001f\u0010.\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u008f\u0001\u00109\u001a\u0005\b\u0090\u0001\u0010;\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0091\u0001"}, m122960d2 = {"Landroidx/compose/material3/p1;", "", "Landroidx/compose/ui/graphics/Color;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Landroidx/compose/foundation/text/selection/t0;", "textSelectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "<init>", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/t0;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getFocusedTextColor-0d7_KjU", "()J", "b", "getUnfocusedTextColor-0d7_KjU", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getDisabledTextColor-0d7_KjU", "d", "getErrorTextColor-0d7_KjU", "e", "getFocusedContainerColor-0d7_KjU", PhoneLaunchActivity.TAG, "getUnfocusedContainerColor-0d7_KjU", "g", "getDisabledContainerColor-0d7_KjU", "h", "getErrorContainerColor-0d7_KjU", "i", "getCursorColor-0d7_KjU", "j", "getErrorCursorColor-0d7_KjU", "k", "Landroidx/compose/foundation/text/selection/t0;", "getTextSelectionColors", "()Landroidx/compose/foundation/text/selection/t0;", "l", "getFocusedIndicatorColor-0d7_KjU", "m", "getUnfocusedIndicatorColor-0d7_KjU", "n", "getDisabledIndicatorColor-0d7_KjU", "o", "getErrorIndicatorColor-0d7_KjU", "p", "getFocusedLeadingIconColor-0d7_KjU", "q", "getUnfocusedLeadingIconColor-0d7_KjU", "r", "getDisabledLeadingIconColor-0d7_KjU", "s", "getErrorLeadingIconColor-0d7_KjU", "t", "getFocusedTrailingIconColor-0d7_KjU", "u", "getUnfocusedTrailingIconColor-0d7_KjU", Defaults.ABLY_VERSION_PARAM, "getDisabledTrailingIconColor-0d7_KjU", "w", "getErrorTrailingIconColor-0d7_KjU", "x", "getFocusedLabelColor-0d7_KjU", "y", "getUnfocusedLabelColor-0d7_KjU", "z", "getDisabledLabelColor-0d7_KjU", "A", "getErrorLabelColor-0d7_KjU", "B", "getFocusedPlaceholderColor-0d7_KjU", "C", "getUnfocusedPlaceholderColor-0d7_KjU", "D", "getDisabledPlaceholderColor-0d7_KjU", "E", "getErrorPlaceholderColor-0d7_KjU", "F", "getFocusedSupportingTextColor-0d7_KjU", "G", "getUnfocusedSupportingTextColor-0d7_KjU", "H", "getDisabledSupportingTextColor-0d7_KjU", "I", "getErrorSupportingTextColor-0d7_KjU", "getFocusedPrefixColor-0d7_KjU", "K", "getUnfocusedPrefixColor-0d7_KjU", "L", "getDisabledPrefixColor-0d7_KjU", "M", "getErrorPrefixColor-0d7_KjU", "N", "getFocusedSuffixColor-0d7_KjU", "O", "getUnfocusedSuffixColor-0d7_KjU", "P", "getDisabledSuffixColor-0d7_KjU", "Q", "getErrorSuffixColor-0d7_KjU", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.p1 */
/* loaded from: classes.dex */
public final class C2989p1 {

    /* renamed from: A, reason: from kotlin metadata */
    public final long errorLabelColor;

    /* renamed from: B, reason: from kotlin metadata */
    public final long focusedPlaceholderColor;

    /* renamed from: C, reason: from kotlin metadata */
    public final long unfocusedPlaceholderColor;

    /* renamed from: D, reason: from kotlin metadata */
    public final long disabledPlaceholderColor;

    /* renamed from: E, reason: from kotlin metadata */
    public final long errorPlaceholderColor;

    /* renamed from: F, reason: from kotlin metadata */
    public final long focusedSupportingTextColor;

    /* renamed from: G, reason: from kotlin metadata */
    public final long unfocusedSupportingTextColor;

    /* renamed from: H, reason: from kotlin metadata */
    public final long disabledSupportingTextColor;

    /* renamed from: I, reason: from kotlin metadata */
    public final long errorSupportingTextColor;

    /* renamed from: J, reason: from kotlin metadata */
    public final long focusedPrefixColor;

    /* renamed from: K, reason: from kotlin metadata */
    public final long unfocusedPrefixColor;

    /* renamed from: L, reason: from kotlin metadata */
    public final long disabledPrefixColor;

    /* renamed from: M, reason: from kotlin metadata */
    public final long errorPrefixColor;

    /* renamed from: N, reason: from kotlin metadata */
    public final long focusedSuffixColor;

    /* renamed from: O, reason: from kotlin metadata */
    public final long unfocusedSuffixColor;

    /* renamed from: P, reason: from kotlin metadata */
    public final long disabledSuffixColor;

    /* renamed from: Q, reason: from kotlin metadata */
    public final long errorSuffixColor;

    /* renamed from: a, reason: from kotlin metadata */
    public final long focusedTextColor;

    /* renamed from: b, reason: from kotlin metadata */
    public final long unfocusedTextColor;

    /* renamed from: c, reason: from kotlin metadata */
    public final long disabledTextColor;

    /* renamed from: d, reason: from kotlin metadata */
    public final long errorTextColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final long focusedContainerColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final long unfocusedContainerColor;

    /* renamed from: g, reason: from kotlin metadata */
    public final long disabledContainerColor;

    /* renamed from: h, reason: from kotlin metadata */
    public final long errorContainerColor;

    /* renamed from: i, reason: from kotlin metadata */
    public final long cursorColor;

    /* renamed from: j, reason: from kotlin metadata */
    public final long errorCursorColor;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final SelectionColors textSelectionColors;

    /* renamed from: l, reason: from kotlin metadata */
    public final long focusedIndicatorColor;

    /* renamed from: m, reason: from kotlin metadata */
    public final long unfocusedIndicatorColor;

    /* renamed from: n, reason: from kotlin metadata */
    public final long disabledIndicatorColor;

    /* renamed from: o, reason: from kotlin metadata */
    public final long errorIndicatorColor;

    /* renamed from: p, reason: from kotlin metadata */
    public final long focusedLeadingIconColor;

    /* renamed from: q, reason: from kotlin metadata */
    public final long unfocusedLeadingIconColor;

    /* renamed from: r, reason: from kotlin metadata */
    public final long disabledLeadingIconColor;

    /* renamed from: s, reason: from kotlin metadata */
    public final long errorLeadingIconColor;

    /* renamed from: t, reason: from kotlin metadata */
    public final long focusedTrailingIconColor;

    /* renamed from: u, reason: from kotlin metadata */
    public final long unfocusedTrailingIconColor;

    /* renamed from: v, reason: from kotlin metadata */
    public final long disabledTrailingIconColor;

    /* renamed from: w, reason: from kotlin metadata */
    public final long errorTrailingIconColor;

    /* renamed from: x, reason: from kotlin metadata */
    public final long focusedLabelColor;

    /* renamed from: y, reason: from kotlin metadata */
    public final long unfocusedLabelColor;

    /* renamed from: z, reason: from kotlin metadata */
    public final long disabledLabelColor;

    public /* synthetic */ C2989p1(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, SelectionColors selectionColors, long j28, long j29, long j34, long j35, long j36, long j37, long j38, long j39, long j44, long j45, long j46, long j47, long j48, long j49, long j54, long j55, long j56, long j57, long j58, long j59, long j64, long j65, long j66, long j67, long j68, long j69, long j74, long j75, long j76, long j77, long j78, long j79, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, j18, j19, j24, j25, j26, j27, selectionColors, j28, j29, j34, j35, j36, j37, j38, j39, j44, j45, j46, j47, j48, j49, j54, j55, j56, j57, j58, j59, j64, j65, j66, j67, j68, j69, j74, j75, j76, j77, j78, j79);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C2989p1)) {
            return false;
        }
        C2989p1 c2989p1 = (C2989p1) other;
        return Color.m13122p(this.focusedTextColor, c2989p1.focusedTextColor) && Color.m13122p(this.unfocusedTextColor, c2989p1.unfocusedTextColor) && Color.m13122p(this.disabledTextColor, c2989p1.disabledTextColor) && Color.m13122p(this.errorTextColor, c2989p1.errorTextColor) && Color.m13122p(this.focusedContainerColor, c2989p1.focusedContainerColor) && Color.m13122p(this.unfocusedContainerColor, c2989p1.unfocusedContainerColor) && Color.m13122p(this.disabledContainerColor, c2989p1.disabledContainerColor) && Color.m13122p(this.errorContainerColor, c2989p1.errorContainerColor) && Color.m13122p(this.cursorColor, c2989p1.cursorColor) && Color.m13122p(this.errorCursorColor, c2989p1.errorCursorColor) && Intrinsics.m123810e(this.textSelectionColors, c2989p1.textSelectionColors) && Color.m13122p(this.focusedIndicatorColor, c2989p1.focusedIndicatorColor) && Color.m13122p(this.unfocusedIndicatorColor, c2989p1.unfocusedIndicatorColor) && Color.m13122p(this.disabledIndicatorColor, c2989p1.disabledIndicatorColor) && Color.m13122p(this.errorIndicatorColor, c2989p1.errorIndicatorColor) && Color.m13122p(this.focusedLeadingIconColor, c2989p1.focusedLeadingIconColor) && Color.m13122p(this.unfocusedLeadingIconColor, c2989p1.unfocusedLeadingIconColor) && Color.m13122p(this.disabledLeadingIconColor, c2989p1.disabledLeadingIconColor) && Color.m13122p(this.errorLeadingIconColor, c2989p1.errorLeadingIconColor) && Color.m13122p(this.focusedTrailingIconColor, c2989p1.focusedTrailingIconColor) && Color.m13122p(this.unfocusedTrailingIconColor, c2989p1.unfocusedTrailingIconColor) && Color.m13122p(this.disabledTrailingIconColor, c2989p1.disabledTrailingIconColor) && Color.m13122p(this.errorTrailingIconColor, c2989p1.errorTrailingIconColor) && Color.m13122p(this.focusedLabelColor, c2989p1.focusedLabelColor) && Color.m13122p(this.unfocusedLabelColor, c2989p1.unfocusedLabelColor) && Color.m13122p(this.disabledLabelColor, c2989p1.disabledLabelColor) && Color.m13122p(this.errorLabelColor, c2989p1.errorLabelColor) && Color.m13122p(this.focusedPlaceholderColor, c2989p1.focusedPlaceholderColor) && Color.m13122p(this.unfocusedPlaceholderColor, c2989p1.unfocusedPlaceholderColor) && Color.m13122p(this.disabledPlaceholderColor, c2989p1.disabledPlaceholderColor) && Color.m13122p(this.errorPlaceholderColor, c2989p1.errorPlaceholderColor) && Color.m13122p(this.focusedSupportingTextColor, c2989p1.focusedSupportingTextColor) && Color.m13122p(this.unfocusedSupportingTextColor, c2989p1.unfocusedSupportingTextColor) && Color.m13122p(this.disabledSupportingTextColor, c2989p1.disabledSupportingTextColor) && Color.m13122p(this.errorSupportingTextColor, c2989p1.errorSupportingTextColor) && Color.m13122p(this.focusedPrefixColor, c2989p1.focusedPrefixColor) && Color.m13122p(this.unfocusedPrefixColor, c2989p1.unfocusedPrefixColor) && Color.m13122p(this.disabledPrefixColor, c2989p1.disabledPrefixColor) && Color.m13122p(this.errorPrefixColor, c2989p1.errorPrefixColor) && Color.m13122p(this.focusedSuffixColor, c2989p1.focusedSuffixColor) && Color.m13122p(this.unfocusedSuffixColor, c2989p1.unfocusedSuffixColor) && Color.m13122p(this.disabledSuffixColor, c2989p1.disabledSuffixColor) && Color.m13122p(this.errorSuffixColor, c2989p1.errorSuffixColor);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Color.m13128v(this.focusedTextColor) * 31) + Color.m13128v(this.unfocusedTextColor)) * 31) + Color.m13128v(this.disabledTextColor)) * 31) + Color.m13128v(this.errorTextColor)) * 31) + Color.m13128v(this.focusedContainerColor)) * 31) + Color.m13128v(this.unfocusedContainerColor)) * 31) + Color.m13128v(this.disabledContainerColor)) * 31) + Color.m13128v(this.errorContainerColor)) * 31) + Color.m13128v(this.cursorColor)) * 31) + Color.m13128v(this.errorCursorColor)) * 31) + this.textSelectionColors.hashCode()) * 31) + Color.m13128v(this.focusedIndicatorColor)) * 31) + Color.m13128v(this.unfocusedIndicatorColor)) * 31) + Color.m13128v(this.disabledIndicatorColor)) * 31) + Color.m13128v(this.errorIndicatorColor)) * 31) + Color.m13128v(this.focusedLeadingIconColor)) * 31) + Color.m13128v(this.unfocusedLeadingIconColor)) * 31) + Color.m13128v(this.disabledLeadingIconColor)) * 31) + Color.m13128v(this.errorLeadingIconColor)) * 31) + Color.m13128v(this.focusedTrailingIconColor)) * 31) + Color.m13128v(this.unfocusedTrailingIconColor)) * 31) + Color.m13128v(this.disabledTrailingIconColor)) * 31) + Color.m13128v(this.errorTrailingIconColor)) * 31) + Color.m13128v(this.focusedLabelColor)) * 31) + Color.m13128v(this.unfocusedLabelColor)) * 31) + Color.m13128v(this.disabledLabelColor)) * 31) + Color.m13128v(this.errorLabelColor)) * 31) + Color.m13128v(this.focusedPlaceholderColor)) * 31) + Color.m13128v(this.unfocusedPlaceholderColor)) * 31) + Color.m13128v(this.disabledPlaceholderColor)) * 31) + Color.m13128v(this.errorPlaceholderColor)) * 31) + Color.m13128v(this.focusedSupportingTextColor)) * 31) + Color.m13128v(this.unfocusedSupportingTextColor)) * 31) + Color.m13128v(this.disabledSupportingTextColor)) * 31) + Color.m13128v(this.errorSupportingTextColor)) * 31) + Color.m13128v(this.focusedPrefixColor)) * 31) + Color.m13128v(this.unfocusedPrefixColor)) * 31) + Color.m13128v(this.disabledPrefixColor)) * 31) + Color.m13128v(this.errorPrefixColor)) * 31) + Color.m13128v(this.focusedSuffixColor)) * 31) + Color.m13128v(this.unfocusedSuffixColor)) * 31) + Color.m13128v(this.disabledSuffixColor)) * 31) + Color.m13128v(this.errorSuffixColor);
    }

    public C2989p1(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, SelectionColors selectionColors, long j28, long j29, long j34, long j35, long j36, long j37, long j38, long j39, long j44, long j45, long j46, long j47, long j48, long j49, long j54, long j55, long j56, long j57, long j58, long j59, long j64, long j65, long j66, long j67, long j68, long j69, long j74, long j75, long j76, long j77, long j78, long j79) {
        this.focusedTextColor = j14;
        this.unfocusedTextColor = j15;
        this.disabledTextColor = j16;
        this.errorTextColor = j17;
        this.focusedContainerColor = j18;
        this.unfocusedContainerColor = j19;
        this.disabledContainerColor = j24;
        this.errorContainerColor = j25;
        this.cursorColor = j26;
        this.errorCursorColor = j27;
        this.textSelectionColors = selectionColors;
        this.focusedIndicatorColor = j28;
        this.unfocusedIndicatorColor = j29;
        this.disabledIndicatorColor = j34;
        this.errorIndicatorColor = j35;
        this.focusedLeadingIconColor = j36;
        this.unfocusedLeadingIconColor = j37;
        this.disabledLeadingIconColor = j38;
        this.errorLeadingIconColor = j39;
        this.focusedTrailingIconColor = j44;
        this.unfocusedTrailingIconColor = j45;
        this.disabledTrailingIconColor = j46;
        this.errorTrailingIconColor = j47;
        this.focusedLabelColor = j48;
        this.unfocusedLabelColor = j49;
        this.disabledLabelColor = j54;
        this.errorLabelColor = j55;
        this.focusedPlaceholderColor = j56;
        this.unfocusedPlaceholderColor = j57;
        this.disabledPlaceholderColor = j58;
        this.errorPlaceholderColor = j59;
        this.focusedSupportingTextColor = j64;
        this.unfocusedSupportingTextColor = j65;
        this.disabledSupportingTextColor = j66;
        this.errorSupportingTextColor = j67;
        this.focusedPrefixColor = j68;
        this.unfocusedPrefixColor = j69;
        this.disabledPrefixColor = j74;
        this.errorPrefixColor = j75;
        this.focusedSuffixColor = j76;
        this.unfocusedSuffixColor = j77;
        this.disabledSuffixColor = j78;
        this.errorSuffixColor = j79;
    }
}
