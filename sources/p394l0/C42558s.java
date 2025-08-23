package p394l0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: SwitchTokens.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u007f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0015\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u001b\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001a\u0010!\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\u000eR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010'\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b&\u0010\u000eR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u0010:\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b8\u0010\f\u001a\u0004\b9\u0010\u000eR\u001d\u0010=\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b<\u0010\u000eR\u0017\u0010@\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\bR\u001d\u0010L\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bJ\u0010\f\u001a\u0004\bK\u0010\u000eR\u001d\u0010N\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bM\u0010\f\u001a\u0004\b\u0005\u0010\u000eR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\bS\u0010\bR\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\bR\u0017\u0010Z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bX\u0010\u0006\u001a\u0004\bY\u0010\bR\u001d\u0010]\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b[\u0010\f\u001a\u0004\b\\\u0010\u000eR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u0017\u0010f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\be\u0010\bR\u0017\u0010h\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bg\u0010\bR\u0017\u0010k\u001a\u0002018\u0006¢\u0006\f\n\u0004\bi\u00103\u001a\u0004\bj\u00105R\u001d\u0010n\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bl\u0010\f\u001a\u0004\bm\u0010\u000eR\u001d\u0010p\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bo\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u001d\u0010r\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bq\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010u\u001a\u0002018\u0006¢\u0006\f\n\u0004\bs\u00103\u001a\u0004\bt\u00105R\u001d\u0010w\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bv\u0010\f\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bx\u0010\u0006\u001a\u0004\by\u0010\bR\u0017\u0010}\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\b|\u0010\bR\u0018\u0010\u0080\u0001\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b~\u0010\u0006\u001a\u0004\b\u007f\u0010\bR\u001a\u0010\u0083\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u0006\u001a\u0005\b\u0082\u0001\u0010\bR\u001a\u0010\u0086\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0006\u001a\u0005\b\u0085\u0001\u0010\bR \u0010\u0089\u0001\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\f\u001a\u0005\b\u0088\u0001\u0010\u000eR\u001f\u0010\u008b\u0001\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u008a\u0001\u0010\f\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\u008e\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0006\u001a\u0005\b\u008d\u0001\u0010\bR\u001a\u0010\u0091\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u0090\u0001\u0010\bR\u001a\u0010\u0094\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\u0006\u001a\u0005\b\u0093\u0001\u0010\bR\u001a\u0010\u0097\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010\u0006\u001a\u0005\b\u0096\u0001\u0010\bR\u001a\u0010\u009a\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010\u0006\u001a\u0005\b\u0099\u0001\u0010\bR \u0010\u009d\u0001\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010\f\u001a\u0005\b\u009c\u0001\u0010\u000eR\u001a\u0010 \u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009e\u0001\u0010\u0006\u001a\u0005\b\u009f\u0001\u0010\bR\u001a\u0010£\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010\u0006\u001a\u0005\b¢\u0001\u0010\bR\u001a\u0010¦\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¤\u0001\u0010\u0006\u001a\u0005\b¥\u0001\u0010\bR\u001a\u0010©\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b§\u0001\u0010\u0006\u001a\u0005\b¨\u0001\u0010\bR\u001a\u0010¬\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bª\u0001\u0010\u0006\u001a\u0005\b«\u0001\u0010\bR\u001a\u0010¯\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u00ad\u0001\u0010\u0006\u001a\u0005\b®\u0001\u0010\bR \u0010²\u0001\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b°\u0001\u0010\f\u001a\u0005\b±\u0001\u0010\u000eR \u0010µ\u0001\u001a\u0002078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b³\u0001\u0010\f\u001a\u0005\b´\u0001\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¶\u0001"}, m122960d2 = {"Ll0/s;", "", "<init>", "()V", "Ll0/c;", "b", "Ll0/c;", "getDisabledSelectedHandleColor", "()Ll0/c;", "DisabledSelectedHandleColor", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "getDisabledSelectedHandleOpacity", "()F", "DisabledSelectedHandleOpacity", "d", "getDisabledSelectedIconColor", "DisabledSelectedIconColor", "e", "getDisabledSelectedIconOpacity", "DisabledSelectedIconOpacity", PhoneLaunchActivity.TAG, "getDisabledSelectedTrackColor", "DisabledSelectedTrackColor", "g", "getDisabledTrackOpacity", "DisabledTrackOpacity", "h", "getDisabledUnselectedHandleColor", "DisabledUnselectedHandleColor", "i", "getDisabledUnselectedHandleOpacity", "DisabledUnselectedHandleOpacity", "j", "getDisabledUnselectedIconColor", "DisabledUnselectedIconColor", "k", "getDisabledUnselectedIconOpacity", "DisabledUnselectedIconOpacity", "l", "getDisabledUnselectedTrackColor", "DisabledUnselectedTrackColor", "m", "getDisabledUnselectedTrackOutlineColor", "DisabledUnselectedTrackOutlineColor", "n", "getFocusIndicatorColor", "FocusIndicatorColor", "Ll0/n;", "o", "Ll0/n;", "getHandleShape", "()Ll0/n;", "HandleShape", "Ll2/h;", "p", "getPressedHandleHeight-D9Ej5fM", "PressedHandleHeight", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "PressedHandleWidth", "r", "getSelectedFocusHandleColor", "SelectedFocusHandleColor", "s", "getSelectedFocusIconColor", "SelectedFocusIconColor", "t", "getSelectedFocusTrackColor", "SelectedFocusTrackColor", "u", "getSelectedHandleColor", "SelectedHandleColor", Defaults.ABLY_VERSION_PARAM, "getSelectedHandleHeight-D9Ej5fM", "SelectedHandleHeight", "w", "SelectedHandleWidth", "x", "getSelectedHoverHandleColor", "SelectedHoverHandleColor", "y", "getSelectedHoverIconColor", "SelectedHoverIconColor", "z", "getSelectedHoverTrackColor", "SelectedHoverTrackColor", "A", "getSelectedIconColor", "SelectedIconColor", "B", "getSelectedIconSize-D9Ej5fM", "SelectedIconSize", "C", "getSelectedPressedHandleColor", "SelectedPressedHandleColor", "D", "getSelectedPressedIconColor", "SelectedPressedIconColor", "E", "getSelectedPressedTrackColor", "SelectedPressedTrackColor", "getSelectedTrackColor", "SelectedTrackColor", "G", "getStateLayerShape", "StateLayerShape", "H", "getStateLayerSize-D9Ej5fM", "StateLayerSize", "I", "TrackHeight", "J", "TrackOutlineWidth", "K", "getTrackShape", "TrackShape", "L", "TrackWidth", "M", "getUnselectedFocusHandleColor", "UnselectedFocusHandleColor", "N", "getUnselectedFocusIconColor", "UnselectedFocusIconColor", "O", "getUnselectedFocusTrackColor", "UnselectedFocusTrackColor", "P", "getUnselectedFocusTrackOutlineColor", "UnselectedFocusTrackOutlineColor", "Q", "getUnselectedHandleColor", "UnselectedHandleColor", "R", "getUnselectedHandleHeight-D9Ej5fM", "UnselectedHandleHeight", "S", "UnselectedHandleWidth", "T", "getUnselectedHoverHandleColor", "UnselectedHoverHandleColor", "U", "getUnselectedHoverIconColor", "UnselectedHoverIconColor", "V", "getUnselectedHoverTrackColor", "UnselectedHoverTrackColor", "W", "getUnselectedHoverTrackOutlineColor", "UnselectedHoverTrackOutlineColor", "X", "getUnselectedIconColor", "UnselectedIconColor", "Y", "getUnselectedIconSize-D9Ej5fM", "UnselectedIconSize", "Z", "getUnselectedPressedHandleColor", "UnselectedPressedHandleColor", "a0", "getUnselectedPressedIconColor", "UnselectedPressedIconColor", "b0", "getUnselectedPressedTrackColor", "UnselectedPressedTrackColor", "c0", "getUnselectedPressedTrackOutlineColor", "UnselectedPressedTrackOutlineColor", "d0", "getUnselectedTrackColor", "UnselectedTrackColor", "e0", "getUnselectedTrackOutlineColor", "UnselectedTrackOutlineColor", "f0", "getIconHandleHeight-D9Ej5fM", "IconHandleHeight", "g0", "getIconHandleWidth-D9Ej5fM", "IconHandleWidth", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l0.s */
/* loaded from: classes.dex */
public final class C42558s {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedIconColor;

    /* renamed from: B, reason: from kotlin metadata */
    public static final float SelectedIconSize;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedPressedHandleColor;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedPressedIconColor;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedPressedTrackColor;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedTrackColor;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n StateLayerShape;

    /* renamed from: H, reason: from kotlin metadata */
    public static final float StateLayerSize;

    /* renamed from: I, reason: from kotlin metadata */
    public static final float TrackHeight;

    /* renamed from: J, reason: from kotlin metadata */
    public static final float TrackOutlineWidth;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n TrackShape;

    /* renamed from: L, reason: from kotlin metadata */
    public static final float TrackWidth;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedFocusHandleColor;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedFocusIconColor;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedFocusTrackColor;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedFocusTrackOutlineColor;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedHandleColor;

    /* renamed from: R, reason: from kotlin metadata */
    public static final float UnselectedHandleHeight;

    /* renamed from: S, reason: from kotlin metadata */
    public static final float UnselectedHandleWidth;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedHoverHandleColor;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedHoverIconColor;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedHoverTrackColor;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedHoverTrackOutlineColor;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedIconColor;

    /* renamed from: Y, reason: from kotlin metadata */
    public static final float UnselectedIconSize;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedPressedHandleColor;

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedPressedIconColor;

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedPressedTrackColor;

    /* renamed from: c0, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedPressedTrackOutlineColor;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledSelectedIconColor;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedTrackColor;

    /* renamed from: e, reason: from kotlin metadata */
    public static final float DisabledSelectedIconOpacity;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c UnselectedTrackOutlineColor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledSelectedTrackColor;

    /* renamed from: f0, reason: from kotlin metadata */
    public static final float IconHandleHeight;

    /* renamed from: g, reason: from kotlin metadata */
    public static final float DisabledTrackOpacity;

    /* renamed from: g0, reason: from kotlin metadata */
    public static final float IconHandleWidth;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledUnselectedHandleColor;

    /* renamed from: i, reason: from kotlin metadata */
    public static final float DisabledUnselectedHandleOpacity;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledUnselectedIconColor;

    /* renamed from: k, reason: from kotlin metadata */
    public static final float DisabledUnselectedIconOpacity;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledUnselectedTrackColor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledUnselectedTrackOutlineColor;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c FocusIndicatorColor;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n HandleShape;

    /* renamed from: p, reason: from kotlin metadata */
    public static final float PressedHandleHeight;

    /* renamed from: q, reason: from kotlin metadata */
    public static final float PressedHandleWidth;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedFocusHandleColor;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedFocusIconColor;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedFocusTrackColor;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedHandleColor;

    /* renamed from: v, reason: from kotlin metadata */
    public static final float SelectedHandleHeight;

    /* renamed from: w, reason: from kotlin metadata */
    public static final float SelectedHandleWidth;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedHoverHandleColor;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedHoverIconColor;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c SelectedHoverTrackColor;

    /* renamed from: a */
    @NotNull
    public static final C42558s f169494a = new C42558s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DisabledSelectedHandleColor = EnumC42542c.Surface;

    /* renamed from: c, reason: from kotlin metadata */
    public static final float DisabledSelectedHandleOpacity = 1.0f;

    static {
        EnumC42542c enumC42542c = EnumC42542c.OnSurface;
        DisabledSelectedIconColor = enumC42542c;
        DisabledSelectedIconOpacity = 0.38f;
        DisabledSelectedTrackColor = enumC42542c;
        DisabledTrackOpacity = 0.12f;
        DisabledUnselectedHandleColor = enumC42542c;
        DisabledUnselectedHandleOpacity = 0.38f;
        EnumC42542c enumC42542c2 = EnumC42542c.SurfaceContainerHighest;
        DisabledUnselectedIconColor = enumC42542c2;
        DisabledUnselectedIconOpacity = 0.38f;
        DisabledUnselectedTrackColor = enumC42542c2;
        DisabledUnselectedTrackOutlineColor = enumC42542c;
        FocusIndicatorColor = EnumC42542c.Secondary;
        EnumC42553n enumC42553n = EnumC42553n.CornerFull;
        HandleShape = enumC42553n;
        float f14 = (float) 28.0d;
        PressedHandleHeight = C42759h.m134762p(f14);
        PressedHandleWidth = C42759h.m134762p(f14);
        EnumC42542c enumC42542c3 = EnumC42542c.PrimaryContainer;
        SelectedFocusHandleColor = enumC42542c3;
        EnumC42542c enumC42542c4 = EnumC42542c.OnPrimaryContainer;
        SelectedFocusIconColor = enumC42542c4;
        EnumC42542c enumC42542c5 = EnumC42542c.Primary;
        SelectedFocusTrackColor = enumC42542c5;
        SelectedHandleColor = EnumC42542c.OnPrimary;
        float f15 = (float) 24.0d;
        SelectedHandleHeight = C42759h.m134762p(f15);
        SelectedHandleWidth = C42759h.m134762p(f15);
        SelectedHoverHandleColor = enumC42542c3;
        SelectedHoverIconColor = enumC42542c4;
        SelectedHoverTrackColor = enumC42542c5;
        SelectedIconColor = enumC42542c4;
        float f16 = (float) 16.0d;
        SelectedIconSize = C42759h.m134762p(f16);
        SelectedPressedHandleColor = enumC42542c3;
        SelectedPressedIconColor = enumC42542c4;
        SelectedPressedTrackColor = enumC42542c5;
        SelectedTrackColor = enumC42542c5;
        StateLayerShape = enumC42553n;
        StateLayerSize = C42759h.m134762p((float) 40.0d);
        TrackHeight = C42759h.m134762p((float) 32.0d);
        TrackOutlineWidth = C42759h.m134762p((float) 2.0d);
        TrackShape = enumC42553n;
        TrackWidth = C42759h.m134762p((float) 52.0d);
        EnumC42542c enumC42542c6 = EnumC42542c.OnSurfaceVariant;
        UnselectedFocusHandleColor = enumC42542c6;
        UnselectedFocusIconColor = enumC42542c2;
        UnselectedFocusTrackColor = enumC42542c2;
        EnumC42542c enumC42542c7 = EnumC42542c.Outline;
        UnselectedFocusTrackOutlineColor = enumC42542c7;
        UnselectedHandleColor = enumC42542c7;
        UnselectedHandleHeight = C42759h.m134762p(f16);
        UnselectedHandleWidth = C42759h.m134762p(f16);
        UnselectedHoverHandleColor = enumC42542c6;
        UnselectedHoverIconColor = enumC42542c2;
        UnselectedHoverTrackColor = enumC42542c2;
        UnselectedHoverTrackOutlineColor = enumC42542c7;
        UnselectedIconColor = enumC42542c2;
        UnselectedIconSize = C42759h.m134762p(f16);
        UnselectedPressedHandleColor = enumC42542c6;
        UnselectedPressedIconColor = enumC42542c2;
        UnselectedPressedTrackColor = enumC42542c2;
        UnselectedPressedTrackOutlineColor = enumC42542c7;
        UnselectedTrackColor = enumC42542c2;
        UnselectedTrackOutlineColor = enumC42542c7;
        IconHandleHeight = C42759h.m134762p(f15);
        IconHandleWidth = C42759h.m134762p(f15);
    }

    /* renamed from: a */
    public final float m134046a() {
        return PressedHandleWidth;
    }

    /* renamed from: b */
    public final float m134047b() {
        return SelectedHandleWidth;
    }

    /* renamed from: c */
    public final float m134048c() {
        return TrackHeight;
    }

    /* renamed from: d */
    public final float m134049d() {
        return TrackOutlineWidth;
    }

    /* renamed from: e */
    public final float m134050e() {
        return TrackWidth;
    }

    /* renamed from: f */
    public final float m134051f() {
        return UnselectedHandleWidth;
    }
}
