package f21;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageGalleryClosed.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000212B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m122960d2 = {"Lf21/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lf21/b;", "event", "Lf21/c;", "experience", "Lf21/a;", "additionalContext", "", "Lf21/g;", ShareLogConstants.ROOMS, "<init>", "(Lf21/b;Lf21/c;Lf21/a;[Lf21/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lf21/b;", "getEvent", "()Lf21/b;", "setEvent", "(Lf21/b;)V", "e", "Lf21/c;", "getExperience", "()Lf21/c;", "setExperience", "(Lf21/c;)V", PhoneLaunchActivity.TAG, "Lf21/a;", "getAdditionalContext", "()Lf21/a;", "setAdditionalContext", "(Lf21/a;)V", "g", "[Lf21/g;", "getRooms", "()[Lf21/g;", "setRooms", "([Lf21/g;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f21.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImageGalleryClosed implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f95356i = 8;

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

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ShareLogConstants.ROOMS)
    public RoomsItem[] rooms;

    /* compiled from: ImageGalleryClosed.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lf21/e$a;", "", "Lf21/b;", "event", "Lf21/c;", "experience", "Lf21/a;", "additionalContext", "<init>", "(Lf21/b;Lf21/c;Lf21/a;)V", "", "Lf21/g;", ShareLogConstants.ROOMS, "b", "([Lf21/g;)Lf21/e$a;", "Lf21/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lf21/e;", "Lf21/b;", "Lf21/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lf21/a;", "d", "[Lf21/g;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f21.e$a */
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

        /* renamed from: d, reason: from kotlin metadata */
        public RoomsItem[] rooms;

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
        public final ImageGalleryClosed m78032a() {
            return new ImageGalleryClosed(this.event, this.experience, this.additionalContext, this.rooms);
        }

        @NotNull
        /* renamed from: b */
        public final a m78033b(RoomsItem[] rooms) {
            this.rooms = rooms;
            return this;
        }
    }

    /* compiled from: ImageGalleryClosed.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lf21/e$b;", "", "<init>", "()V", "Lf21/b;", "event", "Lf21/c;", "experience", "Lf21/a;", "additionalContext", "Lf21/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf21/b;Lf21/c;Lf21/a;)Lf21/e$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f21.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m78034a(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            return new a(event, experience, additionalContext);
        }

        public Companion() {
        }
    }

    public ImageGalleryClosed(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, RoomsItem[] roomsItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.rooms = roomsItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGalleryClosed)) {
            return false;
        }
        ImageGalleryClosed imageGalleryClosed = (ImageGalleryClosed) other;
        return Intrinsics.m123810e(this.event, imageGalleryClosed.event) && Intrinsics.m123810e(this.experience, imageGalleryClosed.experience) && Intrinsics.m123810e(this.additionalContext, imageGalleryClosed.additionalContext) && Intrinsics.m123810e(this.rooms, imageGalleryClosed.rooms);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.additionalContext.hashCode()) * 31;
        RoomsItem[] roomsItemArr = this.rooms;
        return iHashCode + (roomsItemArr == null ? 0 : Arrays.hashCode(roomsItemArr));
    }

    @NotNull
    public String toString() {
        return "ImageGalleryClosed(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", rooms=" + Arrays.toString(this.rooms) + ")";
    }
}
