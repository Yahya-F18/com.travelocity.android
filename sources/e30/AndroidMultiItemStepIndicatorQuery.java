package e30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import f30.C26311d;
import f30.C26319l;
import g30.FlightStepIndicatorChangeSelection;
import g30.FlightStepIndicatorLabel;
import g30.StepIndicatorChangeSelection;
import ge.EgdsBadge;
import i30.C33560a;
import java.util.List;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p587rx.APIIcon;
import p755xw.PackageUIPriceFragment;
import qa.InterfaceC62145g;

/* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\f0234.56+(17/BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b.\u0010-R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b/\u0010-R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b0\u0010-¨\u00068"}, m122960d2 = {"Le30/a;", "Lma/y0;", "Le30/a$e;", "Lmd0/u40;", "context", "Lma/w0;", "", "journeyContinuationId", "multiItemPriceToken", "multiItemSessionId", UrlParamsAndKeys.obidParam, "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "i", "l", "h", "j", "k", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e30.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AndroidMultiItemStepIndicatorQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> journeyContinuationId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> multiItemPriceToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> multiItemSessionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> originalBookingId;

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Le30/a$a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "egdsElementId", "size", TextNodeElement.JSON_PROPERTY_TEXT, "theme", "Le30/a$f;", "graphic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Le30/a$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "Le30/a$f;", "()Le30/a$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$a, reason: from toString */
    public static final /* data */ class Badge1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String theme;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        public Badge1(String str, String str2, String str3, String str4, String str5, Graphic graphic) {
            this.accessibility = str;
            this.egdsElementId = str2;
            this.size = str3;
            this.text = str4;
            this.theme = str5;
            this.graphic = graphic;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        /* renamed from: c, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: d, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge1)) {
                return false;
            }
            Badge1 badge1 = (Badge1) other;
            return Intrinsics.m123810e(this.accessibility, badge1.accessibility) && Intrinsics.m123810e(this.egdsElementId, badge1.egdsElementId) && Intrinsics.m123810e(this.size, badge1.size) && Intrinsics.m123810e(this.text, badge1.text) && Intrinsics.m123810e(this.theme, badge1.theme) && Intrinsics.m123810e(this.graphic, badge1.graphic);
        }

        /* renamed from: f, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.egdsElementId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.size;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.text;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.theme;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Graphic graphic = this.graphic;
            return iHashCode5 + (graphic != null ? graphic.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Badge1(accessibility=" + this.accessibility + ", egdsElementId=" + this.egdsElementId + ", size=" + this.size + ", text=" + this.text + ", theme=" + this.theme + ", graphic=" + this.graphic + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le30/a$b;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBadge egdsBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsBadge egdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBadge, "egdsBadge");
            this.__typename = __typename;
            this.egdsBadge = egdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBadge getEgdsBadge() {
            return this.egdsBadge;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsBadge, badge.egdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsBadge=" + this.egdsBadge + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Le30/a$c;", "", "", "__typename", "Lg30/f;", "stepIndicatorChangeSelection", "Lg30/a;", "flightStepIndicatorChangeSelection", "<init>", "(Ljava/lang/String;Lg30/f;Lg30/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lg30/f;", "()Lg30/f;", "Lg30/a;", "()Lg30/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$c, reason: from toString */
    public static final /* data */ class ChangeSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final StepIndicatorChangeSelection stepIndicatorChangeSelection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightStepIndicatorChangeSelection flightStepIndicatorChangeSelection;

        public ChangeSelection(@NotNull String __typename, @NotNull StepIndicatorChangeSelection stepIndicatorChangeSelection, FlightStepIndicatorChangeSelection flightStepIndicatorChangeSelection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(stepIndicatorChangeSelection, "stepIndicatorChangeSelection");
            this.__typename = __typename;
            this.stepIndicatorChangeSelection = stepIndicatorChangeSelection;
            this.flightStepIndicatorChangeSelection = flightStepIndicatorChangeSelection;
        }

        /* renamed from: a, reason: from getter */
        public final FlightStepIndicatorChangeSelection getFlightStepIndicatorChangeSelection() {
            return this.flightStepIndicatorChangeSelection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final StepIndicatorChangeSelection getStepIndicatorChangeSelection() {
            return this.stepIndicatorChangeSelection;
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
            if (!(other instanceof ChangeSelection)) {
                return false;
            }
            ChangeSelection changeSelection = (ChangeSelection) other;
            return Intrinsics.m123810e(this.__typename, changeSelection.__typename) && Intrinsics.m123810e(this.stepIndicatorChangeSelection, changeSelection.stepIndicatorChangeSelection) && Intrinsics.m123810e(this.flightStepIndicatorChangeSelection, changeSelection.flightStepIndicatorChangeSelection);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.stepIndicatorChangeSelection.hashCode()) * 31;
            FlightStepIndicatorChangeSelection flightStepIndicatorChangeSelection = this.flightStepIndicatorChangeSelection;
            return iHashCode + (flightStepIndicatorChangeSelection == null ? 0 : flightStepIndicatorChangeSelection.hashCode());
        }

        @NotNull
        public String toString() {
            return "ChangeSelection(__typename=" + this.__typename + ", stepIndicatorChangeSelection=" + this.stepIndicatorChangeSelection + ", flightStepIndicatorChangeSelection=" + this.flightStepIndicatorChangeSelection + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Le30/a$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m70279a() {
            return "query androidMultiItemStepIndicator($context: ContextInput!, $journeyContinuationId: String, $multiItemPriceToken: String, $multiItemSessionId: String, $originalBookingId: String = null ) { multiItemStepIndicator(context: $context, journeyContinuationId: $journeyContinuationId, multiItemPriceToken: $multiItemPriceToken, multiItemSessionId: $multiItemSessionId, originalBookingId: $originalBookingId) { steps { a11yLabel currentStep label { __typename text ...flightStepIndicatorLabel } changeSelection { __typename ...stepIndicatorChangeSelection ...flightStepIndicatorChangeSelection } } priceLockup { priceSummary { __typename ...packageUIPriceFragment badge { __typename ...egdsBadge } } a11yPrice lockupPrice priceSubtextStandard strikeThroughDialogText strikeThroughPrice badge { accessibility egdsElementId size text theme graphic { __typename ...APIIcon ...mark } } installmentPlan { totalPrice } } } }  fragment flightStepIndicatorLabel on FlightStepIndicatorLabel { icon { id } origin destination }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment stepIndicatorChangeSelection on StepIndicatorChangeSelection { label a11yLabel action { analytics { __typename ...clientSideAnalytics } } multiItemShoppingAction { shoppingContext { __typename ...shoppingContext } } }  fragment flightStepIndicatorChangeSelection on FlightStepIndicatorChangeSelection { journeyContinuationId }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { buttons { __typename ...egdsButton } } }  fragment packageUIDisclaimerDialog on PackageUIDisclaimerDialog { analytics { __typename ...clientSideAnalytics } dialog { __typename ...egdsActionDialog } graphic { __typename ...icon } text }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment packageUIPriceFragment on PackageUIPrice { priceDisplay { price strikethroughPrice { price disclaimer { __typename ...packageUIDisclaimerDialog } } } messageItems { __typename ...egdsPlainText ...egdsStylizedText } accessibility }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Le30/a$e;", "Lma/y0$a;", "Le30/a$i;", "multiItemStepIndicator", "<init>", "(Le30/a$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le30/a$i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le30/a$i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final MultiItemStepIndicator multiItemStepIndicator;

        public Data(@NotNull MultiItemStepIndicator multiItemStepIndicator) {
            Intrinsics.checkNotNullParameter(multiItemStepIndicator, "multiItemStepIndicator");
            this.multiItemStepIndicator = multiItemStepIndicator;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MultiItemStepIndicator getMultiItemStepIndicator() {
            return this.multiItemStepIndicator;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.multiItemStepIndicator, ((Data) other).multiItemStepIndicator);
        }

        public int hashCode() {
            return this.multiItemStepIndicator.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(multiItemStepIndicator=" + this.multiItemStepIndicator + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Le30/a$f;", "", "", "__typename", "Lrx/d0;", "aPIIcon", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lrx/d0;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrx/d0;", "()Lrx/d0;", "Lke/n2;", "()Lke/n2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$f, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final APIIcon aPIIcon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Mark mark;

        public Graphic(@NotNull String __typename, APIIcon aPIIcon, Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.aPIIcon = aPIIcon;
            this.mark = mark;
        }

        /* renamed from: a, reason: from getter */
        public final APIIcon getAPIIcon() {
            return this.aPIIcon;
        }

        /* renamed from: b, reason: from getter */
        public final Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.aPIIcon, graphic.aPIIcon) && Intrinsics.m123810e(this.mark, graphic.mark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            APIIcon aPIIcon = this.aPIIcon;
            int iHashCode2 = (iHashCode + (aPIIcon == null ? 0 : aPIIcon.hashCode())) * 31;
            Mark mark = this.mark;
            return iHashCode2 + (mark != null ? mark.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", aPIIcon=" + this.aPIIcon + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Le30/a$g;", "", "", "totalPrice", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$g, reason: from toString */
    public static final /* data */ class InstallmentPlan {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String totalPrice;

        public InstallmentPlan(@NotNull String totalPrice) {
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            this.totalPrice = totalPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InstallmentPlan) && Intrinsics.m123810e(this.totalPrice, ((InstallmentPlan) other).totalPrice);
        }

        public int hashCode() {
            return this.totalPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "InstallmentPlan(totalPrice=" + this.totalPrice + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Le30/a$h;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "Lg30/c;", "flightStepIndicatorLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lg30/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lg30/c;", "()Lg30/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$h, reason: from toString */
    public static final /* data */ class Label {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightStepIndicatorLabel flightStepIndicatorLabel;

        public Label(@NotNull String __typename, @NotNull String text, FlightStepIndicatorLabel flightStepIndicatorLabel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            this.__typename = __typename;
            this.text = text;
            this.flightStepIndicatorLabel = flightStepIndicatorLabel;
        }

        /* renamed from: a, reason: from getter */
        public final FlightStepIndicatorLabel getFlightStepIndicatorLabel() {
            return this.flightStepIndicatorLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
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
            if (!(other instanceof Label)) {
                return false;
            }
            Label label = (Label) other;
            return Intrinsics.m123810e(this.__typename, label.__typename) && Intrinsics.m123810e(this.text, label.text) && Intrinsics.m123810e(this.flightStepIndicatorLabel, label.flightStepIndicatorLabel);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31;
            FlightStepIndicatorLabel flightStepIndicatorLabel = this.flightStepIndicatorLabel;
            return iHashCode + (flightStepIndicatorLabel == null ? 0 : flightStepIndicatorLabel.hashCode());
        }

        @NotNull
        public String toString() {
            return "Label(__typename=" + this.__typename + ", text=" + this.text + ", flightStepIndicatorLabel=" + this.flightStepIndicatorLabel + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Le30/a$i;", "", "", "Le30/a$l;", "steps", "Le30/a$j;", "priceLockup", "<init>", "(Ljava/util/List;Le30/a$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Le30/a$j;", "()Le30/a$j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$i, reason: from toString */
    public static final /* data */ class MultiItemStepIndicator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Step> steps;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PriceLockup priceLockup;

        public MultiItemStepIndicator(@NotNull List<Step> steps, PriceLockup priceLockup) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            this.steps = steps;
            this.priceLockup = priceLockup;
        }

        /* renamed from: a, reason: from getter */
        public final PriceLockup getPriceLockup() {
            return this.priceLockup;
        }

        @NotNull
        /* renamed from: b */
        public final List<Step> m70289b() {
            return this.steps;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiItemStepIndicator)) {
                return false;
            }
            MultiItemStepIndicator multiItemStepIndicator = (MultiItemStepIndicator) other;
            return Intrinsics.m123810e(this.steps, multiItemStepIndicator.steps) && Intrinsics.m123810e(this.priceLockup, multiItemStepIndicator.priceLockup);
        }

        public int hashCode() {
            int iHashCode = this.steps.hashCode() * 31;
            PriceLockup priceLockup = this.priceLockup;
            return iHashCode + (priceLockup == null ? 0 : priceLockup.hashCode());
        }

        @NotNull
        public String toString() {
            return "MultiItemStepIndicator(steps=" + this.steps + ", priceLockup=" + this.priceLockup + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b \u0010!\u001a\u0004\b\u001a\u0010\u0012R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u0012\u0004\b$\u0010!\u001a\u0004\b#\u0010\u0012R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010%\u0012\u0004\b(\u0010!\u001a\u0004\b&\u0010'R\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001f\u0012\u0004\b*\u0010!\u001a\u0004\b)\u0010\u0012R\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001f\u0012\u0004\b,\u0010!\u001a\u0004\b+\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010-\u001a\u0004\b\u001e\u0010.R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010/\u0012\u0004\b1\u0010!\u001a\u0004\b\"\u00100¨\u00062"}, m122960d2 = {"Le30/a$j;", "", "Le30/a$k;", "priceSummary", "", "a11yPrice", "lockupPrice", "", "priceSubtextStandard", "strikeThroughDialogText", "strikeThroughPrice", "Le30/a$a;", "badge", "Le30/a$g;", "installmentPlan", "<init>", "(Le30/a$k;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Le30/a$a;Le30/a$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le30/a$k;", PhoneLaunchActivity.TAG, "()Le30/a$k;", "b", "Ljava/lang/String;", "getA11yPrice$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getLockupPrice$annotations", "Ljava/util/List;", "e", "()Ljava/util/List;", "getPriceSubtextStandard$annotations", "g", "getStrikeThroughDialogText$annotations", "h", "getStrikeThroughPrice$annotations", "Le30/a$a;", "()Le30/a$a;", "Le30/a$g;", "()Le30/a$g;", "getInstallmentPlan$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$j, reason: from toString */
    public static final /* data */ class PriceLockup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceSummary priceSummary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String a11yPrice;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String lockupPrice;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<String> priceSubtextStandard;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String strikeThroughDialogText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String strikeThroughPrice;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Badge1 badge;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final InstallmentPlan installmentPlan;

        public PriceLockup(@NotNull PriceSummary priceSummary, @NotNull String a11yPrice, @NotNull String lockupPrice, List<String> list, String str, String str2, Badge1 badge1, InstallmentPlan installmentPlan) {
            Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
            Intrinsics.checkNotNullParameter(a11yPrice, "a11yPrice");
            Intrinsics.checkNotNullParameter(lockupPrice, "lockupPrice");
            this.priceSummary = priceSummary;
            this.a11yPrice = a11yPrice;
            this.lockupPrice = lockupPrice;
            this.priceSubtextStandard = list;
            this.strikeThroughDialogText = str;
            this.strikeThroughPrice = str2;
            this.badge = badge1;
            this.installmentPlan = installmentPlan;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getA11yPrice() {
            return this.a11yPrice;
        }

        /* renamed from: b, reason: from getter */
        public final Badge1 getBadge() {
            return this.badge;
        }

        /* renamed from: c, reason: from getter */
        public final InstallmentPlan getInstallmentPlan() {
            return this.installmentPlan;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getLockupPrice() {
            return this.lockupPrice;
        }

        /* renamed from: e */
        public final List<String> m70294e() {
            return this.priceSubtextStandard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceLockup)) {
                return false;
            }
            PriceLockup priceLockup = (PriceLockup) other;
            return Intrinsics.m123810e(this.priceSummary, priceLockup.priceSummary) && Intrinsics.m123810e(this.a11yPrice, priceLockup.a11yPrice) && Intrinsics.m123810e(this.lockupPrice, priceLockup.lockupPrice) && Intrinsics.m123810e(this.priceSubtextStandard, priceLockup.priceSubtextStandard) && Intrinsics.m123810e(this.strikeThroughDialogText, priceLockup.strikeThroughDialogText) && Intrinsics.m123810e(this.strikeThroughPrice, priceLockup.strikeThroughPrice) && Intrinsics.m123810e(this.badge, priceLockup.badge) && Intrinsics.m123810e(this.installmentPlan, priceLockup.installmentPlan);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
        }

        /* renamed from: g, reason: from getter */
        public final String getStrikeThroughDialogText() {
            return this.strikeThroughDialogText;
        }

        /* renamed from: h, reason: from getter */
        public final String getStrikeThroughPrice() {
            return this.strikeThroughPrice;
        }

        public int hashCode() {
            int iHashCode = ((((this.priceSummary.hashCode() * 31) + this.a11yPrice.hashCode()) * 31) + this.lockupPrice.hashCode()) * 31;
            List<String> list = this.priceSubtextStandard;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.strikeThroughDialogText;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.strikeThroughPrice;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Badge1 badge1 = this.badge;
            int iHashCode5 = (iHashCode4 + (badge1 == null ? 0 : badge1.hashCode())) * 31;
            InstallmentPlan installmentPlan = this.installmentPlan;
            return iHashCode5 + (installmentPlan != null ? installmentPlan.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PriceLockup(priceSummary=" + this.priceSummary + ", a11yPrice=" + this.a11yPrice + ", lockupPrice=" + this.lockupPrice + ", priceSubtextStandard=" + this.priceSubtextStandard + ", strikeThroughDialogText=" + this.strikeThroughDialogText + ", strikeThroughPrice=" + this.strikeThroughPrice + ", badge=" + this.badge + ", installmentPlan=" + this.installmentPlan + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Le30/a$k;", "", "", "__typename", "Le30/a$b;", "badge", "Lxw/q2;", "packageUIPriceFragment", "<init>", "(Ljava/lang/String;Le30/a$b;Lxw/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Le30/a$b;", "()Le30/a$b;", "Lxw/q2;", "()Lxw/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$k, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Badge badge;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageUIPriceFragment packageUIPriceFragment;

        public PriceSummary(@NotNull String __typename, Badge badge, @NotNull PackageUIPriceFragment packageUIPriceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageUIPriceFragment, "packageUIPriceFragment");
            this.__typename = __typename;
            this.badge = badge;
            this.packageUIPriceFragment = packageUIPriceFragment;
        }

        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PackageUIPriceFragment getPackageUIPriceFragment() {
            return this.packageUIPriceFragment;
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
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.__typename, priceSummary.__typename) && Intrinsics.m123810e(this.badge, priceSummary.badge) && Intrinsics.m123810e(this.packageUIPriceFragment, priceSummary.packageUIPriceFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Badge badge = this.badge;
            return ((iHashCode + (badge == null ? 0 : badge.hashCode())) * 31) + this.packageUIPriceFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSummary(__typename=" + this.__typename + ", badge=" + this.badge + ", packageUIPriceFragment=" + this.packageUIPriceFragment + ")";
        }
    }

    /* compiled from: AndroidMultiItemStepIndicatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Le30/a$l;", "", "", "a11yLabel", "", "currentStep", "Le30/a$h;", PillElement.JSON_PROPERTY_LABEL, "Le30/a$c;", "changeSelection", "<init>", "(Ljava/lang/String;ZLe30/a$h;Le30/a$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Le30/a$h;", "d", "()Le30/a$h;", "Le30/a$c;", "()Le30/a$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e30.a$l, reason: from toString */
    public static final /* data */ class Step {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String a11yLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean currentStep;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Label label;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ChangeSelection changeSelection;

        public Step(@NotNull String a11yLabel, boolean z14, @NotNull Label label, ChangeSelection changeSelection) {
            Intrinsics.checkNotNullParameter(a11yLabel, "a11yLabel");
            Intrinsics.checkNotNullParameter(label, "label");
            this.a11yLabel = a11yLabel;
            this.currentStep = z14;
            this.label = label;
            this.changeSelection = changeSelection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getA11yLabel() {
            return this.a11yLabel;
        }

        /* renamed from: b, reason: from getter */
        public final ChangeSelection getChangeSelection() {
            return this.changeSelection;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getCurrentStep() {
            return this.currentStep;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Label getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return Intrinsics.m123810e(this.a11yLabel, step.a11yLabel) && this.currentStep == step.currentStep && Intrinsics.m123810e(this.label, step.label) && Intrinsics.m123810e(this.changeSelection, step.changeSelection);
        }

        public int hashCode() {
            int iHashCode = ((((this.a11yLabel.hashCode() * 31) + Boolean.hashCode(this.currentStep)) * 31) + this.label.hashCode()) * 31;
            ChangeSelection changeSelection = this.changeSelection;
            return iHashCode + (changeSelection == null ? 0 : changeSelection.hashCode());
        }

        @NotNull
        public String toString() {
            return "Step(a11yLabel=" + this.a11yLabel + ", currentStep=" + this.currentStep + ", label=" + this.label + ", changeSelection=" + this.changeSelection + ")";
        }
    }

    public AndroidMultiItemStepIndicatorQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> journeyContinuationId, @NotNull AbstractC46506w0<String> multiItemPriceToken, @NotNull AbstractC46506w0<String> multiItemSessionId, @NotNull AbstractC46506w0<String> originalBookingId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        this.context = context;
        this.journeyContinuationId = journeyContinuationId;
        this.multiItemPriceToken = multiItemPriceToken;
        this.multiItemSessionId = multiItemSessionId;
        this.originalBookingId = originalBookingId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C26311d.f95657a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m70264b() {
        return this.journeyContinuationId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m70265c() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m70266d() {
        return this.multiItemSessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m70279a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m70267e() {
        return this.originalBookingId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidMultiItemStepIndicatorQuery)) {
            return false;
        }
        AndroidMultiItemStepIndicatorQuery androidMultiItemStepIndicatorQuery = (AndroidMultiItemStepIndicatorQuery) other;
        return Intrinsics.m123810e(this.context, androidMultiItemStepIndicatorQuery.context) && Intrinsics.m123810e(this.journeyContinuationId, androidMultiItemStepIndicatorQuery.journeyContinuationId) && Intrinsics.m123810e(this.multiItemPriceToken, androidMultiItemStepIndicatorQuery.multiItemPriceToken) && Intrinsics.m123810e(this.multiItemSessionId, androidMultiItemStepIndicatorQuery.multiItemSessionId) && Intrinsics.m123810e(this.originalBookingId, androidMultiItemStepIndicatorQuery.originalBookingId);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.journeyContinuationId.hashCode()) * 31) + this.multiItemPriceToken.hashCode()) * 31) + this.multiItemSessionId.hashCode()) * 31) + this.originalBookingId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "98b64c48924ea3d54a7d2c320c610fc0002cf5901f1bed3bbcac7fd05f79b18d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidMultiItemStepIndicator";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C33560a.f126731a.m99686a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C26319l.f95673a.m78248a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidMultiItemStepIndicatorQuery(context=" + this.context + ", journeyContinuationId=" + this.journeyContinuationId + ", multiItemPriceToken=" + this.multiItemPriceToken + ", multiItemSessionId=" + this.multiItemSessionId + ", originalBookingId=" + this.originalBookingId + ")";
    }
}
