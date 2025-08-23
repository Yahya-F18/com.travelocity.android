package com.expedia.profile.account;

import android.content.Intent;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountNavigationAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/account/AccountNavigationAction;", "", "IntentAction", "ShowDialog", "SignIn", "SignOut", "Lcom/expedia/profile/account/AccountNavigationAction$IntentAction;", "Lcom/expedia/profile/account/AccountNavigationAction$ShowDialog;", "Lcom/expedia/profile/account/AccountNavigationAction$SignIn;", "Lcom/expedia/profile/account/AccountNavigationAction$SignOut;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface AccountNavigationAction {

    /* compiled from: AccountNavigationAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/account/AccountNavigationAction$IntentAction;", "Lcom/expedia/profile/account/AccountNavigationAction;", CancelUrlParams.intent, "Landroid/content/Intent;", "<init>", "(Landroid/content/Intent;)V", "getIntent", "()Landroid/content/Intent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class IntentAction implements AccountNavigationAction {
        public static final int $stable = 8;

        @NotNull
        private final Intent intent;

        public IntentAction(@NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.intent = intent;
        }

        public static /* synthetic */ IntentAction copy$default(IntentAction intentAction, Intent intent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                intent = intentAction.intent;
            }
            return intentAction.copy(intent);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        @NotNull
        public final IntentAction copy(@NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return new IntentAction(intent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IntentAction) && Intrinsics.m123810e(this.intent, ((IntentAction) other).intent);
        }

        @NotNull
        public final Intent getIntent() {
            return this.intent;
        }

        public int hashCode() {
            return this.intent.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntentAction(intent=" + this.intent + ")";
        }
    }

    /* compiled from: AccountNavigationAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/profile/account/AccountNavigationAction$ShowDialog;", "Lcom/expedia/profile/account/AccountNavigationAction;", "Landroidx/fragment/app/l;", "dialog", "", "tag", "<init>", "(Landroidx/fragment/app/l;Ljava/lang/String;)V", "component1", "()Landroidx/fragment/app/l;", "component2", "()Ljava/lang/String;", "copy", "(Landroidx/fragment/app/l;Ljava/lang/String;)Lcom/expedia/profile/account/AccountNavigationAction$ShowDialog;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/fragment/app/l;", "getDialog", "Ljava/lang/String;", "getTag", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ShowDialog implements AccountNavigationAction {
        public static final int $stable = 8;

        @NotNull
        private final DialogInterfaceOnCancelListenerC4017l dialog;

        @NotNull
        private final String tag;

        public ShowDialog(@NotNull DialogInterfaceOnCancelListenerC4017l dialog, @NotNull String tag) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.dialog = dialog;
            this.tag = tag;
        }

        public static /* synthetic */ ShowDialog copy$default(ShowDialog showDialog, DialogInterfaceOnCancelListenerC4017l dialogInterfaceOnCancelListenerC4017l, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                dialogInterfaceOnCancelListenerC4017l = showDialog.dialog;
            }
            if ((i14 & 2) != 0) {
                str = showDialog.tag;
            }
            return showDialog.copy(dialogInterfaceOnCancelListenerC4017l, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final DialogInterfaceOnCancelListenerC4017l getDialog() {
            return this.dialog;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        @NotNull
        public final ShowDialog copy(@NotNull DialogInterfaceOnCancelListenerC4017l dialog, @NotNull String tag) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new ShowDialog(dialog, tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowDialog)) {
                return false;
            }
            ShowDialog showDialog = (ShowDialog) other;
            return Intrinsics.m123810e(this.dialog, showDialog.dialog) && Intrinsics.m123810e(this.tag, showDialog.tag);
        }

        @NotNull
        public final DialogInterfaceOnCancelListenerC4017l getDialog() {
            return this.dialog;
        }

        @NotNull
        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return (this.dialog.hashCode() * 31) + this.tag.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowDialog(dialog=" + this.dialog + ", tag=" + this.tag + ")";
        }
    }

    /* compiled from: AccountNavigationAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/account/AccountNavigationAction$SignIn;", "Lcom/expedia/profile/account/AccountNavigationAction;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SignIn implements AccountNavigationAction {
        public static final int $stable = 0;

        @NotNull
        public static final SignIn INSTANCE = new SignIn();

        private SignIn() {
        }
    }

    /* compiled from: AccountNavigationAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/account/AccountNavigationAction$SignOut;", "Lcom/expedia/profile/account/AccountNavigationAction;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SignOut implements AccountNavigationAction {
        public static final int $stable = 0;

        @NotNull
        public static final SignOut INSTANCE = new SignOut();

        private SignOut() {
        }
    }
}
