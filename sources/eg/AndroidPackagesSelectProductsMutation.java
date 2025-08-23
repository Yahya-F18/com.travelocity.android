package eg;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.CarNaturalKeyInput;
import md0.ContextInput;
import md0.FlightNaturalKeyInput;
import md0.PropertyNaturalKeyInput;
import md0.ak2;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p241fg.C27112d;
import p241fg.C27197u;
import p318ig.C34206a;
import p714wr.CarSearchCriteria;
import p755xw.MishopUIEmptyStateError;
import qa.InterfaceC62145g;

/* compiled from: AndroidPackagesSelectProductsMutation.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00158;<=.>?:@A9BC6DEF0G73B\u0083\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0005\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b&\u0010\u0014J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b6\u0010\u0014R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00104R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u00104R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b7\u00104R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b.\u00104¨\u0006H"}, m122960d2 = {"Leg/a;", "Lma/q0;", "Leg/a$e;", "Lmd0/u40;", "context", "Lma/w0;", "", "dealMarker", "sessionId", "priceToken", "", "Lmd0/t13;", "properties", "Lmd0/py0;", "flights", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "<init>", "(Lmd0/u40;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "Ljava/lang/String;", "g", "d", "e", PhoneLaunchActivity.TAG, "h", "j", "q", "n", "m", "u", "l", "r", "p", "s", "k", "t", "i", "o", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eg.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidPackagesSelectProductsMutation implements InterfaceC46494q0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> dealMarker;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> priceToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> properties;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> flights;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CarNaturalKeyInput>> cars;

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m122960d2 = {"Leg/a$a;", "", "", "__typename", "Leg/a$m;", "onFlightSearchMultiItemShoppingAction", "Leg/a$l;", "onDetailsMultiItemShoppingAction", "Leg/a$p;", "onPropertySearchMultiItemShoppingAction", "Leg/a$k;", "onCarSearchMultiItemShoppingAction", "<init>", "(Ljava/lang/String;Leg/a$m;Leg/a$l;Leg/a$p;Leg/a$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Leg/a$m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Leg/a$m;", "Leg/a$l;", "()Leg/a$l;", "d", "Leg/a$p;", "()Leg/a$p;", "Leg/a$k;", "()Leg/a$k;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightSearchMultiItemShoppingAction onFlightSearchMultiItemShoppingAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnPropertySearchMultiItemShoppingAction onPropertySearchMultiItemShoppingAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final OnCarSearchMultiItemShoppingAction onCarSearchMultiItemShoppingAction;

        public Action(@NotNull String __typename, OnFlightSearchMultiItemShoppingAction onFlightSearchMultiItemShoppingAction, OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingAction, OnPropertySearchMultiItemShoppingAction onPropertySearchMultiItemShoppingAction, OnCarSearchMultiItemShoppingAction onCarSearchMultiItemShoppingAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightSearchMultiItemShoppingAction = onFlightSearchMultiItemShoppingAction;
            this.onDetailsMultiItemShoppingAction = onDetailsMultiItemShoppingAction;
            this.onPropertySearchMultiItemShoppingAction = onPropertySearchMultiItemShoppingAction;
            this.onCarSearchMultiItemShoppingAction = onCarSearchMultiItemShoppingAction;
        }

        /* renamed from: a, reason: from getter */
        public final OnCarSearchMultiItemShoppingAction getOnCarSearchMultiItemShoppingAction() {
            return this.onCarSearchMultiItemShoppingAction;
        }

        /* renamed from: b, reason: from getter */
        public final OnDetailsMultiItemShoppingAction getOnDetailsMultiItemShoppingAction() {
            return this.onDetailsMultiItemShoppingAction;
        }

        /* renamed from: c, reason: from getter */
        public final OnFlightSearchMultiItemShoppingAction getOnFlightSearchMultiItemShoppingAction() {
            return this.onFlightSearchMultiItemShoppingAction;
        }

        /* renamed from: d, reason: from getter */
        public final OnPropertySearchMultiItemShoppingAction getOnPropertySearchMultiItemShoppingAction() {
            return this.onPropertySearchMultiItemShoppingAction;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.onFlightSearchMultiItemShoppingAction, action.onFlightSearchMultiItemShoppingAction) && Intrinsics.m123810e(this.onDetailsMultiItemShoppingAction, action.onDetailsMultiItemShoppingAction) && Intrinsics.m123810e(this.onPropertySearchMultiItemShoppingAction, action.onPropertySearchMultiItemShoppingAction) && Intrinsics.m123810e(this.onCarSearchMultiItemShoppingAction, action.onCarSearchMultiItemShoppingAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightSearchMultiItemShoppingAction onFlightSearchMultiItemShoppingAction = this.onFlightSearchMultiItemShoppingAction;
            int iHashCode2 = (iHashCode + (onFlightSearchMultiItemShoppingAction == null ? 0 : onFlightSearchMultiItemShoppingAction.hashCode())) * 31;
            OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingAction = this.onDetailsMultiItemShoppingAction;
            int iHashCode3 = (iHashCode2 + (onDetailsMultiItemShoppingAction == null ? 0 : onDetailsMultiItemShoppingAction.hashCode())) * 31;
            OnPropertySearchMultiItemShoppingAction onPropertySearchMultiItemShoppingAction = this.onPropertySearchMultiItemShoppingAction;
            int iHashCode4 = (iHashCode3 + (onPropertySearchMultiItemShoppingAction == null ? 0 : onPropertySearchMultiItemShoppingAction.hashCode())) * 31;
            OnCarSearchMultiItemShoppingAction onCarSearchMultiItemShoppingAction = this.onCarSearchMultiItemShoppingAction;
            return iHashCode4 + (onCarSearchMultiItemShoppingAction != null ? onCarSearchMultiItemShoppingAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", onFlightSearchMultiItemShoppingAction=" + this.onFlightSearchMultiItemShoppingAction + ", onDetailsMultiItemShoppingAction=" + this.onDetailsMultiItemShoppingAction + ", onPropertySearchMultiItemShoppingAction=" + this.onPropertySearchMultiItemShoppingAction + ", onCarSearchMultiItemShoppingAction=" + this.onCarSearchMultiItemShoppingAction + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$b;", "", "", "__typename", "Lwr/e;", "carSearchCriteria", "<init>", "(Ljava/lang/String;Lwr/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/e;", "()Lwr/e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$b, reason: from toString */
    public static final /* data */ class Car {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchCriteria carSearchCriteria;

        public Car(@NotNull String __typename, @NotNull CarSearchCriteria carSearchCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carSearchCriteria, "carSearchCriteria");
            this.__typename = __typename;
            this.carSearchCriteria = carSearchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchCriteria getCarSearchCriteria() {
            return this.carSearchCriteria;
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
            if (!(other instanceof Car)) {
                return false;
            }
            Car car = (Car) other;
            return Intrinsics.m123810e(this.__typename, car.__typename) && Intrinsics.m123810e(this.carSearchCriteria, car.carSearchCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carSearchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Car(__typename=" + this.__typename + ", carSearchCriteria=" + this.carSearchCriteria + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Leg/a$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m73089a() {
            return "mutation androidPackagesSelectProducts($context: ContextInput!, $dealMarker: String, $sessionId: String!, $priceToken: String, $properties: [PropertyNaturalKeyInput!], $flights: [FlightNaturalKeyInput!], $cars: [CarNaturalKeyInput!]) { multiItemShopping(context: $context) { selectProducts(dealMarker: $dealMarker, sessionId: $sessionId, priceToken: $priceToken, properties: $properties, flights: $flights, cars: $cars) { __typename ... on MultiItemSearchContextCreatedResponse { action { __typename ... on FlightSearchMultiItemShoppingAction { __typename journeyContinuationId shoppingContext { multiItem { id packageType } } } ... on DetailsMultiItemShoppingAction { __typename shoppingContext { multiItem { id packageType } } } ... on PropertySearchMultiItemShoppingAction { __typename shoppingContext { multiItem { id packageType } } } ... on CarSearchMultiItemShoppingAction { __typename shoppingContext { __typename ...shoppingContext } multiItemSearchContext { cars { __typename ...carSearchCriteria } } } } } ... on MultiItemSearchContextErrorResponse { content { __typename ...mishopUIEmptyStateError } message } } } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment date on Date { day month year }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment carSearchCriteria on CarSearchCriteria { primary { __typename ... on PrimaryCarCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment homeMultiItemShoppingAction on HomeMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment retryMultiItemShoppingAction on RetryMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment mishopUIButton on MishopUIButton { accessibility action { __typename ...homeMultiItemShoppingAction ...retryMultiItemShoppingAction } analytics { __typename ...clientSideAnalytics } }  fragment packageUISelectPackageButton on PackageUISelectPackageButton { __typename ...mishopUIButton label }  fragment mishopUIExternalLinkButton on MishopUIExternalLinkButton { __typename ...mishopUIButton label }  fragment icon on Icon { id description size token theme title spotLight }  fragment mishopUIEmptyStateError on MishopUIEmptyStateError { action { __typename ...packageUISelectPackageButton ...mishopUIExternalLinkButton } icon { __typename ...icon } primary { text } secondaries { text } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$d;", "", "", "__typename", "Lxw/k0;", "mishopUIEmptyStateError", "<init>", "(Ljava/lang/String;Lxw/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/k0;", "()Lxw/k0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIEmptyStateError mishopUIEmptyStateError;

        public Content(@NotNull String __typename, @NotNull MishopUIEmptyStateError mishopUIEmptyStateError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIEmptyStateError, "mishopUIEmptyStateError");
            this.__typename = __typename;
            this.mishopUIEmptyStateError = mishopUIEmptyStateError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIEmptyStateError getMishopUIEmptyStateError() {
            return this.mishopUIEmptyStateError;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.mishopUIEmptyStateError, content.mishopUIEmptyStateError);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIEmptyStateError.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", mishopUIEmptyStateError=" + this.mishopUIEmptyStateError + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Leg/a$e;", "Lma/q0$a;", "Leg/a$j;", "multiItemShopping", "<init>", "(Leg/a$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Leg/a$j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Leg/a$j;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final MultiItemShopping multiItemShopping;

        public Data(@NotNull MultiItemShopping multiItemShopping) {
            Intrinsics.checkNotNullParameter(multiItemShopping, "multiItemShopping");
            this.multiItemShopping = multiItemShopping;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MultiItemShopping getMultiItemShopping() {
            return this.multiItemShopping;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.multiItemShopping, ((Data) other).multiItemShopping);
        }

        public int hashCode() {
            return this.multiItemShopping.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(multiItemShopping=" + this.multiItemShopping + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$f;", "", "", "id", "Lmd0/ak2;", "packageType", "<init>", "(Ljava/lang/String;Lmd0/ak2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/ak2;", "()Lmd0/ak2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$f, reason: from toString */
    public static final /* data */ class MultiItem1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ak2 packageType;

        public MultiItem1(@NotNull String id4, @NotNull ak2 packageType) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(packageType, "packageType");
            this.id = id4;
            this.packageType = packageType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ak2 getPackageType() {
            return this.packageType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiItem1)) {
                return false;
            }
            MultiItem1 multiItem1 = (MultiItem1) other;
            return Intrinsics.m123810e(this.id, multiItem1.id) && this.packageType == multiItem1.packageType;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.packageType.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItem1(id=" + this.id + ", packageType=" + this.packageType + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$g;", "", "", "id", "Lmd0/ak2;", "packageType", "<init>", "(Ljava/lang/String;Lmd0/ak2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/ak2;", "()Lmd0/ak2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$g, reason: from toString */
    public static final /* data */ class MultiItem2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ak2 packageType;

        public MultiItem2(@NotNull String id4, @NotNull ak2 packageType) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(packageType, "packageType");
            this.id = id4;
            this.packageType = packageType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ak2 getPackageType() {
            return this.packageType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiItem2)) {
                return false;
            }
            MultiItem2 multiItem2 = (MultiItem2) other;
            return Intrinsics.m123810e(this.id, multiItem2.id) && this.packageType == multiItem2.packageType;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.packageType.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItem2(id=" + this.id + ", packageType=" + this.packageType + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$h;", "", "", "id", "Lmd0/ak2;", "packageType", "<init>", "(Ljava/lang/String;Lmd0/ak2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/ak2;", "()Lmd0/ak2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$h, reason: from toString */
    public static final /* data */ class MultiItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ak2 packageType;

        public MultiItem(@NotNull String id4, @NotNull ak2 packageType) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(packageType, "packageType");
            this.id = id4;
            this.packageType = packageType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ak2 getPackageType() {
            return this.packageType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiItem)) {
                return false;
            }
            MultiItem multiItem = (MultiItem) other;
            return Intrinsics.m123810e(this.id, multiItem.id) && this.packageType == multiItem.packageType;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.packageType.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItem(id=" + this.id + ", packageType=" + this.packageType + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Leg/a$i;", "", "", "Leg/a$b;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$i, reason: from toString */
    public static final /* data */ class MultiItemSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Car> cars;

        public MultiItemSearchContext(List<Car> list) {
            this.cars = list;
        }

        /* renamed from: a */
        public final List<Car> m73099a() {
            return this.cars;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultiItemSearchContext) && Intrinsics.m123810e(this.cars, ((MultiItemSearchContext) other).cars);
        }

        public int hashCode() {
            List<Car> list = this.cars;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemSearchContext(cars=" + this.cars + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/a$j;", "", "Leg/a$q;", "selectProducts", "<init>", "(Leg/a$q;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/a$q;", "()Leg/a$q;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$j, reason: from toString */
    public static final /* data */ class MultiItemShopping {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectProducts selectProducts;

        public MultiItemShopping(@NotNull SelectProducts selectProducts) {
            Intrinsics.checkNotNullParameter(selectProducts, "selectProducts");
            this.selectProducts = selectProducts;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SelectProducts getSelectProducts() {
            return this.selectProducts;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultiItemShopping) && Intrinsics.m123810e(this.selectProducts, ((MultiItemShopping) other).selectProducts);
        }

        public int hashCode() {
            return this.selectProducts.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemShopping(selectProducts=" + this.selectProducts + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Leg/a$k;", "", "", "__typename", "Leg/a$t;", FlightsConstants.SHOPPING_CONTEXT, "Leg/a$i;", "multiItemSearchContext", "<init>", "(Ljava/lang/String;Leg/a$t;Leg/a$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Leg/a$t;", "()Leg/a$t;", "Leg/a$i;", "()Leg/a$i;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$k, reason: from toString */
    public static final /* data */ class OnCarSearchMultiItemShoppingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext3 shoppingContext;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final MultiItemSearchContext multiItemSearchContext;

        public OnCarSearchMultiItemShoppingAction(@NotNull String __typename, @NotNull ShoppingContext3 shoppingContext, @NotNull MultiItemSearchContext multiItemSearchContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            Intrinsics.checkNotNullParameter(multiItemSearchContext, "multiItemSearchContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
            this.multiItemSearchContext = multiItemSearchContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MultiItemSearchContext getMultiItemSearchContext() {
            return this.multiItemSearchContext;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ShoppingContext3 getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof OnCarSearchMultiItemShoppingAction)) {
                return false;
            }
            OnCarSearchMultiItemShoppingAction onCarSearchMultiItemShoppingAction = (OnCarSearchMultiItemShoppingAction) other;
            return Intrinsics.m123810e(this.__typename, onCarSearchMultiItemShoppingAction.__typename) && Intrinsics.m123810e(this.shoppingContext, onCarSearchMultiItemShoppingAction.shoppingContext) && Intrinsics.m123810e(this.multiItemSearchContext, onCarSearchMultiItemShoppingAction.multiItemSearchContext);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.shoppingContext.hashCode()) * 31) + this.multiItemSearchContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCarSearchMultiItemShoppingAction(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ", multiItemSearchContext=" + this.multiItemSearchContext + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$l;", "", "", "__typename", "Leg/a$r;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Leg/a$r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/a$r;", "()Leg/a$r;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$l, reason: from toString */
    public static final /* data */ class OnDetailsMultiItemShoppingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext1 shoppingContext;

        public OnDetailsMultiItemShoppingAction(@NotNull String __typename, @NotNull ShoppingContext1 shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext1 getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof OnDetailsMultiItemShoppingAction)) {
                return false;
            }
            OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingAction = (OnDetailsMultiItemShoppingAction) other;
            return Intrinsics.m123810e(this.__typename, onDetailsMultiItemShoppingAction.__typename) && Intrinsics.m123810e(this.shoppingContext, onDetailsMultiItemShoppingAction.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDetailsMultiItemShoppingAction(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Leg/a$m;", "", "", "__typename", "journeyContinuationId", "Leg/a$u;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Leg/a$u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Leg/a$u;", "()Leg/a$u;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$m, reason: from toString */
    public static final /* data */ class OnFlightSearchMultiItemShoppingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String journeyContinuationId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext shoppingContext;

        public OnFlightSearchMultiItemShoppingAction(@NotNull String __typename, String str, @NotNull ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.journeyContinuationId = str;
            this.shoppingContext = shoppingContext;
        }

        /* renamed from: a, reason: from getter */
        public final String getJourneyContinuationId() {
            return this.journeyContinuationId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof OnFlightSearchMultiItemShoppingAction)) {
                return false;
            }
            OnFlightSearchMultiItemShoppingAction onFlightSearchMultiItemShoppingAction = (OnFlightSearchMultiItemShoppingAction) other;
            return Intrinsics.m123810e(this.__typename, onFlightSearchMultiItemShoppingAction.__typename) && Intrinsics.m123810e(this.journeyContinuationId, onFlightSearchMultiItemShoppingAction.journeyContinuationId) && Intrinsics.m123810e(this.shoppingContext, onFlightSearchMultiItemShoppingAction.shoppingContext);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.journeyContinuationId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightSearchMultiItemShoppingAction(__typename=" + this.__typename + ", journeyContinuationId=" + this.journeyContinuationId + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/a$n;", "", "Leg/a$a;", "action", "<init>", "(Leg/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/a$a;", "()Leg/a$a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$n, reason: from toString */
    public static final /* data */ class OnMultiItemSearchContextCreatedResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public OnMultiItemSearchContextCreatedResponse(@NotNull Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMultiItemSearchContextCreatedResponse) && Intrinsics.m123810e(this.action, ((OnMultiItemSearchContextCreatedResponse) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSearchContextCreatedResponse(action=" + this.action + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\t¨\u0006\u0018"}, m122960d2 = {"Leg/a$o;", "", "Leg/a$d;", "content", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Leg/a$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/a$d;", "()Leg/a$d;", "getContent$annotations", "()V", "b", "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$o, reason: from toString */
    public static final /* data */ class OnMultiItemSearchContextErrorResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Content content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String message;

        public OnMultiItemSearchContextErrorResponse(Content content, String str) {
            this.content = content;
            this.message = str;
        }

        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMultiItemSearchContextErrorResponse)) {
                return false;
            }
            OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse = (OnMultiItemSearchContextErrorResponse) other;
            return Intrinsics.m123810e(this.content, onMultiItemSearchContextErrorResponse.content) && Intrinsics.m123810e(this.message, onMultiItemSearchContextErrorResponse.message);
        }

        public int hashCode() {
            Content content = this.content;
            int iHashCode = (content == null ? 0 : content.hashCode()) * 31;
            String str = this.message;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSearchContextErrorResponse(content=" + this.content + ", message=" + this.message + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$p;", "", "", "__typename", "Leg/a$s;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Leg/a$s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/a$s;", "()Leg/a$s;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$p, reason: from toString */
    public static final /* data */ class OnPropertySearchMultiItemShoppingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext2 shoppingContext;

        public OnPropertySearchMultiItemShoppingAction(@NotNull String __typename, @NotNull ShoppingContext2 shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext2 getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof OnPropertySearchMultiItemShoppingAction)) {
                return false;
            }
            OnPropertySearchMultiItemShoppingAction onPropertySearchMultiItemShoppingAction = (OnPropertySearchMultiItemShoppingAction) other;
            return Intrinsics.m123810e(this.__typename, onPropertySearchMultiItemShoppingAction.__typename) && Intrinsics.m123810e(this.shoppingContext, onPropertySearchMultiItemShoppingAction.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPropertySearchMultiItemShoppingAction(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Leg/a$q;", "", "", "__typename", "Leg/a$n;", "onMultiItemSearchContextCreatedResponse", "Leg/a$o;", "onMultiItemSearchContextErrorResponse", "<init>", "(Ljava/lang/String;Leg/a$n;Leg/a$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Leg/a$n;", "()Leg/a$n;", "Leg/a$o;", "()Leg/a$o;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$q, reason: from toString */
    public static final /* data */ class SelectProducts {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse;

        public SelectProducts(@NotNull String __typename, OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse, OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMultiItemSearchContextCreatedResponse = onMultiItemSearchContextCreatedResponse;
            this.onMultiItemSearchContextErrorResponse = onMultiItemSearchContextErrorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final OnMultiItemSearchContextCreatedResponse getOnMultiItemSearchContextCreatedResponse() {
            return this.onMultiItemSearchContextCreatedResponse;
        }

        /* renamed from: b, reason: from getter */
        public final OnMultiItemSearchContextErrorResponse getOnMultiItemSearchContextErrorResponse() {
            return this.onMultiItemSearchContextErrorResponse;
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
            if (!(other instanceof SelectProducts)) {
                return false;
            }
            SelectProducts selectProducts = (SelectProducts) other;
            return Intrinsics.m123810e(this.__typename, selectProducts.__typename) && Intrinsics.m123810e(this.onMultiItemSearchContextCreatedResponse, selectProducts.onMultiItemSearchContextCreatedResponse) && Intrinsics.m123810e(this.onMultiItemSearchContextErrorResponse, selectProducts.onMultiItemSearchContextErrorResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse = this.onMultiItemSearchContextCreatedResponse;
            int iHashCode2 = (iHashCode + (onMultiItemSearchContextCreatedResponse == null ? 0 : onMultiItemSearchContextCreatedResponse.hashCode())) * 31;
            OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse = this.onMultiItemSearchContextErrorResponse;
            return iHashCode2 + (onMultiItemSearchContextErrorResponse != null ? onMultiItemSearchContextErrorResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SelectProducts(__typename=" + this.__typename + ", onMultiItemSearchContextCreatedResponse=" + this.onMultiItemSearchContextCreatedResponse + ", onMultiItemSearchContextErrorResponse=" + this.onMultiItemSearchContextErrorResponse + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/a$r;", "", "Leg/a$f;", "multiItem", "<init>", "(Leg/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/a$f;", "()Leg/a$f;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$r, reason: from toString */
    public static final /* data */ class ShoppingContext1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final MultiItem1 multiItem;

        public ShoppingContext1(MultiItem1 multiItem1) {
            this.multiItem = multiItem1;
        }

        /* renamed from: a, reason: from getter */
        public final MultiItem1 getMultiItem() {
            return this.multiItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShoppingContext1) && Intrinsics.m123810e(this.multiItem, ((ShoppingContext1) other).multiItem);
        }

        public int hashCode() {
            MultiItem1 multiItem1 = this.multiItem;
            if (multiItem1 == null) {
                return 0;
            }
            return multiItem1.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext1(multiItem=" + this.multiItem + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/a$s;", "", "Leg/a$g;", "multiItem", "<init>", "(Leg/a$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/a$g;", "()Leg/a$g;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$s, reason: from toString */
    public static final /* data */ class ShoppingContext2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final MultiItem2 multiItem;

        public ShoppingContext2(MultiItem2 multiItem2) {
            this.multiItem = multiItem2;
        }

        /* renamed from: a, reason: from getter */
        public final MultiItem2 getMultiItem() {
            return this.multiItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShoppingContext2) && Intrinsics.m123810e(this.multiItem, ((ShoppingContext2) other).multiItem);
        }

        public int hashCode() {
            MultiItem2 multiItem2 = this.multiItem;
            if (multiItem2 == null) {
                return 0;
            }
            return multiItem2.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext2(multiItem=" + this.multiItem + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/a$t;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$t, reason: from toString */
    public static final /* data */ class ShoppingContext3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext3(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext3)) {
                return false;
            }
            ShoppingContext3 shoppingContext3 = (ShoppingContext3) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext3.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext3.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext3(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: AndroidPackagesSelectProductsMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/a$u;", "", "Leg/a$h;", "multiItem", "<init>", "(Leg/a$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/a$h;", "()Leg/a$h;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.a$u, reason: from toString */
    public static final /* data */ class ShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final MultiItem multiItem;

        public ShoppingContext(MultiItem multiItem) {
            this.multiItem = multiItem;
        }

        /* renamed from: a, reason: from getter */
        public final MultiItem getMultiItem() {
            return this.multiItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShoppingContext) && Intrinsics.m123810e(this.multiItem, ((ShoppingContext) other).multiItem);
        }

        public int hashCode() {
            MultiItem multiItem = this.multiItem;
            if (multiItem == null) {
                return 0;
            }
            return multiItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext(multiItem=" + this.multiItem + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidPackagesSelectProductsMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> dealMarker, @NotNull String sessionId, @NotNull AbstractC46506w0<String> priceToken, @NotNull AbstractC46506w0<? extends List<PropertyNaturalKeyInput>> properties, @NotNull AbstractC46506w0<? extends List<FlightNaturalKeyInput>> flights, @NotNull AbstractC46506w0<? extends List<CarNaturalKeyInput>> cars) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dealMarker, "dealMarker");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(cars, "cars");
        this.context = context;
        this.dealMarker = dealMarker;
        this.sessionId = sessionId;
        this.priceToken = priceToken;
        this.properties = properties;
        this.flights = flights;
        this.cars = cars;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<CarNaturalKeyInput>> m73075a() {
        return this.cars;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C27112d.f99409a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m73077c() {
        return this.dealMarker;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> m73078d() {
        return this.flights;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m73089a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m73079e() {
        return this.priceToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPackagesSelectProductsMutation)) {
            return false;
        }
        AndroidPackagesSelectProductsMutation androidPackagesSelectProductsMutation = (AndroidPackagesSelectProductsMutation) other;
        return Intrinsics.m123810e(this.context, androidPackagesSelectProductsMutation.context) && Intrinsics.m123810e(this.dealMarker, androidPackagesSelectProductsMutation.dealMarker) && Intrinsics.m123810e(this.sessionId, androidPackagesSelectProductsMutation.sessionId) && Intrinsics.m123810e(this.priceToken, androidPackagesSelectProductsMutation.priceToken) && Intrinsics.m123810e(this.properties, androidPackagesSelectProductsMutation.properties) && Intrinsics.m123810e(this.flights, androidPackagesSelectProductsMutation.flights) && Intrinsics.m123810e(this.cars, androidPackagesSelectProductsMutation.cars);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> m73080f() {
        return this.properties;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return (((((((((((this.context.hashCode() * 31) + this.dealMarker.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.priceToken.hashCode()) * 31) + this.properties.hashCode()) * 31) + this.flights.hashCode()) * 31) + this.cars.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6e7c8b1764bc68c1c549037ebbc2d28606521a7a4d16d5ae94b55abb25c350b1";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidPackagesSelectProducts";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C34206a.f129903a.m101924a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C27197u.f99574a.m80643a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPackagesSelectProductsMutation(context=" + this.context + ", dealMarker=" + this.dealMarker + ", sessionId=" + this.sessionId + ", priceToken=" + this.priceToken + ", properties=" + this.properties + ", flights=" + this.flights + ", cars=" + this.cars + ")";
    }
}
