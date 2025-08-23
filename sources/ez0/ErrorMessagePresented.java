package ez0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorMessagePresented.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001)B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, m122960d2 = {"Lez0/b;", "Lcom/eg/clickstream/schema_v5/Event;", "Lez0/c;", "event", "Lez0/d;", "experience", "", "Lez0/a;", "errorList", "<init>", "(Lez0/c;Lez0/d;[Lez0/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lez0/c;", "getEvent", "()Lez0/c;", "setEvent", "(Lez0/c;)V", "e", "Lez0/d;", "getExperience", "()Lez0/d;", "setExperience", "(Lez0/d;)V", PhoneLaunchActivity.TAG, "[Lez0/a;", "getErrorList", "()[Lez0/a;", "setErrorList", "([Lez0/a;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ErrorMessagePresented implements Event {

    /* renamed from: h */
    public static final int f94659h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("error_list")
    @NotNull
    public C26121a[] errorList;

    public ErrorMessagePresented(@NotNull Event event, @NotNull Experience experience, @NotNull C26121a[] errorList) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(errorList, "errorList");
        this.event = event;
        this.experience = experience;
        this.errorList = errorList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorMessagePresented)) {
            return false;
        }
        ErrorMessagePresented errorMessagePresented = (ErrorMessagePresented) other;
        return Intrinsics.m123810e(this.event, errorMessagePresented.event) && Intrinsics.m123810e(this.experience, errorMessagePresented.experience) && Intrinsics.m123810e(this.errorList, errorMessagePresented.errorList);
    }

    public int hashCode() {
        return (((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.errorList);
    }

    @NotNull
    public String toString() {
        return "ErrorMessagePresented(event=" + this.event + ", experience=" + this.experience + ", errorList=" + Arrays.toString(this.errorList) + ")";
    }
}
