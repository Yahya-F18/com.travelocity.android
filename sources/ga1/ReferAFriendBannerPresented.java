package ga1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferAFriendBannerPresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001*B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006+"}, m122960d2 = {"Lga1/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lga1/a;", "event", "Lga1/c;", "identifiers", "Lga1/b;", "experience", "Lga1/f;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lga1/a;Lga1/c;Lga1/b;Lga1/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lga1/a;", "getEvent", "()Lga1/a;", "setEvent", "(Lga1/a;)V", "e", "Lga1/c;", "getIdentifiers", "()Lga1/c;", "setIdentifiers", "(Lga1/c;)V", PhoneLaunchActivity.TAG, "Lga1/b;", "getExperience", "()Lga1/b;", "setExperience", "(Lga1/b;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ga1.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ReferAFriendBannerPresented implements Event {

    /* renamed from: h */
    public static final int f108387h = 8;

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

    public ReferAFriendBannerPresented(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C29205f c29205f) {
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
        if (!(other instanceof ReferAFriendBannerPresented)) {
            return false;
        }
        ReferAFriendBannerPresented referAFriendBannerPresented = (ReferAFriendBannerPresented) other;
        return Intrinsics.m123810e(this.event, referAFriendBannerPresented.event) && Intrinsics.m123810e(this.identifiers, referAFriendBannerPresented.identifiers) && Intrinsics.m123810e(this.experience, referAFriendBannerPresented.experience) && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        return ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31;
    }

    @NotNull
    public String toString() {
        return "ReferAFriendBannerPresented(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", request=" + ((Object) null) + ")";
    }

    public /* synthetic */ ReferAFriendBannerPresented(Event event, Identifiers identifiers, Experience experience, C29205f c29205f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, identifiers, experience, (i14 & 8) != 0 ? null : c29205f);
    }
}
