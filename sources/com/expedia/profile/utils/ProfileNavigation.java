package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNavigation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/utils/ProfileNavigation;", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "getElement", "()Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "action", "", "getAction", "()Ljava/lang/Integer;", "Lcom/expedia/profile/utils/ProfileBottomSheet;", "Lcom/expedia/profile/utils/ProfilePop;", "Lcom/expedia/profile/utils/ProfilePush;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ProfileNavigation {
    Integer getAction();

    @NotNull
    SDUIElement getElement();
}
