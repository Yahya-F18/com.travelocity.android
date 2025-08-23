package com.expedia.android.design.component.dialog;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogContent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "", ListElement.JSON_PROPERTY_ORIENTATION, "Lcom/expedia/android/design/component/dialog/DialogButtonOrientation;", OTUXParamsKeys.OT_UX_BUTTONS, "", "Lcom/expedia/android/design/component/dialog/DialogButton;", "<init>", "(Lcom/expedia/android/design/component/dialog/DialogButtonOrientation;Ljava/util/List;)V", "getOrientation", "()Lcom/expedia/android/design/component/dialog/DialogButtonOrientation;", "getButtons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DialogButtonStructure {

    @NotNull
    private final List<DialogButton> buttons;

    @NotNull
    private final DialogButtonOrientation orientation;

    public DialogButtonStructure(@NotNull DialogButtonOrientation orientation, @NotNull List<DialogButton> buttons) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        this.orientation = orientation;
        this.buttons = buttons;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DialogButtonStructure copy$default(DialogButtonStructure dialogButtonStructure, DialogButtonOrientation dialogButtonOrientation, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dialogButtonOrientation = dialogButtonStructure.orientation;
        }
        if ((i14 & 2) != 0) {
            list = dialogButtonStructure.buttons;
        }
        return dialogButtonStructure.copy(dialogButtonOrientation, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DialogButtonOrientation getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final List<DialogButton> component2() {
        return this.buttons;
    }

    @NotNull
    public final DialogButtonStructure copy(@NotNull DialogButtonOrientation orientation, @NotNull List<DialogButton> buttons) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        return new DialogButtonStructure(orientation, buttons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogButtonStructure)) {
            return false;
        }
        DialogButtonStructure dialogButtonStructure = (DialogButtonStructure) other;
        return this.orientation == dialogButtonStructure.orientation && Intrinsics.m123810e(this.buttons, dialogButtonStructure.buttons);
    }

    @NotNull
    public final List<DialogButton> getButtons() {
        return this.buttons;
    }

    @NotNull
    public final DialogButtonOrientation getOrientation() {
        return this.orientation;
    }

    public int hashCode() {
        return (this.orientation.hashCode() * 31) + this.buttons.hashCode();
    }

    @NotNull
    public String toString() {
        return "DialogButtonStructure(orientation=" + this.orientation + ", buttons=" + this.buttons + ")";
    }
}
