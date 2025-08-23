package fa1;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInterface.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0011B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m122960d2 = {"Lfa1/g;", "", "", "componentElementText", "componentName", "componentElementName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentElementText", "setComponentElementText", "(Ljava/lang/String;)V", "b", "getComponentName", "setComponentName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getComponentElementName", "setComponentElementName", "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fa1.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class UserInterface {

    /* renamed from: e */
    public static final int f97208e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_element_text")
    public String componentElementText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(GoogleEngageTelemetry.COMPONENT_NAME)
    public String componentName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_element_name")
    public String componentElementName;

    public UserInterface() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInterface)) {
            return false;
        }
        UserInterface userInterface = (UserInterface) other;
        return Intrinsics.m123810e(this.componentElementText, userInterface.componentElementText) && Intrinsics.m123810e(this.componentName, userInterface.componentName) && Intrinsics.m123810e(this.componentElementName, userInterface.componentElementName);
    }

    public int hashCode() {
        String str = this.componentElementText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.componentElementName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserInterface(componentElementText=" + this.componentElementText + ", componentName=" + this.componentName + ", componentElementName=" + this.componentElementName + ")";
    }

    public UserInterface(String str, String str2, String str3) {
        this.componentElementText = str;
        this.componentName = str2;
        this.componentElementName = str3;
    }

    public /* synthetic */ UserInterface(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
