package p573rf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsToast;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsTravelerDetailsInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p601sf.C68639r;
import p601sf.C68642u;
import p670vf.C77736d;
import qa.InterfaceC62145g;

/* compiled from: AndroidPriceAlertsOptInMutation.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004037-BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00050\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b%\u0010\u0014J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00050\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b8\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b3\u0010\u0014R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\b7\u0010;¨\u0006="}, m122960d2 = {"Lrf/d;", "Lma/q0;", "Lrf/d$b;", "Lmd0/u40;", "context", "", "Lmd0/j51;", "journeyCriteria", "Lma/w0;", "Lmd0/qd1;", "travelerDetails", "Lmd0/v91;", "searchPreferences", "", "lowestPrice", "", "optInStatus", "<init>", "(Lmd0/u40;Ljava/util/List;Lma/w0;Lma/w0;Ljava/lang/String;Z)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", PhoneLaunchActivity.TAG, "()Lma/w0;", "d", "e", "Ljava/lang/String;", "Z", "()Z", "g", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf.d, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidPriceAlertsOptInMutation implements InterfaceC46494q0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> travelerDetails;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lowestPrice;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean optInStatus;

    /* compiled from: AndroidPriceAlertsOptInMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrf/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m204429a() {
            return "mutation AndroidPriceAlertsOptInMutation($context: ContextInput!, $journeyCriteria: [FlightsJourneyCriteriaInput!]!, $travelerDetails: [FlightsTravelerDetailsInput!], $searchPreferences: FlightsSearchPreferencesInput, $lowestPrice: String!, $optInStatus: Boolean!) { setFlightPriceAlertOptIn(context: $context, journeyCriteria: $journeyCriteria, travelerDetails: $travelerDetails, searchPreferences: $searchPreferences, lowestPrice: $lowestPrice, optInStatus: $optInStatus) { optInStatus toast { __typename ...egdsToast } } }  fragment egdsToast on EGDSToast { text }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPriceAlertsOptInMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrf/d$b;", "Lma/q0$a;", "Lrf/d$c;", "setFlightPriceAlertOptIn", "<init>", "(Lrf/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrf/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrf/d$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.d$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SetFlightPriceAlertOptIn setFlightPriceAlertOptIn;

        public Data(SetFlightPriceAlertOptIn setFlightPriceAlertOptIn) {
            this.setFlightPriceAlertOptIn = setFlightPriceAlertOptIn;
        }

        /* renamed from: a, reason: from getter */
        public final SetFlightPriceAlertOptIn getSetFlightPriceAlertOptIn() {
            return this.setFlightPriceAlertOptIn;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.setFlightPriceAlertOptIn, ((Data) other).setFlightPriceAlertOptIn);
        }

        public int hashCode() {
            SetFlightPriceAlertOptIn setFlightPriceAlertOptIn = this.setFlightPriceAlertOptIn;
            if (setFlightPriceAlertOptIn == null) {
                return 0;
            }
            return setFlightPriceAlertOptIn.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(setFlightPriceAlertOptIn=" + this.setFlightPriceAlertOptIn + ")";
        }
    }

    /* compiled from: AndroidPriceAlertsOptInMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrf/d$c;", "", "", "optInStatus", "Lrf/d$d;", "toast", "<init>", "(ZLrf/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Lrf/d$d;", "()Lrf/d$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.d$c, reason: from toString */
    public static final /* data */ class SetFlightPriceAlertOptIn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean optInStatus;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Toast toast;

        public SetFlightPriceAlertOptIn(boolean z14, @NotNull Toast toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            this.optInStatus = z14;
            this.toast = toast;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getOptInStatus() {
            return this.optInStatus;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Toast getToast() {
            return this.toast;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetFlightPriceAlertOptIn)) {
                return false;
            }
            SetFlightPriceAlertOptIn setFlightPriceAlertOptIn = (SetFlightPriceAlertOptIn) other;
            return this.optInStatus == setFlightPriceAlertOptIn.optInStatus && Intrinsics.m123810e(this.toast, setFlightPriceAlertOptIn.toast);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.optInStatus) * 31) + this.toast.hashCode();
        }

        @NotNull
        public String toString() {
            return "SetFlightPriceAlertOptIn(optInStatus=" + this.optInStatus + ", toast=" + this.toast + ")";
        }
    }

    /* compiled from: AndroidPriceAlertsOptInMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrf/d$d;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.d$d, reason: from toString */
    public static final /* data */ class Toast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsToast egdsToast;

        public Toast(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof Toast)) {
                return false;
            }
            Toast toast = (Toast) other;
            return Intrinsics.m123810e(this.__typename, toast.__typename) && Intrinsics.m123810e(this.egdsToast, toast.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidPriceAlertsOptInMutation(@NotNull ContextInput context, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull AbstractC46506w0<? extends List<FlightsTravelerDetailsInput>> travelerDetails, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences, @NotNull String lowestPrice, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(lowestPrice, "lowestPrice");
        this.context = context;
        this.journeyCriteria = journeyCriteria;
        this.travelerDetails = travelerDetails;
        this.searchPreferences = searchPreferences;
        this.lowestPrice = lowestPrice;
        this.optInStatus = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C68639r.f275059a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsJourneyCriteriaInput> m204424b() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLowestPrice() {
        return this.lowestPrice;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getOptInStatus() {
        return this.optInStatus;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m204429a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<FlightsSearchPreferencesInput> m204427e() {
        return this.searchPreferences;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPriceAlertsOptInMutation)) {
            return false;
        }
        AndroidPriceAlertsOptInMutation androidPriceAlertsOptInMutation = (AndroidPriceAlertsOptInMutation) other;
        return Intrinsics.m123810e(this.context, androidPriceAlertsOptInMutation.context) && Intrinsics.m123810e(this.journeyCriteria, androidPriceAlertsOptInMutation.journeyCriteria) && Intrinsics.m123810e(this.travelerDetails, androidPriceAlertsOptInMutation.travelerDetails) && Intrinsics.m123810e(this.searchPreferences, androidPriceAlertsOptInMutation.searchPreferences) && Intrinsics.m123810e(this.lowestPrice, androidPriceAlertsOptInMutation.lowestPrice) && this.optInStatus == androidPriceAlertsOptInMutation.optInStatus;
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> m204428f() {
        return this.travelerDetails;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31) + this.travelerDetails.hashCode()) * 31) + this.searchPreferences.hashCode()) * 31) + this.lowestPrice.hashCode()) * 31) + Boolean.hashCode(this.optInStatus);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "9fbef3d450dbd7bb4389f9dd3e333d75b353e04f8bce9050b8772724c70b299d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AndroidPriceAlertsOptInMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C77736d.f317175a.m243846a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68642u.f275065a.m214602a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPriceAlertsOptInMutation(context=" + this.context + ", journeyCriteria=" + this.journeyCriteria + ", travelerDetails=" + this.travelerDetails + ", searchPreferences=" + this.searchPreferences + ", lowestPrice=" + this.lowestPrice + ", optInStatus=" + this.optInStatus + ")";
    }
}
