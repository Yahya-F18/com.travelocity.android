package fj1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityMessageTile;

/* compiled from: ActivitySearchResult.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b\u0018\u0010&¨\u0006'"}, m122960d2 = {"Lfj1/e;", "", "Lwk/s4$e;", IconElement.JSON_PROPERTY_ICON, "Lwk/s4$f;", "mark", "Lwk/s4$h;", "title", "Lwk/s4$g;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lwk/s4$a;", "action", "<init>", "(Lwk/s4$e;Lwk/s4$f;Lwk/s4$h;Lwk/s4$g;Lwk/s4$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwk/s4$e;", "b", "()Lwk/s4$e;", "Lwk/s4$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwk/s4$f;", "Lwk/s4$h;", "e", "()Lwk/s4$h;", "d", "Lwk/s4$g;", "()Lwk/s4$g;", "Lwk/s4$a;", "()Lwk/s4$a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityMessageCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ActivityMessageTile.Icon icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityMessageTile.Mark mark;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityMessageTile.Title title;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityMessageTile.Subtitle subtitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActivityMessageTile.Action action;

    public ActivityMessageCard(ActivityMessageTile.Icon icon, ActivityMessageTile.Mark mark, ActivityMessageTile.Title title, ActivityMessageTile.Subtitle subtitle, ActivityMessageTile.Action action) {
        this.icon = icon;
        this.mark = mark;
        this.title = title;
        this.subtitle = subtitle;
        this.action = action;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityMessageTile.Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityMessageTile.Icon getIcon() {
        return this.icon;
    }

    /* renamed from: c, reason: from getter */
    public final ActivityMessageTile.Mark getMark() {
        return this.mark;
    }

    /* renamed from: d, reason: from getter */
    public final ActivityMessageTile.Subtitle getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: e, reason: from getter */
    public final ActivityMessageTile.Title getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityMessageCard)) {
            return false;
        }
        ActivityMessageCard activityMessageCard = (ActivityMessageCard) other;
        return Intrinsics.m123810e(this.icon, activityMessageCard.icon) && Intrinsics.m123810e(this.mark, activityMessageCard.mark) && Intrinsics.m123810e(this.title, activityMessageCard.title) && Intrinsics.m123810e(this.subtitle, activityMessageCard.subtitle) && Intrinsics.m123810e(this.action, activityMessageCard.action);
    }

    public int hashCode() {
        ActivityMessageTile.Icon icon = this.icon;
        int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
        ActivityMessageTile.Mark mark = this.mark;
        int iHashCode2 = (iHashCode + (mark == null ? 0 : mark.hashCode())) * 31;
        ActivityMessageTile.Title title = this.title;
        int iHashCode3 = (iHashCode2 + (title == null ? 0 : title.hashCode())) * 31;
        ActivityMessageTile.Subtitle subtitle = this.subtitle;
        int iHashCode4 = (iHashCode3 + (subtitle == null ? 0 : subtitle.hashCode())) * 31;
        ActivityMessageTile.Action action = this.action;
        return iHashCode4 + (action != null ? action.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityMessageCard(icon=" + this.icon + ", mark=" + this.mark + ", title=" + this.title + ", subtitle=" + this.subtitle + ", action=" + this.action + ")";
    }
}
