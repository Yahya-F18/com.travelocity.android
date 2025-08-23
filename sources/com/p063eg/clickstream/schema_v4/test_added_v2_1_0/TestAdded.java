package com.p063eg.clickstream.schema_v4.test_added_v2_1_0;

import com.p063eg.clickstream.schema_v4.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TestAdded.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/TestAdded;", "Lcom/eg/clickstream/schema_v4/Event;", "event", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Event;", "experience", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Experience;", "searchRequest", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/SearchRequest;", "<init>", "(Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Event;Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Experience;Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/SearchRequest;)V", "getEvent", "()Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Event;", "setEvent", "(Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Event;)V", "getExperience", "()Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Experience;", "setExperience", "(Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Experience;)V", "getSearchRequest", "()Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/SearchRequest;", "setSearchRequest", "(Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/SearchRequest;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class TestAdded implements Event {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("event")
    @NotNull
    private Event event;

    @InterfaceC55851c("experience")
    @NotNull
    private Experience experience;

    @InterfaceC55851c("search_request")
    private SearchRequest searchRequest;

    /* compiled from: TestAdded.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/TestAdded$Builder;", "", "event", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Event;", "experience", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Experience;", "<init>", "(Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Event;Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Experience;)V", "searchRequest", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/SearchRequest;", "build", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/TestAdded;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private Event event;

        @NotNull
        private Experience experience;
        private SearchRequest searchRequest;

        public Builder(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.experience = experience;
        }

        @NotNull
        public final TestAdded build() {
            return new TestAdded(this.event, this.experience, this.searchRequest);
        }

        @NotNull
        public final Builder event(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            return this;
        }

        @NotNull
        public final Builder experience(@NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.experience = experience;
            return this;
        }

        @NotNull
        public final Builder searchRequest(SearchRequest searchRequest) {
            this.searchRequest = searchRequest;
            return this;
        }
    }

    /* compiled from: TestAdded.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/TestAdded$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/TestAdded$Builder;", "event", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Event;", "experience", "Lcom/eg/clickstream/schema_v4/test_added_v2_1_0/Experience;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new Builder(event, experience);
        }

        private Companion() {
        }
    }

    public TestAdded(@NotNull Event event, @NotNull Experience experience, SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.searchRequest = searchRequest;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Event event, @NotNull Experience experience) {
        return INSTANCE.builder(event, experience);
    }

    public static /* synthetic */ TestAdded copy$default(TestAdded testAdded, Event event, Experience experience, SearchRequest searchRequest, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = testAdded.event;
        }
        if ((i14 & 2) != 0) {
            experience = testAdded.experience;
        }
        if ((i14 & 4) != 0) {
            searchRequest = testAdded.searchRequest;
        }
        return testAdded.copy(event, experience, searchRequest);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    /* renamed from: component3, reason: from getter */
    public final SearchRequest getSearchRequest() {
        return this.searchRequest;
    }

    @NotNull
    public final TestAdded copy(@NotNull Event event, @NotNull Experience experience, SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        return new TestAdded(event, experience, searchRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestAdded)) {
            return false;
        }
        TestAdded testAdded = (TestAdded) other;
        return Intrinsics.m123810e(this.event, testAdded.event) && Intrinsics.m123810e(this.experience, testAdded.experience) && Intrinsics.m123810e(this.searchRequest, testAdded.searchRequest);
    }

    @NotNull
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    public final SearchRequest getSearchRequest() {
        return this.searchRequest;
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        SearchRequest searchRequest = this.searchRequest;
        return iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode());
    }

    public final void setEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<set-?>");
        this.event = event;
    }

    public final void setExperience(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<set-?>");
        this.experience = experience;
    }

    public final void setSearchRequest(SearchRequest searchRequest) {
        this.searchRequest = searchRequest;
    }

    @NotNull
    public String toString() {
        return "TestAdded(event=" + this.event + ", experience=" + this.experience + ", searchRequest=" + this.searchRequest + ")";
    }

    public /* synthetic */ TestAdded(Event event, Experience experience, SearchRequest searchRequest, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, experience, (i14 & 4) != 0 ? null : searchRequest);
    }
}
