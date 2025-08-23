package t12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesSignUpData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"Lt12/a;", "", "Lke/l;", "impression", "checkboxCheckedAnalytics", "checkboxUncheckedAnalytics", "navButtonAnalytics", "actionButtonAnalytics", "loginAnalytics", "<init>", "(Lke/l;Lke/l;Lke/l;Lke/l;Lke/l;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "getImpression", "()Lke/l;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SweepstakesSignUpAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics impression;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics checkboxCheckedAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics checkboxUncheckedAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics navButtonAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics actionButtonAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics loginAnalytics;

    public SweepstakesSignUpAnalytics(ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, ClientSideAnalytics clientSideAnalytics3, ClientSideAnalytics clientSideAnalytics4, ClientSideAnalytics clientSideAnalytics5, ClientSideAnalytics clientSideAnalytics6) {
        this.impression = clientSideAnalytics;
        this.checkboxCheckedAnalytics = clientSideAnalytics2;
        this.checkboxUncheckedAnalytics = clientSideAnalytics3;
        this.navButtonAnalytics = clientSideAnalytics4;
        this.actionButtonAnalytics = clientSideAnalytics5;
        this.loginAnalytics = clientSideAnalytics6;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getActionButtonAnalytics() {
        return this.actionButtonAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getCheckboxCheckedAnalytics() {
        return this.checkboxCheckedAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getCheckboxUncheckedAnalytics() {
        return this.checkboxUncheckedAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getLoginAnalytics() {
        return this.loginAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final ClientSideAnalytics getNavButtonAnalytics() {
        return this.navButtonAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesSignUpAnalytics)) {
            return false;
        }
        SweepstakesSignUpAnalytics sweepstakesSignUpAnalytics = (SweepstakesSignUpAnalytics) other;
        return Intrinsics.m123810e(this.impression, sweepstakesSignUpAnalytics.impression) && Intrinsics.m123810e(this.checkboxCheckedAnalytics, sweepstakesSignUpAnalytics.checkboxCheckedAnalytics) && Intrinsics.m123810e(this.checkboxUncheckedAnalytics, sweepstakesSignUpAnalytics.checkboxUncheckedAnalytics) && Intrinsics.m123810e(this.navButtonAnalytics, sweepstakesSignUpAnalytics.navButtonAnalytics) && Intrinsics.m123810e(this.actionButtonAnalytics, sweepstakesSignUpAnalytics.actionButtonAnalytics) && Intrinsics.m123810e(this.loginAnalytics, sweepstakesSignUpAnalytics.loginAnalytics);
    }

    public int hashCode() {
        ClientSideAnalytics clientSideAnalytics = this.impression;
        int iHashCode = (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.checkboxCheckedAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics3 = this.checkboxUncheckedAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics3 == null ? 0 : clientSideAnalytics3.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics4 = this.navButtonAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics4 == null ? 0 : clientSideAnalytics4.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics5 = this.actionButtonAnalytics;
        int iHashCode5 = (iHashCode4 + (clientSideAnalytics5 == null ? 0 : clientSideAnalytics5.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics6 = this.loginAnalytics;
        return iHashCode5 + (clientSideAnalytics6 != null ? clientSideAnalytics6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SweepstakesSignUpAnalytics(impression=" + this.impression + ", checkboxCheckedAnalytics=" + this.checkboxCheckedAnalytics + ", checkboxUncheckedAnalytics=" + this.checkboxUncheckedAnalytics + ", navButtonAnalytics=" + this.navButtonAnalytics + ", actionButtonAnalytics=" + this.actionButtonAnalytics + ", loginAnalytics=" + this.loginAnalytics + ")";
    }
}
