package bw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ey4;
import md0.u30;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrandPreferencesAction.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lbw1/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbw1/a$a;", "Lbw1/a$b;", "Lbw1/a$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw1.a */
/* loaded from: classes18.dex */
public interface InterfaceC7127a {

    /* compiled from: BrandPreferencesAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lbw1/a$a;", "Lbw1/a;", "<init>", "()V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.a$a */
    public static final class a implements InterfaceC7127a {

        /* renamed from: a */
        @NotNull
        public static final a f37154a = new a();
    }

    /* compiled from: BrandPreferencesAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lbw1/a$b;", "Lbw1/a;", "", "url", "Lmd0/u30;", "communicationPreferencesOptionsType", "<init>", "(Ljava/lang/String;Lmd0/u30;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u30;", "getCommunicationPreferencesOptionsType", "()Lmd0/u30;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.a$b, reason: from toString */
    public static final /* data */ class OpenWebView implements InterfaceC7127a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final u30 communicationPreferencesOptionsType;

        public OpenWebView(@NotNull String url, @NotNull u30 communicationPreferencesOptionsType) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(communicationPreferencesOptionsType, "communicationPreferencesOptionsType");
            this.url = url;
            this.communicationPreferencesOptionsType = communicationPreferencesOptionsType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenWebView)) {
                return false;
            }
            OpenWebView openWebView = (OpenWebView) other;
            return Intrinsics.m123810e(this.url, openWebView.url) && this.communicationPreferencesOptionsType == openWebView.communicationPreferencesOptionsType;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.communicationPreferencesOptionsType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenWebView(url=" + this.url + ", communicationPreferencesOptionsType=" + this.communicationPreferencesOptionsType + ")";
        }
    }

    /* compiled from: BrandPreferencesAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lbw1/a$c;", "Lbw1/a;", "", PlaceTypes.ROUTE, "Lmd0/u30;", "communicationPreferencesOptionsType", "Lmd0/ey4;", "subExperienceType", "<init>", "(Ljava/lang/String;Lmd0/u30;Lmd0/ey4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u30;", "()Lmd0/u30;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ey4;", "()Lmd0/ey4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.a$c, reason: from toString */
    public static final /* data */ class RoutingAction implements InterfaceC7127a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String route;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final u30 communicationPreferencesOptionsType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ey4 subExperienceType;

        public RoutingAction(@NotNull String route, u30 u30Var, ey4 ey4Var) {
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
            this.communicationPreferencesOptionsType = u30Var;
            this.subExperienceType = ey4Var;
        }

        /* renamed from: a, reason: from getter */
        public final u30 getCommunicationPreferencesOptionsType() {
            return this.communicationPreferencesOptionsType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getRoute() {
            return this.route;
        }

        /* renamed from: c, reason: from getter */
        public final ey4 getSubExperienceType() {
            return this.subExperienceType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoutingAction)) {
                return false;
            }
            RoutingAction routingAction = (RoutingAction) other;
            return Intrinsics.m123810e(this.route, routingAction.route) && this.communicationPreferencesOptionsType == routingAction.communicationPreferencesOptionsType && this.subExperienceType == routingAction.subExperienceType;
        }

        public int hashCode() {
            int iHashCode = this.route.hashCode() * 31;
            u30 u30Var = this.communicationPreferencesOptionsType;
            int iHashCode2 = (iHashCode + (u30Var == null ? 0 : u30Var.hashCode())) * 31;
            ey4 ey4Var = this.subExperienceType;
            return iHashCode2 + (ey4Var != null ? ey4Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RoutingAction(route=" + this.route + ", communicationPreferencesOptionsType=" + this.communicationPreferencesOptionsType + ", subExperienceType=" + this.subExperienceType + ")";
        }
    }
}
