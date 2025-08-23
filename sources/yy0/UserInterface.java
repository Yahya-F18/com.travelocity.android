package yy0;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInterface.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001\u0013B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u0017¨\u0006'"}, m122960d2 = {"Lyy0/j;", "", "", "componentName", "componentId", "", "componentPosition", "contentId", "componentPlacement", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentName", "setComponentName", "(Ljava/lang/String;)V", "b", "getComponentId", "setComponentId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getComponentPosition", "setComponentPosition", "(I)V", "d", "getContentId", "setContentId", "e", "getComponentPlacement", "setComponentPlacement", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yy0.j, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class UserInterface {

    /* renamed from: g */
    public static final int f356395g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(GoogleEngageTelemetry.COMPONENT_NAME)
    @NotNull
    public String componentName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_id")
    @NotNull
    public String componentId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_position")
    public int componentPosition;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("content_id")
    @NotNull
    public String contentId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_placement")
    public String componentPlacement;

    public UserInterface(@NotNull String componentName, @NotNull String componentId, int i14, @NotNull String contentId, String str) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        this.componentName = componentName;
        this.componentId = componentId;
        this.componentPosition = i14;
        this.contentId = contentId;
        this.componentPlacement = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInterface)) {
            return false;
        }
        UserInterface userInterface = (UserInterface) other;
        return Intrinsics.m123810e(this.componentName, userInterface.componentName) && Intrinsics.m123810e(this.componentId, userInterface.componentId) && this.componentPosition == userInterface.componentPosition && Intrinsics.m123810e(this.contentId, userInterface.contentId) && Intrinsics.m123810e(this.componentPlacement, userInterface.componentPlacement);
    }

    public int hashCode() {
        int iHashCode = ((((((this.componentName.hashCode() * 31) + this.componentId.hashCode()) * 31) + Integer.hashCode(this.componentPosition)) * 31) + this.contentId.hashCode()) * 31;
        String str = this.componentPlacement;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "UserInterface(componentName=" + this.componentName + ", componentId=" + this.componentId + ", componentPosition=" + this.componentPosition + ", contentId=" + this.contentId + ", componentPlacement=" + this.componentPlacement + ")";
    }
}
