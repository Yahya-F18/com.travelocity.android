package ee3;

import androidx.compose.p019ui.focus.InterfaceC3114f0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamSliderTextInputs.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00128\b\u0002\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010/R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010,\u001a\u0004\b+\u0010\u0018\"\u0004\b0\u0010/R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b(\u0010\u0018\"\u0004\b2\u0010/R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108RR\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00109\u001a\u0004\b1\u0010:\"\u0004\b;\u0010<R$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010,\u001a\u0004\b3\u0010\u0018\"\u0004\b=\u0010/R$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010,\u001a\u0004\b>\u0010\u0018\"\u0004\b?\u0010/¨\u0006@"}, m122960d2 = {"Lee3/b;", "", "", "value", "limit", "defaultLimit", "", PillElement.JSON_PROPERTY_LABEL, "boundedValueString", "boundedAccessibility", "", "readOnly", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Landroidx/compose/ui/focus/f0;", "state", "", "focusCleared", Element.JSON_PROPERTY_KEY, "template", "<init>", "(FFFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "l", "()F", "m", "(F)V", "b", "i", "setLimit", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "setDefaultLimit", "d", "Ljava/lang/String;", "h", "setLabel", "(Ljava/lang/String;)V", "setBoundedValueString", PhoneLaunchActivity.TAG, "setBoundedAccessibility", "g", "Z", "j", "()Z", "setReadOnly", "(Z)V", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "setFocusCleared", "(Lkotlin/jvm/functions/Function2;)V", "setKey", "k", "setTemplate", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ee3.b, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class SliderTextInputData {

    /* renamed from: k */
    public static final int f88063k = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public float value;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public float limit;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public float defaultLimit;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public String boundedValueString;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public String boundedAccessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public boolean readOnly;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public Function2<? super Float, ? super InterfaceC3114f0, Unit> focusCleared;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public String key;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public String template;

    public SliderTextInputData(float f14, float f15, float f16, @NotNull String label, String str, String str2, boolean z14, @NotNull Function2<? super Float, ? super InterfaceC3114f0, Unit> focusCleared, String str3, String str4) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(focusCleared, "focusCleared");
        this.value = f14;
        this.limit = f15;
        this.defaultLimit = f16;
        this.label = label;
        this.boundedValueString = str;
        this.boundedAccessibility = str2;
        this.readOnly = z14;
        this.focusCleared = focusCleared;
        this.key = str3;
        this.template = str4;
    }

    /* renamed from: b */
    public static final Unit m72960b(float f14, InterfaceC3114f0 interfaceC3114f0) {
        Intrinsics.checkNotNullParameter(interfaceC3114f0, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: c, reason: from getter */
    public final String getBoundedAccessibility() {
        return this.boundedAccessibility;
    }

    /* renamed from: d, reason: from getter */
    public final String getBoundedValueString() {
        return this.boundedValueString;
    }

    /* renamed from: e, reason: from getter */
    public final float getDefaultLimit() {
        return this.defaultLimit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SliderTextInputData)) {
            return false;
        }
        SliderTextInputData sliderTextInputData = (SliderTextInputData) other;
        return Float.compare(this.value, sliderTextInputData.value) == 0 && Float.compare(this.limit, sliderTextInputData.limit) == 0 && Float.compare(this.defaultLimit, sliderTextInputData.defaultLimit) == 0 && Intrinsics.m123810e(this.label, sliderTextInputData.label) && Intrinsics.m123810e(this.boundedValueString, sliderTextInputData.boundedValueString) && Intrinsics.m123810e(this.boundedAccessibility, sliderTextInputData.boundedAccessibility) && this.readOnly == sliderTextInputData.readOnly && Intrinsics.m123810e(this.focusCleared, sliderTextInputData.focusCleared) && Intrinsics.m123810e(this.key, sliderTextInputData.key) && Intrinsics.m123810e(this.template, sliderTextInputData.template);
    }

    @NotNull
    /* renamed from: f */
    public final Function2<Float, InterfaceC3114f0, Unit> m72964f() {
        return this.focusCleared;
    }

    /* renamed from: g, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.value) * 31) + Float.hashCode(this.limit)) * 31) + Float.hashCode(this.defaultLimit)) * 31) + this.label.hashCode()) * 31;
        String str = this.boundedValueString;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.boundedAccessibility;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31) + this.focusCleared.hashCode()) * 31;
        String str3 = this.key;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.template;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final float getLimit() {
        return this.limit;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: k, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    /* renamed from: l, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    /* renamed from: m */
    public final void m72971m(float f14) {
        this.value = f14;
    }

    @NotNull
    public String toString() {
        return "SliderTextInputData(value=" + this.value + ", limit=" + this.limit + ", defaultLimit=" + this.defaultLimit + ", label=" + this.label + ", boundedValueString=" + this.boundedValueString + ", boundedAccessibility=" + this.boundedAccessibility + ", readOnly=" + this.readOnly + ", focusCleared=" + this.focusCleared + ", key=" + this.key + ", template=" + this.template + ")";
    }

    public /* synthetic */ SliderTextInputData(float f14, float f15, float f16, String str, String str2, String str3, boolean z14, Function2 function2, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, str, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? null : str3, (i14 & 64) != 0 ? false : z14, (i14 & 128) != 0 ? new Function2() { // from class: ee3.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SliderTextInputData.m72960b(((Float) obj).floatValue(), (InterfaceC3114f0) obj2);
            }
        } : function2, (i14 & 256) != 0 ? null : str4, (i14 & 512) != 0 ? null : str5);
    }
}
