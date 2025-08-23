package p164d0;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.C2458j0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p724x1.C81433t0;

/* compiled from: TextUndoOperation.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/text/input/TextFieldState;", "Ld0/d;", "op", "", "b", "(Landroidx/compose/foundation/text/input/TextFieldState;Ld0/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d0.e */
/* loaded from: classes.dex */
public final class C21030e {
    /* renamed from: a */
    public static final void m61635a(@NotNull TextFieldState textFieldState, @NotNull C21029d c21029d) {
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m9457q(c21029d.getIndex(), c21029d.getIndex() + c21029d.getPreText().length(), c21029d.getPostText());
        mainBuffer.m9461u(C81433t0.m257767n(c21029d.getPostSelection()), C81433t0.m257762i(c21029d.getPostSelection()));
        textFieldState.m9058t(textFieldState.m9050l(), new C5808d(textFieldState.getMainBuffer().toString(), textFieldState.getMainBuffer().m9453m(), textFieldState.getMainBuffer().m9447g(), null, 8, null), true);
    }

    /* renamed from: b */
    public static final void m61636b(@NotNull TextFieldState textFieldState, @NotNull C21029d c21029d) {
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m9457q(c21029d.getIndex(), c21029d.getIndex() + c21029d.getPostText().length(), c21029d.getPreText());
        mainBuffer.m9461u(C81433t0.m257767n(c21029d.getPreSelection()), C81433t0.m257762i(c21029d.getPreSelection()));
        textFieldState.m9058t(textFieldState.m9050l(), new C5808d(textFieldState.getMainBuffer().toString(), textFieldState.getMainBuffer().m9453m(), textFieldState.getMainBuffer().m9447g(), null, 8, null), true);
    }
}
