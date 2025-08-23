package com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton;

import android.graphics.drawable.Drawable;
import com.expedia.android.design.component.typography.UDSTypographyViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RightChevronButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0010\u001a\u00020\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderoverview/rightchevronbutton/RightChevronButtonViewModel;", "", "titleViewModel", "Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "getTitleViewModel", "()Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", TextNodeElement.JSON_PROPERTY_TEXT, "", "getText", "()Ljava/lang/String;", IconElement.JSON_PROPERTY_ICON, "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "contentDescription", "getContentDescription", "handleClickAction", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface RightChevronButtonViewModel {
    @NotNull
    String getContentDescription();

    Drawable getIcon();

    String getText();

    @NotNull
    UDSTypographyViewModel getTitleViewModel();

    void handleClickAction();
}
