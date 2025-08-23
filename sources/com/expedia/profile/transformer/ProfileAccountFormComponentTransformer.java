package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.ProfileAccountFormComponent;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.FormContent;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.util.KotlinStandardKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileAccountFormComponentTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/transformer/ProfileAccountFormComponentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "fragmentsToElementsResolver", "<init>", "(Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;)V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileAccountFormComponentTransformer implements GQLFragmentTransformer {
    public static final int $stable = 8;

    @NotNull
    private final FragmentsToElementsResolver fragmentsToElementsResolver;

    public ProfileAccountFormComponentTransformer(@NotNull FragmentsToElementsResolver fragmentsToElementsResolver) {
        Intrinsics.checkNotNullParameter(fragmentsToElementsResolver, "fragmentsToElementsResolver");
        this.fragmentsToElementsResolver = fragmentsToElementsResolver;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        InterfaceC46486m0 interfaceC46486m0;
        SDUIElement sDUIElementTransform;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ProfileAccountFormComponent profileAccountFormComponent = fragment instanceof ProfileAccountFormComponent ? (ProfileAccountFormComponent) fragment : null;
        if (profileAccountFormComponent == null || (interfaceC46486m0 = (InterfaceC46486m0) KotlinStandardKt.find(profileAccountFormComponent.getProfileFormBottomSheet(), profileAccountFormComponent.getProfileFormVerticalComponent(), profileAccountFormComponent.getProfilePopUIToRoot(), profileAccountFormComponent.getProfilePresentUI(), profileAccountFormComponent.getProfilePushUI())) == null || (sDUIElementTransform = this.fragmentsToElementsResolver.transform(interfaceC46486m0)) == null) {
            return null;
        }
        return new SDUIProfileElement.FormContentContainer((FormContent) sDUIElementTransform);
    }
}
