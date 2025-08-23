package z11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpArticleSearchSubmitted.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, m122960d2 = {"Lz11/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lz11/b;", "event", "Lz11/c;", "experience", "Lz11/a;", "article", "<init>", "(Lz11/b;Lz11/c;Lz11/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lz11/b;", "getEvent", "()Lz11/b;", "setEvent", "(Lz11/b;)V", "e", "Lz11/c;", "getExperience", "()Lz11/c;", "setExperience", "(Lz11/c;)V", PhoneLaunchActivity.TAG, "Lz11/a;", "getArticle", "()Lz11/a;", "setArticle", "(Lz11/a;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z11.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class HelpArticleSearchSubmitted implements Event {

    /* renamed from: h */
    public static final int f357001h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("article")
    @NotNull
    public Article article;

    public HelpArticleSearchSubmitted(@NotNull Event event, @NotNull Experience experience, @NotNull Article article) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(article, "article");
        this.event = event;
        this.experience = experience;
        this.article = article;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpArticleSearchSubmitted)) {
            return false;
        }
        HelpArticleSearchSubmitted helpArticleSearchSubmitted = (HelpArticleSearchSubmitted) other;
        return Intrinsics.m123810e(this.event, helpArticleSearchSubmitted.event) && Intrinsics.m123810e(this.experience, helpArticleSearchSubmitted.experience) && Intrinsics.m123810e(this.article, helpArticleSearchSubmitted.article);
    }

    public int hashCode() {
        return (((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.article.hashCode();
    }

    @NotNull
    public String toString() {
        return "HelpArticleSearchSubmitted(event=" + this.event + ", experience=" + this.experience + ", article=" + this.article + ")";
    }
}
