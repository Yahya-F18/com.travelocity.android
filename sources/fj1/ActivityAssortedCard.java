package fj1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityAssortedTile;

/* compiled from: ActivitySearchResult.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfj1/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lwk/p$c;", "onLinkClickAction", "<init>", "(Ljava/lang/String;Lwk/p$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/p$c;", "()Lwk/p$c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityAssortedCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityAssortedTile.OnActivityLinkClickAction onLinkClickAction;

    public ActivityAssortedCard(String str, ActivityAssortedTile.OnActivityLinkClickAction onActivityLinkClickAction) {
        this.text = str;
        this.onLinkClickAction = onActivityLinkClickAction;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityAssortedTile.OnActivityLinkClickAction getOnLinkClickAction() {
        return this.onLinkClickAction;
    }

    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityAssortedCard)) {
            return false;
        }
        ActivityAssortedCard activityAssortedCard = (ActivityAssortedCard) other;
        return Intrinsics.m123810e(this.text, activityAssortedCard.text) && Intrinsics.m123810e(this.onLinkClickAction, activityAssortedCard.onLinkClickAction);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ActivityAssortedTile.OnActivityLinkClickAction onActivityLinkClickAction = this.onLinkClickAction;
        return iHashCode + (onActivityLinkClickAction != null ? onActivityLinkClickAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityAssortedCard(text=" + this.text + ", onLinkClickAction=" + this.onLinkClickAction + ")";
    }
}
