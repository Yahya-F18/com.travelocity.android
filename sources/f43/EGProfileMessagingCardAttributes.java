package f43;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGProfileMessagingCardAttributes.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lf43/a;", "", "", "heading", "", "", "secondaries", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f43.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGProfileMessagingCardAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<CharSequence> secondaries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DrawableResource.ResIdHolder icon;

    /* JADX WARN: Multi-variable type inference failed */
    public EGProfileMessagingCardAttributes(String str, List<? extends CharSequence> list, DrawableResource.ResIdHolder resIdHolder) {
        this.heading = str;
        this.secondaries = list;
        this.icon = resIdHolder;
    }

    /* renamed from: a, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: b, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: c */
    public final List<CharSequence> m78488c() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGProfileMessagingCardAttributes)) {
            return false;
        }
        EGProfileMessagingCardAttributes eGProfileMessagingCardAttributes = (EGProfileMessagingCardAttributes) other;
        return Intrinsics.m123810e(this.heading, eGProfileMessagingCardAttributes.heading) && Intrinsics.m123810e(this.secondaries, eGProfileMessagingCardAttributes.secondaries) && Intrinsics.m123810e(this.icon, eGProfileMessagingCardAttributes.icon);
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CharSequence> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        return iHashCode2 + (resIdHolder != null ? resIdHolder.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGProfileMessagingCardAttributes(heading=" + this.heading + ", secondaries=" + this.secondaries + ", icon=" + this.icon + ")";
    }
}
