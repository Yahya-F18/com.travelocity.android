package com.expedia.profile.utils;

import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkDialogFlowProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/utils/NetworkDialogState;", "", "Dismiss", "Open", "Lcom/expedia/profile/utils/NetworkDialogState$Dismiss;", "Lcom/expedia/profile/utils/NetworkDialogState$Open;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface NetworkDialogState {

    /* compiled from: NetworkDialogFlowProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/profile/utils/NetworkDialogState$Dismiss;", "Lcom/expedia/profile/utils/NetworkDialogState;", "<init>", "()V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Dismiss implements NetworkDialogState {
        public static final int $stable = 0;

        @NotNull
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
        }
    }

    /* compiled from: NetworkDialogFlowProvider.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012(\u0010\b\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ2\u0010\u000b\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ<\u0010\r\u001a\u00020\u00002*\b\u0002\u0010\b\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R9\u0010\b\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/profile/utils/NetworkDialogState$Open;", "Lcom/expedia/profile/utils/NetworkDialogState;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "", "call", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "component1", "()Lkotlin/jvm/functions/Function1;", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/expedia/profile/utils/NetworkDialogState$Open;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function1;", "getCall", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Open implements NetworkDialogState {
        public static final int $stable = 8;

        @NotNull
        private final Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> call;

        /* JADX WARN: Multi-variable type inference failed */
        public Open(@NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Open copy$default(Open open, Function1 function1, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                function1 = open.call;
            }
            return open.copy(function1);
        }

        @NotNull
        public final Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> component1() {
            return this.call;
        }

        @NotNull
        public final Open copy(@NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return new Open(call);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Open) && Intrinsics.m123810e(this.call, ((Open) other).call);
        }

        @NotNull
        public final Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> getCall() {
            return this.call;
        }

        public int hashCode() {
            return this.call.hashCode();
        }

        @NotNull
        public String toString() {
            return "Open(call=" + this.call + ")";
        }
    }
}
