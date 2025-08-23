package com.expedia.profile.personalinfo;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.profile.transformer.ElementsToEGCItemsResolver;
import com.expedia.profile.utils.FormContentResolver;
import com.expedia.profile.utils.UnhandledFragmentSystemEvent;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import du3.C23268a;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIElementConsumerImpl.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/SDUIElementConsumerImpl;", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "elementsResolver", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "flowProvider", "Lcom/expedia/profile/personalinfo/EGCItemsFlowProvider;", "formContentResolver", "Lcom/expedia/profile/utils/FormContentResolver;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEvent", "Lcom/expedia/profile/utils/UnhandledFragmentSystemEvent;", "<init>", "(Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;Lcom/expedia/profile/personalinfo/EGCItemsFlowProvider;Lcom/expedia/profile/utils/FormContentResolver;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/profile/utils/UnhandledFragmentSystemEvent;)V", "handle", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitElement", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SDUIElementConsumerImpl implements SDUIElementConsumer {
    public static final int $stable = 8;

    @NotNull
    private final ElementsToEGCItemsResolver elementsResolver;

    @NotNull
    private final EGCItemsFlowProvider flowProvider;

    @NotNull
    private final FormContentResolver formContentResolver;

    @NotNull
    private final UnhandledFragmentSystemEvent systemEvent;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public SDUIElementConsumerImpl(@NotNull ElementsToEGCItemsResolver elementsResolver, @NotNull EGCItemsFlowProvider flowProvider, @NotNull FormContentResolver formContentResolver, @NotNull SystemEventLogger systemEventLogger, @NotNull UnhandledFragmentSystemEvent systemEvent) {
        Intrinsics.checkNotNullParameter(elementsResolver, "elementsResolver");
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        Intrinsics.checkNotNullParameter(formContentResolver, "formContentResolver");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(systemEvent, "systemEvent");
        this.elementsResolver = elementsResolver;
        this.flowProvider = flowProvider;
        this.formContentResolver = formContentResolver;
        this.systemEventLogger = systemEventLogger;
        this.systemEvent = systemEvent;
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

    @Override // com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer
    public Object handle(@NotNull SDUIElement sDUIElement, @NotNull Continuation<? super Unit> continuation) {
        if (sDUIElement instanceof SDUIProfileElement.FormContentContainer) {
            Object objResolve = this.formContentResolver.resolve((SDUIProfileElement.FormContentContainer) sDUIElement, continuation);
            return objResolve == C23268a.m68194g() ? objResolve : Unit.f159932a;
        }
        Object objEmitElement = emitElement(sDUIElement, continuation);
        return objEmitElement == C23268a.m68194g() ? objEmitElement : Unit.f159932a;
    }
}
