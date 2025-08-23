package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsHeading;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardHtmlContentFragment;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lyi1/a;", "", "Luk/d$a;", "expando", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lge/g4;", "heading", "<init>", "(Luk/d$a;Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luk/d$a;", "()Luk/d$a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/g4;", "()Lge/g4;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityCardHtml {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ActivityCardHtmlContentFragment.Expando expando;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsHeading heading;

    public ActivityCardHtml(ActivityCardHtmlContentFragment.Expando expando, @NotNull String text, EgdsHeading egdsHeading) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.expando = expando;
        this.text = text;
        this.heading = egdsHeading;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityCardHtmlContentFragment.Expando getExpando() {
        return this.expando;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityCardHtml)) {
            return false;
        }
        ActivityCardHtml activityCardHtml = (ActivityCardHtml) other;
        return Intrinsics.m123810e(this.expando, activityCardHtml.expando) && Intrinsics.m123810e(this.text, activityCardHtml.text) && Intrinsics.m123810e(this.heading, activityCardHtml.heading);
    }

    public int hashCode() {
        ActivityCardHtmlContentFragment.Expando expando = this.expando;
        int iHashCode = (((expando == null ? 0 : expando.hashCode()) * 31) + this.text.hashCode()) * 31;
        EgdsHeading egdsHeading = this.heading;
        return iHashCode + (egdsHeading != null ? egdsHeading.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityCardHtml(expando=" + this.expando + ", text=" + this.text + ", heading=" + this.heading + ")";
    }
}
