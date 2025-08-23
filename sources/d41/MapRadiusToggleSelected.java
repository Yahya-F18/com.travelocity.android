package d41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapRadiusToggleSelected.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000223B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00064"}, m122960d2 = {"Ld41/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Ld41/b;", "event", "Ld41/d;", "identifiers", "Ld41/c;", "experience", "Ld41/g;", ReqResponseLog.KEY_REQUEST, "Ld41/a;", "additionalContext", "<init>", "(Ld41/b;Ld41/d;Ld41/c;Ld41/g;Ld41/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ld41/b;", "getEvent", "()Ld41/b;", "setEvent", "(Ld41/b;)V", "e", "Ld41/d;", "getIdentifiers", "()Ld41/d;", "setIdentifiers", "(Ld41/d;)V", PhoneLaunchActivity.TAG, "Ld41/c;", "getExperience", "()Ld41/c;", "setExperience", "(Ld41/c;)V", "g", "Ld41/a;", "getAdditionalContext", "()Ld41/a;", "setAdditionalContext", "(Ld41/a;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d41.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapRadiusToggleSelected implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f73259i = 8;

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

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    /* compiled from: MapRadiusToggleSelected.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ld41/e$a;", "", "Ld41/b;", "event", "Ld41/d;", "identifiers", "Ld41/c;", "experience", "<init>", "(Ld41/b;Ld41/d;Ld41/c;)V", "Ld41/a;", "additionalContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld41/a;)Ld41/e$a;", "Ld41/e;", "b", "()Ld41/e;", "Ld41/b;", "Ld41/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld41/c;", "d", "Ld41/a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d41.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Identifiers identifiers;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: d, reason: from kotlin metadata */
        public AdditionalContext additionalContext;

        public a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.identifiers = identifiers;
            this.experience = experience;
        }

        @NotNull
        /* renamed from: a */
        public final a m62397a(AdditionalContext additionalContext) {
            this.additionalContext = additionalContext;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final MapRadiusToggleSelected m62398b() {
            return new MapRadiusToggleSelected(this.event, this.identifiers, this.experience, null, this.additionalContext);
        }
    }

    /* compiled from: MapRadiusToggleSelected.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ld41/e$b;", "", "<init>", "()V", "Ld41/b;", "event", "Ld41/d;", "identifiers", "Ld41/c;", "experience", "Ld41/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld41/b;Ld41/d;Ld41/c;)Ld41/e$a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d41.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m62399a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, identifiers, experience);
        }

        public Companion() {
        }
    }

    public MapRadiusToggleSelected(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C21251g c21251g, AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapRadiusToggleSelected)) {
            return false;
        }
        MapRadiusToggleSelected mapRadiusToggleSelected = (MapRadiusToggleSelected) other;
        return Intrinsics.m123810e(this.event, mapRadiusToggleSelected.event) && Intrinsics.m123810e(this.identifiers, mapRadiusToggleSelected.identifiers) && Intrinsics.m123810e(this.experience, mapRadiusToggleSelected.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.additionalContext, mapRadiusToggleSelected.additionalContext);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 961;
        AdditionalContext additionalContext = this.additionalContext;
        return iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode());
    }

    @NotNull
    public String toString() {
        return "MapRadiusToggleSelected(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", request=" + ((Object) null) + ", additionalContext=" + this.additionalContext + ")";
    }
}
