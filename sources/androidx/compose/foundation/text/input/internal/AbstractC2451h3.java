package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.C2374d0;
import androidx.compose.foundation.text.C2566j;
import androidx.compose.foundation.text.C2582p;
import androidx.compose.foundation.text.C2585q0;
import androidx.compose.foundation.text.C2588s;
import androidx.compose.foundation.text.EnumC2580o;
import androidx.compose.foundation.text.InterfaceC2584q;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p049c0.C7293d;
import p164d0.EnumC21028c;
import p165d1.C21063i;
import p165d1.C21067m;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: TextFieldKeyEventHandler.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010JP\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/h3;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/ui/focus/m;", "focusManager", "Landroidx/compose/ui/platform/p2;", "keyboardController", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/m;Landroidx/compose/ui/platform/p2;)Z", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "editable", "singleLine", "Lkotlin/Function0;", "", "onSubmit", "b", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;ZZLkotlin/jvm/functions/Function0;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;)F", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "preparedSelectionState", "Landroidx/compose/foundation/text/j;", "Landroidx/compose/foundation/text/j;", "deadKeyCombiner", "Landroidx/compose/foundation/text/q;", "Landroidx/compose/foundation/text/q;", "keyMapping", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.h3 */
/* loaded from: classes.dex */
public abstract class AbstractC2451h3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TextFieldPreparedSelectionState preparedSelectionState = new TextFieldPreparedSelectionState();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2566j deadKeyCombiner = new C2566j();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2584q keyMapping = C2588s.m9909a();

    /* compiled from: TextFieldKeyEventHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.h3$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12737a;

        static {
            int[] iArr = new int[EnumC2580o.values().length];
            try {
                iArr[EnumC2580o.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2580o.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2580o.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2580o.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2580o.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC2580o.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC2580o.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC2580o.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC2580o.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC2580o.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC2580o.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC2580o.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC2580o.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC2580o.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC2580o.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC2580o.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC2580o.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC2580o.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC2580o.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC2580o.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC2580o.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC2580o.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC2580o.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC2580o.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC2580o.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC2580o.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumC2580o.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumC2580o.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumC2580o.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumC2580o.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumC2580o.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumC2580o.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumC2580o.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumC2580o.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumC2580o.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumC2580o.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[EnumC2580o.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[EnumC2580o.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[EnumC2580o.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[EnumC2580o.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[EnumC2580o.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[EnumC2580o.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[EnumC2580o.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[EnumC2580o.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[EnumC2580o.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[EnumC2580o.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[EnumC2580o.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[EnumC2580o.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f12737a = iArr;
        }
    }

    /* compiled from: TextFieldKeyEventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lc0/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc0/d;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.h3$b */
    public static final class b extends Lambda implements Function1<C7293d, Unit> {

        /* renamed from: d */
        public static final b f12738d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m9418a(@NotNull C7293d c7293d) {
            c7293d.m30722D();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C7293d c7293d) {
            m9418a(c7293d);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldKeyEventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lc0/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc0/d;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.h3$c */
    public static final class c extends Lambda implements Function1<C7293d, Unit> {

        /* renamed from: d */
        public static final c f12739d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m9419a(@NotNull C7293d c7293d) {
            c7293d.m30730L();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C7293d c7293d) {
            m9419a(c7293d);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public final float m9417a(TextLayoutState textLayoutState) {
        InterfaceC3348w interfaceC3348wM9117j = textLayoutState.m9117j();
        if (interfaceC3348wM9117j == null) {
            return Float.NaN;
        }
        C21063i c21063iM14154O = null;
        if (!interfaceC3348wM9117j.isAttached()) {
            interfaceC3348wM9117j = null;
        }
        if (interfaceC3348wM9117j == null) {
            return Float.NaN;
        }
        InterfaceC3348w interfaceC3348wM9113e = textLayoutState.m9113e();
        if (interfaceC3348wM9113e != null) {
            if (!interfaceC3348wM9113e.isAttached()) {
                interfaceC3348wM9113e = null;
            }
            if (interfaceC3348wM9113e != null) {
                c21063iM14154O = InterfaceC3348w.m14154O(interfaceC3348wM9113e, interfaceC3348wM9117j, false, 2, null);
            }
        }
        if (c21063iM14154O != null) {
            return C21067m.m61966g(c21063iM14154O.m61932q());
        }
        return Float.NaN;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public boolean mo9207b(@NotNull KeyEvent event, @NotNull TransformedTextFieldState textFieldState, @NotNull TextLayoutState textLayoutState, @NotNull TextFieldSelectionState textFieldSelectionState, boolean editable, boolean singleLine, @NotNull Function0<Unit> onSubmit) {
        C81433t0 c81433t0M257755b;
        Integer numM9792a;
        boolean z14 = false;
        if (!C3254d.m13819e(C3255e.m13824b(event), C3254d.INSTANCE.m13820a())) {
            return false;
        }
        if (C2585q0.m9902a(event) && (numM9792a = this.deadKeyCombiner.m9792a(event)) != null) {
            String string = C2374d0.m8961a(new StringBuilder(2), numM9792a.intValue()).toString();
            if (!editable) {
                return false;
            }
            boolean z15 = !C2456i3.m9435c(event);
            TextFieldState textFieldState2 = textFieldState.textFieldState;
            TransformedTextFieldState.m9128b(textFieldState);
            EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
            textFieldState2.getMainBuffer().getChangeTracker().m9537e();
            C2458j0 mainBuffer = textFieldState2.getMainBuffer();
            mainBuffer.m9443c();
            C2453i0.m9420a(mainBuffer, string, 1);
            textFieldState2.m9043e(null, z15, enumC21028c);
            this.preparedSelectionState.m9629b();
            return true;
        }
        EnumC2580o enumC2580oMo9901a = this.keyMapping.mo9901a(event);
        if (enumC2580oMo9901a != null && (!enumC2580oMo9901a.getEditsText() || editable)) {
            C7293d c7293d = new C7293d(textFieldState, textLayoutState.m9114f(), C2456i3.m9435c(event), m9417a(textLayoutState), this.preparedSelectionState);
            switch (a.f12737a[enumC2580oMo9901a.ordinal()]) {
                case 1:
                    textFieldSelectionState.m9668E(false);
                    z14 = true;
                    break;
                case 2:
                    textFieldSelectionState.m9705o0();
                    z14 = true;
                    break;
                case 3:
                    textFieldSelectionState.m9673H();
                    z14 = true;
                    break;
                case 4:
                    c7293d.m30744f(b.f12738d);
                    z14 = true;
                    break;
                case 5:
                    c7293d.m30745g(c.f12739d);
                    z14 = true;
                    break;
                case 6:
                    c7293d.m30723E();
                    z14 = true;
                    break;
                case 7:
                    c7293d.m30731M();
                    z14 = true;
                    break;
                case 8:
                    c7293d.m30728J();
                    z14 = true;
                    break;
                case 9:
                    c7293d.m30725G();
                    z14 = true;
                    break;
                case 10:
                    c7293d.m30738T();
                    z14 = true;
                    break;
                case 11:
                    c7293d.m30720B();
                    z14 = true;
                    break;
                case 12:
                    c7293d.m30739U();
                    z14 = true;
                    break;
                case 13:
                    c7293d.m30721C();
                    z14 = true;
                    break;
                case 14:
                    c7293d.m30737S();
                    z14 = true;
                    break;
                case 15:
                    c7293d.m30734P();
                    z14 = true;
                    break;
                case 16:
                    c7293d.m30735Q();
                    z14 = true;
                    break;
                case 17:
                    c7293d.m30736R();
                    z14 = true;
                    break;
                case 18:
                    c7293d.m30733O();
                    z14 = true;
                    break;
                case 19:
                    c7293d.m30732N();
                    z14 = true;
                    break;
                case 20:
                    if (C81433t0.m257761h(c7293d.getSelection())) {
                        Integer numValueOf = Integer.valueOf(c7293d.m30755t());
                        if (numValueOf.intValue() == -1) {
                            numValueOf = null;
                        }
                        c81433t0M257755b = numValueOf != null ? C81433t0.m257755b(C81435u0.m257778b(numValueOf.intValue(), C81433t0.m257762i(c7293d.getSelection()))) : null;
                        if (c81433t0M257755b != null) {
                            TransformedTextFieldState.m9132w(c7293d.state, "", c81433t0M257755b.getPackedValue(), null, !c7293d.isFromSoftKeyboard, 4, null);
                        }
                    } else {
                        TransformedTextFieldState.m9132w(c7293d.state, "", c7293d.getSelection(), null, !c7293d.isFromSoftKeyboard, 4, null);
                    }
                    z14 = true;
                    break;
                case 21:
                    if (C81433t0.m257761h(c7293d.getSelection())) {
                        Integer numValueOf2 = Integer.valueOf(c7293d.m30752p());
                        if (numValueOf2.intValue() == -1) {
                            numValueOf2 = null;
                        }
                        c81433t0M257755b = numValueOf2 != null ? C81433t0.m257755b(C81435u0.m257778b(C81433t0.m257767n(c7293d.getSelection()), numValueOf2.intValue())) : null;
                        if (c81433t0M257755b != null) {
                            TransformedTextFieldState.m9132w(c7293d.state, "", c81433t0M257755b.getPackedValue(), null, !c7293d.isFromSoftKeyboard, 4, null);
                        }
                    } else {
                        TransformedTextFieldState.m9132w(c7293d.state, "", c7293d.getSelection(), null, !c7293d.isFromSoftKeyboard, 4, null);
                    }
                    z14 = true;
                    break;
                case 22:
                    if (C81433t0.m257761h(c7293d.getSelection())) {
                        TransformedTextFieldState.m9132w(c7293d.state, "", C81435u0.m257778b(c7293d.m30757w(), C81433t0.m257762i(c7293d.getSelection())), null, !c7293d.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m9132w(c7293d.state, "", c7293d.getSelection(), null, !c7293d.isFromSoftKeyboard, 4, null);
                    }
                    z14 = true;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    if (C81433t0.m257761h(c7293d.getSelection())) {
                        TransformedTextFieldState.m9132w(c7293d.state, "", C81435u0.m257778b(C81433t0.m257767n(c7293d.getSelection()), c7293d.m30753q()), null, !c7293d.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m9132w(c7293d.state, "", c7293d.getSelection(), null, !c7293d.isFromSoftKeyboard, 4, null);
                    }
                    z14 = true;
                    break;
                case 24:
                    if (C81433t0.m257761h(c7293d.getSelection())) {
                        TransformedTextFieldState.m9132w(c7293d.state, "", C81435u0.m257778b(c7293d.m30750m(), C81433t0.m257762i(c7293d.getSelection())), null, !c7293d.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m9132w(c7293d.state, "", c7293d.getSelection(), null, !c7293d.isFromSoftKeyboard, 4, null);
                    }
                    z14 = true;
                    break;
                case 25:
                    if (C81433t0.m257761h(c7293d.getSelection())) {
                        TransformedTextFieldState.m9132w(c7293d.state, "", C81435u0.m257778b(C81433t0.m257767n(c7293d.getSelection()), c7293d.m30748j()), null, !c7293d.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m9132w(c7293d.state, "", c7293d.getSelection(), null, !c7293d.isFromSoftKeyboard, 4, null);
                    }
                    z14 = true;
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    if (singleLine) {
                        onSubmit.invoke();
                    } else {
                        TextFieldState textFieldState3 = textFieldState.textFieldState;
                        TransformedTextFieldState.m9128b(textFieldState);
                        EnumC21028c enumC21028c2 = EnumC21028c.MergeIfPossible;
                        textFieldState3.getMainBuffer().getChangeTracker().m9537e();
                        C2458j0 mainBuffer2 = textFieldState3.getMainBuffer();
                        mainBuffer2.m9443c();
                        C2453i0.m9420a(mainBuffer2, "\n", 1);
                        textFieldState3.m9043e(null, true, enumC21028c2);
                    }
                    z14 = true;
                    break;
                case 27:
                    if (!singleLine) {
                        TextFieldState textFieldState4 = textFieldState.textFieldState;
                        TransformedTextFieldState.m9128b(textFieldState);
                        EnumC21028c enumC21028c3 = EnumC21028c.MergeIfPossible;
                        textFieldState4.getMainBuffer().getChangeTracker().m9537e();
                        C2458j0 mainBuffer3 = textFieldState4.getMainBuffer();
                        mainBuffer3.m9443c();
                        C2453i0.m9420a(mainBuffer3, "\t", 1);
                        textFieldState4.m9043e(null, true, enumC21028c3);
                        z14 = true;
                        break;
                    }
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    c7293d.m30740V();
                    z14 = true;
                    break;
                case 29:
                    c7293d.m30722D().m30741W();
                    z14 = true;
                    break;
                case 30:
                    c7293d.m30730L().m30741W();
                    z14 = true;
                    break;
                case 31:
                    c7293d.m30723E().m30741W();
                    z14 = true;
                    break;
                case 32:
                    c7293d.m30731M().m30741W();
                    z14 = true;
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    c7293d.m30728J().m30741W();
                    z14 = true;
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    c7293d.m30725G().m30741W();
                    z14 = true;
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    c7293d.m30737S().m30741W();
                    z14 = true;
                    break;
                case 36:
                    c7293d.m30734P().m30741W();
                    z14 = true;
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    c7293d.m30735Q().m30741W();
                    z14 = true;
                    break;
                case 38:
                    c7293d.m30736R().m30741W();
                    z14 = true;
                    break;
                case 39:
                    c7293d.m30738T().m30741W();
                    z14 = true;
                    break;
                case 40:
                    c7293d.m30720B().m30741W();
                    z14 = true;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    c7293d.m30739U().m30741W();
                    z14 = true;
                    break;
                case 42:
                    c7293d.m30721C().m30741W();
                    z14 = true;
                    break;
                case 43:
                    c7293d.m30733O().m30741W();
                    z14 = true;
                    break;
                case 44:
                    c7293d.m30732N().m30741W();
                    z14 = true;
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    c7293d.m30746h();
                    z14 = true;
                    break;
                case 46:
                    textFieldState.m9134B();
                    z14 = true;
                    break;
                case 47:
                    textFieldState.m9149r();
                    z14 = true;
                    break;
                case 48:
                    C2582p.m9897b();
                    z14 = true;
                    break;
                default:
                    z14 = true;
                    break;
            }
            if (!C81433t0.m257760g(c7293d.getSelection(), c7293d.getInitialValue().getSelection())) {
                textFieldState.m9154y(c7293d.getSelection());
            }
        }
        return z14;
    }

    /* renamed from: c */
    public boolean mo9208c(@NotNull KeyEvent event, @NotNull TransformedTextFieldState textFieldState, @NotNull TextFieldSelectionState textFieldSelectionState, @NotNull InterfaceC3127m focusManager, @NotNull InterfaceC3514p2 keyboardController) {
        if (C81433t0.m257761h(textFieldState.m9143l().getSelection()) || !C2582p.m9896a(event)) {
            return false;
        }
        textFieldSelectionState.m9674I();
        return true;
    }
}
