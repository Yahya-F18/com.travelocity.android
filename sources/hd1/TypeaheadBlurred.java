package hd1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadBlurred.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001*B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006+"}, m122960d2 = {"Lhd1/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lhd1/b;", "event", "Lhd1/c;", "experience", "Lhd1/a;", "destination", "Lhd1/d;", "typeahead", "<init>", "(Lhd1/b;Lhd1/c;Lhd1/a;Lhd1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhd1/b;", "getEvent", "()Lhd1/b;", "setEvent", "(Lhd1/b;)V", "e", "Lhd1/c;", "getExperience", "()Lhd1/c;", "setExperience", "(Lhd1/c;)V", PhoneLaunchActivity.TAG, "Lhd1/d;", "getTypeahead", "()Lhd1/d;", "setTypeahead", "(Lhd1/d;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hd1.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TypeaheadBlurred implements Event {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("typeahead")
    public Typeahead typeahead;

    public TypeaheadBlurred(@NotNull Event event, @NotNull Experience experience, C31837a c31837a, Typeahead typeahead) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.typeahead = typeahead;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadBlurred)) {
            return false;
        }
        TypeaheadBlurred typeaheadBlurred = (TypeaheadBlurred) other;
        return Intrinsics.m123810e(this.event, typeaheadBlurred.event) && Intrinsics.m123810e(this.experience, typeaheadBlurred.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.typeahead, typeaheadBlurred.typeahead);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 961;
        Typeahead typeahead = this.typeahead;
        return iHashCode + (typeahead == null ? 0 : typeahead.hashCode());
    }

    @NotNull
    public String toString() {
        return "TypeaheadBlurred(event=" + this.event + ", experience=" + this.experience + ", destination=" + ((Object) null) + ", typeahead=" + this.typeahead + ")";
    }
}
