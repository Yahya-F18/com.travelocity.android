package com.expedia.profile.helpfeedback;

import android.os.Bundle;
import com.expedia.profile.C17494R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpFeedbackBaseFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/HelpFeedbackBaseFragmentDirections;", "", "<init>", "()V", "HelpAndFeedbackBaseToHelpCenterExpedia", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HelpFeedbackBaseFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: HelpFeedbackBaseFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/HelpFeedbackBaseFragmentDirections$Companion;", "", "<init>", "()V", "Li7/w;", "helpAndFeedbackBaseToHelpCenterVrbo", "()Li7/w;", "", "url", "helpAndFeedbackBaseToHelpCenterExpedia", "(Ljava/lang/String;)Li7/w;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w helpAndFeedbackBaseToHelpCenterExpedia$default(Companion companion, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = "null";
            }
            return companion.helpAndFeedbackBaseToHelpCenterExpedia(str);
        }

        @NotNull
        public final InterfaceC33754w helpAndFeedbackBaseToHelpCenterExpedia(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new HelpAndFeedbackBaseToHelpCenterExpedia(url);
        }

        @NotNull
        public final InterfaceC33754w helpAndFeedbackBaseToHelpCenterVrbo() {
            return new ActionOnlyNavDirections(C17494R.id.help_and_feedback_base_to_help_center_vrbo);
        }

        private Companion() {
        }
    }

    /* compiled from: HelpFeedbackBaseFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/HelpFeedbackBaseFragmentDirections$HelpAndFeedbackBaseToHelpCenterExpedia;", "Li7/w;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/profile/helpfeedback/HelpFeedbackBaseFragmentDirections$HelpAndFeedbackBaseToHelpCenterExpedia;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HelpAndFeedbackBaseToHelpCenterExpedia implements InterfaceC33754w {
        private final int actionId;

        @NotNull
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public HelpAndFeedbackBaseToHelpCenterExpedia() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ HelpAndFeedbackBaseToHelpCenterExpedia copy$default(HelpAndFeedbackBaseToHelpCenterExpedia helpAndFeedbackBaseToHelpCenterExpedia, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = helpAndFeedbackBaseToHelpCenterExpedia.url;
            }
            return helpAndFeedbackBaseToHelpCenterExpedia.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final HelpAndFeedbackBaseToHelpCenterExpedia copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new HelpAndFeedbackBaseToHelpCenterExpedia(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HelpAndFeedbackBaseToHelpCenterExpedia) && Intrinsics.m123810e(this.url, ((HelpAndFeedbackBaseToHelpCenterExpedia) other).url);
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
            bundle.putString("url", this.url);
            return bundle;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "HelpAndFeedbackBaseToHelpCenterExpedia(url=" + this.url + ")";
        }

        public HelpAndFeedbackBaseToHelpCenterExpedia(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.actionId = C17494R.id.help_and_feedback_base_to_help_center_expedia;
        }

        public /* synthetic */ HelpAndFeedbackBaseToHelpCenterExpedia(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "null" : str);
        }
    }

    private HelpFeedbackBaseFragmentDirections() {
    }
}
