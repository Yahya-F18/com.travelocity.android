package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.EGDSCheckBoxState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsBasicCheckBoxAPI.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u0003=>?Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0080\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b3\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00104\u001a\u0004\b5\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b6\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b\u000b\u0010\u0018R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b8\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\b:\u0010!R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\b<\u0010#¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI;", "Lma/m0;", "", "checkBoxDescription", "egdsElementId", "", "enabled", "errorMessage", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;", "checkBoxLabel", "name", "isRequired", "Lcom/expedia/bookings/apollographql/type/EGDSCheckBoxState;", "state", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;", "checkedAnalytics", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;", "uncheckedAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;Ljava/lang/String;ZLcom/expedia/bookings/apollographql/type/EGDSCheckBoxState;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;", "component6", "component7", "component8", "()Lcom/expedia/bookings/apollographql/type/EGDSCheckBoxState;", "component9", "()Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;", "component10", "()Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;Ljava/lang/String;ZLcom/expedia/bookings/apollographql/type/EGDSCheckBoxState;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;)Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCheckBoxDescription", "getEgdsElementId", "Z", "getEnabled", "getErrorMessage", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;", "getCheckBoxLabel", "getName", "Lcom/expedia/bookings/apollographql/type/EGDSCheckBoxState;", "getState", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;", "getCheckedAnalytics", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;", "getUncheckedAnalytics", "CheckBoxLabel", "CheckedAnalytics", "UncheckedAnalytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EgdsBasicCheckBoxAPI implements InterfaceC46486m0 {
    private final String checkBoxDescription;

    @NotNull
    private final CheckBoxLabel checkBoxLabel;
    private final CheckedAnalytics checkedAnalytics;
    private final String egdsElementId;
    private final boolean enabled;
    private final String errorMessage;
    private final boolean isRequired;
    private final String name;

    @NotNull
    private final EGDSCheckBoxState state;
    private final UncheckedAnalytics uncheckedAnalytics;

    /* compiled from: EgdsBasicCheckBoxAPI.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CheckBoxLabel {

        @NotNull
        private final String text;

        public CheckBoxLabel(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ CheckBoxLabel copy$default(CheckBoxLabel checkBoxLabel, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = checkBoxLabel.text;
            }
            return checkBoxLabel.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final CheckBoxLabel copy(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new CheckBoxLabel(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckBoxLabel) && Intrinsics.m123810e(this.text, ((CheckBoxLabel) other).text);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckBoxLabel(text=" + this.text + ")";
        }
    }

    /* compiled from: EgdsBasicCheckBoxAPI.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;", "", "__typename", "", "clientAnalytics", "Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;)V", "get__typename", "()Ljava/lang/String;", "getClientAnalytics", "()Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CheckedAnalytics {

        @NotNull
        private final String __typename;

        @NotNull
        private final ClientAnalytics clientAnalytics;

        public CheckedAnalytics(@NotNull String __typename, @NotNull ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            this.__typename = __typename;
            this.clientAnalytics = clientAnalytics;
        }

        public static /* synthetic */ CheckedAnalytics copy$default(CheckedAnalytics checkedAnalytics, String str, ClientAnalytics clientAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = checkedAnalytics.__typename;
            }
            if ((i14 & 2) != 0) {
                clientAnalytics = checkedAnalytics.clientAnalytics;
            }
            return checkedAnalytics.copy(str, clientAnalytics);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ClientAnalytics getClientAnalytics() {
            return this.clientAnalytics;
        }

        @NotNull
        public final CheckedAnalytics copy(@NotNull String __typename, @NotNull ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            return new CheckedAnalytics(__typename, clientAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckedAnalytics)) {
                return false;
            }
            CheckedAnalytics checkedAnalytics = (CheckedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, checkedAnalytics.__typename) && Intrinsics.m123810e(this.clientAnalytics, checkedAnalytics.clientAnalytics);
        }

        @NotNull
        public final ClientAnalytics getClientAnalytics() {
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
            return "CheckedAnalytics(__typename=" + this.__typename + ", clientAnalytics=" + this.clientAnalytics + ")";
        }
    }

    /* compiled from: EgdsBasicCheckBoxAPI.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;", "", "__typename", "", "clientAnalytics", "Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;)V", "get__typename", "()Ljava/lang/String;", "getClientAnalytics", "()Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UncheckedAnalytics {

        @NotNull
        private final String __typename;

        @NotNull
        private final ClientAnalytics clientAnalytics;

        public UncheckedAnalytics(@NotNull String __typename, @NotNull ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            this.__typename = __typename;
            this.clientAnalytics = clientAnalytics;
        }

        public static /* synthetic */ UncheckedAnalytics copy$default(UncheckedAnalytics uncheckedAnalytics, String str, ClientAnalytics clientAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = uncheckedAnalytics.__typename;
            }
            if ((i14 & 2) != 0) {
                clientAnalytics = uncheckedAnalytics.clientAnalytics;
            }
            return uncheckedAnalytics.copy(str, clientAnalytics);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ClientAnalytics getClientAnalytics() {
            return this.clientAnalytics;
        }

        @NotNull
        public final UncheckedAnalytics copy(@NotNull String __typename, @NotNull ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            return new UncheckedAnalytics(__typename, clientAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UncheckedAnalytics)) {
                return false;
            }
            UncheckedAnalytics uncheckedAnalytics = (UncheckedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, uncheckedAnalytics.__typename) && Intrinsics.m123810e(this.clientAnalytics, uncheckedAnalytics.clientAnalytics);
        }

        @NotNull
        public final ClientAnalytics getClientAnalytics() {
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
            return "UncheckedAnalytics(__typename=" + this.__typename + ", clientAnalytics=" + this.clientAnalytics + ")";
        }
    }

    public EgdsBasicCheckBoxAPI(String str, String str2, boolean z14, String str3, @NotNull CheckBoxLabel checkBoxLabel, String str4, boolean z15, @NotNull EGDSCheckBoxState state, CheckedAnalytics checkedAnalytics, UncheckedAnalytics uncheckedAnalytics) {
        Intrinsics.checkNotNullParameter(checkBoxLabel, "checkBoxLabel");
        Intrinsics.checkNotNullParameter(state, "state");
        this.checkBoxDescription = str;
        this.egdsElementId = str2;
        this.enabled = z14;
        this.errorMessage = str3;
        this.checkBoxLabel = checkBoxLabel;
        this.name = str4;
        this.isRequired = z15;
        this.state = state;
        this.checkedAnalytics = checkedAnalytics;
        this.uncheckedAnalytics = uncheckedAnalytics;
    }

    public static /* synthetic */ EgdsBasicCheckBoxAPI copy$default(EgdsBasicCheckBoxAPI egdsBasicCheckBoxAPI, String str, String str2, boolean z14, String str3, CheckBoxLabel checkBoxLabel, String str4, boolean z15, EGDSCheckBoxState eGDSCheckBoxState, CheckedAnalytics checkedAnalytics, UncheckedAnalytics uncheckedAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = egdsBasicCheckBoxAPI.checkBoxDescription;
        }
        if ((i14 & 2) != 0) {
            str2 = egdsBasicCheckBoxAPI.egdsElementId;
        }
        if ((i14 & 4) != 0) {
            z14 = egdsBasicCheckBoxAPI.enabled;
        }
        if ((i14 & 8) != 0) {
            str3 = egdsBasicCheckBoxAPI.errorMessage;
        }
        if ((i14 & 16) != 0) {
            checkBoxLabel = egdsBasicCheckBoxAPI.checkBoxLabel;
        }
        if ((i14 & 32) != 0) {
            str4 = egdsBasicCheckBoxAPI.name;
        }
        if ((i14 & 64) != 0) {
            z15 = egdsBasicCheckBoxAPI.isRequired;
        }
        if ((i14 & 128) != 0) {
            eGDSCheckBoxState = egdsBasicCheckBoxAPI.state;
        }
        if ((i14 & 256) != 0) {
            checkedAnalytics = egdsBasicCheckBoxAPI.checkedAnalytics;
        }
        if ((i14 & 512) != 0) {
            uncheckedAnalytics = egdsBasicCheckBoxAPI.uncheckedAnalytics;
        }
        CheckedAnalytics checkedAnalytics2 = checkedAnalytics;
        UncheckedAnalytics uncheckedAnalytics2 = uncheckedAnalytics;
        boolean z16 = z15;
        EGDSCheckBoxState eGDSCheckBoxState2 = eGDSCheckBoxState;
        CheckBoxLabel checkBoxLabel2 = checkBoxLabel;
        String str5 = str4;
        return egdsBasicCheckBoxAPI.copy(str, str2, z14, str3, checkBoxLabel2, str5, z16, eGDSCheckBoxState2, checkedAnalytics2, uncheckedAnalytics2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCheckBoxDescription() {
        return this.checkBoxDescription;
    }

    /* renamed from: component10, reason: from getter */
    public final UncheckedAnalytics getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component4, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final CheckBoxLabel getCheckBoxLabel() {
        return this.checkBoxLabel;
    }

    /* renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final EGDSCheckBoxState getState() {
        return this.state;
    }

    /* renamed from: component9, reason: from getter */
    public final CheckedAnalytics getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    @NotNull
    public final EgdsBasicCheckBoxAPI copy(String checkBoxDescription, String egdsElementId, boolean enabled, String errorMessage, @NotNull CheckBoxLabel checkBoxLabel, String name, boolean isRequired, @NotNull EGDSCheckBoxState state, CheckedAnalytics checkedAnalytics, UncheckedAnalytics uncheckedAnalytics) {
        Intrinsics.checkNotNullParameter(checkBoxLabel, "checkBoxLabel");
        Intrinsics.checkNotNullParameter(state, "state");
        return new EgdsBasicCheckBoxAPI(checkBoxDescription, egdsElementId, enabled, errorMessage, checkBoxLabel, name, isRequired, state, checkedAnalytics, uncheckedAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsBasicCheckBoxAPI)) {
            return false;
        }
        EgdsBasicCheckBoxAPI egdsBasicCheckBoxAPI = (EgdsBasicCheckBoxAPI) other;
        return Intrinsics.m123810e(this.checkBoxDescription, egdsBasicCheckBoxAPI.checkBoxDescription) && Intrinsics.m123810e(this.egdsElementId, egdsBasicCheckBoxAPI.egdsElementId) && this.enabled == egdsBasicCheckBoxAPI.enabled && Intrinsics.m123810e(this.errorMessage, egdsBasicCheckBoxAPI.errorMessage) && Intrinsics.m123810e(this.checkBoxLabel, egdsBasicCheckBoxAPI.checkBoxLabel) && Intrinsics.m123810e(this.name, egdsBasicCheckBoxAPI.name) && this.isRequired == egdsBasicCheckBoxAPI.isRequired && this.state == egdsBasicCheckBoxAPI.state && Intrinsics.m123810e(this.checkedAnalytics, egdsBasicCheckBoxAPI.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, egdsBasicCheckBoxAPI.uncheckedAnalytics);
    }

    public final String getCheckBoxDescription() {
        return this.checkBoxDescription;
    }

    @NotNull
    public final CheckBoxLabel getCheckBoxLabel() {
        return this.checkBoxLabel;
    }

    public final CheckedAnalytics getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getName() {
        return this.name;
    }

    @NotNull
    public final EGDSCheckBoxState getState() {
        return this.state;
    }

    public final UncheckedAnalytics getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    public int hashCode() {
        String str = this.checkBoxDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.egdsElementId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str3 = this.errorMessage;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.checkBoxLabel.hashCode()) * 31;
        String str4 = this.name;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isRequired)) * 31) + this.state.hashCode()) * 31;
        CheckedAnalytics checkedAnalytics = this.checkedAnalytics;
        int iHashCode5 = (iHashCode4 + (checkedAnalytics == null ? 0 : checkedAnalytics.hashCode())) * 31;
        UncheckedAnalytics uncheckedAnalytics = this.uncheckedAnalytics;
        return iHashCode5 + (uncheckedAnalytics != null ? uncheckedAnalytics.hashCode() : 0);
    }

    public final boolean isRequired() {
        return this.isRequired;
    }

    @NotNull
    public String toString() {
        return "EgdsBasicCheckBoxAPI(checkBoxDescription=" + this.checkBoxDescription + ", egdsElementId=" + this.egdsElementId + ", enabled=" + this.enabled + ", errorMessage=" + this.errorMessage + ", checkBoxLabel=" + this.checkBoxLabel + ", name=" + this.name + ", isRequired=" + this.isRequired + ", state=" + this.state + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ")";
    }
}
