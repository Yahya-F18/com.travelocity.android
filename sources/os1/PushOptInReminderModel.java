package os1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg1.ActionCards;
import org.jetbrains.annotations.NotNull;
import vr1.C78266c;

/* compiled from: PushOptInReminderModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u000e¨\u0006\u001c"}, m122960d2 = {"Los1/c;", "", "", "heading", "body", "action01", "action02", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Llg1/a;", "actionsCards", "(Llg1/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: os1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PushOptInReminderModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String body;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String action01;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String action02;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageUrl;

    public PushOptInReminderModel(@NotNull String heading, @NotNull String body, @NotNull String action01, @NotNull String action02, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(action01, "action01");
        Intrinsics.checkNotNullParameter(action02, "action02");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.heading = heading;
        this.body = body;
        this.action01 = action01;
        this.action02 = action02;
        this.imageUrl = imageUrl;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAction01() {
        return this.action01;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAction02() {
        return this.action02;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushOptInReminderModel)) {
            return false;
        }
        PushOptInReminderModel pushOptInReminderModel = (PushOptInReminderModel) other;
        return Intrinsics.m123810e(this.heading, pushOptInReminderModel.heading) && Intrinsics.m123810e(this.body, pushOptInReminderModel.body) && Intrinsics.m123810e(this.action01, pushOptInReminderModel.action01) && Intrinsics.m123810e(this.action02, pushOptInReminderModel.action02) && Intrinsics.m123810e(this.imageUrl, pushOptInReminderModel.imageUrl);
    }

    public int hashCode() {
        return (((((((this.heading.hashCode() * 31) + this.body.hashCode()) * 31) + this.action01.hashCode()) * 31) + this.action02.hashCode()) * 31) + this.imageUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "PushOptInReminderModel(heading=" + this.heading + ", body=" + this.body + ", action01=" + this.action01 + ", action02=" + this.action02 + ", imageUrl=" + this.imageUrl + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PushOptInReminderModel(@NotNull ActionCards actionsCards) {
        Intrinsics.checkNotNullParameter(actionsCards, "actionsCards");
        ActionCards.Heading heading = actionsCards.getHeading();
        String strM245851p = heading != null ? C78266c.m245851p(heading) : null;
        String str = strM245851p == null ? "" : strM245851p;
        List<ActionCards.Body> listM137732a = actionsCards.m137732a();
        String strM245849n = listM137732a != null ? C78266c.m245849n(listM137732a) : null;
        String str2 = strM245849n == null ? "" : strM245849n;
        List<ActionCards.Link> listM137736e = actionsCards.m137736e();
        String strM245850o = listM137736e != null ? C78266c.m245850o(listM137736e, 0) : null;
        String str3 = strM245850o == null ? "" : strM245850o;
        List<ActionCards.Link> listM137736e2 = actionsCards.m137736e();
        String strM245850o2 = listM137736e2 != null ? C78266c.m245850o(listM137736e2, 1) : null;
        String str4 = strM245850o2 == null ? "" : strM245850o2;
        ActionCards.Image image = actionsCards.getImage();
        String strM245841f = image != null ? C78266c.m245841f(image) : null;
        this(str, str2, str3, str4, strM245841f == null ? "" : strM245841f);
    }
}
