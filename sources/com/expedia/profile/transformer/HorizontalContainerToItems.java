package com.expedia.profile.transformer;

import com.expedia.android.design.component.typography.UDSTypographyViewModel;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t23.EGHorizontalContainerViewModel;

/* compiled from: HorizontalContainerToItems.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\r2\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/transformer/HorizontalContainerToItems;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "resolver", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "<init>", "(Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "", "Lj23/d;", "items", "Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "errorMessageViewModel", "Lt23/a;", "createEgHorizontalContainerViewModel", "(Ljava/util/List;Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;)Lt23/a;", "", "errorMessage", "createErrorViewModel", "(Ljava/lang/CharSequence;)Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HorizontalContainerToItems implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final ElementsToEGCItemsResolver resolver;

    public HorizontalContainerToItems(@NotNull ElementsToEGCItemsResolver resolver, @NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.resolver = resolver;
        this.fetchResources = fetchResources;
    }

    private final EGHorizontalContainerViewModel createEgHorizontalContainerViewModel(List<? extends AbstractC36062d<?>> items, UDSTypographyViewModel errorMessageViewModel) {
        return new EGHorizontalContainerViewModel(items, new SpaceDecoration(this.fetchResources.dimenPixelSize(C18515R.dimen.sizing__1x__half), 0, this.fetchResources.dimenPixelSize(C18515R.dimen.sizing__1x__half), 0, 0, 0, 0, 0, 170, null), true, errorMessageViewModel);
    }

    private final UDSTypographyViewModel createErrorViewModel(CharSequence errorMessage) {
        if (errorMessage != null) {
            return new UDSTypographyViewModel(new UDSTypographyAttrs(errorMessage, null, C18515R.style.TextTypographyParagraphType200, C18515R.color.accent__5, null, null, null, null, null, null, Integer.valueOf(C18515R.dimen.typography__paragraph__type_200__font_leading), null, null, null, false, false, 64498, null), null, 2, null);
        }
        return null;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.HorizontalContainer horizontalContainer = element instanceof SDUIProfileElement.HorizontalContainer ? (SDUIProfileElement.HorizontalContainer) element : null;
        if (horizontalContainer != null) {
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.HorizontalContainer(createEgHorizontalContainerViewModel(this.resolver.getItems(horizontalContainer.getElements()), createErrorViewModel(horizontalContainer.getErrorMessage()))));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
