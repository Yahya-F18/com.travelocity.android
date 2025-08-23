package p394l0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: SliderTokens.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bt\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\r\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\u0010\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u001d\u0010\u0013\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001d\u0010\u001f\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0005\u0010#R\u001d\u0010'\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u0018R\u0017\u0010-\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b+\u0010\u0016\u001a\u0004\b,\u0010\u0018R\u0017\u0010/\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b\u000b\u0010#R\u001a\u00101\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u00103\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b2\u0010\"\u001a\u0004\b\u0011\u0010#R\u001a\u00105\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001d\u00108\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010:\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b9\u0010\"\u001a\u0004\b\u001a\u0010#R\u001a\u0010<\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010?\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b=\u0010\"\u001a\u0004\b>\u0010#R\u0017\u0010B\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\bA\u0010#R\u001d\u0010E\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010H\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bF\u0010\"\u001a\u0004\bG\u0010#R\u0017\u0010K\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bI\u0010\"\u001a\u0004\bJ\u0010#R\u0017\u0010M\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bL\u0010\"\u001a\u0004\b!\u0010#R\u001d\u0010O\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010Q\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bP\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u001d\u0010S\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010V\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bT\u0010\"\u001a\u0004\bU\u0010#R\u001d\u0010Y\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bX\u0010\bR\u0017\u0010\\\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bZ\u0010\"\u001a\u0004\b[\u0010#R\u001a\u0010^\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\b]\u0010\bR\u0017\u0010`\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b_\u0010\"\u001a\u0004\b.\u0010#R\u001d\u0010b\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u0010e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bc\u0010\u0016\u001a\u0004\bd\u0010\u0018R\u0017\u0010h\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bf\u0010\"\u001a\u0004\bg\u0010#R\u0017\u0010k\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bi\u0010\"\u001a\u0004\bj\u0010#R\u0017\u0010n\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bl\u0010\"\u001a\u0004\bm\u0010#R\u0017\u0010q\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bo\u0010\"\u001a\u0004\bp\u0010#R\u001d\u0010t\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\br\u0010\u0006\u001a\u0004\bs\u0010\bR\u0017\u0010w\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bu\u0010\"\u001a\u0004\bv\u0010#R\u0017\u0010z\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bx\u0010\"\u001a\u0004\by\u0010#R\u0017\u0010}\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b{\u0010\"\u001a\u0004\b|\u0010#R\u0018\u0010\u0080\u0001\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b~\u0010\"\u001a\u0004\b\u007f\u0010#R\u001a\u0010\u0083\u0001\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\"\u001a\u0005\b\u0082\u0001\u0010#R\u001a\u0010\u0086\u0001\u001a\u00020\u00148\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0016\u001a\u0005\b\u0085\u0001\u0010\u0018R\u001f\u0010\u0088\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0087\u0001\u0010\u0006\u001a\u0004\b2\u0010\bR \u0010\u008b\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u0006\u001a\u0005\b\u008a\u0001\u0010\bR \u0010\u008e\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0006\u001a\u0005\b\u008d\u0001\u0010\bR\u001a\u0010\u0091\u0001\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\"\u001a\u0005\b\u0090\u0001\u0010#R\u001a\u0010\u0094\u0001\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\"\u001a\u0005\b\u0093\u0001\u0010#R\u001d\u0010\u009a\u0001\u001a\u00030\u0095\u00018\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009b\u0001"}, m122960d2 = {"Ll0/q;", "", "<init>", "()V", "", "b", "F", "getActiveContainerOpacity", "()F", "ActiveContainerOpacity", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getActiveHandleHeight-D9Ej5fM", "ActiveHandleHeight", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ActiveHandleLeadingSpace", "e", "getActiveHandlePadding-D9Ej5fM", "ActiveHandlePadding", "Ll0/n;", PhoneLaunchActivity.TAG, "Ll0/n;", "getActiveHandleShape", "()Ll0/n;", "ActiveHandleShape", "g", "getActiveHandleTrailingSpace-D9Ej5fM", "ActiveHandleTrailingSpace", "h", "getActiveHandleWidth-D9Ej5fM", "ActiveHandleWidth", "Ll0/c;", "i", "Ll0/c;", "()Ll0/c;", "ActiveTrackColor", "j", "getActiveTrackHeight-D9Ej5fM", "ActiveTrackHeight", "k", "getActiveTrackShape", "ActiveTrackShape", "l", "getActiveTrackShapeLeading", "ActiveTrackShapeLeading", "m", "DisabledActiveTrackColor", "n", "DisabledActiveTrackOpacity", "o", "DisabledHandleColor", "p", "DisabledHandleOpacity", "q", "getDisabledHandleWidth-D9Ej5fM", "DisabledHandleWidth", "r", "DisabledInactiveTrackColor", "s", "DisabledInactiveTrackOpacity", "t", "getDisabledStopColor", "DisabledStopColor", "u", "getFocusActiveTrackColor", "FocusActiveTrackColor", Defaults.ABLY_VERSION_PARAM, "getFocusHandleWidth-D9Ej5fM", "FocusHandleWidth", "w", "getFocusInactiveTrackColor", "FocusInactiveTrackColor", "x", "getFocusStopColor", "FocusStopColor", "y", "HandleColor", "z", "HandleHeight", "A", "HandleShape", "B", "HandleWidth", "C", "getHoverHandleColor", "HoverHandleColor", "D", "getHoverHandleWidth-D9Ej5fM", "HoverHandleWidth", "E", "getHoverStopColor", "HoverStopColor", "getInactiveContainerOpacity", "InactiveContainerOpacity", "G", "InactiveTrackColor", "H", "InactiveTrackHeight", "I", "getInactiveTrackShape", "InactiveTrackShape", "J", "getLabelContainerColor", "LabelContainerColor", "K", "getLabelTextColor", "LabelTextColor", "L", "getPressedActiveTrackColor", "PressedActiveTrackColor", "M", "getPressedHandleColor", "PressedHandleColor", "N", "getPressedHandleWidth-D9Ej5fM", "PressedHandleWidth", "O", "getPressedInactiveTrackColor", "PressedInactiveTrackColor", "P", "getPressedStopColor", "PressedStopColor", "Q", "getSliderActiveHandleColor", "SliderActiveHandleColor", "R", "getStopIndicatorColor", "StopIndicatorColor", "S", "getStopIndicatorColorSelected", "StopIndicatorColorSelected", "T", "getStopIndicatorShape", "StopIndicatorShape", "U", "StopIndicatorSize", "V", "getStopIndicatorTrailingSpace-D9Ej5fM", "StopIndicatorTrailingSpace", "W", "getValueIndicatorActiveBottomSpace-D9Ej5fM", "ValueIndicatorActiveBottomSpace", "X", "getValueIndicatorContainerColor", "ValueIndicatorContainerColor", "Y", "getValueIndicatorLabelTextColor", "ValueIndicatorLabelTextColor", "Ll0/w;", "Z", "Ll0/w;", "getValueIndicatorLabelTextFont", "()Ll0/w;", "ValueIndicatorLabelTextFont", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l0.q */
/* loaded from: classes.dex */
public final class C42556q {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n HandleShape;

    /* renamed from: B, reason: from kotlin metadata */
    public static final float HandleWidth;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c HoverHandleColor;

    /* renamed from: D, reason: from kotlin metadata */
    public static final float HoverHandleWidth;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c HoverStopColor;

    /* renamed from: F, reason: from kotlin metadata */
    public static final float InactiveContainerOpacity;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c InactiveTrackColor;

    /* renamed from: H, reason: from kotlin metadata */
    public static final float InactiveTrackHeight;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n InactiveTrackShape;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c LabelContainerColor;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c LabelTextColor;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PressedActiveTrackColor;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PressedHandleColor;

    /* renamed from: N, reason: from kotlin metadata */
    public static final float PressedHandleWidth;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PressedInactiveTrackColor;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c PressedStopColor;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SliderActiveHandleColor;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c StopIndicatorColor;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c StopIndicatorColorSelected;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n StopIndicatorShape;

    /* renamed from: U, reason: from kotlin metadata */
    public static final float StopIndicatorSize;

    /* renamed from: V, reason: from kotlin metadata */
    public static final float StopIndicatorTrailingSpace;

    /* renamed from: W, reason: from kotlin metadata */
    public static final float ValueIndicatorActiveBottomSpace;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ValueIndicatorContainerColor;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ValueIndicatorLabelTextColor;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42562w ValueIndicatorLabelTextFont;

    /* renamed from: a */
    @NotNull
    public static final C42556q f169424a = new C42556q();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float ActiveContainerOpacity = 1.0f;

    /* renamed from: c, reason: from kotlin metadata */
    public static final float ActiveHandleHeight;

    /* renamed from: d, reason: from kotlin metadata */
    public static final float ActiveHandleLeadingSpace;

    /* renamed from: e, reason: from kotlin metadata */
    public static final float ActiveHandlePadding;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ActiveHandleShape;

    /* renamed from: g, reason: from kotlin metadata */
    public static final float ActiveHandleTrailingSpace;

    /* renamed from: h, reason: from kotlin metadata */
    public static final float ActiveHandleWidth;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c ActiveTrackColor;

    /* renamed from: j, reason: from kotlin metadata */
    public static final float ActiveTrackHeight;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ActiveTrackShape;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n ActiveTrackShapeLeading;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledActiveTrackColor;

    /* renamed from: n, reason: from kotlin metadata */
    public static final float DisabledActiveTrackOpacity;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledHandleColor;

    /* renamed from: p, reason: from kotlin metadata */
    public static final float DisabledHandleOpacity;

    /* renamed from: q, reason: from kotlin metadata */
    public static final float DisabledHandleWidth;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledInactiveTrackColor;

    /* renamed from: s, reason: from kotlin metadata */
    public static final float DisabledInactiveTrackOpacity;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledStopColor;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c FocusActiveTrackColor;

    /* renamed from: v, reason: from kotlin metadata */
    public static final float FocusHandleWidth;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c FocusInactiveTrackColor;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c FocusStopColor;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c HandleColor;

    /* renamed from: z, reason: from kotlin metadata */
    public static final float HandleHeight;

    static {
        float f14 = (float) 44.0d;
        ActiveHandleHeight = C42759h.m134762p(f14);
        float f15 = (float) 6.0d;
        ActiveHandleLeadingSpace = C42759h.m134762p(f15);
        ActiveHandlePadding = C42759h.m134762p(f15);
        EnumC42553n enumC42553n = EnumC42553n.CornerFull;
        ActiveHandleShape = enumC42553n;
        ActiveHandleTrailingSpace = C42759h.m134762p(f15);
        float f16 = (float) 4.0d;
        ActiveHandleWidth = C42759h.m134762p(f16);
        EnumC42542c enumC42542c = EnumC42542c.Primary;
        ActiveTrackColor = enumC42542c;
        float f17 = (float) 16.0d;
        ActiveTrackHeight = C42759h.m134762p(f17);
        ActiveTrackShape = enumC42553n;
        ActiveTrackShapeLeading = enumC42553n;
        EnumC42542c enumC42542c2 = EnumC42542c.OnSurface;
        DisabledActiveTrackColor = enumC42542c2;
        DisabledActiveTrackOpacity = 0.38f;
        DisabledHandleColor = enumC42542c2;
        DisabledHandleOpacity = 0.38f;
        DisabledHandleWidth = C42759h.m134762p(f16);
        DisabledInactiveTrackColor = enumC42542c2;
        DisabledInactiveTrackOpacity = 0.12f;
        DisabledStopColor = enumC42542c2;
        FocusActiveTrackColor = enumC42542c;
        float f18 = (float) 2.0d;
        FocusHandleWidth = C42759h.m134762p(f18);
        EnumC42542c enumC42542c3 = EnumC42542c.SecondaryContainer;
        FocusInactiveTrackColor = enumC42542c3;
        FocusStopColor = enumC42542c;
        HandleColor = enumC42542c;
        HandleHeight = C42759h.m134762p(f14);
        HandleShape = enumC42553n;
        HandleWidth = C42759h.m134762p(f16);
        HoverHandleColor = enumC42542c;
        HoverHandleWidth = C42759h.m134762p(f16);
        HoverStopColor = enumC42542c;
        InactiveContainerOpacity = 1.0f;
        InactiveTrackColor = enumC42542c3;
        InactiveTrackHeight = C42759h.m134762p(f17);
        InactiveTrackShape = enumC42553n;
        LabelContainerColor = enumC42542c;
        EnumC42542c enumC42542c4 = EnumC42542c.InverseOnSurface;
        LabelTextColor = enumC42542c4;
        PressedActiveTrackColor = enumC42542c;
        PressedHandleColor = enumC42542c;
        PressedHandleWidth = C42759h.m134762p(f18);
        PressedInactiveTrackColor = enumC42542c3;
        PressedStopColor = enumC42542c;
        SliderActiveHandleColor = enumC42542c;
        StopIndicatorColor = enumC42542c3;
        StopIndicatorColorSelected = enumC42542c3;
        StopIndicatorShape = enumC42553n;
        StopIndicatorSize = C42759h.m134762p(f16);
        StopIndicatorTrailingSpace = C42759h.m134762p(f15);
        ValueIndicatorActiveBottomSpace = C42759h.m134762p((float) 12.0d);
        ValueIndicatorContainerColor = EnumC42542c.InverseSurface;
        ValueIndicatorLabelTextColor = enumC42542c4;
        ValueIndicatorLabelTextFont = EnumC42562w.LabelLarge;
    }

    /* renamed from: a */
    public final float m134029a() {
        return ActiveHandleLeadingSpace;
    }

    @NotNull
    /* renamed from: b */
    public final EnumC42542c m134030b() {
        return ActiveTrackColor;
    }

    @NotNull
    /* renamed from: c */
    public final EnumC42542c m134031c() {
        return DisabledActiveTrackColor;
    }

    /* renamed from: d */
    public final float m134032d() {
        return DisabledActiveTrackOpacity;
    }

    @NotNull
    /* renamed from: e */
    public final EnumC42542c m134033e() {
        return DisabledHandleColor;
    }

    /* renamed from: f */
    public final float m134034f() {
        return DisabledHandleOpacity;
    }

    @NotNull
    /* renamed from: g */
    public final EnumC42542c m134035g() {
        return DisabledInactiveTrackColor;
    }

    /* renamed from: h */
    public final float m134036h() {
        return DisabledInactiveTrackOpacity;
    }

    @NotNull
    /* renamed from: i */
    public final EnumC42542c m134037i() {
        return HandleColor;
    }

    /* renamed from: j */
    public final float m134038j() {
        return HandleHeight;
    }

    @NotNull
    /* renamed from: k */
    public final EnumC42553n m134039k() {
        return HandleShape;
    }

    /* renamed from: l */
    public final float m134040l() {
        return HandleWidth;
    }

    @NotNull
    /* renamed from: m */
    public final EnumC42542c m134041m() {
        return InactiveTrackColor;
    }

    /* renamed from: n */
    public final float m134042n() {
        return InactiveTrackHeight;
    }

    /* renamed from: o */
    public final float m134043o() {
        return StopIndicatorSize;
    }
}
