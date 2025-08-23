package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsPriceAlertSwitchCardVM.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b'\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010&R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010&R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b*\u00102R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b-\u00106R+\u0010;\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u00105\u001a\u0004\b+\u0010\u001b\"\u0004\b4\u0010:R+\u0010=\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u00105\u001a\u0004\b)\u0010\u001b\"\u0004\b0\u0010:R+\u0010@\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b,\u0010%\"\u0004\b/\u0010\u0017*\u0004\b>\u0010?R\u0013\u0010B\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b(\u0010A¨\u0006C"}, m122960d2 = {"Lkb2/k1;", "Lkb2/s0;", "", "isEnabled", "", "egdsElementId", "initiallyChecked", "checkedLabel", "uncheckedLabel", "checkedDescription", "uncheckedDescription", "checkedAccessibilityLabel", "uncheckedAccessibilityLabel", "Lke/l;", "checkedAnalytics", "uncheckedAnalytics", "Lza2/c;", "impressionAnalytics", "<init>", "(ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;Lke/l;Lza2/c;)V", "checked", "", "b", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "j", "()Z", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "g", "h", "i", "Lke/l;", "k", "l", "Lza2/c;", "()Lza2/c;", "Ln0/i1;", "m", "Ln0/i1;", "()Ln0/i1;", "isCheckedState", "<set-?>", "n", "(Ljava/lang/String;)V", PillElement.JSON_PROPERTY_LABEL, "o", "contentDescription", "isChecked$delegate", "(Lkb2/k1;)Ljava/lang/Object;", "isChecked", "()Lke/l;", "analytics", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.k1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsPriceAlertSwitchCardVM implements InterfaceC39110s0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean initiallyChecked;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkedLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uncheckedLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String checkedDescription;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String uncheckedDescription;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String checkedAccessibilityLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String uncheckedAccessibilityLabel;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics checkedAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics uncheckedAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionAnalytics impressionAnalytics;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isCheckedState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 label;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 contentDescription;

    public TripsPriceAlertSwitchCardVM(boolean z14, String str, boolean z15, @NotNull String checkedLabel, @NotNull String uncheckedLabel, String str2, String str3, String str4, String str5, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(checkedLabel, "checkedLabel");
        Intrinsics.checkNotNullParameter(uncheckedLabel, "uncheckedLabel");
        this.isEnabled = z14;
        this.egdsElementId = str;
        this.initiallyChecked = z15;
        this.checkedLabel = checkedLabel;
        this.uncheckedLabel = uncheckedLabel;
        this.checkedDescription = str2;
        this.uncheckedDescription = str3;
        this.checkedAccessibilityLabel = str4;
        this.uncheckedAccessibilityLabel = str5;
        this.checkedAnalytics = clientSideAnalytics;
        this.uncheckedAnalytics = clientSideAnalytics2;
        this.impressionAnalytics = clientSideImpressionAnalytics;
        this.isCheckedState = C53513x2.m167685f(Boolean.valueOf(z15), null, 2, null);
        this.label = C53513x2.m167685f("", null, 2, null);
        this.contentDescription = C53513x2.m167685f("", null, 2, null);
        m116726b(z15);
    }

    /* renamed from: a */
    public final void m116725a() {
        m116726b(!m116732h());
    }

    /* renamed from: b */
    public final void m116726b(boolean checked) {
        String str;
        m116735k(checked);
        m116737m(checked ? this.checkedLabel : this.uncheckedLabel);
        String str2 = "";
        if (!checked ? (str = this.uncheckedAccessibilityLabel) != null : (str = this.checkedAccessibilityLabel) != null) {
            str2 = str;
        }
        m116736l(str2);
    }

    /* renamed from: c */
    public final ClientSideAnalytics m116727c() {
        return m116732h() ? this.checkedAnalytics : this.uncheckedAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: d */
    public final String m116728d() {
        return (String) this.contentDescription.getValue();
    }

    /* renamed from: e, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPriceAlertSwitchCardVM)) {
            return false;
        }
        TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM = (TripsPriceAlertSwitchCardVM) other;
        return this.isEnabled == tripsPriceAlertSwitchCardVM.isEnabled && Intrinsics.m123810e(this.egdsElementId, tripsPriceAlertSwitchCardVM.egdsElementId) && this.initiallyChecked == tripsPriceAlertSwitchCardVM.initiallyChecked && Intrinsics.m123810e(this.checkedLabel, tripsPriceAlertSwitchCardVM.checkedLabel) && Intrinsics.m123810e(this.uncheckedLabel, tripsPriceAlertSwitchCardVM.uncheckedLabel) && Intrinsics.m123810e(this.checkedDescription, tripsPriceAlertSwitchCardVM.checkedDescription) && Intrinsics.m123810e(this.uncheckedDescription, tripsPriceAlertSwitchCardVM.uncheckedDescription) && Intrinsics.m123810e(this.checkedAccessibilityLabel, tripsPriceAlertSwitchCardVM.checkedAccessibilityLabel) && Intrinsics.m123810e(this.uncheckedAccessibilityLabel, tripsPriceAlertSwitchCardVM.uncheckedAccessibilityLabel) && Intrinsics.m123810e(this.checkedAnalytics, tripsPriceAlertSwitchCardVM.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, tripsPriceAlertSwitchCardVM.uncheckedAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, tripsPriceAlertSwitchCardVM.impressionAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final ClientSideImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: g */
    public final String m116731g() {
        return (String) this.label.getValue();
    }

    /* renamed from: h */
    public final boolean m116732h() {
        return this.isCheckedState.getValue().booleanValue();
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isEnabled) * 31;
        String str = this.egdsElementId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.initiallyChecked)) * 31) + this.checkedLabel.hashCode()) * 31) + this.uncheckedLabel.hashCode()) * 31;
        String str2 = this.checkedDescription;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uncheckedDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.checkedAccessibilityLabel;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.uncheckedAccessibilityLabel;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.checkedAnalytics;
        int iHashCode7 = (iHashCode6 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.uncheckedAnalytics;
        int iHashCode8 = (iHashCode7 + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = this.impressionAnalytics;
        return iHashCode8 + (clientSideImpressionAnalytics != null ? clientSideImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC53449i1<Boolean> m116733i() {
        return this.isCheckedState;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: k */
    public final void m116735k(boolean z14) {
        this.isCheckedState.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public final void m116736l(String str) {
        this.contentDescription.setValue(str);
    }

    /* renamed from: m */
    public final void m116737m(String str) {
        this.label.setValue(str);
    }

    @NotNull
    public String toString() {
        return "TripsPriceAlertSwitchCardVM(isEnabled=" + this.isEnabled + ", egdsElementId=" + this.egdsElementId + ", initiallyChecked=" + this.initiallyChecked + ", checkedLabel=" + this.checkedLabel + ", uncheckedLabel=" + this.uncheckedLabel + ", checkedDescription=" + this.checkedDescription + ", uncheckedDescription=" + this.uncheckedDescription + ", checkedAccessibilityLabel=" + this.checkedAccessibilityLabel + ", uncheckedAccessibilityLabel=" + this.uncheckedAccessibilityLabel + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
