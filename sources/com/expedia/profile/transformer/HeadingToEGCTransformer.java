package com.expedia.profile.transformer;

import b53.EnumC6044a;
import b53.InterfaceC6057n;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SectionHeading;
import com.expedia.profile.utils.HeadingHelper;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HeadingToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/transformer/HeadingToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/HeadingHelper;", "headingHelper", "<init>", "(Lcom/expedia/profile/utils/HeadingHelper;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/HeadingHelper;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HeadingToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 0;

    @NotNull
    private final HeadingHelper headingHelper;

    public HeadingToEGCTransformer(@NotNull HeadingHelper headingHelper) {
        Intrinsics.checkNotNullParameter(headingHelper, "headingHelper");
        this.headingHelper = headingHelper;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        List<AbstractC36062d<?>> listM123518e;
        Intrinsics.checkNotNullParameter(element, "element");
        final SectionHeading sectionHeading = element instanceof SectionHeading ? (SectionHeading) element : null;
        return (sectionHeading == null || (listM123518e = C41062e.m123518e(new AbstractC36062d.Typography(new InterfaceC6057n(this, sectionHeading) { // from class: com.expedia.profile.transformer.HeadingToEGCTransformer$transform$1$1
            private final EnumC6044a baseStyle;
            private final String contentDescription;
            private final DrawableResource.ResIdHolder icon;
            private final Integer listPosition;
            private final CharSequence text;

            {
                this.baseStyle = this.headingHelper.getBaseStyle(sectionHeading.getStyle());
                this.text = sectionHeading.getValue();
            }

            @Override // b53.InterfaceC6057n
            public EnumC6044a getBaseStyle() {
                return this.baseStyle;
            }

            @Override // b53.InterfaceC6057n
            public String getContentDescription() {
                return this.contentDescription;
            }

            @Override // b53.InterfaceC6057n
            public DrawableResource.ResIdHolder getIcon() {
                return this.icon;
            }

            @Override // b53.InterfaceC6057n
            public Integer getListPosition() {
                return this.listPosition;
            }

            @Override // b53.InterfaceC6057n
            public CharSequence getText() {
                return this.text;
            }

            @Override // kotlin.InterfaceC7551p
            public String getTag() {
                return InterfaceC6057n.a.m26873a(this);
            }
        }))) == null) ? C41063f.m123527n() : listM123518e;
    }
}
