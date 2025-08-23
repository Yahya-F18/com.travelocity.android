package m21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageScrollSelected.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002()B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006*"}, m122960d2 = {"Lm21/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lm21/b;", "event", "Lm21/c;", "experience", "Lm21/a;", "additionalContext", "<init>", "(Lm21/b;Lm21/c;Lm21/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lm21/b;", "getEvent", "()Lm21/b;", "setEvent", "(Lm21/b;)V", "e", "Lm21/c;", "getExperience", "()Lm21/c;", "setExperience", "(Lm21/c;)V", PhoneLaunchActivity.TAG, "Lm21/a;", "getAdditionalContext", "()Lm21/a;", "setAdditionalContext", "(Lm21/a;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m21.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImageScrollSelected implements Event {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f184897h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* compiled from: ImageScrollSelected.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lm21/e$a;", "", "Lm21/b;", "event", "Lm21/c;", "experience", "Lm21/a;", "additionalContext", "<init>", "(Lm21/b;Lm21/c;Lm21/a;)V", "Lm21/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lm21/e;", "Lm21/b;", "b", "Lm21/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm21/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m21.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public AdditionalContext additionalContext;

        public a(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            this.event = event;
            this.experience = experience;
            this.additionalContext = additionalContext;
        }

        @NotNull
        /* renamed from: a */
        public final ImageScrollSelected m144887a() {
            return new ImageScrollSelected(this.event, this.experience, this.additionalContext);
        }
    }

    /* compiled from: ImageScrollSelected.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lm21/e$b;", "", "<init>", "()V", "Lm21/b;", "event", "Lm21/c;", "experience", "Lm21/a;", "additionalContext", "Lm21/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm21/b;Lm21/c;Lm21/a;)Lm21/e$a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m21.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m144888a(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            return new a(event, experience, additionalContext);
        }

        public Companion() {
        }
    }

    public ImageScrollSelected(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageScrollSelected)) {
            return false;
        }
        ImageScrollSelected imageScrollSelected = (ImageScrollSelected) other;
        return Intrinsics.m123810e(this.event, imageScrollSelected.event) && Intrinsics.m123810e(this.experience, imageScrollSelected.experience) && Intrinsics.m123810e(this.additionalContext, imageScrollSelected.additionalContext);
    }

    public int hashCode() {
        return (((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.additionalContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageScrollSelected(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ")";
    }
}
