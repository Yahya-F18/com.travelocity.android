package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.google.gson.C19427e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessPayloadProvider.kt */
@kotlin.Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/LoyaltyProfileCompletenessPayloadProvider;", "", "<init>", "()V", "createJsonFromPayloadData", "", "profileCompletenessPayloadData", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessPayloadData;", "createPayloadData", "eventName", ProductTemplateFailureEventKeys.EVENT_TYPE, ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyProfileCompletenessPayloadProvider {
    public static final int $stable = 0;

    @NotNull
    public final String createJsonFromPayloadData(@NotNull ProfileCompletenessPayloadData profileCompletenessPayloadData) {
        Intrinsics.checkNotNullParameter(profileCompletenessPayloadData, "profileCompletenessPayloadData");
        String strM53917x = new C19427e().m53917x(profileCompletenessPayloadData);
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        return strM53917x;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ProfileCompletenessPayloadData createPayloadData(@NotNull String eventName, @NotNull String eventType, @NotNull String eventVersion) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        int i14 = 1;
        Metadata metadata = new Metadata((String) null, i14, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        Events events = new Events((UserAccountCommunicationModuleData) null, (UserAccountCommunicationModuleData) null, (UserAccountCommunicationModuleData) null, (UserAccountCommunicationModuleData) null, (UserAccountCommunicationModuleData) null, (UserAccountCommunicationModuleData) null, 63, (DefaultConstructorMarker) null);
        UserAccountCommunicationModuleData userAccountCommunicationModuleData = new UserAccountCommunicationModuleData(new Version(new EventData(new Event(eventType, eventName, eventVersion, (String) null, 8, (DefaultConstructorMarker) null), new Experience((String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0)), new Form((String) (0 == true ? 1 : 0), i14, (DefaultConstructorMarker) (0 == true ? 1 : 0)))));
        switch (eventName.hashCode()) {
            case -1756885501:
                if (eventName.equals(ProfileCompletenessPayloadProviderKt.DISMISS_EVENT)) {
                    events.setUserAccountCommunicationsModuleClosed(userAccountCommunicationModuleData);
                    break;
                }
                break;
            case -984106043:
                if (eventName.equals(ProfileCompletenessPayloadProviderKt.MUTATION_SUCCEEDED_EVENT)) {
                    events.setUserAccountCommunicationsSucceeded(userAccountCommunicationModuleData);
                    break;
                }
                break;
            case -659946872:
                if (eventName.equals(ProfileCompletenessPayloadProviderKt.POSTPONED_EVENT)) {
                    events.setUserAccountCommunicationsClosed(userAccountCommunicationModuleData);
                    break;
                }
                break;
            case -584403623:
                if (eventName.equals(ProfileCompletenessPayloadProviderKt.MUTATION_FAILED_EVENT)) {
                    events.setUserAccountCommunicationsFailed(userAccountCommunicationModuleData);
                    break;
                }
                break;
            case 1443183614:
                if (eventName.equals(ProfileCompletenessPayloadProviderKt.IMPRESSION_EVENT)) {
                    events.setUserAccountCommunicationsPresented(userAccountCommunicationModuleData);
                    break;
                }
                break;
            case 1544961207:
                if (eventName.equals(ProfileCompletenessPayloadProviderKt.PRIMARY_BUTTON_CLICKED)) {
                    events.setUserAccountCommunicationsSelected(userAccountCommunicationModuleData);
                    break;
                }
                break;
        }
        return new ProfileCompletenessPayloadData(metadata, events);
    }
}
