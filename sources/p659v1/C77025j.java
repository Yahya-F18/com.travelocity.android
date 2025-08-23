package p659v1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p724x1.C81400d;
import p724x1.TextLayoutResult;

/* compiled from: SemanticsProperties.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R5\u0010\u000e\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR)\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rRS\u0010\u001e\u001a>\u0012:\u00128\u00124\u00122\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u00160\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rRH\u0010$\u001a3\u0012/\u0012-\b\u0001\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0!\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00160\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\rR/\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\rR2\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b+\u0010\rR>\u0010/\u001a)\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b.\u0010\rR;\u00102\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t000\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u000b\u001a\u0004\b\u001a\u0010\rR/\u00103\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u001b\u0010\rR/\u00106\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u000b\u001a\u0004\b5\u0010\rR/\u00108\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b7\u0010\rR)\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u000b\u001a\u0004\b:\u0010\rR/\u0010=\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u000b\u001a\u0004\b1\u0010\rR)\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u000b\u001a\u0004\b4\u0010\rR2\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010\u000b\u0012\u0004\bB\u0010\u0003\u001a\u0004\bA\u0010\rR)\u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u000b\u001a\u0004\b\u0010\u0010\rR)\u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u000b\u001a\u0004\b\u001c\u0010\rR)\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\bD\u0010\rR)\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b&\u0010\rR)\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b\n\u0010\rR)\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u000b\u001a\u0004\b\"\u0010\rR)\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\bF\u0010\rR#\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u0013\u0010\rR)\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u000b\u001a\u0004\b@\u0010\rR)\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u000b\u001a\u0004\b<\u0010\rR)\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u000b\u001a\u0004\b9\u0010\rR)\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u000b\u001a\u0004\b>\u0010\rR5\u0010W\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\u000b\u001a\u0004\b*\u0010\r¨\u0006X"}, m122960d2 = {"Lv1/j;", "", "<init>", "()V", "Lv1/v;", "Lv1/a;", "Lkotlin/Function1;", "", "Lx1/o0;", "", "b", "Lv1/v;", "i", "()Lv1/v;", "GetTextLayoutResult", "Lkotlin/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "OnClick", "d", "m", "OnLongClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "e", "t", "ScrollBy", "Ld1/g;", "offset", "Lkotlin/coroutines/Continuation;", PhoneLaunchActivity.TAG, "u", "ScrollByOffset", "", "g", Defaults.ABLY_VERSION_PARAM, "ScrollToIndex", "Lx1/d;", "h", "getOnAutofillText$ui_release", "OnAutofillText", "progress", "w", "SetProgress", "Lkotlin/Function3;", "j", "SetSelection", "SetText", "l", "z", "SetTextSubstitution", "A", "ShowTextSubstitution", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ClearTextSubstitution", "o", "InsertTextAtCursor", "p", "OnImeAction", "q", "getPerformImeAction", "getPerformImeAction$annotations", "PerformImeAction", "r", "CopyText", "s", "CutText", "PasteText", "Expand", "Collapse", "Dismiss", "RequestFocus", "", "Lv1/e;", "CustomActions", "PageUp", "PageLeft", "B", "PageDown", "C", "PageRight", "D", "GetScrollViewportLength", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v1.j */
/* loaded from: classes.dex */
public final class C77025j {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> PageLeft;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> PageDown;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> PageRight;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<List<Float>, Boolean>>> GetScrollViewportLength;

    /* renamed from: E */
    public static final int f312831E;

    /* renamed from: a */
    @NotNull
    public static final C77025j f312832a = new C77025j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<List<TextLayoutResult>, Boolean>>> GetTextLayoutResult;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> OnClick;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> OnLongClick;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function2<Float, Float, Boolean>>> ScrollBy;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Function2<C21061g, Continuation<? super C21061g>, Object>> ScrollByOffset;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<Integer, Boolean>>> ScrollToIndex;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<C81400d, Boolean>>> OnAutofillText;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<Float, Boolean>>> SetProgress;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function3<Integer, Integer, Boolean, Boolean>>> SetSelection;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<C81400d, Boolean>>> SetText;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<C81400d, Boolean>>> SetTextSubstitution;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<Boolean, Boolean>>> ShowTextSubstitution;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> ClearTextSubstitution;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function1<C81400d, Boolean>>> InsertTextAtCursor;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> OnImeAction;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> PerformImeAction;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> CopyText;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> CutText;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> PasteText;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> Expand;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> Collapse;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> Dismiss;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> RequestFocus;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<List<CustomAccessibilityAction>> CustomActions;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<AccessibilityAction<Function0<Boolean>>> PageUp;

    static {
        C77034s c77034s = C77034s.f312930d;
        GetTextLayoutResult = C77035t.m241627b("GetTextLayoutResult", c77034s);
        OnClick = C77035t.m241627b("OnClick", c77034s);
        OnLongClick = C77035t.m241627b("OnLongClick", c77034s);
        ScrollBy = C77035t.m241627b("ScrollBy", c77034s);
        ScrollByOffset = new C77037v<>("ScrollByOffset", null, 2, null);
        ScrollToIndex = C77035t.m241627b("ScrollToIndex", c77034s);
        OnAutofillText = C77035t.m241627b("OnAutofillText", c77034s);
        SetProgress = C77035t.m241627b("SetProgress", c77034s);
        SetSelection = C77035t.m241627b("SetSelection", c77034s);
        SetText = C77035t.m241627b("SetText", c77034s);
        SetTextSubstitution = C77035t.m241627b("SetTextSubstitution", c77034s);
        ShowTextSubstitution = C77035t.m241627b("ShowTextSubstitution", c77034s);
        ClearTextSubstitution = C77035t.m241627b("ClearTextSubstitution", c77034s);
        InsertTextAtCursor = C77035t.m241627b("InsertTextAtCursor", c77034s);
        OnImeAction = C77035t.m241627b("PerformImeAction", c77034s);
        PerformImeAction = C77035t.m241627b("PerformImeAction", c77034s);
        CopyText = C77035t.m241627b("CopyText", c77034s);
        CutText = C77035t.m241627b("CutText", c77034s);
        PasteText = C77035t.m241627b("PasteText", c77034s);
        Expand = C77035t.m241627b("Expand", c77034s);
        Collapse = C77035t.m241627b("Collapse", c77034s);
        Dismiss = C77035t.m241627b("Dismiss", c77034s);
        RequestFocus = C77035t.m241627b("RequestFocus", c77034s);
        CustomActions = C77035t.m241625a("CustomActions");
        PageUp = C77035t.m241627b("PageUp", c77034s);
        PageLeft = C77035t.m241627b("PageLeft", c77034s);
        PageDown = C77035t.m241627b("PageDown", c77034s);
        PageRight = C77035t.m241627b("PageRight", c77034s);
        GetScrollViewportLength = C77035t.m241627b("GetScrollViewportLength", c77034s);
        f312831E = 8;
    }

    @NotNull
    /* renamed from: A */
    public final C77037v<AccessibilityAction<Function1<Boolean, Boolean>>> m241452A() {
        return ShowTextSubstitution;
    }

    @NotNull
    /* renamed from: a */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241453a() {
        return ClearTextSubstitution;
    }

    @NotNull
    /* renamed from: b */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241454b() {
        return Collapse;
    }

    @NotNull
    /* renamed from: c */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241455c() {
        return CopyText;
    }

    @NotNull
    /* renamed from: d */
    public final C77037v<List<CustomAccessibilityAction>> m241456d() {
        return CustomActions;
    }

    @NotNull
    /* renamed from: e */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241457e() {
        return CutText;
    }

    @NotNull
    /* renamed from: f */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241458f() {
        return Dismiss;
    }

    @NotNull
    /* renamed from: g */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241459g() {
        return Expand;
    }

    @NotNull
    /* renamed from: h */
    public final C77037v<AccessibilityAction<Function1<List<Float>, Boolean>>> m241460h() {
        return GetScrollViewportLength;
    }

    @NotNull
    /* renamed from: i */
    public final C77037v<AccessibilityAction<Function1<List<TextLayoutResult>, Boolean>>> m241461i() {
        return GetTextLayoutResult;
    }

    @NotNull
    /* renamed from: j */
    public final C77037v<AccessibilityAction<Function1<C81400d, Boolean>>> m241462j() {
        return InsertTextAtCursor;
    }

    @NotNull
    /* renamed from: k */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241463k() {
        return OnClick;
    }

    @NotNull
    /* renamed from: l */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241464l() {
        return OnImeAction;
    }

    @NotNull
    /* renamed from: m */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241465m() {
        return OnLongClick;
    }

    @NotNull
    /* renamed from: n */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241466n() {
        return PageDown;
    }

    @NotNull
    /* renamed from: o */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241467o() {
        return PageLeft;
    }

    @NotNull
    /* renamed from: p */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241468p() {
        return PageRight;
    }

    @NotNull
    /* renamed from: q */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241469q() {
        return PageUp;
    }

    @NotNull
    /* renamed from: r */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241470r() {
        return PasteText;
    }

    @NotNull
    /* renamed from: s */
    public final C77037v<AccessibilityAction<Function0<Boolean>>> m241471s() {
        return RequestFocus;
    }

    @NotNull
    /* renamed from: t */
    public final C77037v<AccessibilityAction<Function2<Float, Float, Boolean>>> m241472t() {
        return ScrollBy;
    }

    @NotNull
    /* renamed from: u */
    public final C77037v<Function2<C21061g, Continuation<? super C21061g>, Object>> m241473u() {
        return ScrollByOffset;
    }

    @NotNull
    /* renamed from: v */
    public final C77037v<AccessibilityAction<Function1<Integer, Boolean>>> m241474v() {
        return ScrollToIndex;
    }

    @NotNull
    /* renamed from: w */
    public final C77037v<AccessibilityAction<Function1<Float, Boolean>>> m241475w() {
        return SetProgress;
    }

    @NotNull
    /* renamed from: x */
    public final C77037v<AccessibilityAction<Function3<Integer, Integer, Boolean, Boolean>>> m241476x() {
        return SetSelection;
    }

    @NotNull
    /* renamed from: y */
    public final C77037v<AccessibilityAction<Function1<C81400d, Boolean>>> m241477y() {
        return SetText;
    }

    @NotNull
    /* renamed from: z */
    public final C77037v<AccessibilityAction<Function1<C81400d, Boolean>>> m241478z() {
        return SetTextSubstitution;
    }
}
