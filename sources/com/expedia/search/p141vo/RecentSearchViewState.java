package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.EmptyStateListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchViewState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\n\u000b\fR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/search/vo/RecentSearchViewState;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "heading", "", "getHeading", "()Ljava/lang/String;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "Items", "Message", "Loading", "Lcom/expedia/search/vo/RecentSearchViewState$Items;", "Lcom/expedia/search/vo/RecentSearchViewState$Loading;", "Lcom/expedia/search/vo/RecentSearchViewState$Message;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RecentSearchViewState extends Block {

    /* compiled from: RecentSearchViewState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BlockViewType getBlockViewType(@NotNull RecentSearchViewState recentSearchViewState) {
            return BlockViewType.RECENT_SEARCHES;
        }
    }

    /* compiled from: RecentSearchViewState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/search/vo/RecentSearchViewState$Items;", "Lcom/expedia/search/vo/RecentSearchViewState;", "id", "", "heading", "subsections", "", "Lcom/expedia/search/vo/RecentSearchSubsection;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getHeading", "getSubsections", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Items implements RecentSearchViewState {
        public static final int $stable = 0;
        private final String heading;

        @NotNull
        private final String id;

        @NotNull
        private final List<RecentSearchSubsection> subsections;

        public Items(@NotNull String id4, String str, @NotNull List<RecentSearchSubsection> subsections) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(subsections, "subsections");
            this.id = id4;
            this.heading = str;
            this.subsections = subsections;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Items copy$default(Items items, String str, String str2, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = items.id;
            }
            if ((i14 & 2) != 0) {
                str2 = items.heading;
            }
            if ((i14 & 4) != 0) {
                list = items.subsections;
            }
            return items.copy(str, str2, list);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        public final List<RecentSearchSubsection> component3() {
            return this.subsections;
        }

        @NotNull
        public final Items copy(@NotNull String id4, String heading, @NotNull List<RecentSearchSubsection> subsections) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(subsections, "subsections");
            return new Items(id4, heading, subsections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Items)) {
                return false;
            }
            Items items = (Items) other;
            return Intrinsics.m123810e(this.id, items.id) && Intrinsics.m123810e(this.heading, items.heading) && Intrinsics.m123810e(this.subsections, items.subsections);
        }

        @Override // com.expedia.search.p141vo.RecentSearchViewState, com.expedia.bookings.androidcommon.template.block.Block
        public BlockViewType getBlockViewType() {
            return DefaultImpls.getBlockViewType(this);
        }

        @Override // com.expedia.search.p141vo.RecentSearchViewState
        public String getHeading() {
            return this.heading;
        }

        @Override // com.expedia.bookings.androidcommon.template.block.Block
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final List<RecentSearchSubsection> getSubsections() {
            return this.subsections;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.heading;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.subsections.hashCode();
        }

        @NotNull
        public String toString() {
            return "Items(id=" + this.id + ", heading=" + this.heading + ", subsections=" + this.subsections + ")";
        }
    }

    /* compiled from: RecentSearchViewState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/search/vo/RecentSearchViewState$Loading;", "Lcom/expedia/search/vo/RecentSearchViewState;", "id", "", "heading", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getHeading", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loading implements RecentSearchViewState {
        public static final int $stable = 0;
        private final String heading;

        @NotNull
        private final String id;

        public Loading(@NotNull String id4, String str) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            this.heading = str;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = loading.id;
            }
            if ((i14 & 2) != 0) {
                str2 = loading.heading;
            }
            return loading.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        public final Loading copy(@NotNull String id4, String heading) {
            Intrinsics.checkNotNullParameter(id4, "id");
            return new Loading(id4, heading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading loading = (Loading) other;
            return Intrinsics.m123810e(this.id, loading.id) && Intrinsics.m123810e(this.heading, loading.heading);
        }

        @Override // com.expedia.search.p141vo.RecentSearchViewState, com.expedia.bookings.androidcommon.template.block.Block
        public BlockViewType getBlockViewType() {
            return DefaultImpls.getBlockViewType(this);
        }

        @Override // com.expedia.search.p141vo.RecentSearchViewState
        public String getHeading() {
            return this.heading;
        }

        @Override // com.expedia.bookings.androidcommon.template.block.Block
        @NotNull
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.heading;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Loading(id=" + this.id + ", heading=" + this.heading + ")";
        }
    }

    /* compiled from: RecentSearchViewState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/search/vo/RecentSearchViewState$Message;", "Lcom/expedia/search/vo/RecentSearchViewState;", "id", "", "heading", "displayMessage", "Lcom/expedia/bookings/androidcommon/uilistitem/EmptyStateListItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/EmptyStateListItem;)V", "getId", "()Ljava/lang/String;", "getHeading", "getDisplayMessage", "()Lcom/expedia/bookings/androidcommon/uilistitem/EmptyStateListItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Message implements RecentSearchViewState {
        public static final int $stable = 0;

        @NotNull
        private final EmptyStateListItem displayMessage;
        private final String heading;

        @NotNull
        private final String id;

        public Message(@NotNull String id4, String str, @NotNull EmptyStateListItem displayMessage) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(displayMessage, "displayMessage");
            this.id = id4;
            this.heading = str;
            this.displayMessage = displayMessage;
        }

        public static /* synthetic */ Message copy$default(Message message, String str, String str2, EmptyStateListItem emptyStateListItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = message.id;
            }
            if ((i14 & 2) != 0) {
                str2 = message.heading;
            }
            if ((i14 & 4) != 0) {
                emptyStateListItem = message.displayMessage;
            }
            return message.copy(str, str2, emptyStateListItem);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final EmptyStateListItem getDisplayMessage() {
            return this.displayMessage;
        }

        @NotNull
        public final Message copy(@NotNull String id4, String heading, @NotNull EmptyStateListItem displayMessage) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(displayMessage, "displayMessage");
            return new Message(id4, heading, displayMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.id, message.id) && Intrinsics.m123810e(this.heading, message.heading) && Intrinsics.m123810e(this.displayMessage, message.displayMessage);
        }

        @Override // com.expedia.search.p141vo.RecentSearchViewState, com.expedia.bookings.androidcommon.template.block.Block
        public BlockViewType getBlockViewType() {
            return DefaultImpls.getBlockViewType(this);
        }

        @NotNull
        public final EmptyStateListItem getDisplayMessage() {
            return this.displayMessage;
        }

        @Override // com.expedia.search.p141vo.RecentSearchViewState
        public String getHeading() {
            return this.heading;
        }

        @Override // com.expedia.bookings.androidcommon.template.block.Block
        @NotNull
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.heading;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.displayMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(id=" + this.id + ", heading=" + this.heading + ", displayMessage=" + this.displayMessage + ")";
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    BlockViewType getBlockViewType();

    String getHeading();
}
