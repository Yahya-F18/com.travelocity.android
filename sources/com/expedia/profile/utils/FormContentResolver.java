package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.FormContent;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.profile.fragment.NavigationFlowProvider;
import com.expedia.profile.personalinfo.EGCItemsFlowProvider;
import com.expedia.profile.transformer.ElementsToEGCItemsResolver;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import du3.C23268a;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormContentResolver.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020#H\u0082@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020&H\u0082@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)H\u0082@¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, m122960d2 = {"Lcom/expedia/profile/utils/FormContentResolver;", "", "elementsResolver", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "flowProvider", "Lcom/expedia/profile/personalinfo/EGCItemsFlowProvider;", "sdUiDialogFlowProvider", "Lcom/expedia/profile/utils/SDUiDialogFlowProvider;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEvent", "Lcom/expedia/profile/utils/UnhandledFragmentSystemEvent;", "navigationFlowProvider", "Lcom/expedia/profile/fragment/NavigationFlowProvider;", "pushAction", "", "bottomSheetAction", "<init>", "(Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;Lcom/expedia/profile/personalinfo/EGCItemsFlowProvider;Lcom/expedia/profile/utils/SDUiDialogFlowProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/profile/utils/UnhandledFragmentSystemEvent;Lcom/expedia/profile/fragment/NavigationFlowProvider;II)V", "resolve", "", "formContentContainer", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$FormContentContainer;", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$FormContentContainer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "content", "Lcom/expedia/bookings/data/sdui/profile/FormContent;", "(Lcom/expedia/bookings/data/sdui/profile/FormContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchPop", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$PopNav;", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$PopNav;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitElement", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchBottomSheet", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$BottomSheet;", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$BottomSheet;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchPush", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$PushNav;", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$PushNav;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchPresent", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$PresentNav;", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$PresentNav;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchDialog", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FormContentResolver {
    public static final int $stable = 8;
    private final int bottomSheetAction;

    @NotNull
    private final ElementsToEGCItemsResolver elementsResolver;

    @NotNull
    private final EGCItemsFlowProvider flowProvider;

    @NotNull
    private final NavigationFlowProvider navigationFlowProvider;
    private final int pushAction;

    @NotNull
    private final SDUiDialogFlowProvider sdUiDialogFlowProvider;

    @NotNull
    private final UnhandledFragmentSystemEvent systemEvent;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public FormContentResolver(@NotNull ElementsToEGCItemsResolver elementsResolver, @NotNull EGCItemsFlowProvider flowProvider, @NotNull SDUiDialogFlowProvider sdUiDialogFlowProvider, @NotNull SystemEventLogger systemEventLogger, @NotNull UnhandledFragmentSystemEvent systemEvent, @NotNull NavigationFlowProvider navigationFlowProvider, int i14, int i15) {
        Intrinsics.checkNotNullParameter(elementsResolver, "elementsResolver");
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        Intrinsics.checkNotNullParameter(sdUiDialogFlowProvider, "sdUiDialogFlowProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(systemEvent, "systemEvent");
        Intrinsics.checkNotNullParameter(navigationFlowProvider, "navigationFlowProvider");
        this.elementsResolver = elementsResolver;
        this.flowProvider = flowProvider;
        this.sdUiDialogFlowProvider = sdUiDialogFlowProvider;
        this.systemEventLogger = systemEventLogger;
        this.systemEvent = systemEvent;
        this.navigationFlowProvider = navigationFlowProvider;
        this.pushAction = i14;
        this.bottomSheetAction = i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitElement(SDUIElement sDUIElement, Continuation<? super Unit> continuation) {
        List<AbstractC36062d<?>> items = this.elementsResolver.getItems(sDUIElement);
        if (!items.isEmpty()) {
            Object objEmit = this.flowProvider.getFlow().emit(items, continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        UnhandledFragmentSystemEvent unhandledFragmentSystemEvent = this.systemEvent;
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, unhandledFragmentSystemEvent, C41076s.m123584f(TuplesKt.m122991a(unhandledFragmentSystemEvent.getPageName(), "FAILED")), null, 4, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchBottomSheet(SDUIProfileElement.BottomSheet bottomSheet, Continuation<? super Unit> continuation) {
        Object objEmit = this.navigationFlowProvider.getFlow().emit(new ProfileBottomSheet(new SDUIProfileElement.VerticalComponent(bottomSheet.getElements(), bottomSheet.getImpression(), null, 4, null), this.bottomSheetAction), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchDialog(SDUIElement sDUIElement, Continuation<? super Unit> continuation) {
        Object objEmit = this.sdUiDialogFlowProvider.getFlow().emit(sDUIElement, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchPop(SDUIProfileElement.PopNav popNav, Continuation<? super Unit> continuation) {
        Object objEmit = this.navigationFlowProvider.getFlow().emit(new ProfilePop(popNav.getElement(), null, 2, null), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchPresent(SDUIProfileElement.PresentNav presentNav, Continuation<? super Unit> continuation) {
        Object objResolve = resolve(presentNav.getElement(), continuation);
        return objResolve == C23268a.m68194g() ? objResolve : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchPush(SDUIProfileElement.PushNav pushNav, Continuation<? super Unit> continuation) {
        Object objEmit = this.navigationFlowProvider.getFlow().emit(new ProfilePush(pushNav.getElement(), this.pushAction), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    public final Object resolve(@NotNull SDUIProfileElement.FormContentContainer formContentContainer, @NotNull Continuation<? super Unit> continuation) {
        Object objResolve = resolve(formContentContainer.getContent(), continuation);
        return objResolve == C23268a.m68194g() ? objResolve : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolve(FormContent formContent, Continuation<? super Unit> continuation) {
        if (formContent instanceof SDUIProfileElement.PopNav) {
            Object objLaunchPop = launchPop((SDUIProfileElement.PopNav) formContent, continuation);
            return objLaunchPop == C23268a.m68194g() ? objLaunchPop : Unit.f159932a;
        }
        if (formContent instanceof SDUIProfileElement.BottomSheet) {
            Object objLaunchBottomSheet = launchBottomSheet((SDUIProfileElement.BottomSheet) formContent, continuation);
            return objLaunchBottomSheet == C23268a.m68194g() ? objLaunchBottomSheet : Unit.f159932a;
        }
        if (formContent instanceof SDUIProfileElement.PushNav) {
            Object objLaunchPush = launchPush((SDUIProfileElement.PushNav) formContent, continuation);
            return objLaunchPush == C23268a.m68194g() ? objLaunchPush : Unit.f159932a;
        }
        if (formContent instanceof SDUIProfileElement.PresentNav) {
            Object objLaunchPresent = launchPresent((SDUIProfileElement.PresentNav) formContent, continuation);
            return objLaunchPresent == C23268a.m68194g() ? objLaunchPresent : Unit.f159932a;
        }
        if (formContent instanceof SDUIProfileElement.VerticalComponent) {
            Object objEmitElement = emitElement(formContent, continuation);
            return objEmitElement == C23268a.m68194g() ? objEmitElement : Unit.f159932a;
        }
        if (!(formContent instanceof SDUIProfileElement.DialogComponent)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objLaunchDialog = launchDialog(formContent, continuation);
        return objLaunchDialog == C23268a.m68194g() ? objLaunchDialog : Unit.f159932a;
    }
}
