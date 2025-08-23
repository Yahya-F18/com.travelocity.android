package com.expedia.profile.transformer;

import android.view.View;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.profile.p138vm.ProfileButtonViewModel;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventHandler;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q23.EnumC61882d;

/* compiled from: ButtonToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/transformer/ButtonToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "<init>", "(Lcom/expedia/profile/personalinfo/EventHandler;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "button", "Lcom/expedia/profile/vm/ProfileButtonViewModel;", "provideViewModel", "(Lcom/expedia/bookings/data/sdui/element/SDUIButton;)Lcom/expedia/profile/vm/ProfileButtonViewModel;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/personalinfo/EventHandler;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ButtonToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final EventHandler eventHandler;

    /* compiled from: ButtonToEGCTransformer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUIButtonType.values().length];
            try {
                iArr[SDUIButtonType.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUIButtonType.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SDUIButtonType.TERTIARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SDUIButtonType.OVERLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ButtonToEGCTransformer(@NotNull EventHandler eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.eventHandler = eventHandler;
    }

    private final ProfileButtonViewModel provideViewModel(final SDUIButton button) {
        String primaryText = button.getPrimaryText();
        if (primaryText == null) {
            primaryText = "";
        }
        return new ProfileButtonViewModel(primaryText, null, !button.getDisabled(), EnumC61882d.f246060d, null, button.getContentDescription(), 0, new View.OnClickListener() { // from class: com.expedia.profile.transformer.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonToEGCTransformer.provideViewModel$lambda$1(button, this, view);
            }
        }, 64, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void provideViewModel$lambda$1(SDUIButton sDUIButton, ButtonToEGCTransformer buttonToEGCTransformer, View view) {
        SDUIAction action = sDUIButton.getAction();
        if (action != null) {
            buttonToEGCTransformer.eventHandler.takeEvent(new Event.SDUIEvent(action));
        }
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Object primaryButton;
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIButton sDUIButton = element instanceof SDUIButton ? (SDUIButton) element : null;
        if (sDUIButton != null) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[sDUIButton.getType().ordinal()];
            if (i14 == 1) {
                primaryButton = new AbstractC36062d.PrimaryButton(provideViewModel(sDUIButton));
            } else if (i14 == 2) {
                primaryButton = new AbstractC36062d.SecondaryButton(provideViewModel(sDUIButton));
            } else if (i14 == 3) {
                primaryButton = new AbstractC36062d.TertiaryButton(provideViewModel(sDUIButton));
            } else {
                if (i14 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                primaryButton = new AbstractC36062d.OverlayButton(provideViewModel(sDUIButton));
            }
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(primaryButton);
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
