package tb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingMessagingCardData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\r¨\u0006!"}, m122960d2 = {"Ltb2/c;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "url", "Ltb2/d;", "type", "Lke/l;", "analytics", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ltb2/d;Lke/l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltb2/d;", "getType", "()Ltb2/d;", "d", "Lke/l;", "()Lke/l;", "e", "getAccessibilityLabel", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingMessagingLinkAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String url;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC72060d type;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    public LodgingMessagingLinkAction(String str, String str2, @NotNull EnumC72060d type, ClientSideAnalytics clientSideAnalytics, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.text = str;
        this.url = str2;
        this.type = type;
        this.analytics = clientSideAnalytics;
        this.accessibilityLabel = str3;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingMessagingLinkAction)) {
            return false;
        }
        LodgingMessagingLinkAction lodgingMessagingLinkAction = (LodgingMessagingLinkAction) other;
        return Intrinsics.m123810e(this.text, lodgingMessagingLinkAction.text) && Intrinsics.m123810e(this.url, lodgingMessagingLinkAction.url) && this.type == lodgingMessagingLinkAction.type && Intrinsics.m123810e(this.analytics, lodgingMessagingLinkAction.analytics) && Intrinsics.m123810e(this.accessibilityLabel, lodgingMessagingLinkAction.accessibilityLabel);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        String str3 = this.accessibilityLabel;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingMessagingLinkAction(text=" + this.text + ", url=" + this.url + ", type=" + this.type + ", analytics=" + this.analytics + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }

    public /* synthetic */ LodgingMessagingLinkAction(String str, String str2, EnumC72060d enumC72060d, ClientSideAnalytics clientSideAnalytics, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? EnumC72060d.f288887d : enumC72060d, (i14 & 8) != 0 ? null : clientSideAnalytics, (i14 & 16) != 0 ? null : str3);
    }
}
