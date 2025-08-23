package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.Heading;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SectionHeading;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.profile.utils.HeadingHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: HeadingTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/transformer/HeadingTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/profile/utils/HeadingHelper;", "headingHelper", "<init>", "(Lcom/expedia/profile/utils/HeadingHelper;)V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/profile/utils/HeadingHelper;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HeadingTransformer implements GQLFragmentTransformer {
    public static final int $stable = 0;

    @NotNull
    private final HeadingHelper headingHelper;

    public HeadingTransformer(@NotNull HeadingHelper headingHelper) {
        Intrinsics.checkNotNullParameter(headingHelper, "headingHelper");
        this.headingHelper = headingHelper;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Heading heading = fragment instanceof Heading ? (Heading) fragment : null;
        if (heading != null) {
            return new SectionHeading(this.headingHelper.transformGQLtoSDUI(heading.getHeadingType()), heading.getText());
        }
        return null;
    }
}
