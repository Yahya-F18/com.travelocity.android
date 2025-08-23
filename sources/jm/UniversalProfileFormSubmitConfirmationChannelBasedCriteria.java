package jm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.m30;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileFormSubmitConfirmationChannelBasedCriteria.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ljm/u1;", "Lma/m0;", "", "__typename", "fieldIdentifier", "", "Lmd0/m30;", "channels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.u1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileFormSubmitConfirmationChannelBasedCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String fieldIdentifier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<m30> channels;

    /* JADX WARN: Multi-variable type inference failed */
    public UniversalProfileFormSubmitConfirmationChannelBasedCriteria(@NotNull String __typename, String str, @NotNull List<? extends m30> channels) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(channels, "channels");
        this.__typename = __typename;
        this.fieldIdentifier = str;
        this.channels = channels;
    }

    @NotNull
    /* renamed from: a */
    public final List<m30> m111283a() {
        return this.channels;
    }

    /* renamed from: b, reason: from getter */
    public final String getFieldIdentifier() {
        return this.fieldIdentifier;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileFormSubmitConfirmationChannelBasedCriteria)) {
            return false;
        }
        UniversalProfileFormSubmitConfirmationChannelBasedCriteria universalProfileFormSubmitConfirmationChannelBasedCriteria = (UniversalProfileFormSubmitConfirmationChannelBasedCriteria) other;
        return Intrinsics.m123810e(this.__typename, universalProfileFormSubmitConfirmationChannelBasedCriteria.__typename) && Intrinsics.m123810e(this.fieldIdentifier, universalProfileFormSubmitConfirmationChannelBasedCriteria.fieldIdentifier) && Intrinsics.m123810e(this.channels, universalProfileFormSubmitConfirmationChannelBasedCriteria.channels);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.fieldIdentifier;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.channels.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileFormSubmitConfirmationChannelBasedCriteria(__typename=" + this.__typename + ", fieldIdentifier=" + this.fieldIdentifier + ", channels=" + this.channels + ")";
    }
}
