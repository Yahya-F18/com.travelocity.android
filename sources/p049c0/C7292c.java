package p049c0;

import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.foundation.text.input.internal.C2476m3;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.C2609i0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42769r;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: TextFieldMagnifier.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "selectionState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Ll2/r;", "magnifierSize", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;J)J", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c0.c */
/* loaded from: classes.dex */
public final class C7292c {

    /* compiled from: TextFieldMagnifier.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c0.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37862a;

        static {
            int[] iArr = new int[EnumC2569k.values().length];
            try {
                iArr[EnumC2569k.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2569k.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2569k.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37862a = iArr;
        }
    }

    /* renamed from: a */
    public static final long m30710a(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextFieldSelectionState textFieldSelectionState, @NotNull TextLayoutState textLayoutState, long j14) {
        int iM257767n;
        long jM9688X = textFieldSelectionState.m9688X();
        if (C21062h.m61912d(jM9688X) || transformedTextFieldState.m9143l().length() == 0) {
            return C21061g.INSTANCE.m61907b();
        }
        long selection = transformedTextFieldState.m9143l().getSelection();
        EnumC2569k enumC2569kM9686V = textFieldSelectionState.m9686V();
        int i14 = enumC2569kM9686V == null ? -1 : a.f37862a[enumC2569kM9686V.ordinal()];
        if (i14 == -1) {
            return C21061g.INSTANCE.m61907b();
        }
        if (i14 == 1 || i14 == 2) {
            iM257767n = C81433t0.m257767n(selection);
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iM257767n = C81433t0.m257762i(selection);
        }
        TextLayoutResult textLayoutResultM9114f = textLayoutState.m9114f();
        if (textLayoutResultM9114f == null) {
            return C21061g.INSTANCE.m61907b();
        }
        float fM61896m = C21061g.m61896m(jM9688X);
        int iM257705q = textLayoutResultM9114f.m257705q(iM257767n);
        float fM257707s = textLayoutResultM9114f.m257707s(iM257705q);
        float fM257708t = textLayoutResultM9114f.m257708t(iM257705q);
        float fM123978p = C41123b.m123978p(fM61896m, Math.min(fM257707s, fM257708t), Math.max(fM257707s, fM257708t));
        if (!C42769r.m134844e(j14, C42769r.INSTANCE.m134850a()) && Math.abs(fM61896m - fM123978p) > C42769r.m134846g(j14) / 2) {
            return C21061g.INSTANCE.m61907b();
        }
        float fM257710v = textLayoutResultM9114f.m257710v(iM257705q);
        long jM61909a = C21062h.m61909a(fM123978p, ((textLayoutResultM9114f.m257702m(iM257705q) - fM257710v) / 2) + fM257710v);
        InterfaceC3348w interfaceC3348wM9117j = textLayoutState.m9117j();
        if (interfaceC3348wM9117j != null) {
            if (!interfaceC3348wM9117j.isAttached()) {
                interfaceC3348wM9117j = null;
            }
            if (interfaceC3348wM9117j != null) {
                jM61909a = C2476m3.m9553a(jM61909a, C2609i0.m10135i(interfaceC3348wM9117j));
            }
        }
        return C2476m3.m9555c(textLayoutState, jM61909a);
    }
}
