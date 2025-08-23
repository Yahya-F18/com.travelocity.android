package ha1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferAFriendBannerSelected.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001*B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006+"}, m122960d2 = {"Lha1/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lha1/a;", "event", "Lha1/c;", "identifiers", "Lha1/b;", "experience", "Lha1/f;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lha1/a;Lha1/c;Lha1/b;Lha1/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lha1/a;", "getEvent", "()Lha1/a;", "setEvent", "(Lha1/a;)V", "e", "Lha1/c;", "getIdentifiers", "()Lha1/c;", "setIdentifiers", "(Lha1/c;)V", PhoneLaunchActivity.TAG, "Lha1/b;", "getExperience", "()Lha1/b;", "setExperience", "(Lha1/b;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ha1.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ReferAFriendBannerSelected implements Event {

    /* renamed from: h */
    public static final int f119046h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("identifiers")
    @NotNull
    public Identifiers identifiers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    public ReferAFriendBannerSelected(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C31658f c31658f) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferAFriendBannerSelected)) {
            return false;
        }
        ReferAFriendBannerSelected referAFriendBannerSelected = (ReferAFriendBannerSelected) other;
        return Intrinsics.m123810e(this.event, referAFriendBannerSelected.event) && Intrinsics.m123810e(this.identifiers, referAFriendBannerSelected.identifiers) && Intrinsics.m123810e(this.experience, referAFriendBannerSelected.experience) && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        return ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31;
    }

    @NotNull
    public String toString() {
        return "ReferAFriendBannerSelected(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", request=" + ((Object) null) + ")";
    }

    public /* synthetic */ ReferAFriendBannerSelected(Event event, Identifiers identifiers, Experience experience, C31658f c31658f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, identifiers, experience, (i14 & 8) != 0 ? null : c31658f);
    }
}
