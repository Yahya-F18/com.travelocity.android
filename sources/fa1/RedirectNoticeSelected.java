package fa1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RedirectNoticeSelected.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 02\u00020\u0001:\u00011B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, m122960d2 = {"Lfa1/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Lfa1/c;", "event", "Lfa1/d;", "experience", "", "Lfa1/b;", "errorList", "Lfa1/a;", "additionalContext", "<init>", "(Lfa1/c;Lfa1/d;[Lfa1/b;Lfa1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfa1/c;", "getEvent", "()Lfa1/c;", "setEvent", "(Lfa1/c;)V", "e", "Lfa1/d;", "getExperience", "()Lfa1/d;", "setExperience", "(Lfa1/d;)V", PhoneLaunchActivity.TAG, "[Lfa1/b;", "getErrorList", "()[Lfa1/b;", "setErrorList", "([Lfa1/b;)V", "g", "Lfa1/a;", "getAdditionalContext", "()Lfa1/a;", "setAdditionalContext", "(Lfa1/a;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fa1.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class RedirectNoticeSelected implements Event {

    /* renamed from: i */
    public static final int f97202i = 8;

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
    public ErrorListItem[] errorList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    public RedirectNoticeSelected(@NotNull Event event, @NotNull Experience experience, ErrorListItem[] errorListItemArr, AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.errorList = errorListItemArr;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedirectNoticeSelected)) {
            return false;
        }
        RedirectNoticeSelected redirectNoticeSelected = (RedirectNoticeSelected) other;
        return Intrinsics.m123810e(this.event, redirectNoticeSelected.event) && Intrinsics.m123810e(this.experience, redirectNoticeSelected.experience) && Intrinsics.m123810e(this.errorList, redirectNoticeSelected.errorList) && Intrinsics.m123810e(this.additionalContext, redirectNoticeSelected.additionalContext);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        ErrorListItem[] errorListItemArr = this.errorList;
        int iHashCode2 = (iHashCode + (errorListItemArr == null ? 0 : Arrays.hashCode(errorListItemArr))) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        return iHashCode2 + (additionalContext != null ? additionalContext.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RedirectNoticeSelected(event=" + this.event + ", experience=" + this.experience + ", errorList=" + Arrays.toString(this.errorList) + ", additionalContext=" + this.additionalContext + ")";
    }
}
