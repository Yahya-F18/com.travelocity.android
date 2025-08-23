package com.expedia.packages.udp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p655uw.OneKeyStandardMessagingCard;

/* compiled from: OneKeyLoyaltyCardState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/udp/OneKeyLoyaltyCardState;", "", "<init>", "()V", "Empty", "Loading", "Loaded", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState$Empty;", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState$Loaded;", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState$Loading;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class OneKeyLoyaltyCardState {
    public static final int $stable = 0;

    /* compiled from: OneKeyLoyaltyCardState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/udp/OneKeyLoyaltyCardState$Empty;", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Empty extends OneKeyLoyaltyCardState {
        public static final int $stable = 0;

        @NotNull
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* compiled from: OneKeyLoyaltyCardState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/udp/OneKeyLoyaltyCardState$Loaded;", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState;", "Luw/z0;", "result", "<init>", "(Luw/z0;)V", "Luw/z0;", "getResult", "()Luw/z0;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Loaded extends OneKeyLoyaltyCardState {
        public static final int $stable = 8;

        @NotNull
        private final OneKeyStandardMessagingCard result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loaded(@NotNull OneKeyStandardMessagingCard result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        @NotNull
        public final OneKeyStandardMessagingCard getResult() {
            return this.result;
        }
    }

    /* compiled from: OneKeyLoyaltyCardState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/udp/OneKeyLoyaltyCardState$Loading;", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Loading extends OneKeyLoyaltyCardState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    public /* synthetic */ OneKeyLoyaltyCardState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OneKeyLoyaltyCardState() {
    }
}
