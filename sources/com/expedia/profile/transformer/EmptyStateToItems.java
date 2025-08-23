package com.expedia.profile.transformer;

import b53.EnumC6044a;
import b53.SimpleTypographyViewModel;
import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EmptyStateToItems.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/profile/transformer/EmptyStateToItems;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/transformer/ButtonToEGCTransformer;", "buttonTransformer", "<init>", "(Lcom/expedia/profile/transformer/ButtonToEGCTransformer;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lb53/a;", "style", "Lj23/d$l1;", "createTypographyItem", "(Ljava/lang/CharSequence;Lb53/a;)Lj23/d$l1;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/transformer/ButtonToEGCTransformer;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EmptyStateToItems implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ButtonToEGCTransformer buttonTransformer;

    public EmptyStateToItems(@NotNull ButtonToEGCTransformer buttonTransformer) {
        Intrinsics.checkNotNullParameter(buttonTransformer, "buttonTransformer");
        this.buttonTransformer = buttonTransformer;
    }

    private final AbstractC36062d.Typography createTypographyItem(CharSequence text, EnumC6044a style) {
        return new AbstractC36062d.Typography(new SimpleTypographyViewModel(style, text, null, 4, null));
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIProfileEmptyState sDUIProfileEmptyState = element instanceof SDUIProfileElement.SDUIProfileEmptyState ? (SDUIProfileElement.SDUIProfileEmptyState) element : null;
        if (sDUIProfileEmptyState == null) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        String heading = sDUIProfileEmptyState.getHeading();
        SDUIButton button = sDUIProfileEmptyState.getButton();
        C41068k.m123544E(arrayList, C41063f.m123532s(heading != null ? createTypographyItem(heading, EnumC6044a.f31670e) : null, createTypographyItem(sDUIProfileEmptyState.getBody(), EnumC6044a.f31673h)));
        if (button != null) {
            C41068k.m123544E(arrayList, this.buttonTransformer.transform(button));
        }
        return arrayList;
    }
}
