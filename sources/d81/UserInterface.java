package d81;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInterface.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001\u0013B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u0017¨\u0006'"}, m122960d2 = {"Ld81/i;", "", "", "contentId", "", "componentPosition", "componentId", "componentName", "componentPlacement", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getContentId", "setContentId", "(Ljava/lang/String;)V", "b", "I", "getComponentPosition", "setComponentPosition", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getComponentId", "setComponentId", "d", "getComponentName", "setComponentName", "e", "getComponentPlacement", "setComponentPlacement", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d81.i, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class UserInterface {

    /* renamed from: g */
    public static final int f73688g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("content_id")
    public String contentId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_position")
    public int componentPosition;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_id")
    @NotNull
    public String componentId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(GoogleEngageTelemetry.COMPONENT_NAME)
    @NotNull
    public String componentName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_placement")
    public String componentPlacement;

    public UserInterface(String str, int i14, @NotNull String componentId, @NotNull String componentName, String str2) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.contentId = str;
        this.componentPosition = i14;
        this.componentId = componentId;
        this.componentName = componentName;
        this.componentPlacement = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInterface)) {
            return false;
        }
        UserInterface userInterface = (UserInterface) other;
        return Intrinsics.m123810e(this.contentId, userInterface.contentId) && this.componentPosition == userInterface.componentPosition && Intrinsics.m123810e(this.componentId, userInterface.componentId) && Intrinsics.m123810e(this.componentName, userInterface.componentName) && Intrinsics.m123810e(this.componentPlacement, userInterface.componentPlacement);
    }

    public int hashCode() {
        String str = this.contentId;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.componentPosition)) * 31) + this.componentId.hashCode()) * 31) + this.componentName.hashCode()) * 31;
        String str2 = this.componentPlacement;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserInterface(contentId=" + this.contentId + ", componentPosition=" + this.componentPosition + ", componentId=" + this.componentId + ", componentName=" + this.componentName + ", componentPlacement=" + this.componentPlacement + ")";
    }
}
