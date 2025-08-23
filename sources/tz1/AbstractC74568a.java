package tz1;

import bo.DirectFeedbackPageFragment;
import bo.DirectFeedbackPagesFragment;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PromptState.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\u0006\n\u000bB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Ltz1/a;", "", "Lbo/i$a;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "<init>", "(Lbo/i$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbo/i$a;", "()Lbo/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "Ltz1/a$a;", "Ltz1/a$b;", "Ltz1/a$c;", "Ltz1/a$d;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC74568a {

    /* renamed from: a, reason: from kotlin metadata */
    public final DirectFeedbackPagesFragment.Page page;

    /* compiled from: PromptState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ltz1/a$a;", "Ltz1/a;", "Lbo/i$a;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "apiKey", "Lbo/a$a;", "follow", "<init>", "(Lbo/i$a;Ljava/lang/String;Lbo/a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lbo/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbo/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lbo/a$a;", "()Lbo/a$a;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz1.a$a, reason: from toString */
    public static final /* data */ class ArkoseProtect extends AbstractC74568a {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DirectFeedbackPagesFragment.Page page;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String apiKey;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DirectFeedbackPageFragment.Action follow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ArkoseProtect(DirectFeedbackPagesFragment.Page page, @NotNull String apiKey, @NotNull DirectFeedbackPageFragment.Action follow) {
            super(page, null);
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(follow, "follow");
            this.page = page;
            this.apiKey = apiKey;
            this.follow = follow;
        }

        @Override // tz1.AbstractC74568a
        /* renamed from: a, reason: from getter */
        public DirectFeedbackPagesFragment.Page getPage() {
            return this.page;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getApiKey() {
            return this.apiKey;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final DirectFeedbackPageFragment.Action getFollow() {
            return this.follow;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ArkoseProtect)) {
                return false;
            }
            ArkoseProtect arkoseProtect = (ArkoseProtect) other;
            return Intrinsics.m123810e(this.page, arkoseProtect.page) && Intrinsics.m123810e(this.apiKey, arkoseProtect.apiKey) && Intrinsics.m123810e(this.follow, arkoseProtect.follow);
        }

        public int hashCode() {
            DirectFeedbackPagesFragment.Page page = this.page;
            return ((((page == null ? 0 : page.hashCode()) * 31) + this.apiKey.hashCode()) * 31) + this.follow.hashCode();
        }

        @NotNull
        public String toString() {
            return "ArkoseProtect(page=" + this.page + ", apiKey=" + this.apiKey + ", follow=" + this.follow + ")";
        }
    }

    /* compiled from: PromptState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltz1/a$b;", "Ltz1/a;", "Lbo/i$a;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "<init>", "(Lbo/i$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lbo/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbo/i$a;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz1.a$b, reason: from toString */
    public static final /* data */ class Error extends AbstractC74568a {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DirectFeedbackPagesFragment.Page page;

        public Error(DirectFeedbackPagesFragment.Page page) {
            super(page, null);
            this.page = page;
        }

        @Override // tz1.AbstractC74568a
        /* renamed from: a, reason: from getter */
        public DirectFeedbackPagesFragment.Page getPage() {
            return this.page;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m123810e(this.page, ((Error) other).page);
        }

        public int hashCode() {
            DirectFeedbackPagesFragment.Page page = this.page;
            if (page == null) {
                return 0;
            }
            return page.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(page=" + this.page + ")";
        }
    }

    /* compiled from: PromptState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltz1/a$c;", "Ltz1/a;", "Lbo/i$a;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "<init>", "(Lbo/i$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lbo/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbo/i$a;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz1.a$c, reason: from toString */
    public static final /* data */ class Loading extends AbstractC74568a {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DirectFeedbackPagesFragment.Page page;

        public Loading(DirectFeedbackPagesFragment.Page page) {
            super(page, null);
            this.page = page;
        }

        @Override // tz1.AbstractC74568a
        /* renamed from: a, reason: from getter */
        public DirectFeedbackPagesFragment.Page getPage() {
            return this.page;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.m123810e(this.page, ((Loading) other).page);
        }

        public int hashCode() {
            DirectFeedbackPagesFragment.Page page = this.page;
            if (page == null) {
                return 0;
            }
            return page.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(page=" + this.page + ")";
        }
    }

    /* compiled from: PromptState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltz1/a$d;", "Ltz1/a;", "Lbo/i$a;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "<init>", "(Lbo/i$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lbo/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbo/i$a;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz1.a$d, reason: from toString */
    public static final /* data */ class Ready extends AbstractC74568a {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DirectFeedbackPagesFragment.Page page;

        public Ready(DirectFeedbackPagesFragment.Page page) {
            super(page, null);
            this.page = page;
        }

        @Override // tz1.AbstractC74568a
        /* renamed from: a, reason: from getter */
        public DirectFeedbackPagesFragment.Page getPage() {
            return this.page;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && Intrinsics.m123810e(this.page, ((Ready) other).page);
        }

        public int hashCode() {
            DirectFeedbackPagesFragment.Page page = this.page;
            if (page == null) {
                return 0;
            }
            return page.hashCode();
        }

        @NotNull
        public String toString() {
            return "Ready(page=" + this.page + ")";
        }
    }

    public /* synthetic */ AbstractC74568a(DirectFeedbackPagesFragment.Page page, DefaultConstructorMarker defaultConstructorMarker) {
        this(page);
    }

    /* renamed from: a, reason: from getter */
    public DirectFeedbackPagesFragment.Page getPage() {
        return this.page;
    }

    public AbstractC74568a(DirectFeedbackPagesFragment.Page page) {
        this.page = page;
    }
}
