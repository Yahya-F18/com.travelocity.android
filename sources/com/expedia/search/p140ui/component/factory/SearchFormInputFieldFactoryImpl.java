package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.utils.IconResIdHolderFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import com.expedia.search.event.SearchFormActionHandler;
import com.expedia.search.p140ui.component.SearchFormFieldViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormInputFieldFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactoryImpl;", "Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactory;", "Lcom/expedia/search/event/SearchFormActionHandler;", "actionHandler", "Lcom/expedia/bookings/androidcommon/utils/IconResIdHolderFactory;", "iconResIdHolderFactory", "<init>", "(Lcom/expedia/search/event/SearchFormActionHandler;Lcom/expedia/bookings/androidcommon/utils/IconResIdHolderFactory;)V", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "inputField", "", "value", "", "isError", "Lj23/d$d0;", "createInputField", "(Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;Ljava/lang/CharSequence;Z)Lj23/d$d0;", "Lcom/expedia/search/event/SearchFormActionHandler;", "Lcom/expedia/bookings/androidcommon/utils/IconResIdHolderFactory;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchFormInputFieldFactoryImpl implements SearchFormInputFieldFactory {
    public static final int $stable = 8;

    @NotNull
    private final SearchFormActionHandler actionHandler;

    @NotNull
    private final IconResIdHolderFactory iconResIdHolderFactory;

    public SearchFormInputFieldFactoryImpl(@NotNull SearchFormActionHandler actionHandler, @NotNull IconResIdHolderFactory iconResIdHolderFactory) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(iconResIdHolderFactory, "iconResIdHolderFactory");
        this.actionHandler = actionHandler;
        this.iconResIdHolderFactory = iconResIdHolderFactory;
    }

    @Override // com.expedia.search.p140ui.component.factory.SearchFormInputFieldFactory
    @NotNull
    public AbstractC36062d.FormField createInputField(@NotNull SDUISearchFormInputField inputField, CharSequence value, boolean isError) {
        Intrinsics.checkNotNullParameter(inputField, "inputField");
        String id4 = inputField.getId();
        String label = inputField.getLabel();
        if (label == null) {
            label = "";
        }
        String str = label;
        SDUIIcon leftIcon = inputField.getLeftIcon();
        DrawableResource.ResIdHolder resIdHolderCreateDrawableResource = leftIcon != null ? this.iconResIdHolderFactory.createDrawableResource(leftIcon) : null;
        SDUIIcon rightIcon = inputField.getRightIcon();
        return new AbstractC36062d.FormField(new SearchFormFieldViewModel(id4, str, value, resIdHolderCreateDrawableResource, rightIcon != null ? this.iconResIdHolderFactory.createDrawableResource(rightIcon) : null, inputField.getErrorMessage(), isError, false, inputField.getAction(), this.actionHandler, null, 1024, null));
    }
}
