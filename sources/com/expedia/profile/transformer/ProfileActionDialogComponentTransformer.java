package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.ProfileActionDialogAPIComponent;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileActionDialogComponentTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/transformer/ProfileActionDialogComponentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/profile/transformer/ProfileButtonTransformer;", "buttonTransformer", "<init>", "(Lcom/expedia/profile/transformer/ProfileButtonTransformer;)V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/profile/transformer/ProfileButtonTransformer;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileActionDialogComponentTransformer implements GQLFragmentTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ProfileButtonTransformer buttonTransformer;

    public ProfileActionDialogComponentTransformer(@NotNull ProfileButtonTransformer buttonTransformer) {
        Intrinsics.checkNotNullParameter(buttonTransformer, "buttonTransformer");
        this.buttonTransformer = buttonTransformer;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ArrayList arrayList = null;
        ProfileActionDialogAPIComponent profileActionDialogAPIComponent = fragment instanceof ProfileActionDialogAPIComponent ? (ProfileActionDialogAPIComponent) fragment : null;
        if (profileActionDialogAPIComponent == null) {
            return null;
        }
        ProfileActionDialogAPIComponent.ImpressionAnalytics impressionAnalytics = profileActionDialogAPIComponent.getImpressionAnalytics();
        SDUIImpressionEventTracking sDUIImpressionEventTracking = impressionAnalytics != null ? new SDUIImpressionEventTracking(impressionAnalytics.getEvent(), impressionAnalytics.getReferrerId(), (String) null, 4, (DefaultConstructorMarker) null) : null;
        String heading = profileActionDialogAPIComponent.getHeading();
        List<ProfileActionDialogAPIComponent.DialogContent> dialogContent = profileActionDialogAPIComponent.getDialogContent();
        if (dialogContent != null) {
            List<ProfileActionDialogAPIComponent.DialogContent> list = dialogContent;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ProfileActionDialogAPIComponent.OnEGDSPlainText onEGDSPlainText = ((ProfileActionDialogAPIComponent.DialogContent) it.next()).getOnEGDSPlainText();
                arrayList2.add(new SDUIProfileElement.SDUIEGDSPlainText(onEGDSPlainText != null ? onEGDSPlainText.getText() : null));
            }
            arrayList = arrayList2;
        }
        List<ProfileActionDialogAPIComponent.ActionButton> actionButtons = profileActionDialogAPIComponent.getActionButtons();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(actionButtons, 10));
        Iterator<T> it4 = actionButtons.iterator();
        while (it4.hasNext()) {
            arrayList3.add(this.buttonTransformer.transform(((ProfileActionDialogAPIComponent.ActionButton) it4.next()).getProfileButton()));
        }
        return new SDUIProfileElement.DialogComponent(heading, arrayList, arrayList3, sDUIImpressionEventTracking);
    }
}
