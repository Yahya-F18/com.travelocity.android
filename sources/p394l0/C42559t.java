package p394l0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: TimePickerTokens.kt */
@Metadata(m122959d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0003\b\u0092\u0001\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010$\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b#\u0010\u000eR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 R\u001d\u0010-\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b,\u0010\u000eR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\bR\u001d\u00103\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\u000eR\u0017\u00106\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010 R\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u001d\u0010?\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b=\u0010\f\u001a\u0004\b>\u0010\u000eR\u0017\u0010B\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b@\u0010\u001e\u001a\u0004\bA\u0010 R\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010H\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bF\u0010\u0012\u001a\u0004\bG\u0010\u0014R\u0017\u0010K\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bI\u0010\u001e\u001a\u0004\bJ\u0010 R\u001d\u0010N\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bL\u0010\f\u001a\u0004\bM\u0010\u000eR\u001d\u0010Q\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bO\u0010\f\u001a\u0004\bP\u0010\u000eR\u0017\u0010T\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bR\u0010\u0012\u001a\u0004\bS\u0010\u0014R\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\bR\u001d\u0010Z\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bX\u0010\f\u001a\u0004\bY\u0010\u000eR\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b\\\u0010\bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u0017\u0010f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\be\u0010\bR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bh\u0010\bR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bj\u0010\bR\u0017\u0010n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\bm\u0010\bR\u0017\u0010q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bo\u0010\u0006\u001a\u0004\bp\u0010\bR\u0017\u0010t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\br\u0010\u0006\u001a\u0004\bs\u0010\bR\u001d\u0010w\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bu\u0010\f\u001a\u0004\bv\u0010\u000eR\u001d\u0010z\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bx\u0010\f\u001a\u0004\by\u0010\u000eR\u001d\u0010}\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b{\u0010\f\u001a\u0004\b|\u0010\u000eR\u001e\u0010\u0080\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b~\u0010\f\u001a\u0004\b\u007f\u0010\u000eR\u001a\u0010\u0083\u0001\u001a\u00020\u001c8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u001e\u001a\u0005\b\u0082\u0001\u0010 R \u0010\u0086\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\f\u001a\u0005\b\u0085\u0001\u0010\u000eR\u001a\u0010\u0089\u0001\u001a\u00020\u00108\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u0012\u001a\u0005\b\u0088\u0001\u0010\u0014R\u001a\u0010\u008c\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0006\u001a\u0005\b\u008b\u0001\u0010\bR\u001a\u0010\u008f\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u0006\u001a\u0005\b\u008e\u0001\u0010\bR\u001a\u0010\u0092\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u0006\u001a\u0005\b\u0091\u0001\u0010\bR\u001a\u0010\u0095\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u0006\u001a\u0005\b\u0094\u0001\u0010\bR\u001a\u0010\u0098\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u0006\u001a\u0005\b\u0097\u0001\u0010\bR\u001a\u0010\u009b\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010\u0006\u001a\u0005\b\u009a\u0001\u0010\bR\u001a\u0010\u009e\u0001\u001a\u00020\u00108\u0006¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010\u0012\u001a\u0005\b\u009d\u0001\u0010\u0014R\u001a\u0010¡\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u0006\u001a\u0005\b \u0001\u0010\bR\u001a\u0010¤\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¢\u0001\u0010\u0006\u001a\u0005\b£\u0001\u0010\bR\u001a\u0010§\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010\u0006\u001a\u0005\b¦\u0001\u0010\bR\u001a\u0010ª\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¨\u0001\u0010\u0006\u001a\u0005\b©\u0001\u0010\bR\u001a\u0010\u00ad\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010\u0006\u001a\u0005\b¬\u0001\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006®\u0001"}, m122960d2 = {"Ll0/t;", "", "<init>", "()V", "Ll0/c;", "b", "Ll0/c;", "getClockDialColor", "()Ll0/c;", "ClockDialColor", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "getClockDialContainerSize-D9Ej5fM", "()F", "ClockDialContainerSize", "Ll0/w;", "d", "Ll0/w;", "getClockDialLabelTextFont", "()Ll0/w;", "ClockDialLabelTextFont", "e", "getClockDialSelectedLabelTextColor", "ClockDialSelectedLabelTextColor", PhoneLaunchActivity.TAG, "getClockDialSelectorCenterContainerColor", "ClockDialSelectorCenterContainerColor", "Ll0/n;", "g", "Ll0/n;", "getClockDialSelectorCenterContainerShape", "()Ll0/n;", "ClockDialSelectorCenterContainerShape", "h", "getClockDialSelectorCenterContainerSize-D9Ej5fM", "ClockDialSelectorCenterContainerSize", "i", "getClockDialSelectorHandleContainerColor", "ClockDialSelectorHandleContainerColor", "j", "getClockDialSelectorHandleContainerShape", "ClockDialSelectorHandleContainerShape", "k", "getClockDialSelectorHandleContainerSize-D9Ej5fM", "ClockDialSelectorHandleContainerSize", "l", "getClockDialSelectorTrackContainerColor", "ClockDialSelectorTrackContainerColor", "m", "getClockDialSelectorTrackContainerWidth-D9Ej5fM", "ClockDialSelectorTrackContainerWidth", "n", "getClockDialShape", "ClockDialShape", "o", "getClockDialUnselectedLabelTextColor", "ClockDialUnselectedLabelTextColor", "p", "getContainerColor", "ContainerColor", "q", "getContainerElevation-D9Ej5fM", "ContainerElevation", "r", "getContainerShape", "ContainerShape", "s", "getHeadlineColor", "HeadlineColor", "t", "getHeadlineFont", "HeadlineFont", "u", "getPeriodSelectorContainerShape", "PeriodSelectorContainerShape", Defaults.ABLY_VERSION_PARAM, "getPeriodSelectorHorizontalContainerHeight-D9Ej5fM", "PeriodSelectorHorizontalContainerHeight", "w", "getPeriodSelectorHorizontalContainerWidth-D9Ej5fM", "PeriodSelectorHorizontalContainerWidth", "x", "getPeriodSelectorLabelTextFont", "PeriodSelectorLabelTextFont", "y", "getPeriodSelectorOutlineColor", "PeriodSelectorOutlineColor", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "PeriodSelectorOutlineWidth", "A", "getPeriodSelectorSelectedContainerColor", "PeriodSelectorSelectedContainerColor", "B", "getPeriodSelectorSelectedFocusLabelTextColor", "PeriodSelectorSelectedFocusLabelTextColor", "C", "getPeriodSelectorSelectedHoverLabelTextColor", "PeriodSelectorSelectedHoverLabelTextColor", "D", "getPeriodSelectorSelectedLabelTextColor", "PeriodSelectorSelectedLabelTextColor", "E", "getPeriodSelectorSelectedPressedLabelTextColor", "PeriodSelectorSelectedPressedLabelTextColor", "getPeriodSelectorUnselectedFocusLabelTextColor", "PeriodSelectorUnselectedFocusLabelTextColor", "G", "getPeriodSelectorUnselectedHoverLabelTextColor", "PeriodSelectorUnselectedHoverLabelTextColor", "H", "getPeriodSelectorUnselectedLabelTextColor", "PeriodSelectorUnselectedLabelTextColor", "I", "getPeriodSelectorUnselectedPressedLabelTextColor", "PeriodSelectorUnselectedPressedLabelTextColor", "J", "getPeriodSelectorVerticalContainerHeight-D9Ej5fM", "PeriodSelectorVerticalContainerHeight", "K", "getPeriodSelectorVerticalContainerWidth-D9Ej5fM", "PeriodSelectorVerticalContainerWidth", "L", "getTimeSelector24HVerticalContainerWidth-D9Ej5fM", "TimeSelector24HVerticalContainerWidth", "M", "getTimeSelectorContainerHeight-D9Ej5fM", "TimeSelectorContainerHeight", "N", "getTimeSelectorContainerShape", "TimeSelectorContainerShape", "O", "getTimeSelectorContainerWidth-D9Ej5fM", "TimeSelectorContainerWidth", "P", "getTimeSelectorLabelTextFont", "TimeSelectorLabelTextFont", "Q", "getTimeSelectorSelectedContainerColor", "TimeSelectorSelectedContainerColor", "R", "getTimeSelectorSelectedFocusLabelTextColor", "TimeSelectorSelectedFocusLabelTextColor", "S", "getTimeSelectorSelectedHoverLabelTextColor", "TimeSelectorSelectedHoverLabelTextColor", "T", "getTimeSelectorSelectedLabelTextColor", "TimeSelectorSelectedLabelTextColor", "U", "getTimeSelectorSelectedPressedLabelTextColor", "TimeSelectorSelectedPressedLabelTextColor", "V", "getTimeSelectorSeparatorColor", "TimeSelectorSeparatorColor", "W", "getTimeSelectorSeparatorFont", "TimeSelectorSeparatorFont", "X", "getTimeSelectorUnselectedContainerColor", "TimeSelectorUnselectedContainerColor", "Y", "getTimeSelectorUnselectedFocusLabelTextColor", "TimeSelectorUnselectedFocusLabelTextColor", "Z", "getTimeSelectorUnselectedHoverLabelTextColor", "TimeSelectorUnselectedHoverLabelTextColor", "a0", "getTimeSelectorUnselectedLabelTextColor", "TimeSelectorUnselectedLabelTextColor", "b0", "getTimeSelectorUnselectedPressedLabelTextColor", "TimeSelectorUnselectedPressedLabelTextColor", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l0.t */
/* loaded from: classes.dex */
public final class C42559t {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorSelectedContainerColor;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorSelectedFocusLabelTextColor;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorSelectedHoverLabelTextColor;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorSelectedLabelTextColor;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorSelectedPressedLabelTextColor;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorUnselectedFocusLabelTextColor;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorUnselectedHoverLabelTextColor;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorUnselectedLabelTextColor;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorUnselectedPressedLabelTextColor;

    /* renamed from: J, reason: from kotlin metadata */
    public static final float PeriodSelectorVerticalContainerHeight;

    /* renamed from: K, reason: from kotlin metadata */
    public static final float PeriodSelectorVerticalContainerWidth;

    /* renamed from: L, reason: from kotlin metadata */
    public static final float TimeSelector24HVerticalContainerWidth;

    /* renamed from: M, reason: from kotlin metadata */
    public static final float TimeSelectorContainerHeight;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n TimeSelectorContainerShape;

    /* renamed from: O, reason: from kotlin metadata */
    public static final float TimeSelectorContainerWidth;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w TimeSelectorLabelTextFont;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorSelectedContainerColor;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorSelectedFocusLabelTextColor;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorSelectedHoverLabelTextColor;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorSelectedLabelTextColor;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorSelectedPressedLabelTextColor;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorSeparatorColor;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w TimeSelectorSeparatorFont;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorUnselectedContainerColor;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorUnselectedFocusLabelTextColor;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorUnselectedHoverLabelTextColor;

    /* renamed from: a */
    @NotNull
    public static final C42559t f169553a = new C42559t();

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorUnselectedLabelTextColor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ClockDialColor;

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c TimeSelectorUnselectedPressedLabelTextColor;

    /* renamed from: c, reason: from kotlin metadata */
    public static final float ClockDialContainerSize;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w ClockDialLabelTextFont;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ClockDialSelectedLabelTextColor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ClockDialSelectorCenterContainerColor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ClockDialSelectorCenterContainerShape;

    /* renamed from: h, reason: from kotlin metadata */
    public static final float ClockDialSelectorCenterContainerSize;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ClockDialSelectorHandleContainerColor;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ClockDialSelectorHandleContainerShape;

    /* renamed from: k, reason: from kotlin metadata */
    public static final float ClockDialSelectorHandleContainerSize;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ClockDialSelectorTrackContainerColor;

    /* renamed from: m, reason: from kotlin metadata */
    public static final float ClockDialSelectorTrackContainerWidth;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ClockDialShape;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ClockDialUnselectedLabelTextColor;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ContainerColor;

    /* renamed from: q, reason: from kotlin metadata */
    public static final float ContainerElevation;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ContainerShape;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c HeadlineColor;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w HeadlineFont;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n PeriodSelectorContainerShape;

    /* renamed from: v, reason: from kotlin metadata */
    public static final float PeriodSelectorHorizontalContainerHeight;

    /* renamed from: w, reason: from kotlin metadata */
    public static final float PeriodSelectorHorizontalContainerWidth;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w PeriodSelectorLabelTextFont;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PeriodSelectorOutlineColor;

    /* renamed from: z, reason: from kotlin metadata */
    public static final float PeriodSelectorOutlineWidth;

    static {
        EnumC42542c enumC42542c = EnumC42542c.SurfaceContainerHighest;
        ClockDialColor = enumC42542c;
        ClockDialContainerSize = C42759h.m134762p((float) 256.0d);
        ClockDialLabelTextFont = EnumC42562w.BodyLarge;
        ClockDialSelectedLabelTextColor = EnumC42542c.OnPrimary;
        EnumC42542c enumC42542c2 = EnumC42542c.Primary;
        ClockDialSelectorCenterContainerColor = enumC42542c2;
        EnumC42553n enumC42553n = EnumC42553n.CornerFull;
        ClockDialSelectorCenterContainerShape = enumC42553n;
        ClockDialSelectorCenterContainerSize = C42759h.m134762p((float) 8.0d);
        ClockDialSelectorHandleContainerColor = enumC42542c2;
        ClockDialSelectorHandleContainerShape = enumC42553n;
        ClockDialSelectorHandleContainerSize = C42759h.m134762p((float) 48.0d);
        ClockDialSelectorTrackContainerColor = enumC42542c2;
        ClockDialSelectorTrackContainerWidth = C42759h.m134762p((float) 2.0d);
        ClockDialShape = enumC42553n;
        EnumC42542c enumC42542c3 = EnumC42542c.OnSurface;
        ClockDialUnselectedLabelTextColor = enumC42542c3;
        ContainerColor = EnumC42542c.SurfaceContainerHigh;
        ContainerElevation = C42544e.f169135a.m133955d();
        ContainerShape = EnumC42553n.CornerExtraLarge;
        EnumC42542c enumC42542c4 = EnumC42542c.OnSurfaceVariant;
        HeadlineColor = enumC42542c4;
        HeadlineFont = EnumC42562w.LabelMedium;
        EnumC42553n enumC42553n2 = EnumC42553n.CornerSmall;
        PeriodSelectorContainerShape = enumC42553n2;
        PeriodSelectorHorizontalContainerHeight = C42759h.m134762p((float) 38.0d);
        PeriodSelectorHorizontalContainerWidth = C42759h.m134762p((float) 216.0d);
        PeriodSelectorLabelTextFont = EnumC42562w.TitleMedium;
        PeriodSelectorOutlineColor = EnumC42542c.Outline;
        PeriodSelectorOutlineWidth = C42759h.m134762p((float) 1.0d);
        PeriodSelectorSelectedContainerColor = EnumC42542c.TertiaryContainer;
        EnumC42542c enumC42542c5 = EnumC42542c.OnTertiaryContainer;
        PeriodSelectorSelectedFocusLabelTextColor = enumC42542c5;
        PeriodSelectorSelectedHoverLabelTextColor = enumC42542c5;
        PeriodSelectorSelectedLabelTextColor = enumC42542c5;
        PeriodSelectorSelectedPressedLabelTextColor = enumC42542c5;
        PeriodSelectorUnselectedFocusLabelTextColor = enumC42542c4;
        PeriodSelectorUnselectedHoverLabelTextColor = enumC42542c4;
        PeriodSelectorUnselectedLabelTextColor = enumC42542c4;
        PeriodSelectorUnselectedPressedLabelTextColor = enumC42542c4;
        float f14 = (float) 80.0d;
        PeriodSelectorVerticalContainerHeight = C42759h.m134762p(f14);
        PeriodSelectorVerticalContainerWidth = C42759h.m134762p((float) 52.0d);
        TimeSelector24HVerticalContainerWidth = C42759h.m134762p((float) 114.0d);
        TimeSelectorContainerHeight = C42759h.m134762p(f14);
        TimeSelectorContainerShape = enumC42553n2;
        TimeSelectorContainerWidth = C42759h.m134762p((float) 96.0d);
        EnumC42562w enumC42562w = EnumC42562w.DisplayLarge;
        TimeSelectorLabelTextFont = enumC42562w;
        TimeSelectorSelectedContainerColor = EnumC42542c.PrimaryContainer;
        EnumC42542c enumC42542c6 = EnumC42542c.OnPrimaryContainer;
        TimeSelectorSelectedFocusLabelTextColor = enumC42542c6;
        TimeSelectorSelectedHoverLabelTextColor = enumC42542c6;
        TimeSelectorSelectedLabelTextColor = enumC42542c6;
        TimeSelectorSelectedPressedLabelTextColor = enumC42542c6;
        TimeSelectorSeparatorColor = enumC42542c3;
        TimeSelectorSeparatorFont = enumC42562w;
        TimeSelectorUnselectedContainerColor = enumC42542c;
        TimeSelectorUnselectedFocusLabelTextColor = enumC42542c3;
        TimeSelectorUnselectedHoverLabelTextColor = enumC42542c3;
        TimeSelectorUnselectedLabelTextColor = enumC42542c3;
        TimeSelectorUnselectedPressedLabelTextColor = enumC42542c3;
    }

    /* renamed from: a */
    public final float m134052a() {
        return PeriodSelectorOutlineWidth;
    }
}
