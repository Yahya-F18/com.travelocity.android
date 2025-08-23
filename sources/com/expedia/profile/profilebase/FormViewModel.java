package com.expedia.profile.profilebase;

import android.content.Intent;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.profile.common.UniversalProfileDefaultRouteHandler;
import iw1.InterfaceC35679c;
import iw1.InterfaceC35680d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FormViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001fB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, m122960d2 = {"Lcom/expedia/profile/profilebase/FormViewModel;", "Landroidx/lifecycle/d1;", "Liw1/d;", "Lxv3/k0;", "mainCoroutineDispatcher", "Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;", "defaultRouteHandler", "<init>", "(Lxv3/k0;Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;)V", "Liw1/c;", "action", "", "handle", "(Liw1/c;)V", "Lxv3/k0;", "Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;", "Law3/d0;", "Lcom/expedia/profile/profilebase/FormViewModel$Action;", "_actionState", "Law3/d0;", "", "popToDestination", "I", "getPopToDestination", "()I", "setPopToDestination", "(I)V", "Law3/i0;", "getActionState", "()Law3/i0;", "actionState", "Action", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FormViewModel extends AbstractC4086d1 implements InterfaceC35680d {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Action> _actionState;

    @NotNull
    private final UniversalProfileDefaultRouteHandler defaultRouteHandler;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;
    private int popToDestination;

    /* compiled from: FormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/profilebase/FormViewModel$Action;", "", "Back", "Save", "RefreshProfile", "NavByIntent", "ShowDialog", "Lcom/expedia/profile/profilebase/FormViewModel$Action$Back;", "Lcom/expedia/profile/profilebase/FormViewModel$Action$NavByIntent;", "Lcom/expedia/profile/profilebase/FormViewModel$Action$RefreshProfile;", "Lcom/expedia/profile/profilebase/FormViewModel$Action$Save;", "Lcom/expedia/profile/profilebase/FormViewModel$Action$ShowDialog;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Action {

        /* compiled from: FormViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/profilebase/FormViewModel$Action$Back;", "Lcom/expedia/profile/profilebase/FormViewModel$Action;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Back implements Action {
            public static final int $stable = 0;

            @NotNull
            public static final Back INSTANCE = new Back();

            private Back() {
            }
        }

        /* compiled from: FormViewModel.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/profilebase/FormViewModel$Action$NavByIntent;", "Lcom/expedia/profile/profilebase/FormViewModel$Action;", CancelUrlParams.intent, "Landroid/content/Intent;", "<init>", "(Landroid/content/Intent;)V", "getIntent", "()Landroid/content/Intent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class NavByIntent implements Action {
            public static final int $stable = 8;

            @NotNull
            private final Intent intent;

            public NavByIntent(@NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.intent = intent;
            }

            public static /* synthetic */ NavByIntent copy$default(NavByIntent navByIntent, Intent intent, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    intent = navByIntent.intent;
                }
                return navByIntent.copy(intent);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final Intent getIntent() {
                return this.intent;
            }

            @NotNull
            public final NavByIntent copy(@NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                return new NavByIntent(intent);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavByIntent) && Intrinsics.m123810e(this.intent, ((NavByIntent) other).intent);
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
                return "NavByIntent(intent=" + this.intent + ")";
            }
        }

        /* compiled from: FormViewModel.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/profilebase/FormViewModel$Action$RefreshProfile;", "Lcom/expedia/profile/profilebase/FormViewModel$Action;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class RefreshProfile implements Action {
            public static final int $stable = 0;

            @NotNull
            public static final RefreshProfile INSTANCE = new RefreshProfile();

            private RefreshProfile() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RefreshProfile);
            }

            public int hashCode() {
                return 626539416;
            }

            @NotNull
            public String toString() {
                return "RefreshProfile";
            }
        }

        /* compiled from: FormViewModel.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/profilebase/FormViewModel$Action$Save;", "Lcom/expedia/profile/profilebase/FormViewModel$Action;", GrowthMobileProviderImpl.MESSAGE, "", "destination", "", "<init>", "(Ljava/lang/String;I)V", "getMessage", "()Ljava/lang/String;", "getDestination", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class Save implements Action {
            public static final int $stable = 0;
            private final int destination;

            @NotNull
            private final String message;

            public Save(@NotNull String message, int i14) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
                this.destination = i14;
            }

            public static /* synthetic */ Save copy$default(Save save, String str, int i14, int i15, Object obj) {
                if ((i15 & 1) != 0) {
                    str = save.message;
                }
                if ((i15 & 2) != 0) {
                    i14 = save.destination;
                }
                return save.copy(str, i14);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            /* renamed from: component2, reason: from getter */
            public final int getDestination() {
                return this.destination;
            }

            @NotNull
            public final Save copy(@NotNull String message, int destination) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Save(message, destination);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Save)) {
                    return false;
                }
                Save save = (Save) other;
                return Intrinsics.m123810e(this.message, save.message) && this.destination == save.destination;
            }

            public final int getDestination() {
                return this.destination;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return (this.message.hashCode() * 31) + Integer.hashCode(this.destination);
            }

            @NotNull
            public String toString() {
                return "Save(message=" + this.message + ", destination=" + this.destination + ")";
            }
        }

        /* compiled from: FormViewModel.kt */
        @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/profile/profilebase/FormViewModel$Action$ShowDialog;", "Lcom/expedia/profile/profilebase/FormViewModel$Action;", "Landroidx/fragment/app/l;", "dialog", "", "tag", "<init>", "(Landroidx/fragment/app/l;Ljava/lang/String;)V", "component1", "()Landroidx/fragment/app/l;", "component2", "()Ljava/lang/String;", "copy", "(Landroidx/fragment/app/l;Ljava/lang/String;)Lcom/expedia/profile/profilebase/FormViewModel$Action$ShowDialog;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/fragment/app/l;", "getDialog", "Ljava/lang/String;", "getTag", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class ShowDialog implements Action {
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
    }

    /* compiled from: FormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.profilebase.FormViewModel$handle$1", m123675f = "FormViewModel.kt", m123676l = {42, 43, 49, 51, 54}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.profilebase.FormViewModel$handle$1 */
    public static final class C177181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC35679c $action;
        int label;
        final /* synthetic */ FormViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C177181(InterfaceC35679c interfaceC35679c, FormViewModel formViewModel, Continuation<? super C177181> continuation) {
            super(2, continuation);
            this.$action = interfaceC35679c;
            this.this$0 = formViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C177181(this.$action, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
        
            if (r1.emit(r2, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
        
            if (r1.emit(r3, r7) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L25
                if (r1 == r6) goto L20
                if (r1 == r5) goto L20
                if (r1 == r4) goto L20
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L20
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L20:
                kotlin.ResultKt.m122984b(r8)
                goto Lc7
            L25:
                kotlin.ResultKt.m122984b(r8)
                iw1.c r8 = r7.$action
                boolean r1 = r8 instanceof iw1.InterfaceC35679c.SaveAction
                if (r1 == 0) goto L51
                com.expedia.profile.profilebase.FormViewModel r8 = r7.this$0
                aw3.d0 r8 = com.expedia.profile.profilebase.FormViewModel.access$get_actionState$p(r8)
                com.expedia.profile.profilebase.FormViewModel$Action$Save r1 = new com.expedia.profile.profilebase.FormViewModel$Action$Save
                iw1.c r2 = r7.$action
                iw1.c$e r2 = (iw1.InterfaceC35679c.SaveAction) r2
                java.lang.String r2 = r2.getToastMessage()
                com.expedia.profile.profilebase.FormViewModel r3 = r7.this$0
                int r3 = r3.getPopToDestination()
                r1.<init>(r2, r3)
                r7.label = r6
                java.lang.Object r7 = r8.emit(r1, r7)
                if (r7 != r0) goto Lc7
                goto Lc6
            L51:
                boolean r1 = r8 instanceof iw1.InterfaceC35679c.a
                if (r1 == 0) goto L66
                com.expedia.profile.profilebase.FormViewModel r8 = r7.this$0
                aw3.d0 r8 = com.expedia.profile.profilebase.FormViewModel.access$get_actionState$p(r8)
                com.expedia.profile.profilebase.FormViewModel$Action$Back r1 = com.expedia.profile.profilebase.FormViewModel.Action.Back.INSTANCE
                r7.label = r5
                java.lang.Object r7 = r8.emit(r1, r7)
                if (r7 != r0) goto Lc7
                goto Lc6
            L66:
                boolean r1 = r8 instanceof iw1.InterfaceC35679c.b
                if (r1 == 0) goto L88
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$Companion r8 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.INSTANCE
                md0.mk1 r1 = md0.mk1.f195778g
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment r8 = r8.newInstance(r1)
                com.expedia.profile.profilebase.FormViewModel r1 = r7.this$0
                aw3.d0 r1 = com.expedia.profile.profilebase.FormViewModel.access$get_actionState$p(r1)
                com.expedia.profile.profilebase.FormViewModel$Action$ShowDialog r2 = new com.expedia.profile.profilebase.FormViewModel$Action$ShowDialog
                java.lang.String r3 = "MobileNumberVerificationFragment"
                r2.<init>(r8, r3)
                r7.label = r4
                java.lang.Object r7 = r1.emit(r2, r7)
                if (r7 != r0) goto Lc7
                goto Lc6
            L88:
                boolean r1 = r8 instanceof iw1.InterfaceC35679c.d
                if (r1 == 0) goto L9d
                com.expedia.profile.profilebase.FormViewModel r8 = r7.this$0
                aw3.d0 r8 = com.expedia.profile.profilebase.FormViewModel.access$get_actionState$p(r8)
                com.expedia.profile.profilebase.FormViewModel$Action$RefreshProfile r1 = com.expedia.profile.profilebase.FormViewModel.Action.RefreshProfile.INSTANCE
                r7.label = r3
                java.lang.Object r7 = r8.emit(r1, r7)
                if (r7 != r0) goto Lc7
                goto Lc6
            L9d:
                boolean r8 = r8 instanceof iw1.InterfaceC35679c.RedirectAction
                if (r8 == 0) goto Lc7
                com.expedia.profile.profilebase.FormViewModel r8 = r7.this$0
                com.expedia.profile.common.UniversalProfileDefaultRouteHandler r8 = com.expedia.profile.profilebase.FormViewModel.access$getDefaultRouteHandler$p(r8)
                iw1.c r1 = r7.$action
                iw1.c$c r1 = (iw1.InterfaceC35679c.RedirectAction) r1
                java.lang.String r1 = r1.getRoute()
                android.content.Intent r8 = r8.getNavIntent(r1)
                com.expedia.profile.profilebase.FormViewModel r1 = r7.this$0
                aw3.d0 r1 = com.expedia.profile.profilebase.FormViewModel.access$get_actionState$p(r1)
                com.expedia.profile.profilebase.FormViewModel$Action$NavByIntent r3 = new com.expedia.profile.profilebase.FormViewModel$Action$NavByIntent
                r3.<init>(r8)
                r7.label = r2
                java.lang.Object r7 = r1.emit(r3, r7)
                if (r7 != r0) goto Lc7
            Lc6:
                return r0
            Lc7:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.profilebase.FormViewModel.C177181.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FormViewModel(@NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull UniversalProfileDefaultRouteHandler defaultRouteHandler) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(defaultRouteHandler, "defaultRouteHandler");
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.defaultRouteHandler = defaultRouteHandler;
        this._actionState = C5609k0.m25715b(0, 0, null, 7, null);
        this.popToDestination = -1;
    }

    @NotNull
    public final InterfaceC5605i0<Action> getActionState() {
        return this._actionState;
    }

    public final int getPopToDestination() {
        return this.popToDestination;
    }

    @Override // iw1.InterfaceC35680d
    public void handle(@NotNull InterfaceC35679c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C84086k.m264625d(C4089e1.m18680a(this), this.mainCoroutineDispatcher, null, new C177181(action, this, null), 2, null);
    }

    public final void setPopToDestination(int i14) {
        this.popToDestination = i14;
    }
}
