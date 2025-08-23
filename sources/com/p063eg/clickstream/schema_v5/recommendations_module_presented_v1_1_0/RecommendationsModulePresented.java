package com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0;

import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendationsModulePresented.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0002)*B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006+"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsModulePresented;", "Lcom/eg/clickstream/schema_v5/Event;", "event", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Experience;", "recommendationModule", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationModule;", "<init>", "(Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Event;Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Identifiers;Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Experience;Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationModule;)V", "getEvent", "()Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Event;", "setEvent", "(Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Event;)V", "getIdentifiers", "()Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Identifiers;", "setIdentifiers", "(Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Identifiers;)V", "getExperience", "()Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Experience;", "setExperience", "(Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Experience;)V", "getRecommendationModule", "()Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationModule;", "setRecommendationModule", "(Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationModule;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class RecommendationsModulePresented implements Event {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("event")
    @NotNull
    private Event event;

    @InterfaceC55851c("experience")
    @NotNull
    private Experience experience;

    @InterfaceC55851c("identifiers")
    @NotNull
    private Identifiers identifiers;

    @InterfaceC55851c("recommendation_module")
    @NotNull
    private RecommendationModule recommendationModule;

    /* compiled from: RecommendationsModulePresented.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsModulePresented$Builder;", "", "event", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Experience;", "recommendationModule", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationModule;", "<init>", "(Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Event;Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Identifiers;Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Experience;Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationModule;)V", "build", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsModulePresented;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private Event event;

        @NotNull
        private Experience experience;

        @NotNull
        private Identifiers identifiers;

        @NotNull
        private RecommendationModule recommendationModule;

        public Builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull RecommendationModule recommendationModule) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(recommendationModule, "recommendationModule");
            this.event = event;
            this.identifiers = identifiers;
            this.experience = experience;
            this.recommendationModule = recommendationModule;
        }

        @NotNull
        public final RecommendationsModulePresented build() {
            return new RecommendationsModulePresented(this.event, this.identifiers, this.experience, this.recommendationModule);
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
        public final Builder identifiers(@NotNull Identifiers identifiers) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            this.identifiers = identifiers;
            return this;
        }

        @NotNull
        public final Builder recommendationModule(@NotNull RecommendationModule recommendationModule) {
            Intrinsics.checkNotNullParameter(recommendationModule, "recommendationModule");
            this.recommendationModule = recommendationModule;
            return this;
        }
    }

    /* compiled from: RecommendationsModulePresented.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsModulePresented$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsModulePresented$Builder;", "event", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/Experience;", "recommendationModule", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationModule;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull RecommendationModule recommendationModule) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(recommendationModule, "recommendationModule");
            return new Builder(event, identifiers, experience, recommendationModule);
        }

        private Companion() {
        }
    }

    public RecommendationsModulePresented(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull RecommendationModule recommendationModule) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(recommendationModule, "recommendationModule");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.recommendationModule = recommendationModule;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull RecommendationModule recommendationModule) {
        return INSTANCE.builder(event, identifiers, experience, recommendationModule);
    }

    public static /* synthetic */ RecommendationsModulePresented copy$default(RecommendationsModulePresented recommendationsModulePresented, Event event, Identifiers identifiers, Experience experience, RecommendationModule recommendationModule, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = recommendationsModulePresented.event;
        }
        if ((i14 & 2) != 0) {
            identifiers = recommendationsModulePresented.identifiers;
        }
        if ((i14 & 4) != 0) {
            experience = recommendationsModulePresented.experience;
        }
        if ((i14 & 8) != 0) {
            recommendationModule = recommendationsModulePresented.recommendationModule;
        }
        return recommendationsModulePresented.copy(event, identifiers, experience, recommendationModule);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final RecommendationModule getRecommendationModule() {
        return this.recommendationModule;
    }

    @NotNull
    public final RecommendationsModulePresented copy(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull RecommendationModule recommendationModule) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(recommendationModule, "recommendationModule");
        return new RecommendationsModulePresented(event, identifiers, experience, recommendationModule);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationsModulePresented)) {
            return false;
        }
        RecommendationsModulePresented recommendationsModulePresented = (RecommendationsModulePresented) other;
        return Intrinsics.m123810e(this.event, recommendationsModulePresented.event) && Intrinsics.m123810e(this.identifiers, recommendationsModulePresented.identifiers) && Intrinsics.m123810e(this.experience, recommendationsModulePresented.experience) && Intrinsics.m123810e(this.recommendationModule, recommendationsModulePresented.recommendationModule);
    }

    @NotNull
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    public final RecommendationModule getRecommendationModule() {
        return this.recommendationModule;
    }

    public int hashCode() {
        return (((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31) + this.recommendationModule.hashCode();
    }

    public final void setEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<set-?>");
        this.event = event;
    }

    public final void setExperience(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<set-?>");
        this.experience = experience;
    }

    public final void setIdentifiers(@NotNull Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(identifiers, "<set-?>");
        this.identifiers = identifiers;
    }

    public final void setRecommendationModule(@NotNull RecommendationModule recommendationModule) {
        Intrinsics.checkNotNullParameter(recommendationModule, "<set-?>");
        this.recommendationModule = recommendationModule;
    }

    @NotNull
    public String toString() {
        return "RecommendationsModulePresented(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", recommendationModule=" + this.recommendationModule + ")";
    }
}
