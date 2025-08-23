package hp1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b!\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010\u0015R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b-\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b.\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b/\u0010\u0015R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b%\u0010\u0015¨\u00060"}, m122960d2 = {"Lhp1/g;", "", "Lhp1/h;", "eventName", "", "", "errors", "Lhp1/b;", "componentElementText", "Lhp1/a;", "formAttributes", "eventActionLocation", "Lhp1/e;", "filterItemList", "formVersion", "formName", "actionReason", "errorName", "<init>", "(Lhp1/h;Ljava/util/List;Lhp1/b;Lhp1/a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhp1/h;", PhoneLaunchActivity.TAG, "()Lhp1/h;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhp1/b;", "()Lhp1/b;", "Lhp1/a;", "h", "()Lhp1/a;", "e", "Ljava/lang/String;", "g", "j", "i", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SmartFormTrackingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC32703h eventName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<String> errors;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC32697b componentElementText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FormAttributes formAttributes;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String eventActionLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<SmartFormSideSheetFilterItem> filterItemList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String formVersion;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String formName;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String actionReason;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String errorName;

    public SmartFormTrackingData() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getActionReason() {
        return this.actionReason;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC32697b getComponentElementText() {
        return this.componentElementText;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorName() {
        return this.errorName;
    }

    /* renamed from: d */
    public final List<String> m96868d() {
        return this.errors;
    }

    /* renamed from: e, reason: from getter */
    public final String getEventActionLocation() {
        return this.eventActionLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormTrackingData)) {
            return false;
        }
        SmartFormTrackingData smartFormTrackingData = (SmartFormTrackingData) other;
        return this.eventName == smartFormTrackingData.eventName && Intrinsics.m123810e(this.errors, smartFormTrackingData.errors) && this.componentElementText == smartFormTrackingData.componentElementText && Intrinsics.m123810e(this.formAttributes, smartFormTrackingData.formAttributes) && Intrinsics.m123810e(this.eventActionLocation, smartFormTrackingData.eventActionLocation) && Intrinsics.m123810e(this.filterItemList, smartFormTrackingData.filterItemList) && Intrinsics.m123810e(this.formVersion, smartFormTrackingData.formVersion) && Intrinsics.m123810e(this.formName, smartFormTrackingData.formName) && Intrinsics.m123810e(this.actionReason, smartFormTrackingData.actionReason) && Intrinsics.m123810e(this.errorName, smartFormTrackingData.errorName);
    }

    /* renamed from: f, reason: from getter */
    public final EnumC32703h getEventName() {
        return this.eventName;
    }

    /* renamed from: g */
    public final List<SmartFormSideSheetFilterItem> m96871g() {
        return this.filterItemList;
    }

    /* renamed from: h, reason: from getter */
    public final FormAttributes getFormAttributes() {
        return this.formAttributes;
    }

    public int hashCode() {
        EnumC32703h enumC32703h = this.eventName;
        int iHashCode = (enumC32703h == null ? 0 : enumC32703h.hashCode()) * 31;
        List<String> list = this.errors;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        EnumC32697b enumC32697b = this.componentElementText;
        int iHashCode3 = (iHashCode2 + (enumC32697b == null ? 0 : enumC32697b.hashCode())) * 31;
        FormAttributes formAttributes = this.formAttributes;
        int iHashCode4 = (iHashCode3 + (formAttributes == null ? 0 : formAttributes.hashCode())) * 31;
        String str = this.eventActionLocation;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<SmartFormSideSheetFilterItem> list2 = this.filterItemList;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.formVersion;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formName;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.actionReason;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorName;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getFormName() {
        return this.formName;
    }

    /* renamed from: j, reason: from getter */
    public final String getFormVersion() {
        return this.formVersion;
    }

    @NotNull
    public String toString() {
        return "SmartFormTrackingData(eventName=" + this.eventName + ", errors=" + this.errors + ", componentElementText=" + this.componentElementText + ", formAttributes=" + this.formAttributes + ", eventActionLocation=" + this.eventActionLocation + ", filterItemList=" + this.filterItemList + ", formVersion=" + this.formVersion + ", formName=" + this.formName + ", actionReason=" + this.actionReason + ", errorName=" + this.errorName + ")";
    }

    public SmartFormTrackingData(EnumC32703h enumC32703h, List<String> list, EnumC32697b enumC32697b, FormAttributes formAttributes, String str, List<SmartFormSideSheetFilterItem> list2, String str2, String str3, String str4, String str5) {
        this.eventName = enumC32703h;
        this.errors = list;
        this.componentElementText = enumC32697b;
        this.formAttributes = formAttributes;
        this.eventActionLocation = str;
        this.filterItemList = list2;
        this.formVersion = str2;
        this.formName = str3;
        this.actionReason = str4;
        this.errorName = str5;
    }

    public /* synthetic */ SmartFormTrackingData(EnumC32703h enumC32703h, List list, EnumC32697b enumC32697b, FormAttributes formAttributes, String str, List list2, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : enumC32703h, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : enumC32697b, (i14 & 8) != 0 ? null : formAttributes, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? null : list2, (i14 & 64) != 0 ? null : str2, (i14 & 128) != 0 ? null : str3, (i14 & 256) != 0 ? null : str4, (i14 & 512) != 0 ? null : str5);
    }
}
