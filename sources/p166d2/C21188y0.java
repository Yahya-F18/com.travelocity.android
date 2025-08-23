package p166d2;

import androidx.compose.p019ui.graphics.C3171f1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p724x1.TextLayoutResult;

/* compiled from: TextInputService.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010%\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\"\u0010$¨\u0006&"}, m122960d2 = {"Ld2/y0;", "", "Ld2/s0;", "textInputService", "Ld2/l0;", "platformTextInputService", "<init>", "(Ld2/s0;Ld2/l0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Ld1/i;", "rect", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld1/i;)Z", "Ld2/q0;", "textFieldValue", "Ld2/h0;", "offsetMapping", "Lx1/o0;", "textLayoutResult", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/f1;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "e", "(Ld2/q0;Ld2/h0;Lx1/o0;Lkotlin/jvm/functions/Function1;Ld1/i;Ld1/i;)Z", "oldValue", "newValue", "d", "(Ld2/q0;Ld2/q0;)Z", "Ld2/s0;", "b", "Ld2/l0;", "()Z", "isOpen", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d2.y0 */
/* loaded from: classes.dex */
public final class C21188y0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C21176s0 textInputService;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21162l0 platformTextInputService;

    public C21188y0(@NotNull C21176s0 c21176s0, @NotNull InterfaceC21162l0 interfaceC21162l0) {
        this.textInputService = c21176s0;
        this.platformTextInputService = interfaceC21162l0;
    }

    /* renamed from: a */
    public final void m62269a() {
        this.textInputService.m62179g(this);
    }

    /* renamed from: b */
    public final boolean m62270b() {
        return Intrinsics.m123810e(this.textInputService.m62173a(), this);
    }

    /* renamed from: c */
    public final boolean m62271c(@NotNull C21063i rect) {
        boolean zM62270b = m62270b();
        if (zM62270b) {
            this.platformTextInputService.mo9174f(rect);
        }
        return zM62270b;
    }

    /* renamed from: d */
    public final boolean m62272d(TextFieldValue oldValue, @NotNull TextFieldValue newValue) {
        boolean zM62270b = m62270b();
        if (zM62270b) {
            this.platformTextInputService.mo9172c(oldValue, newValue);
        }
        return zM62270b;
    }

    /* renamed from: e */
    public final boolean m62273e(@NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull Function1<? super C3171f1, Unit> textFieldToRootTransform, @NotNull C21063i innerTextFieldBounds, @NotNull C21063i decorationBoxBounds) {
        boolean zM62270b = m62270b();
        if (zM62270b) {
            this.platformTextInputService.mo9171b(textFieldValue, offsetMapping, textLayoutResult, textFieldToRootTransform, innerTextFieldBounds, decorationBoxBounds);
        }
        return zM62270b;
    }
}
