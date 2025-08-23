package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileExitFlowAPIAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction$ClientAnalytics;", "clientAnalytics", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction$ClientAnalytics;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction$ClientAnalytics;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction$ClientAnalytics;)Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction$ClientAnalytics;", "getClientAnalytics", "ClientAnalytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileExitFlowAPIAction implements InterfaceC46486m0 {
    private final String accessibility;

    @NotNull
    private final ClientAnalytics clientAnalytics;

    /* compiled from: ProfileExitFlowAPIAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction$ClientAnalytics;", "", "__typename", "", "clientAnalytics", "Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;)V", "get__typename", "()Ljava/lang/String;", "getClientAnalytics", "()Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ClientAnalytics {

        @NotNull
        private final String __typename;

        @NotNull
        private final com.expedia.bookings.apollographql.fragment.ClientAnalytics clientAnalytics;

        public ClientAnalytics(@NotNull String __typename, @NotNull com.expedia.bookings.apollographql.fragment.ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            this.__typename = __typename;
            this.clientAnalytics = clientAnalytics;
        }

        public static /* synthetic */ ClientAnalytics copy$default(ClientAnalytics clientAnalytics, String str, com.expedia.bookings.apollographql.fragment.ClientAnalytics clientAnalytics2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = clientAnalytics.__typename;
            }
            if ((i14 & 2) != 0) {
                clientAnalytics2 = clientAnalytics.clientAnalytics;
            }
            return clientAnalytics.copy(str, clientAnalytics2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final com.expedia.bookings.apollographql.fragment.ClientAnalytics getClientAnalytics() {
            return this.clientAnalytics;
        }

        @NotNull
        public final ClientAnalytics copy(@NotNull String __typename, @NotNull com.expedia.bookings.apollographql.fragment.ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            return new ClientAnalytics(__typename, clientAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientAnalytics)) {
                return false;
            }
            ClientAnalytics clientAnalytics = (ClientAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientAnalytics.__typename) && Intrinsics.m123810e(this.clientAnalytics, clientAnalytics.clientAnalytics);
        }

        @NotNull
        public final com.expedia.bookings.apollographql.fragment.ClientAnalytics getClientAnalytics() {
            return this.clientAnalytics;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientAnalytics(__typename=" + this.__typename + ", clientAnalytics=" + this.clientAnalytics + ")";
        }
    }

    public ProfileExitFlowAPIAction(String str, @NotNull ClientAnalytics clientAnalytics) {
        Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
        this.accessibility = str;
        this.clientAnalytics = clientAnalytics;
    }

    public static /* synthetic */ ProfileExitFlowAPIAction copy$default(ProfileExitFlowAPIAction profileExitFlowAPIAction, String str, ClientAnalytics clientAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileExitFlowAPIAction.accessibility;
        }
        if ((i14 & 2) != 0) {
            clientAnalytics = profileExitFlowAPIAction.clientAnalytics;
        }
        return profileExitFlowAPIAction.copy(str, clientAnalytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ClientAnalytics getClientAnalytics() {
        return this.clientAnalytics;
    }

    @NotNull
    public final ProfileExitFlowAPIAction copy(String accessibility, @NotNull ClientAnalytics clientAnalytics) {
        Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
        return new ProfileExitFlowAPIAction(accessibility, clientAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileExitFlowAPIAction)) {
            return false;
        }
        ProfileExitFlowAPIAction profileExitFlowAPIAction = (ProfileExitFlowAPIAction) other;
        return Intrinsics.m123810e(this.accessibility, profileExitFlowAPIAction.accessibility) && Intrinsics.m123810e(this.clientAnalytics, profileExitFlowAPIAction.clientAnalytics);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final ClientAnalytics getClientAnalytics() {
        return this.clientAnalytics;
    }

    public int hashCode() {
        String str = this.accessibility;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.clientAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileExitFlowAPIAction(accessibility=" + this.accessibility + ", clientAnalytics=" + this.clientAnalytics + ")";
    }
}
