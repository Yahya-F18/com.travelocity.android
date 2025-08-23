package com.expedia.bookings.launch;

import android.os.Bundle;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PhoneLaunchFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragmentDirections;", "", "<init>", "()V", "ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PhoneLaunchFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragmentDirections$Companion;", "", "<init>", "()V", "", "pageName", "trackingPageName", "pageLocation", "", "fromFabClick", "Li7/w;", "actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Li7/w;", "actionNavigateToVacActivity", "()Li7/w;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment$default(Companion companion, String str, String str2, String str3, boolean z14, int i14, Object obj) {
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            return companion.actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment(str, str2, str3, z14);
        }

        @NotNull
        public final InterfaceC33754w actionNavigateToVacActivity() {
            return new ActionOnlyNavDirections(C9869R.id.action_navigate_to_vacActivity);
        }

        @NotNull
        public final InterfaceC33754w actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment(@NotNull String pageName, @NotNull String trackingPageName, @NotNull String pageLocation, boolean fromFabClick) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
            Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
            return new ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment(pageName, trackingPageName, pageLocation, fromFabClick);
        }

        private Companion() {
        }
    }

    private PhoneLaunchFragmentDirections() {
    }

    /* compiled from: PhoneLaunchFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010 \u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0015R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragmentDirections$ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment;", "Li7/w;", "", "pageName", "trackingPageName", "pageLocation", "", "fromFabClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/expedia/bookings/launch/PhoneLaunchFragmentDirections$ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPageName", "getTrackingPageName", "getPageLocation", "Z", "getFromFabClick", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment implements InterfaceC33754w {
        private final int actionId;
        private final boolean fromFabClick;

        @NotNull
        private final String pageLocation;

        @NotNull
        private final String pageName;

        @NotNull
        private final String trackingPageName;

        public ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment(@NotNull String pageName, @NotNull String trackingPageName, @NotNull String pageLocation, boolean z14) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
            Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
            this.pageName = pageName;
            this.trackingPageName = trackingPageName;
            this.pageLocation = pageLocation;
            this.fromFabClick = z14;
            this.actionId = C9869R.id.action_phoneLaunchFragment_to_loadChatBotUrlDialogFragment;
        }

        public static /* synthetic */ ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment copy$default(ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment, String str, String str2, String str3, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.pageName;
            }
            if ((i14 & 2) != 0) {
                str2 = actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.trackingPageName;
            }
            if ((i14 & 4) != 0) {
                str3 = actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.pageLocation;
            }
            if ((i14 & 8) != 0) {
                z14 = actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.fromFabClick;
            }
            return actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.copy(str, str2, str3, z14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTrackingPageName() {
            return this.trackingPageName;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getPageLocation() {
            return this.pageLocation;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getFromFabClick() {
            return this.fromFabClick;
        }

        @NotNull
        public final ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment copy(@NotNull String pageName, @NotNull String trackingPageName, @NotNull String pageLocation, boolean fromFabClick) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
            Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
            return new ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment(pageName, trackingPageName, pageLocation, fromFabClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment)) {
                return false;
            }
            ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment = (ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment) other;
            return Intrinsics.m123810e(this.pageName, actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.pageName) && Intrinsics.m123810e(this.trackingPageName, actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.trackingPageName) && Intrinsics.m123810e(this.pageLocation, actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.pageLocation) && this.fromFabClick == actionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment.fromFabClick;
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        /* renamed from: getArguments */
        public Bundle getCom.expediagroup.ui.platform.mojo.protocol.model.Condition.JSON_PROPERTY_ARGUMENTS java.lang.String() {
            Bundle bundle = new Bundle();
            bundle.putString("pageName", this.pageName);
            bundle.putString("trackingPageName", this.trackingPageName);
            bundle.putString("pageLocation", this.pageLocation);
            bundle.putBoolean("fromFabClick", this.fromFabClick);
            return bundle;
        }

        public final boolean getFromFabClick() {
            return this.fromFabClick;
        }

        @NotNull
        public final String getPageLocation() {
            return this.pageLocation;
        }

        @NotNull
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        public final String getTrackingPageName() {
            return this.trackingPageName;
        }

        public int hashCode() {
            return (((((this.pageName.hashCode() * 31) + this.trackingPageName.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + Boolean.hashCode(this.fromFabClick);
        }

        @NotNull
        public String toString() {
            return "ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment(pageName=" + this.pageName + ", trackingPageName=" + this.trackingPageName + ", pageLocation=" + this.pageLocation + ", fromFabClick=" + this.fromFabClick + ")";
        }

        public /* synthetic */ ActionPhoneLaunchFragmentToLoadChatBotUrlDialogFragment(String str, String str2, String str3, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i14 & 8) != 0 ? false : z14);
        }
    }
}
