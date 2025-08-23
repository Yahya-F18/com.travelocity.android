package com.expedia.flights.results.common;

import e52.AbstractC24049c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.InsuranceCriteriaFragment;

/* compiled from: ListingActionFlowProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\n\u000b\fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/results/common/ExpandoListingFlowData;", "", "layoutPosition", "", "getLayoutPosition", "()I", "jcid", "", "getJcid", "()Ljava/lang/String;", "OnToggleExpand", "OnFlightAction", "OnTogglePMP", "Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnFlightAction;", "Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnToggleExpand;", "Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnTogglePMP;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ExpandoListingFlowData {
    String getJcid();

    int getLayoutPosition();

    /* compiled from: ListingActionFlowProvider.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnFlightAction;", "Lcom/expedia/flights/results/common/ExpandoListingFlowData;", "Le52/c;", "action", "", "layoutPosition", "", "jcid", "<init>", "(Le52/c;ILjava/lang/String;)V", "component1", "()Le52/c;", "component2", "()I", "component3", "()Ljava/lang/String;", "copy", "(Le52/c;ILjava/lang/String;)Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnFlightAction;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Le52/c;", "getAction", "I", "getLayoutPosition", "Ljava/lang/String;", "getJcid", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnFlightAction implements ExpandoListingFlowData {
        public static final int $stable = AbstractC24049c.f84814b;

        @NotNull
        private final AbstractC24049c action;
        private final String jcid;
        private final int layoutPosition;

        public OnFlightAction(@NotNull AbstractC24049c action, int i14, String str) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.layoutPosition = i14;
            this.jcid = str;
        }

        public static /* synthetic */ OnFlightAction copy$default(OnFlightAction onFlightAction, AbstractC24049c abstractC24049c, int i14, String str, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                abstractC24049c = onFlightAction.action;
            }
            if ((i15 & 2) != 0) {
                i14 = onFlightAction.layoutPosition;
            }
            if ((i15 & 4) != 0) {
                str = onFlightAction.jcid;
            }
            return onFlightAction.copy(abstractC24049c, i14, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final AbstractC24049c getAction() {
            return this.action;
        }

        /* renamed from: component2, reason: from getter */
        public final int getLayoutPosition() {
            return this.layoutPosition;
        }

        /* renamed from: component3, reason: from getter */
        public final String getJcid() {
            return this.jcid;
        }

        @NotNull
        public final OnFlightAction copy(@NotNull AbstractC24049c action, int layoutPosition, String jcid) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new OnFlightAction(action, layoutPosition, jcid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightAction)) {
                return false;
            }
            OnFlightAction onFlightAction = (OnFlightAction) other;
            return Intrinsics.m123810e(this.action, onFlightAction.action) && this.layoutPosition == onFlightAction.layoutPosition && Intrinsics.m123810e(this.jcid, onFlightAction.jcid);
        }

        @NotNull
        public final AbstractC24049c getAction() {
            return this.action;
        }

        @Override // com.expedia.flights.results.common.ExpandoListingFlowData
        public String getJcid() {
            return this.jcid;
        }

        @Override // com.expedia.flights.results.common.ExpandoListingFlowData
        public int getLayoutPosition() {
            return this.layoutPosition;
        }

        public int hashCode() {
            int iHashCode = ((this.action.hashCode() * 31) + Integer.hashCode(this.layoutPosition)) * 31;
            String str = this.jcid;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnFlightAction(action=" + this.action + ", layoutPosition=" + this.layoutPosition + ", jcid=" + this.jcid + ")";
        }

        public /* synthetic */ OnFlightAction(AbstractC24049c abstractC24049c, int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractC24049c, i14, (i15 & 4) != 0 ? null : str);
        }
    }

    /* compiled from: ListingActionFlowProvider.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnToggleExpand;", "Lcom/expedia/flights/results/common/ExpandoListingFlowData;", "isExpanded", "", "layoutPosition", "", "jcid", "", "offerId", "<init>", "(ZILjava/lang/String;Ljava/lang/String;)V", "()Z", "getLayoutPosition", "()I", "getJcid", "()Ljava/lang/String;", "getOfferId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnToggleExpand implements ExpandoListingFlowData {
        public static final int $stable = 0;
        private final boolean isExpanded;
        private final String jcid;
        private final int layoutPosition;
        private final String offerId;

        public OnToggleExpand(boolean z14, int i14, String str, String str2) {
            this.isExpanded = z14;
            this.layoutPosition = i14;
            this.jcid = str;
            this.offerId = str2;
        }

        public static /* synthetic */ OnToggleExpand copy$default(OnToggleExpand onToggleExpand, boolean z14, int i14, String str, String str2, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                z14 = onToggleExpand.isExpanded;
            }
            if ((i15 & 2) != 0) {
                i14 = onToggleExpand.layoutPosition;
            }
            if ((i15 & 4) != 0) {
                str = onToggleExpand.jcid;
            }
            if ((i15 & 8) != 0) {
                str2 = onToggleExpand.offerId;
            }
            return onToggleExpand.copy(z14, i14, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsExpanded() {
            return this.isExpanded;
        }

        /* renamed from: component2, reason: from getter */
        public final int getLayoutPosition() {
            return this.layoutPosition;
        }

        /* renamed from: component3, reason: from getter */
        public final String getJcid() {
            return this.jcid;
        }

        /* renamed from: component4, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        @NotNull
        public final OnToggleExpand copy(boolean isExpanded, int layoutPosition, String jcid, String offerId) {
            return new OnToggleExpand(isExpanded, layoutPosition, jcid, offerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnToggleExpand)) {
                return false;
            }
            OnToggleExpand onToggleExpand = (OnToggleExpand) other;
            return this.isExpanded == onToggleExpand.isExpanded && this.layoutPosition == onToggleExpand.layoutPosition && Intrinsics.m123810e(this.jcid, onToggleExpand.jcid) && Intrinsics.m123810e(this.offerId, onToggleExpand.offerId);
        }

        @Override // com.expedia.flights.results.common.ExpandoListingFlowData
        public String getJcid() {
            return this.jcid;
        }

        @Override // com.expedia.flights.results.common.ExpandoListingFlowData
        public int getLayoutPosition() {
            return this.layoutPosition;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.isExpanded) * 31) + Integer.hashCode(this.layoutPosition)) * 31;
            String str = this.jcid;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.offerId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final boolean isExpanded() {
            return this.isExpanded;
        }

        @NotNull
        public String toString() {
            return "OnToggleExpand(isExpanded=" + this.isExpanded + ", layoutPosition=" + this.layoutPosition + ", jcid=" + this.jcid + ", offerId=" + this.offerId + ")";
        }

        public /* synthetic */ OnToggleExpand(boolean z14, int i14, String str, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(z14, i14, (i15 & 4) != 0 ? null : str, (i15 & 8) != 0 ? null : str2);
        }
    }

    /* compiled from: ListingActionFlowProvider.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012JF\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b&\u0010\u0012¨\u0006'"}, m122960d2 = {"Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnTogglePMP;", "Lcom/expedia/flights/results/common/ExpandoListingFlowData;", "", "toggledOn", "Llq/bg;", "action", "", "jcidOrToken", "", "layoutPosition", "jcid", "<init>", "(ZLlq/bg;Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Z", "component2", "()Llq/bg;", "component3", "()Ljava/lang/String;", "component4", "()I", "component5", "copy", "(ZLlq/bg;Ljava/lang/String;ILjava/lang/String;)Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnTogglePMP;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getToggledOn", "Llq/bg;", "getAction", "Ljava/lang/String;", "getJcidOrToken", "I", "getLayoutPosition", "getJcid", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnTogglePMP implements ExpandoListingFlowData {
        public static final int $stable = 8;

        @NotNull
        private final InsuranceCriteriaFragment action;
        private final String jcid;
        private final String jcidOrToken;
        private final int layoutPosition;
        private final boolean toggledOn;

        public OnTogglePMP(boolean z14, @NotNull InsuranceCriteriaFragment action, String str, int i14, String str2) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.toggledOn = z14;
            this.action = action;
            this.jcidOrToken = str;
            this.layoutPosition = i14;
            this.jcid = str2;
        }

        public static /* synthetic */ OnTogglePMP copy$default(OnTogglePMP onTogglePMP, boolean z14, InsuranceCriteriaFragment insuranceCriteriaFragment, String str, int i14, String str2, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                z14 = onTogglePMP.toggledOn;
            }
            if ((i15 & 2) != 0) {
                insuranceCriteriaFragment = onTogglePMP.action;
            }
            if ((i15 & 4) != 0) {
                str = onTogglePMP.jcidOrToken;
            }
            if ((i15 & 8) != 0) {
                i14 = onTogglePMP.layoutPosition;
            }
            if ((i15 & 16) != 0) {
                str2 = onTogglePMP.jcid;
            }
            String str3 = str2;
            String str4 = str;
            return onTogglePMP.copy(z14, insuranceCriteriaFragment, str4, i14, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getToggledOn() {
            return this.toggledOn;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final InsuranceCriteriaFragment getAction() {
            return this.action;
        }

        /* renamed from: component3, reason: from getter */
        public final String getJcidOrToken() {
            return this.jcidOrToken;
        }

        /* renamed from: component4, reason: from getter */
        public final int getLayoutPosition() {
            return this.layoutPosition;
        }

        /* renamed from: component5, reason: from getter */
        public final String getJcid() {
            return this.jcid;
        }

        @NotNull
        public final OnTogglePMP copy(boolean toggledOn, @NotNull InsuranceCriteriaFragment action, String jcidOrToken, int layoutPosition, String jcid) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new OnTogglePMP(toggledOn, action, jcidOrToken, layoutPosition, jcid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTogglePMP)) {
                return false;
            }
            OnTogglePMP onTogglePMP = (OnTogglePMP) other;
            return this.toggledOn == onTogglePMP.toggledOn && Intrinsics.m123810e(this.action, onTogglePMP.action) && Intrinsics.m123810e(this.jcidOrToken, onTogglePMP.jcidOrToken) && this.layoutPosition == onTogglePMP.layoutPosition && Intrinsics.m123810e(this.jcid, onTogglePMP.jcid);
        }

        @NotNull
        public final InsuranceCriteriaFragment getAction() {
            return this.action;
        }

        @Override // com.expedia.flights.results.common.ExpandoListingFlowData
        public String getJcid() {
            return this.jcid;
        }

        public final String getJcidOrToken() {
            return this.jcidOrToken;
        }

        @Override // com.expedia.flights.results.common.ExpandoListingFlowData
        public int getLayoutPosition() {
            return this.layoutPosition;
        }

        public final boolean getToggledOn() {
            return this.toggledOn;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.toggledOn) * 31) + this.action.hashCode()) * 31;
            String str = this.jcidOrToken;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.layoutPosition)) * 31;
            String str2 = this.jcid;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnTogglePMP(toggledOn=" + this.toggledOn + ", action=" + this.action + ", jcidOrToken=" + this.jcidOrToken + ", layoutPosition=" + this.layoutPosition + ", jcid=" + this.jcid + ")";
        }

        public /* synthetic */ OnTogglePMP(boolean z14, InsuranceCriteriaFragment insuranceCriteriaFragment, String str, int i14, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(z14, insuranceCriteriaFragment, str, i14, (i15 & 16) != 0 ? null : str2);
        }
    }
}
