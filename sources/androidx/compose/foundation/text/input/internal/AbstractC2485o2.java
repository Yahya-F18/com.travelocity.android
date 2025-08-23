package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.C2625q0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.p019ui.platform.InterfaceC3464f2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21162l0;
import xv3.InterfaceC84046b2;

/* compiled from: LegacyPlatformTextInputServiceAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b \u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u0003R(\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00048\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/o2;", "Ld2/l0;", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/o2$a;", "node", "", "j", "(Landroidx/compose/foundation/text/input/internal/o2$a;)V", "l", "h", "e", "k", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/o2$a;", "i", "()Landroidx/compose/foundation/text/input/internal/o2$a;", "textInputModifierNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.o2 */
/* loaded from: classes.dex */
public abstract class AbstractC2485o2 implements InterfaceC21162l0 {

    /* renamed from: a, reason: from kotlin metadata */
    public a textInputModifierNode;

    /* compiled from: LegacyPlatformTextInputServiceAdapter.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J:\u0010\t\u001a\u0004\u0018\u00010\b2'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0002\b\u0006H&¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/o2$a;", "", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/f2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lxv3/b2;", "f1", "(Lkotlin/jvm/functions/Function2;)Lxv3/b2;", "Landroidx/compose/ui/platform/p2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/p2;", "softwareKeyboardController", "Landroidx/compose/ui/layout/w;", "r", "()Landroidx/compose/ui/layout/w;", "layoutCoordinates", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "y0", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/q0;", "l0", "()Landroidx/compose/foundation/text/selection/q0;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.o2$a */
    public interface a {
        /* renamed from: f1 */
        InterfaceC84046b2 mo9526f1(@NotNull Function2<? super InterfaceC3464f2, ? super Continuation<?>, ? extends Object> block);

        InterfaceC3514p2 getSoftwareKeyboardController();

        @NotNull
        InterfaceC3450c3 getViewConfiguration();

        /* renamed from: l0 */
        C2625q0 mo9527l0();

        /* renamed from: r */
        InterfaceC3348w mo9528r();

        /* renamed from: y0 */
        LegacyTextFieldState mo9529y0();
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: e */
    public final void mo9570e() {
        InterfaceC3514p2 softwareKeyboardController;
        a aVar = this.textInputModifierNode;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.mo14995b();
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: h */
    public final void mo9571h() {
        InterfaceC3514p2 softwareKeyboardController;
        a aVar = this.textInputModifierNode;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.mo14994a();
    }

    /* renamed from: i, reason: from getter */
    public final a getTextInputModifierNode() {
        return this.textInputModifierNode;
    }

    /* renamed from: j */
    public final void m9573j(@NotNull a node) {
        if (this.textInputModifierNode != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null");
        }
        this.textInputModifierNode = node;
    }

    /* renamed from: k */
    public abstract void mo9176k();

    /* renamed from: l */
    public final void m9574l(@NotNull a node) {
        if (this.textInputModifierNode == node) {
            this.textInputModifierNode = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + node + " but was " + this.textInputModifierNode).toString());
    }
}
