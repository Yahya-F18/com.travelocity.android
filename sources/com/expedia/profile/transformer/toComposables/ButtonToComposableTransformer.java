package com.expedia.profile.transformer.toComposables;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.element.ButtonSize;
import com.expedia.bookings.data.sdui.element.ButtonWidth;
import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.bookings.data.sdui.element.SDUIButtonAttributes;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventHandler;
import com.expedia.profile.transformer.SDUIToComposableTransformer;
import com.expedia.profile.transformer.toComposables.ButtonToComposableTransformer;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ButtonToComposableTransformer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0018²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/profile/transformer/toComposables/ButtonToComposableTransformer;", "Lcom/expedia/profile/transformer/SDUIToComposableTransformer;", "Lcom/expedia/profile/personalinfo/EventHandler;", "handler", "Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;", "loaderFlowProvider", "<init>", "(Lcom/expedia/profile/personalinfo/EventHandler;Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;)V", "Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "sduiType", "Lcom/expedia/bookings/data/sdui/element/ButtonSize;", "size", "Lxb3/k;", "getType", "(Lcom/expedia/bookings/data/sdui/SDUIButtonType;Lcom/expedia/bookings/data/sdui/element/ButtonSize;)Lxb3/k;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/profile/personalinfo/EventHandler;", "Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;", "", "isLoading", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ButtonToComposableTransformer implements SDUIToComposableTransformer {
    public static final int $stable = 0;

    @NotNull
    private final EventHandler handler;

    @NotNull
    private final ScreenLoaderFlowProvider loaderFlowProvider;

    /* compiled from: ButtonToComposableTransformer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ButtonSize.values().length];
            try {
                iArr[ButtonSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ButtonSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ButtonSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SDUIButtonType.values().length];
            try {
                iArr2[SDUIButtonType.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SDUIButtonType.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SDUIButtonType.TERTIARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SDUIButtonType.OVERLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ButtonToComposableTransformer(@NotNull EventHandler handler, @NotNull ScreenLoaderFlowProvider loaderFlowProvider) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(loaderFlowProvider, "loaderFlowProvider");
        this.handler = handler;
        this.loaderFlowProvider = loaderFlowProvider;
    }

    private static final boolean Transform$lambda$0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Transform$lambda$3$lambda$2(SDUIElement sDUIElement, ButtonToComposableTransformer buttonToComposableTransformer) {
        SDUIAction action = ((SDUIButton) sDUIElement).getAction();
        if (action != null) {
            buttonToComposableTransformer.handler.takeEvent(new Event.SDUIEvent(action));
        }
        return Unit.f159932a;
    }

    private final AbstractC82441k getType(SDUIButtonType sduiType, ButtonSize size) {
        EnumC82438h enumC82438h;
        int i14 = size == null ? -1 : WhenMappings.$EnumSwitchMapping$0[size.ordinal()];
        if (i14 == -1) {
            enumC82438h = EnumC82438h.f340253g;
        } else if (i14 == 1) {
            enumC82438h = EnumC82438h.f340252f;
        } else if (i14 == 2) {
            enumC82438h = EnumC82438h.f340253g;
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            enumC82438h = EnumC82438h.f340254h;
        }
        int i15 = WhenMappings.$EnumSwitchMapping$1[sduiType.ordinal()];
        if (i15 == 1) {
            return new AbstractC82441k.Primary(enumC82438h);
        }
        if (i15 == 2) {
            return new AbstractC82441k.Secondary(enumC82438h);
        }
        if (i15 == 3) {
            return new AbstractC82441k.Tertiary(enumC82438h, null, 2, null);
        }
        if (i15 == 4) {
            return new AbstractC82441k.Overlay(enumC82438h);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.expedia.profile.transformer.SDUIToComposableTransformer
    public void Transform(@NotNull final SDUIElement element, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(element, "element");
        interfaceC3048a.mo12271u(1034501071);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1034501071, i14, -1, "com.expedia.profile.transformer.toComposables.ButtonToComposableTransformer.Transform (ButtonToComposableTransformer.kt:26)");
        }
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.loaderFlowProvider.getFlow(), null, interfaceC3048a, 0, 1);
        SDUIButton sDUIButton = element instanceof SDUIButton ? (SDUIButton) element : null;
        if (sDUIButton != null) {
            SDUIButtonAttributes attributes = sDUIButton.getAttributes();
            boolean z14 = (attributes != null ? attributes.getWidth() : null) == ButtonWidth.FULL;
            AbstractC82441k type = getType(sDUIButton.getType(), attributes != null ? attributes.getSize() : null);
            String primaryText = sDUIButton.getPrimaryText();
            boolean z15 = (sDUIButton.getDisabled() || Transform$lambda$0(interfaceC53426d3M167615b)) ? false : true;
            Modifier modifierM7573h = Modifier.INSTANCE;
            if (z14) {
                modifierM7573h = C2043r1.m7573h(modifierM7573h, 0.0f, 1, null);
            }
            interfaceC3048a.mo12271u(334274699);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(element) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12203Q(this)) || (i14 & 48) == 32);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: y83.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ButtonToComposableTransformer.Transform$lambda$3$lambda$2(element, this);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45618g(type, (Function0) objMo12199O, modifierM7573h, null, primaryText, null, false, z15, false, null, interfaceC3048a, 0, 872);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
