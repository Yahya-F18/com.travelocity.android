package r11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpArticleCategorySelected.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 02\u00020\u0001:\u00011B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, m122960d2 = {"Lr11/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lr11/c;", "event", "Lr11/d;", "experience", "Lr11/a;", "article", "", "Lr11/b;", "contentCardList", "<init>", "(Lr11/c;Lr11/d;Lr11/a;[Lr11/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lr11/c;", "getEvent", "()Lr11/c;", "setEvent", "(Lr11/c;)V", "e", "Lr11/d;", "getExperience", "()Lr11/d;", "setExperience", "(Lr11/d;)V", PhoneLaunchActivity.TAG, "Lr11/a;", "getArticle", "()Lr11/a;", "setArticle", "(Lr11/a;)V", "g", "[Lr11/b;", "getContentCardList", "()[Lr11/b;", "setContentCardList", "([Lr11/b;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r11.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class HelpArticleCategorySelected implements Event {

    /* renamed from: i */
    public static final int f253501i = 8;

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
    public Article article;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("content_card_list")
    public ContentCardListItem[] contentCardList;

    public HelpArticleCategorySelected(@NotNull Event event, @NotNull Experience experience, Article article, ContentCardListItem[] contentCardListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.article = article;
        this.contentCardList = contentCardListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpArticleCategorySelected)) {
            return false;
        }
        HelpArticleCategorySelected helpArticleCategorySelected = (HelpArticleCategorySelected) other;
        return Intrinsics.m123810e(this.event, helpArticleCategorySelected.event) && Intrinsics.m123810e(this.experience, helpArticleCategorySelected.experience) && Intrinsics.m123810e(this.article, helpArticleCategorySelected.article) && Intrinsics.m123810e(this.contentCardList, helpArticleCategorySelected.contentCardList);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        Article article = this.article;
        int iHashCode2 = (iHashCode + (article == null ? 0 : article.hashCode())) * 31;
        ContentCardListItem[] contentCardListItemArr = this.contentCardList;
        return iHashCode2 + (contentCardListItemArr != null ? Arrays.hashCode(contentCardListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "HelpArticleCategorySelected(event=" + this.event + ", experience=" + this.experience + ", article=" + this.article + ", contentCardList=" + Arrays.toString(this.contentCardList) + ")";
    }
}
