package x11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpArticlePresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00010B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lx11/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lx11/b;", "event", "Lx11/c;", "experience", "Lx11/a;", "article", "Lx11/e;", "workFlowList", "<init>", "(Lx11/b;Lx11/c;Lx11/a;Lx11/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx11/b;", "getEvent", "()Lx11/b;", "setEvent", "(Lx11/b;)V", "e", "Lx11/c;", "getExperience", "()Lx11/c;", "setExperience", "(Lx11/c;)V", PhoneLaunchActivity.TAG, "Lx11/a;", "getArticle", "()Lx11/a;", "setArticle", "(Lx11/a;)V", "g", "Lx11/e;", "getWorkFlowList", "()Lx11/e;", "setWorkFlowList", "(Lx11/e;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x11.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class HelpArticlePresented implements Event {

    /* renamed from: i */
    public static final int f336651i = 8;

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

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("work_flow_list")
    public WorkFlowList workFlowList;

    public HelpArticlePresented(@NotNull Event event, @NotNull Experience experience, @NotNull Article article, WorkFlowList workFlowList) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(article, "article");
        this.event = event;
        this.experience = experience;
        this.article = article;
        this.workFlowList = workFlowList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpArticlePresented)) {
            return false;
        }
        HelpArticlePresented helpArticlePresented = (HelpArticlePresented) other;
        return Intrinsics.m123810e(this.event, helpArticlePresented.event) && Intrinsics.m123810e(this.experience, helpArticlePresented.experience) && Intrinsics.m123810e(this.article, helpArticlePresented.article) && Intrinsics.m123810e(this.workFlowList, helpArticlePresented.workFlowList);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.article.hashCode()) * 31;
        WorkFlowList workFlowList = this.workFlowList;
        return iHashCode + (workFlowList == null ? 0 : workFlowList.hashCode());
    }

    @NotNull
    public String toString() {
        return "HelpArticlePresented(event=" + this.event + ", experience=" + this.experience + ", article=" + this.article + ", workFlowList=" + this.workFlowList + ")";
    }
}
