package lb3;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSInputView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.C46013a;
import p438n3.C53645j;
import sb3.AbstractC68184i;

/* compiled from: EGDSTextInputAccessibilityDelegate.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llb3/b;", "Lm3/a;", "Lcom/expediagroup/egds/components/core/views/EGDSInputView;", "textInput", "<init>", "(Lcom/expediagroup/egds/components/core/views/EGDSInputView;)V", "Landroid/view/View;", "host", "Ln3/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ln3/j;)V", "Landroid/view/accessibility/AccessibilityEvent;", "event", "onPopulateAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expediagroup/egds/components/core/views/EGDSInputView;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lb3.b */
/* loaded from: classes7.dex */
public final class C43393b extends C46013a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGDSInputView textInput;

    public C43393b(@NotNull EGDSInputView textInput) {
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        this.textInput = textInput;
    }

    @Override // p423m3.C46013a
    public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull C53645j info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        AbstractC68184i viewModel = this.textInput.getViewModel();
        CharSequence inputValue = this.textInput.getInputValue();
        boolean z14 = inputValue.length() > 0;
        String label = viewModel.getLabel();
        String placeholder = viewModel.getPlaceholder();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(label);
        if (placeholder != null && placeholder.length() != 0) {
            sb4.append(", " + placeholder);
        }
        String validationAccessibilityString = this.textInput.getValidationAccessibilityString();
        if (validationAccessibilityString.length() > 0) {
            sb4.append(", " + validationAccessibilityString);
        }
        CharSequence instructionsAccessibilityString = this.textInput.getInstructionsAccessibilityString();
        if (instructionsAccessibilityString != null && instructionsAccessibilityString.length() > 0) {
            sb4.append(", " + ((Object) instructionsAccessibilityString));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        boolean z15 = string.length() > 0;
        CharSequence errorMessage = viewModel.getErrorMessage();
        boolean zM213933b = viewModel.m213933b();
        if (z14) {
            info.m168155N0(inputValue);
        } else if (z15) {
            info.m168155N0(sb4);
        }
        if (z15) {
            info.m168210t0(sb4);
            info.m168149K0(!z14);
        }
        if (zM213933b) {
            info.m168202p0(errorMessage);
            info.m168195l0(true);
        }
    }

    @Override // p423m3.C46013a
    public void onPopulateAccessibilityEvent(@NotNull View host, @NotNull AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(host, event);
        String inputValue = this.textInput.getInputValue();
        if (inputValue.length() == 0) {
            inputValue = this.textInput.getViewModel().getLabel();
        }
        if (inputValue.length() > 0) {
            event.getText().add(inputValue);
        }
    }
}
