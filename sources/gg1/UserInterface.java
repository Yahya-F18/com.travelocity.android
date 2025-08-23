package gg1;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInterface.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\u0012\u0017B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u0016R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lgg1/d;", "", "", "componentName", "componentElementName", "componentElementText", "", "componentItemCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentName", "setComponentName", "(Ljava/lang/String;)V", "b", "getComponentElementName", "setComponentElementName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getComponentElementText", "setComponentElementText", "d", "Ljava/lang/Integer;", "getComponentItemCount", "()Ljava/lang/Integer;", "setComponentItemCount", "(Ljava/lang/Integer;)V", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg1.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class UserInterface {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f111682f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(GoogleEngageTelemetry.COMPONENT_NAME)
    public String componentName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_element_name")
    public String componentElementName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_element_text")
    public String componentElementText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("component_item_count")
    public Integer componentItemCount;

    /* compiled from: UserInterface.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgg1/d$a;", "", "<init>", "()V", "", "componentElementText", "b", "(Ljava/lang/String;)Lgg1/d$a;", "", "componentItemCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Integer;)Lgg1/d$a;", "Lgg1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgg1/d;", "Ljava/lang/String;", "componentName", "componentElementName", "d", "Ljava/lang/Integer;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg1.d$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String componentName;

        /* renamed from: b, reason: from kotlin metadata */
        public String componentElementName;

        /* renamed from: c, reason: from kotlin metadata */
        public String componentElementText;

        /* renamed from: d, reason: from kotlin metadata */
        public Integer componentItemCount;

        @NotNull
        /* renamed from: a */
        public final UserInterface m89318a() {
            return new UserInterface(this.componentName, this.componentElementName, this.componentElementText, this.componentItemCount);
        }

        @NotNull
        /* renamed from: b */
        public final a m89319b(String componentElementText) {
            this.componentElementText = componentElementText;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m89320c(Integer componentItemCount) {
            this.componentItemCount = componentItemCount;
            return this;
        }
    }

    /* compiled from: UserInterface.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lgg1/d$b;", "", "<init>", "()V", "Lgg1/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgg1/d$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg1.d$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m89321a() {
            return new a();
        }

        public Companion() {
        }
    }

    public UserInterface() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInterface)) {
            return false;
        }
        UserInterface userInterface = (UserInterface) other;
        return Intrinsics.m123810e(this.componentName, userInterface.componentName) && Intrinsics.m123810e(this.componentElementName, userInterface.componentElementName) && Intrinsics.m123810e(this.componentElementText, userInterface.componentElementText) && Intrinsics.m123810e(this.componentItemCount, userInterface.componentItemCount);
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentElementName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.componentElementText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.componentItemCount;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserInterface(componentName=" + this.componentName + ", componentElementName=" + this.componentElementName + ", componentElementText=" + this.componentElementText + ", componentItemCount=" + this.componentItemCount + ")";
    }

    public UserInterface(String str, String str2, String str3, Integer num) {
        this.componentName = str;
        this.componentElementName = str2;
        this.componentElementText = str3;
        this.componentItemCount = num;
    }

    public /* synthetic */ UserInterface(String str, String str2, String str3, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : num);
    }
}
