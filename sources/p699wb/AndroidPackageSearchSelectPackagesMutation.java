package p699wb;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79510e;
import p734xb.C81915a0;
import p734xb.C82330v;
import qa.InterfaceC62145g;
import re.PackageDetailsMultiItemShoppingAction;
import re.PropertyDetailsMultiItemShoppingAction;

/* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007*+,-%.(B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b(\u0010\u000b¨\u0006/"}, m122960d2 = {"Lwb/e;", "Lma/q0;", "Lwb/e$c;", "Lmd0/u40;", "context", "", "sessionId", "packageOfferId", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "g", "e", PhoneLaunchActivity.TAG, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.e, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AndroidPackageSearchSelectPackagesMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f324632e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageOfferId;

    /* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/e$a;", "", "", "__typename", "Lre/f90;", "packageDetailsMultiItemShoppingAction", "Lre/kb0;", "propertyDetailsMultiItemShoppingAction", "<init>", "(Ljava/lang/String;Lre/f90;Lre/kb0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/f90;", "()Lre/f90;", "Lre/kb0;", "()Lre/kb0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PackageDetailsMultiItemShoppingAction packageDetailsMultiItemShoppingAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PropertyDetailsMultiItemShoppingAction propertyDetailsMultiItemShoppingAction;

        public Action(@NotNull String __typename, PackageDetailsMultiItemShoppingAction packageDetailsMultiItemShoppingAction, PropertyDetailsMultiItemShoppingAction propertyDetailsMultiItemShoppingAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.packageDetailsMultiItemShoppingAction = packageDetailsMultiItemShoppingAction;
            this.propertyDetailsMultiItemShoppingAction = propertyDetailsMultiItemShoppingAction;
        }

        /* renamed from: a, reason: from getter */
        public final PackageDetailsMultiItemShoppingAction getPackageDetailsMultiItemShoppingAction() {
            return this.packageDetailsMultiItemShoppingAction;
        }

        /* renamed from: b, reason: from getter */
        public final PropertyDetailsMultiItemShoppingAction getPropertyDetailsMultiItemShoppingAction() {
            return this.propertyDetailsMultiItemShoppingAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.packageDetailsMultiItemShoppingAction, action.packageDetailsMultiItemShoppingAction) && Intrinsics.m123810e(this.propertyDetailsMultiItemShoppingAction, action.propertyDetailsMultiItemShoppingAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PackageDetailsMultiItemShoppingAction packageDetailsMultiItemShoppingAction = this.packageDetailsMultiItemShoppingAction;
            int iHashCode2 = (iHashCode + (packageDetailsMultiItemShoppingAction == null ? 0 : packageDetailsMultiItemShoppingAction.hashCode())) * 31;
            PropertyDetailsMultiItemShoppingAction propertyDetailsMultiItemShoppingAction = this.propertyDetailsMultiItemShoppingAction;
            return iHashCode2 + (propertyDetailsMultiItemShoppingAction != null ? propertyDetailsMultiItemShoppingAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", packageDetailsMultiItemShoppingAction=" + this.packageDetailsMultiItemShoppingAction + ", propertyDetailsMultiItemShoppingAction=" + this.propertyDetailsMultiItemShoppingAction + ")";
        }
    }

    /* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/e$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248303a() {
            return "mutation androidPackageSearchSelectPackages($context: ContextInput!, $sessionId: String!, $packageOfferId: String!) { multiItemShopping(context: $context) { selectPackage(sessionId: $sessionId, packageOfferId: $packageOfferId) { __typename ... on MultiItemSearchContextCreatedResponse { redirectUrl action { __typename ...packageDetailsMultiItemShoppingAction ...propertyDetailsMultiItemShoppingAction } } ... on MultiItemSearchContextErrorResponse { message } } } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment packageDetailsMultiItemShoppingAction on PackageDetailsMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment propertyDetailsMultiItemShoppingAction on PropertyDetailsMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/e$c;", "Lma/q0$a;", "Lwb/e$d;", "multiItemShopping", "<init>", "(Lwb/e$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/e$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/e$d;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e$c, reason: from toString */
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

    /* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/e$d;", "", "Lwb/e$g;", "selectPackage", "<init>", "(Lwb/e$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/e$g;", "()Lwb/e$g;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e$d, reason: from toString */
    public static final /* data */ class MultiItemShopping {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectPackage selectPackage;

        public MultiItemShopping(@NotNull SelectPackage selectPackage) {
            Intrinsics.checkNotNullParameter(selectPackage, "selectPackage");
            this.selectPackage = selectPackage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SelectPackage getSelectPackage() {
            return this.selectPackage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultiItemShopping) && Intrinsics.m123810e(this.selectPackage, ((MultiItemShopping) other).selectPackage);
        }

        public int hashCode() {
            return this.selectPackage.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemShopping(selectPackage=" + this.selectPackage + ")";
        }
    }

    /* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/e$e;", "", "", "redirectUrl", "Lwb/e$a;", "action", "<init>", "(Ljava/lang/String;Lwb/e$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/e$a;", "()Lwb/e$a;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e$e, reason: from toString */
    public static final /* data */ class OnMultiItemSearchContextCreatedResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String redirectUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public OnMultiItemSearchContextCreatedResponse(String str, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.redirectUrl = str;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final String getRedirectUrl() {
            return this.redirectUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMultiItemSearchContextCreatedResponse)) {
                return false;
            }
            OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse = (OnMultiItemSearchContextCreatedResponse) other;
            return Intrinsics.m123810e(this.redirectUrl, onMultiItemSearchContextCreatedResponse.redirectUrl) && Intrinsics.m123810e(this.action, onMultiItemSearchContextCreatedResponse.action);
        }

        public int hashCode() {
            String str = this.redirectUrl;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSearchContextCreatedResponse(redirectUrl=" + this.redirectUrl + ", action=" + this.action + ")";
        }
    }

    /* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/e$f;", "", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e$f, reason: from toString */
    public static final /* data */ class OnMultiItemSearchContextErrorResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String message;

        public OnMultiItemSearchContextErrorResponse(String str) {
            this.message = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMultiItemSearchContextErrorResponse) && Intrinsics.m123810e(this.message, ((OnMultiItemSearchContextErrorResponse) other).message);
        }

        public int hashCode() {
            String str = this.message;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSearchContextErrorResponse(message=" + this.message + ")";
        }
    }

    /* compiled from: AndroidPackageSearchSelectPackagesMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/e$g;", "", "", "__typename", "Lwb/e$e;", "onMultiItemSearchContextCreatedResponse", "Lwb/e$f;", "onMultiItemSearchContextErrorResponse", "<init>", "(Ljava/lang/String;Lwb/e$e;Lwb/e$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/e$e;", "()Lwb/e$e;", "Lwb/e$f;", "()Lwb/e$f;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e$g, reason: from toString */
    public static final /* data */ class SelectPackage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse;

        public SelectPackage(@NotNull String __typename, OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse, OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse) {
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
            if (!(other instanceof SelectPackage)) {
                return false;
            }
            SelectPackage selectPackage = (SelectPackage) other;
            return Intrinsics.m123810e(this.__typename, selectPackage.__typename) && Intrinsics.m123810e(this.onMultiItemSearchContextCreatedResponse, selectPackage.onMultiItemSearchContextCreatedResponse) && Intrinsics.m123810e(this.onMultiItemSearchContextErrorResponse, selectPackage.onMultiItemSearchContextErrorResponse);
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
            return "SelectPackage(__typename=" + this.__typename + ", onMultiItemSearchContextCreatedResponse=" + this.onMultiItemSearchContextCreatedResponse + ", onMultiItemSearchContextErrorResponse=" + this.onMultiItemSearchContextErrorResponse + ")";
        }
    }

    public AndroidPackageSearchSelectPackagesMutation(@NotNull ContextInput context, @NotNull String sessionId, @NotNull String packageOfferId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(packageOfferId, "packageOfferId");
        this.context = context;
        this.sessionId = sessionId;
        this.packageOfferId = packageOfferId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82330v.f339917a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPackageOfferId() {
        return this.packageOfferId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248303a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPackageSearchSelectPackagesMutation)) {
            return false;
        }
        AndroidPackageSearchSelectPackagesMutation androidPackageSearchSelectPackagesMutation = (AndroidPackageSearchSelectPackagesMutation) other;
        return Intrinsics.m123810e(this.context, androidPackageSearchSelectPackagesMutation.context) && Intrinsics.m123810e(this.sessionId, androidPackageSearchSelectPackagesMutation.sessionId) && Intrinsics.m123810e(this.packageOfferId, androidPackageSearchSelectPackagesMutation.packageOfferId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.packageOfferId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "862e234a4a092ca87c07c8f57c593b6e2ccf3f7ddb59f7a897d4eb6e34d17939";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidPackageSearchSelectPackages";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79510e.f327867a.m250686a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C81915a0.f338788a.m259414a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPackageSearchSelectPackagesMutation(context=" + this.context + ", sessionId=" + this.sessionId + ", packageOfferId=" + this.packageOfferId + ")";
    }
}
