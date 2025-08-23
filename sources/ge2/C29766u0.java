package ge2;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: PropertyCompareOnboardingController.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001c\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR+\u0010$\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u0011R+\u0010(\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u0011R+\u0010+\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010!\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u0011R+\u00101\u001a\u00020,2\u0006\u0010 \u001a\u00020,8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010!\u001a\u0004\b%\u0010.\"\u0004\b/\u00100R$\u0010\u0019\u001a\u00020\f2\u0006\u00102\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u00103\u001a\u0004\b\u0019\u0010\u000eR$\u0010\u001b\u001a\u00020\f2\u0006\u00102\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u00103\u001a\u0004\b4\u0010\u000eR$\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u00103\u001a\u0004\b-\u0010\u000eR+\u00108\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b6\u0010\u000e\"\u0004\b7\u0010\u0011¨\u00069"}, m122960d2 = {"Lge2/u0;", "", "Ltz2/o;", "experimentProvider", "<init>", "(Ltz2/o;)V", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)V", "b", "", "i", "()Z", "newState", "u", "(Z)V", "enabled", Defaults.ABLY_VERSION_PARAM, "t", "interacted", "q", "expanded", "s", "isFeeInclusivePricing", "r", "isThreeDotsMenuEnabled", "w", PhoneLaunchActivity.TAG, "()V", "Ltz2/o;", "<set-?>", "Ln0/i1;", "d", "o", "showOnboardingFlag", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "m", "isListingVisible", "g", "l", "isCompareToolInteracted", "", "e", "()I", "n", "(I)V", "pdpVisitsCounter", "value", "Z", "k", "showPeekFlag", "j", "p", "isSplitViewExpanded", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ge2.u0 */
/* loaded from: classes19.dex */
public final class C29766u0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showOnboardingFlag;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isListingVisible;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isCompareToolInteracted;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 pdpVisitsCounter;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isFeeInclusivePricing;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isThreeDotsMenuEnabled;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean showPeekFlag;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isSplitViewExpanded;

    public C29766u0(@NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.experimentProvider = experimentProvider;
        Boolean bool = Boolean.FALSE;
        this.showOnboardingFlag = C53513x2.m167685f(bool, null, 2, null);
        Boolean bool2 = Boolean.TRUE;
        this.isListingVisible = C53513x2.m167685f(bool2, null, 2, null);
        this.isCompareToolInteracted = C53513x2.m167685f(bool, null, 2, null);
        this.pdpVisitsCounter = C53513x2.m167685f(0, null, 2, null);
        this.isSplitViewExpanded = C53513x2.m167685f(bool2, null, 2, null);
    }

    /* renamed from: a */
    public final void m88791a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("lodgingComparePreferences", 0);
        Intrinsics.m123812g(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("lodgingCompareOnboardingDisabled", true);
        editorEdit.apply();
        m88792b(context);
    }

    /* renamed from: b */
    public final void m88792b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("lodgingComparePreferences", 0);
        Intrinsics.m123812g(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("peekEnabled", false);
        editorEdit.apply();
        m88812v(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final int m88793c() {
        return ((Number) this.pdpVisitsCounter.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final boolean m88794d() {
        return ((Boolean) this.showOnboardingFlag.getValue()).booleanValue();
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowPeekFlag() {
        return this.showPeekFlag;
    }

    /* renamed from: f */
    public final void m88796f() {
        m88804n(m88793c() + 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final boolean m88797g() {
        return ((Boolean) this.isCompareToolInteracted.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public final boolean m88798h() {
        return ((Boolean) this.isListingVisible.getValue()).booleanValue();
    }

    /* renamed from: i */
    public final boolean m88799i() {
        if (this.isFeeInclusivePricing) {
            return false;
        }
        return this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322573u.getId()).isVariant1() || this.experimentProvider.resolveExperiment(EnumC78671a.f322578v.getId()).isVariant1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final boolean m88800j() {
        return ((Boolean) this.isSplitViewExpanded.getValue()).booleanValue();
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsThreeDotsMenuEnabled() {
        return this.isThreeDotsMenuEnabled;
    }

    /* renamed from: l */
    public final void m88802l(boolean z14) {
        this.isCompareToolInteracted.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public final void m88803m(boolean z14) {
        this.isListingVisible.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public final void m88804n(int i14) {
        this.pdpVisitsCounter.setValue(Integer.valueOf(i14));
    }

    /* renamed from: o */
    public final void m88805o(boolean z14) {
        this.showOnboardingFlag.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public final void m88806p(boolean z14) {
        this.isSplitViewExpanded.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public final void m88807q(boolean interacted) {
        m88802l(interacted);
    }

    /* renamed from: r */
    public final void m88808r(boolean isFeeInclusivePricing) {
        this.isFeeInclusivePricing = isFeeInclusivePricing;
    }

    /* renamed from: s */
    public final void m88809s(boolean expanded) {
        m88806p(expanded);
    }

    /* renamed from: t */
    public final void m88810t(boolean newState) {
        m88803m(newState);
    }

    /* renamed from: u */
    public final void m88811u(boolean newState) {
        if (this.isFeeInclusivePricing) {
            return;
        }
        m88805o(newState);
    }

    /* renamed from: v */
    public final void m88812v(boolean enabled) {
        if (this.isFeeInclusivePricing || !m88794d()) {
            this.showPeekFlag = enabled;
        }
    }

    /* renamed from: w */
    public final void m88813w(boolean isThreeDotsMenuEnabled) {
        this.isThreeDotsMenuEnabled = isThreeDotsMenuEnabled;
    }
}
