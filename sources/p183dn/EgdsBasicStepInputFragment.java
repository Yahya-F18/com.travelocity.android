package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsBasicStepInputFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b \u0010$R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b!\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b%\u0010\u0013¨\u0006*"}, m122960d2 = {"Ldn/d5;", "Lma/m0;", "", "decreaseText", "egdsElementId", "increaseText", Element.JSON_PROPERTY_KEY, PillElement.JSON_PROPERTY_LABEL, "", "max", "min", "step", "subLabel", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "k", "I", "l", "m", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.d5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EgdsBasicStepInputFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String decreaseText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String increaseText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String key;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer max;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer min;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int step;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String subLabel;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final int value;

    public EgdsBasicStepInputFragment(String str, String str2, String str3, String str4, @NotNull String label, Integer num, Integer num2, int i14, String str5, int i15) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.decreaseText = str;
        this.egdsElementId = str2;
        this.increaseText = str3;
        this.key = str4;
        this.label = label;
        this.max = num;
        this.min = num2;
        this.step = i14;
        this.subLabel = str5;
        this.value = i15;
    }

    /* renamed from: a, reason: from getter */
    public final String getDecreaseText() {
        return this.decreaseText;
    }

    /* renamed from: b, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: c, reason: from getter */
    public final String getIncreaseText() {
        return this.increaseText;
    }

    /* renamed from: d, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsBasicStepInputFragment)) {
            return false;
        }
        EgdsBasicStepInputFragment egdsBasicStepInputFragment = (EgdsBasicStepInputFragment) other;
        return Intrinsics.m123810e(this.decreaseText, egdsBasicStepInputFragment.decreaseText) && Intrinsics.m123810e(this.egdsElementId, egdsBasicStepInputFragment.egdsElementId) && Intrinsics.m123810e(this.increaseText, egdsBasicStepInputFragment.increaseText) && Intrinsics.m123810e(this.key, egdsBasicStepInputFragment.key) && Intrinsics.m123810e(this.label, egdsBasicStepInputFragment.label) && Intrinsics.m123810e(this.max, egdsBasicStepInputFragment.max) && Intrinsics.m123810e(this.min, egdsBasicStepInputFragment.min) && this.step == egdsBasicStepInputFragment.step && Intrinsics.m123810e(this.subLabel, egdsBasicStepInputFragment.subLabel) && this.value == egdsBasicStepInputFragment.value;
    }

    /* renamed from: f, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* renamed from: g, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    /* renamed from: h, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    public int hashCode() {
        String str = this.decreaseText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.increaseText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.key;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.label.hashCode()) * 31;
        Integer num = this.max;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.min;
        int iHashCode6 = (((iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.step)) * 31;
        String str5 = this.subLabel;
        return ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + Integer.hashCode(this.value);
    }

    /* renamed from: i, reason: from getter */
    public final String getSubLabel() {
        return this.subLabel;
    }

    /* renamed from: j, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "EgdsBasicStepInputFragment(decreaseText=" + this.decreaseText + ", egdsElementId=" + this.egdsElementId + ", increaseText=" + this.increaseText + ", key=" + this.key + ", label=" + this.label + ", max=" + this.max + ", min=" + this.min + ", step=" + this.step + ", subLabel=" + this.subLabel + ", value=" + this.value + ")";
    }
}
