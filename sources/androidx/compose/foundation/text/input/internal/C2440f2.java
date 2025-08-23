package androidx.compose.foundation.text.input.internal;

import android.graphics.PointF;
import androidx.compose.foundation.text.C2649x0;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p166d2.C21161l;
import p166d2.InterfaceC21155i;
import p724x1.C81409h0;
import p724x1.C81414k;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.InterfaceC81417l0;
import p724x1.TextLayoutResult;

/* compiled from: HandwritingGesture.android.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a.\u0010\u0017\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a6\u0010\u001b\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a.\u0010\u001e\u001a\u00020\u0000*\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a6\u0010 \u001a\u00020\u0000*\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001b\u0010#\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$\u001a(\u0010(\u001a\u00020\u0005*\u00020\u00102\u0006\u0010%\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a&\u0010*\u001a\u00020\u0005*\u00020\u001d2\u0006\u0010%\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\u00020\u0006*\u00020,2\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010.\u001a:\u00102\u001a\u00020\u0000*\u0004\u0018\u00010/2\u0006\u0010\u0012\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a2\u00104\u001a\u00020\u0005*\u00020/2\u0006\u0010%\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a<\u00108\u001a\u00020\u0000*\u0004\u0018\u00010,2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a(\u0010;\u001a\u00020\u0005*\u00020/2\u0006\u0010:\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a#\u0010@\u001a\u00020>2\u0012\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020>0=\"\u00020>H\u0002¢\u0006\u0004\b@\u0010A\u001a\"\u0010D\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006F"}, m122960d2 = {"Lx1/t0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "m", "(JLjava/lang/CharSequence;)J", "", "", "A", "(I)Z", "C", "D", "B", "Landroid/graphics/PointF;", "Ld1/g;", "F", "(Landroid/graphics/PointF;)J", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "Ld1/i;", "rectInScreen", "Lx1/h0;", "granularity", "Lx1/l0;", "inclusionStrategy", "w", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Ld1/i;ILx1/l0;)J", "startRectInScreen", "endRectInScreen", "y", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Ld1/i;Ld1/i;ILx1/l0;)J", "Landroidx/compose/foundation/text/LegacyTextFieldState;", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/foundation/text/LegacyTextFieldState;Ld1/i;ILx1/l0;)J", "x", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Ld1/i;Ld1/i;ILx1/l0;)J", "offset", "E", "(Ljava/lang/CharSequence;I)J", "pointInScreen", "Landroidx/compose/ui/platform/c3;", "viewConfiguration", "r", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;JLandroidx/compose/ui/platform/c3;)I", "q", "(Landroidx/compose/foundation/text/LegacyTextFieldState;JLandroidx/compose/ui/platform/c3;)I", "Lx1/o0;", "z", "(Lx1/o0;I)Z", "Lx1/k;", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "u", "(Lx1/k;Ld1/i;Landroidx/compose/ui/layout/w;ILx1/l0;)J", "s", "(Lx1/k;JLandroidx/compose/ui/layout/w;Landroidx/compose/ui/platform/c3;)I", "startPointInScreen", "endPointerInScreen", "t", "(Lx1/o0;JJLandroidx/compose/ui/layout/w;Landroidx/compose/ui/platform/c3;)J", "localPoint", "p", "(Lx1/k;JLandroidx/compose/ui/platform/c3;)I", "", "Ld2/i;", "editCommands", "n", "([Ld2/i;)Ld2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "o", "(JJ)J", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.f2 */
/* loaded from: classes.dex */
public final class C2440f2 {

    /* compiled from: HandwritingGesture.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/f2$a", "Ld2/i;", "Ld2/l;", "buffer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/l;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f2$a */
    public static final class a implements InterfaceC21155i {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21155i[] f12623a;

        public a(InterfaceC21155i[] interfaceC21155iArr) {
            this.f12623a = interfaceC21155iArr;
        }

        @Override // p166d2.InterfaceC21155i
        /* renamed from: a */
        public void mo9339a(@NotNull C21161l buffer) {
            for (InterfaceC21155i interfaceC21155i : this.f12623a) {
                interfaceC21155i.mo9339a(buffer);
            }
        }
    }

    /* renamed from: A */
    public static final boolean m9307A(int i14) {
        int type = Character.getType(i14);
        return type == 14 || type == 13 || i14 == 10;
    }

    /* renamed from: B */
    public static final boolean m9308B(int i14) {
        int type = Character.getType(i14);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* renamed from: C */
    public static final boolean m9309C(int i14) {
        return Character.isWhitespace(i14) || i14 == 160;
    }

    /* renamed from: D */
    public static final boolean m9310D(int i14) {
        return m9309C(i14) && !m9307A(i14);
    }

    /* renamed from: E */
    public static final long m9311E(CharSequence charSequence, int i14) {
        int iCharCount = i14;
        while (iCharCount > 0) {
            int iM9559c = C2477n.m9559c(charSequence, iCharCount);
            if (!m9309C(iM9559c)) {
                break;
            }
            iCharCount -= Character.charCount(iM9559c);
        }
        while (i14 < charSequence.length()) {
            int iM9558b = C2477n.m9558b(charSequence, i14);
            if (!m9309C(iM9558b)) {
                break;
            }
            i14 += C2477n.m9557a(iM9558b);
        }
        return C81435u0.m257778b(iCharCount, i14);
    }

    /* renamed from: F */
    public static final long m9312F(PointF pointF) {
        return C21062h.m61909a(pointF.x, pointF.y);
    }

    /* renamed from: m */
    public static final long m9325m(long j14, CharSequence charSequence) {
        int iM257767n = C81433t0.m257767n(j14);
        int iM257762i = C81433t0.m257762i(j14);
        int iCodePointBefore = iM257767n > 0 ? Character.codePointBefore(charSequence, iM257767n) : 10;
        int iCodePointAt = iM257762i < charSequence.length() ? Character.codePointAt(charSequence, iM257762i) : 10;
        if (m9310D(iCodePointBefore) && (m9309C(iCodePointAt) || m9308B(iCodePointAt))) {
            do {
                iM257767n -= Character.charCount(iCodePointBefore);
                if (iM257767n == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iM257767n);
            } while (m9310D(iCodePointBefore));
            return C81435u0.m257778b(iM257767n, iM257762i);
        }
        if (!m9310D(iCodePointAt)) {
            return j14;
        }
        if (!m9309C(iCodePointBefore) && !m9308B(iCodePointBefore)) {
            return j14;
        }
        do {
            iM257762i += Character.charCount(iCodePointAt);
            if (iM257762i == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iM257762i);
        } while (m9310D(iCodePointAt));
        return C81435u0.m257778b(iM257767n, iM257762i);
    }

    /* renamed from: n */
    public static final InterfaceC21155i m9326n(InterfaceC21155i... interfaceC21155iArr) {
        return new a(interfaceC21155iArr);
    }

    /* renamed from: o */
    public static final long m9327o(long j14, long j15) {
        return C81435u0.m257778b(Math.min(C81433t0.m257767n(j14), C81433t0.m257767n(j14)), Math.max(C81433t0.m257762i(j15), C81433t0.m257762i(j15)));
    }

    /* renamed from: p */
    public static final int m9328p(C81414k c81414k, long j14, InterfaceC3450c3 interfaceC3450c3) {
        float fMo14962d = interfaceC3450c3 != null ? interfaceC3450c3.mo14962d() : 0.0f;
        int iM257641p = c81414k.m257641p(C21061g.m61897n(j14));
        if (C21061g.m61897n(j14) < c81414k.m257645t(iM257641p) - fMo14962d || C21061g.m61897n(j14) > c81414k.m257637l(iM257641p) + fMo14962d || C21061g.m61896m(j14) < (-fMo14962d) || C21061g.m61896m(j14) > c81414k.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + fMo14962d) {
            return -1;
        }
        return iM257641p;
    }

    /* renamed from: q */
    public static final int m9329q(LegacyTextFieldState legacyTextFieldState, long j14, InterfaceC3450c3 interfaceC3450c3) {
        TextLayoutResult value;
        C81414k multiParagraph;
        C2649x0 c2649x0M8825j = legacyTextFieldState.m8825j();
        if (c2649x0M8825j == null || (value = c2649x0M8825j.getValue()) == null || (multiParagraph = value.getMultiParagraph()) == null) {
            return -1;
        }
        return m9331s(multiParagraph, j14, legacyTextFieldState.m8824i(), interfaceC3450c3);
    }

    /* renamed from: r */
    public static final int m9330r(TextLayoutState textLayoutState, long j14, InterfaceC3450c3 interfaceC3450c3) {
        C81414k multiParagraph;
        TextLayoutResult textLayoutResultM9114f = textLayoutState.m9114f();
        if (textLayoutResultM9114f == null || (multiParagraph = textLayoutResultM9114f.getMultiParagraph()) == null) {
            return -1;
        }
        return m9331s(multiParagraph, j14, textLayoutState.m9117j(), interfaceC3450c3);
    }

    /* renamed from: s */
    public static final int m9331s(C81414k c81414k, long j14, InterfaceC3348w interfaceC3348w, InterfaceC3450c3 interfaceC3450c3) {
        long jMo14057r;
        int iM9328p;
        if (interfaceC3348w == null || (iM9328p = m9328p(c81414k, (jMo14057r = interfaceC3348w.mo14057r(j14)), interfaceC3450c3)) == -1) {
            return -1;
        }
        return c81414k.m257646u(C21061g.m61890g(jMo14057r, 0.0f, (c81414k.m257645t(iM9328p) + c81414k.m257637l(iM9328p)) / 2.0f, 1, null));
    }

    /* renamed from: t */
    public static final long m9332t(TextLayoutResult textLayoutResult, long j14, long j15, InterfaceC3348w interfaceC3348w, InterfaceC3450c3 interfaceC3450c3) {
        if (textLayoutResult == null || interfaceC3348w == null) {
            return C81433t0.INSTANCE.m257772a();
        }
        long jMo14057r = interfaceC3348w.mo14057r(j14);
        long jMo14057r2 = interfaceC3348w.mo14057r(j15);
        int iM9328p = m9328p(textLayoutResult.getMultiParagraph(), jMo14057r, interfaceC3450c3);
        int iM9328p2 = m9328p(textLayoutResult.getMultiParagraph(), jMo14057r2, interfaceC3450c3);
        if (iM9328p != -1) {
            if (iM9328p2 != -1) {
                iM9328p = Math.min(iM9328p, iM9328p2);
            }
            iM9328p2 = iM9328p;
        } else if (iM9328p2 == -1) {
            return C81433t0.INSTANCE.m257772a();
        }
        float fM257710v = (textLayoutResult.m257710v(iM9328p2) + textLayoutResult.m257702m(iM9328p2)) / 2;
        return textLayoutResult.getMultiParagraph().m257651z(new C21063i(Math.min(C21061g.m61896m(jMo14057r), C21061g.m61896m(jMo14057r2)), fM257710v - 0.1f, Math.max(C21061g.m61896m(jMo14057r), C21061g.m61896m(jMo14057r2)), fM257710v + 0.1f), C81409h0.INSTANCE.m257609a(), InterfaceC81417l0.INSTANCE.m257665g());
    }

    /* renamed from: u */
    public static final long m9333u(C81414k c81414k, C21063i c21063i, InterfaceC3348w interfaceC3348w, int i14, InterfaceC81417l0 interfaceC81417l0) {
        return (c81414k == null || interfaceC3348w == null) ? C81433t0.INSTANCE.m257772a() : c81414k.m257651z(c21063i.m61917B(interfaceC3348w.mo14057r(C21061g.INSTANCE.m61908c())), i14, interfaceC81417l0);
    }

    /* renamed from: v */
    public static final long m9334v(LegacyTextFieldState legacyTextFieldState, C21063i c21063i, int i14, InterfaceC81417l0 interfaceC81417l0) {
        TextLayoutResult value;
        C2649x0 c2649x0M8825j = legacyTextFieldState.m8825j();
        return m9333u((c2649x0M8825j == null || (value = c2649x0M8825j.getValue()) == null) ? null : value.getMultiParagraph(), c21063i, legacyTextFieldState.m8824i(), i14, interfaceC81417l0);
    }

    /* renamed from: w */
    public static final long m9335w(TextLayoutState textLayoutState, C21063i c21063i, int i14, InterfaceC81417l0 interfaceC81417l0) {
        TextLayoutResult textLayoutResultM9114f = textLayoutState.m9114f();
        return m9333u(textLayoutResultM9114f != null ? textLayoutResultM9114f.getMultiParagraph() : null, c21063i, textLayoutState.m9117j(), i14, interfaceC81417l0);
    }

    /* renamed from: x */
    public static final long m9336x(LegacyTextFieldState legacyTextFieldState, C21063i c21063i, C21063i c21063i2, int i14, InterfaceC81417l0 interfaceC81417l0) {
        long jM9334v = m9334v(legacyTextFieldState, c21063i, i14, interfaceC81417l0);
        if (C81433t0.m257761h(jM9334v)) {
            return C81433t0.INSTANCE.m257772a();
        }
        long jM9334v2 = m9334v(legacyTextFieldState, c21063i2, i14, interfaceC81417l0);
        return C81433t0.m257761h(jM9334v2) ? C81433t0.INSTANCE.m257772a() : m9327o(jM9334v, jM9334v2);
    }

    /* renamed from: y */
    public static final long m9337y(TextLayoutState textLayoutState, C21063i c21063i, C21063i c21063i2, int i14, InterfaceC81417l0 interfaceC81417l0) {
        long jM9335w = m9335w(textLayoutState, c21063i, i14, interfaceC81417l0);
        if (C81433t0.m257761h(jM9335w)) {
            return C81433t0.INSTANCE.m257772a();
        }
        long jM9335w2 = m9335w(textLayoutState, c21063i2, i14, interfaceC81417l0);
        return C81433t0.m257761h(jM9335w2) ? C81433t0.INSTANCE.m257772a() : m9327o(jM9335w, jM9335w2);
    }

    /* renamed from: z */
    public static final boolean m9338z(TextLayoutResult textLayoutResult, int i14) {
        int iM257705q = textLayoutResult.m257705q(i14);
        return (i14 == textLayoutResult.m257709u(iM257705q) || i14 == TextLayoutResult.m257686p(textLayoutResult, iM257705q, false, 2, null)) ? textLayoutResult.m257713y(i14) != textLayoutResult.m257692c(i14) : textLayoutResult.m257692c(i14) != textLayoutResult.m257692c(i14 - 1);
    }
}
