package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;

/* compiled from: SDUIInputField.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\t¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIInputField;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "leftIcon", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getLeftIcon", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", PillElement.JSON_PROPERTY_LABEL, "", "getLabel", "()Ljava/lang/String;", "placeholder", "getPlaceholder", "rightIcon", "getRightIcon", "errorMessage", "getErrorMessage", "instructions", "getInstructions", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUIInputField extends SDUIElement {
    String getErrorMessage();

    String getInstructions();

    String getLabel();

    SDUIIcon getLeftIcon();

    String getPlaceholder();

    SDUIIcon getRightIcon();
}
