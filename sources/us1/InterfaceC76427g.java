package us1;

import as1.AnalyticsUiState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.ConversationModel;
import qs1.EmptyStateModel;
import qs1.ErrorModel;

/* compiled from: ConversationsUiState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lus1/g;", "", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lus1/g$a;", "Lus1/g$b;", "Lus1/g$c;", "Lus1/g$d;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: us1.g */
/* loaded from: classes18.dex */
public interface InterfaceC76427g {

    /* compiled from: ConversationsUiState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lus1/g$a;", "Lus1/g;", "Lqs1/j;", "errorData", "<init>", "(Lqs1/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqs1/j;", "()Lqs1/j;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us1.g$a, reason: from toString */
    public static final /* data */ class Error implements InterfaceC76427g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ErrorModel errorData;

        public Error(ErrorModel errorModel) {
            this.errorData = errorModel;
        }

        /* renamed from: a, reason: from getter */
        public final ErrorModel getErrorData() {
            return this.errorData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m123810e(this.errorData, ((Error) other).errorData);
        }

        public int hashCode() {
            ErrorModel errorModel = this.errorData;
            if (errorModel == null) {
                return 0;
            }
            return errorModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(errorData=" + this.errorData + ")";
        }
    }

    /* compiled from: ConversationsUiState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lus1/g$b;", "Lus1/g;", "", "Lqs1/d;", "conversations", "", "showLoading", "<init>", "(Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getConversations", "()Ljava/util/List;", "b", "Z", "getShowLoading", "()Z", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us1.g$b, reason: from toString */
    public static final /* data */ class Loading implements InterfaceC76427g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ConversationModel> conversations;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean showLoading;

        /* JADX WARN: Multi-variable type inference failed */
        public Loading() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading loading = (Loading) other;
            return Intrinsics.m123810e(this.conversations, loading.conversations) && this.showLoading == loading.showLoading;
        }

        public int hashCode() {
            return (this.conversations.hashCode() * 31) + Boolean.hashCode(this.showLoading);
        }

        @NotNull
        public String toString() {
            return "Loading(conversations=" + this.conversations + ", showLoading=" + this.showLoading + ")";
        }

        public Loading(@NotNull List<ConversationModel> conversations, boolean z14) {
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            this.conversations = conversations;
            this.showLoading = z14;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Loading(List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            list = (i14 & 1) != 0 ? C41063f.m123527n() : list;
            this(list, (i14 & 2) != 0 ? list.isEmpty() : z14);
        }
    }

    /* compiled from: ConversationsUiState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lus1/g$c;", "Lus1/g;", "Lqs1/h;", "emptyState", "Las1/c;", "impressionAnalytics", "<init>", "(Lqs1/h;Las1/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqs1/h;", "getEmptyState", "()Lqs1/h;", "b", "Las1/c;", "getImpressionAnalytics", "()Las1/c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us1.g$c, reason: from toString */
    public static final /* data */ class NoItems implements InterfaceC76427g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EmptyStateModel emptyState;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AnalyticsUiState impressionAnalytics;

        public NoItems(@NotNull EmptyStateModel emptyState, AnalyticsUiState analyticsUiState) {
            Intrinsics.checkNotNullParameter(emptyState, "emptyState");
            this.emptyState = emptyState;
            this.impressionAnalytics = analyticsUiState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoItems)) {
                return false;
            }
            NoItems noItems = (NoItems) other;
            return Intrinsics.m123810e(this.emptyState, noItems.emptyState) && Intrinsics.m123810e(this.impressionAnalytics, noItems.impressionAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.emptyState.hashCode() * 31;
            AnalyticsUiState analyticsUiState = this.impressionAnalytics;
            return iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode());
        }

        @NotNull
        public String toString() {
            return "NoItems(emptyState=" + this.emptyState + ", impressionAnalytics=" + this.impressionAnalytics + ")";
        }
    }

    /* compiled from: ConversationsUiState.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lus1/g$d;", "Lus1/g;", "", "Lqs1/d;", "conversations", "Las1/c;", "impressionAnalytics", "<init>", "(Ljava/util/List;Las1/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getConversations", "()Ljava/util/List;", "b", "Las1/c;", "getImpressionAnalytics", "()Las1/c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us1.g$d, reason: from toString */
    public static final /* data */ class Populated implements InterfaceC76427g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ConversationModel> conversations;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AnalyticsUiState impressionAnalytics;

        public Populated(@NotNull List<ConversationModel> conversations, AnalyticsUiState analyticsUiState) {
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            this.conversations = conversations;
            this.impressionAnalytics = analyticsUiState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Populated)) {
                return false;
            }
            Populated populated = (Populated) other;
            return Intrinsics.m123810e(this.conversations, populated.conversations) && Intrinsics.m123810e(this.impressionAnalytics, populated.impressionAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.conversations.hashCode() * 31;
            AnalyticsUiState analyticsUiState = this.impressionAnalytics;
            return iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode());
        }

        @NotNull
        public String toString() {
            return "Populated(conversations=" + this.conversations + ", impressionAnalytics=" + this.impressionAnalytics + ")";
        }
    }
}
