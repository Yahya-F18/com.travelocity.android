package com.expedia.profile.fragment;

import android.os.Bundle;
import com.expedia.profile.C17494R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileFragmentDirections;", "", "<init>", "()V", "ActionProfileFragmentPush", "ActionProfileFragmentBottomSheet", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ProfileFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileFragmentDirections$ActionProfileFragmentBottomSheet;", "Li7/w;", "", "isPush", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/expedia/profile/fragment/ProfileFragmentDirections$ActionProfileFragmentBottomSheet;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionProfileFragmentBottomSheet implements InterfaceC33754w {
        private final int actionId;
        private final boolean isPush;

        public ActionProfileFragmentBottomSheet() {
            this(false, 1, null);
        }

        public static /* synthetic */ ActionProfileFragmentBottomSheet copy$default(ActionProfileFragmentBottomSheet actionProfileFragmentBottomSheet, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = actionProfileFragmentBottomSheet.isPush;
            }
            return actionProfileFragmentBottomSheet.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsPush() {
            return this.isPush;
        }

        @NotNull
        public final ActionProfileFragmentBottomSheet copy(boolean isPush) {
            return new ActionProfileFragmentBottomSheet(isPush);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionProfileFragmentBottomSheet) && this.isPush == ((ActionProfileFragmentBottomSheet) other).isPush;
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
            return "ActionProfileFragmentBottomSheet(isPush=" + this.isPush + ")";
        }

        public ActionProfileFragmentBottomSheet(boolean z14) {
            this.isPush = z14;
            this.actionId = C17494R.id.action_profileFragment_bottomSheet;
        }

        public /* synthetic */ ActionProfileFragmentBottomSheet(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: ProfileFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileFragmentDirections$ActionProfileFragmentPush;", "Li7/w;", "", "isPush", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/expedia/profile/fragment/ProfileFragmentDirections$ActionProfileFragmentPush;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionProfileFragmentPush implements InterfaceC33754w {
        private final int actionId;
        private final boolean isPush;

        public ActionProfileFragmentPush() {
            this(false, 1, null);
        }

        public static /* synthetic */ ActionProfileFragmentPush copy$default(ActionProfileFragmentPush actionProfileFragmentPush, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = actionProfileFragmentPush.isPush;
            }
            return actionProfileFragmentPush.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsPush() {
            return this.isPush;
        }

        @NotNull
        public final ActionProfileFragmentPush copy(boolean isPush) {
            return new ActionProfileFragmentPush(isPush);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionProfileFragmentPush) && this.isPush == ((ActionProfileFragmentPush) other).isPush;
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
            return "ActionProfileFragmentPush(isPush=" + this.isPush + ")";
        }

        public ActionProfileFragmentPush(boolean z14) {
            this.isPush = z14;
            this.actionId = C17494R.id.action_profileFragment_push;
        }

        public /* synthetic */ ActionProfileFragmentPush(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? true : z14);
        }
    }

    /* compiled from: ProfileFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileFragmentDirections$Companion;", "", "<init>", "()V", "", "isPush", "Li7/w;", "actionProfileFragmentPush", "(Z)Li7/w;", "actionProfileFragmentBottomSheet", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w actionProfileFragmentBottomSheet$default(Companion companion, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return companion.actionProfileFragmentBottomSheet(z14);
        }

        public static /* synthetic */ InterfaceC33754w actionProfileFragmentPush$default(Companion companion, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = true;
            }
            return companion.actionProfileFragmentPush(z14);
        }

        @NotNull
        public final InterfaceC33754w actionProfileFragmentBottomSheet(boolean isPush) {
            return new ActionProfileFragmentBottomSheet(isPush);
        }

        @NotNull
        public final InterfaceC33754w actionProfileFragmentPush(boolean isPush) {
            return new ActionProfileFragmentPush(isPush);
        }

        private Companion() {
        }
    }

    private ProfileFragmentDirections() {
    }
}
