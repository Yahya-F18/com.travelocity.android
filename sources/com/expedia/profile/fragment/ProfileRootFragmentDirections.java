package com.expedia.profile.fragment;

import android.os.Bundle;
import com.expedia.profile.C17494R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileRootFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileRootFragmentDirections;", "", "<init>", "()V", "ActionProfileRootFragmentToProfileFragmentPush", "ActionProfileRootFragmentToProfileFragmentBottomSheet", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileRootFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ProfileRootFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileRootFragmentDirections$ActionProfileRootFragmentToProfileFragmentBottomSheet;", "Li7/w;", "", "isPush", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/expedia/profile/fragment/ProfileRootFragmentDirections$ActionProfileRootFragmentToProfileFragmentBottomSheet;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionProfileRootFragmentToProfileFragmentBottomSheet implements InterfaceC33754w {
        private final int actionId;
        private final boolean isPush;

        public ActionProfileRootFragmentToProfileFragmentBottomSheet() {
            this(false, 1, null);
        }

        public static /* synthetic */ ActionProfileRootFragmentToProfileFragmentBottomSheet copy$default(ActionProfileRootFragmentToProfileFragmentBottomSheet actionProfileRootFragmentToProfileFragmentBottomSheet, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = actionProfileRootFragmentToProfileFragmentBottomSheet.isPush;
            }
            return actionProfileRootFragmentToProfileFragmentBottomSheet.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsPush() {
            return this.isPush;
        }

        @NotNull
        public final ActionProfileRootFragmentToProfileFragmentBottomSheet copy(boolean isPush) {
            return new ActionProfileRootFragmentToProfileFragmentBottomSheet(isPush);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionProfileRootFragmentToProfileFragmentBottomSheet) && this.isPush == ((ActionProfileRootFragmentToProfileFragmentBottomSheet) other).isPush;
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isPush", this.isPush);
            return bundle;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPush);
        }

        public final boolean isPush() {
            return this.isPush;
        }

        @NotNull
        public String toString() {
            return "ActionProfileRootFragmentToProfileFragmentBottomSheet(isPush=" + this.isPush + ")";
        }

        public ActionProfileRootFragmentToProfileFragmentBottomSheet(boolean z14) {
            this.isPush = z14;
            this.actionId = C17494R.id.action_profileRootFragment_to_profileFragment_bottomSheet;
        }

        public /* synthetic */ ActionProfileRootFragmentToProfileFragmentBottomSheet(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: ProfileRootFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileRootFragmentDirections$ActionProfileRootFragmentToProfileFragmentPush;", "Li7/w;", "", "isPush", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/expedia/profile/fragment/ProfileRootFragmentDirections$ActionProfileRootFragmentToProfileFragmentPush;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionProfileRootFragmentToProfileFragmentPush implements InterfaceC33754w {
        private final int actionId;
        private final boolean isPush;

        public ActionProfileRootFragmentToProfileFragmentPush() {
            this(false, 1, null);
        }

        public static /* synthetic */ ActionProfileRootFragmentToProfileFragmentPush copy$default(ActionProfileRootFragmentToProfileFragmentPush actionProfileRootFragmentToProfileFragmentPush, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = actionProfileRootFragmentToProfileFragmentPush.isPush;
            }
            return actionProfileRootFragmentToProfileFragmentPush.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsPush() {
            return this.isPush;
        }

        @NotNull
        public final ActionProfileRootFragmentToProfileFragmentPush copy(boolean isPush) {
            return new ActionProfileRootFragmentToProfileFragmentPush(isPush);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionProfileRootFragmentToProfileFragmentPush) && this.isPush == ((ActionProfileRootFragmentToProfileFragmentPush) other).isPush;
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isPush", this.isPush);
            return bundle;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPush);
        }

        public final boolean isPush() {
            return this.isPush;
        }

        @NotNull
        public String toString() {
            return "ActionProfileRootFragmentToProfileFragmentPush(isPush=" + this.isPush + ")";
        }

        public ActionProfileRootFragmentToProfileFragmentPush(boolean z14) {
            this.isPush = z14;
            this.actionId = C17494R.id.action_profileRootFragment_to_profileFragment_push;
        }

        public /* synthetic */ ActionProfileRootFragmentToProfileFragmentPush(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? true : z14);
        }
    }

    /* compiled from: ProfileRootFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileRootFragmentDirections$Companion;", "", "<init>", "()V", "", "isPush", "Li7/w;", "actionProfileRootFragmentToProfileFragmentPush", "(Z)Li7/w;", "actionProfileRootFragmentToProfileFragmentBottomSheet", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w actionProfileRootFragmentToProfileFragmentBottomSheet$default(Companion companion, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return companion.actionProfileRootFragmentToProfileFragmentBottomSheet(z14);
        }

        public static /* synthetic */ InterfaceC33754w actionProfileRootFragmentToProfileFragmentPush$default(Companion companion, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = true;
            }
            return companion.actionProfileRootFragmentToProfileFragmentPush(z14);
        }

        @NotNull
        public final InterfaceC33754w actionProfileRootFragmentToProfileFragmentBottomSheet(boolean isPush) {
            return new ActionProfileRootFragmentToProfileFragmentBottomSheet(isPush);
        }

        @NotNull
        public final InterfaceC33754w actionProfileRootFragmentToProfileFragmentPush(boolean isPush) {
            return new ActionProfileRootFragmentToProfileFragmentPush(isPush);
        }

        private Companion() {
        }
    }

    private ProfileRootFragmentDirections() {
    }
}
