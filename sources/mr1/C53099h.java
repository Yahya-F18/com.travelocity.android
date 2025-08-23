package mr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import mr1.AbstractC53096e;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: LodgingPropertySignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lmr1/h;", "Lvj0/c;", "Lmr1/e$f;", "Lmr1/h$a;", "payload", "<init>", "(Lmr1/h$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmr1/h$a;", "()Lmr1/h$a;", "b", "Lmr1/e$f;", "()Lmr1/e$f;", "topic", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mr1.h */
/* loaded from: classes18.dex */
public final class C53099h implements InterfaceC77834c<AbstractC53096e.f, OpenCalendarPayload> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OpenCalendarPayload payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC53096e.f topic;

    /* compiled from: LodgingPropertySignals.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lmr1/h$a;", "", "Lmd0/w23;", "searchCriteriaInput", "", "lodgingTemplate", "<init>", "(Lmd0/w23;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/w23;", "b", "()Lmd0/w23;", "Ljava/lang/String;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mr1.h$a, reason: from toString */
    public static final /* data */ class OpenCalendarPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearchCriteriaInput searchCriteriaInput;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String lodgingTemplate;

        public OpenCalendarPayload(@NotNull PropertySearchCriteriaInput searchCriteriaInput, @NotNull String lodgingTemplate) {
            Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
            Intrinsics.checkNotNullParameter(lodgingTemplate, "lodgingTemplate");
            this.searchCriteriaInput = searchCriteriaInput;
            this.lodgingTemplate = lodgingTemplate;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLodgingTemplate() {
            return this.lodgingTemplate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PropertySearchCriteriaInput getSearchCriteriaInput() {
            return this.searchCriteriaInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenCalendarPayload)) {
                return false;
            }
            OpenCalendarPayload openCalendarPayload = (OpenCalendarPayload) other;
            return Intrinsics.m123810e(this.searchCriteriaInput, openCalendarPayload.searchCriteriaInput) && Intrinsics.m123810e(this.lodgingTemplate, openCalendarPayload.lodgingTemplate);
        }

        public int hashCode() {
            return (this.searchCriteriaInput.hashCode() * 31) + this.lodgingTemplate.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenCalendarPayload(searchCriteriaInput=" + this.searchCriteriaInput + ", lodgingTemplate=" + this.lodgingTemplate + ")";
        }
    }

    public C53099h(@NotNull OpenCalendarPayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.topic = AbstractC53096e.f.f212931a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public OpenCalendarPayload getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC53096e.f getTopic() {
        return this.topic;
    }
}
