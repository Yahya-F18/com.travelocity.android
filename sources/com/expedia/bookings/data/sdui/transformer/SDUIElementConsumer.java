package com.expedia.bookings.data.sdui.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIElementConsumer.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "", "handle", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUIElementConsumer {
    Object handle(@NotNull SDUIElement sDUIElement, @NotNull Continuation<? super Unit> continuation);
}
