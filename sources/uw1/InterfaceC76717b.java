package uw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerInfoAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m122960d2 = {"Luw1/b;", "", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luw1/b$a;", "Luw1/b$e;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw1.b */
/* loaded from: classes18.dex */
public interface InterfaceC76717b {

    /* compiled from: TravelerInfoAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Luw1/b$a;", "Luw1/b;", "<init>", "()V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.b$a */
    public static final class a implements InterfaceC76717b {

        /* renamed from: a */
        @NotNull
        public static final a f311226a = new a();
    }

    /* compiled from: TravelerInfoAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Luw1/b$b;", "Luw1/b$e;", "<init>", "()V", "", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", PlaceTypes.ROUTE, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.b$b */
    public static final class b implements e {

        /* renamed from: a */
        @NotNull
        public static final b f311227a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String route = "/BasicInfoEdit";

        @Override // uw1.InterfaceC76717b.e
        @NotNull
        /* renamed from: a */
        public String getRoute() {
            return route;
        }
    }

    /* compiled from: TravelerInfoAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Luw1/b$c;", "Luw1/b$e;", "<init>", "()V", "", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", PlaceTypes.ROUTE, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.b$c */
    public static final class c implements e {

        /* renamed from: a */
        @NotNull
        public static final c f311229a = new c();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String route = "/ContactInfoEdit";

        @Override // uw1.InterfaceC76717b.e
        @NotNull
        /* renamed from: a */
        public String getRoute() {
            return route;
        }
    }

    /* compiled from: TravelerInfoAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Luw1/b$d;", "Luw1/b$e;", "", PlaceTypes.ROUTE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.b$d, reason: from toString */
    public static final /* data */ class Redirect implements e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String route;

        public Redirect(@NotNull String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
        }

        @Override // uw1.InterfaceC76717b.e
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getRoute() {
            return this.route;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Redirect) && Intrinsics.m123810e(this.route, ((Redirect) other).route);
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        @NotNull
        public String toString() {
            return "Redirect(route=" + this.route + ")";
        }
    }

    /* compiled from: TravelerInfoAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m122960d2 = {"Luw1/b$e;", "Luw1/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", PlaceTypes.ROUTE, "Luw1/b$b;", "Luw1/b$c;", "Luw1/b$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.b$e */
    public interface e extends InterfaceC76717b {
        @NotNull
        /* renamed from: a */
        String getRoute();
    }
}
