package com.expedia.bookings.data.sdui.search.factory;

import com.expedia.bookings.data.sdui.search.SDUISearchFormElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import ge.EgdsElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p240ff.EgdsInputField;
import p289hf.EgdsSearchFormElement;

/* compiled from: SDUISearchFormElementFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormElementFactoryImpl;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormElementFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactory;", "inputFieldFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactory;)V", "Lhf/l;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "createSearchFormElement", "(Lhf/l;)Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUISearchFormElementFactoryImpl implements SDUISearchFormElementFactory {

    @NotNull
    private final SDUISearchFormInputFieldFactory inputFieldFactory;

    public SDUISearchFormElementFactoryImpl(@NotNull SDUISearchFormInputFieldFactory inputFieldFactory) {
        Intrinsics.checkNotNullParameter(inputFieldFactory, "inputFieldFactory");
        this.inputFieldFactory = inputFieldFactory;
    }

    @Override // com.expedia.bookings.data.sdui.search.factory.SDUISearchFormElementFactory
    public SDUISearchFormElement createSearchFormElement(@NotNull EgdsSearchFormElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        EgdsElement egdsElement = element.getEgdsElement();
        String egdsElementId = egdsElement != null ? egdsElement.getEgdsElementId() : null;
        EgdsInputField egdsInputField = element.getEgdsInputField();
        if (egdsInputField == null) {
            return null;
        }
        SDUISearchFormInputFieldFactory sDUISearchFormInputFieldFactory = this.inputFieldFactory;
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        return sDUISearchFormInputFieldFactory.createInputField(egdsElementId, egdsInputField, element.getEgdsSearchFormField());
    }
}
