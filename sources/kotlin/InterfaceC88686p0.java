package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCommonAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lzv1/p0;", "", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzv1/p0$a;", "Lzv1/p0$b;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv1.p0 */
/* loaded from: classes18.dex */
public interface InterfaceC88686p0 {

    /* compiled from: UniversalProfileCommonAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzv1/p0$a;", "Lzv1/p0;", "<init>", "()V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv1.p0$a */
    public static final class a implements InterfaceC88686p0 {

        /* renamed from: a */
        @NotNull
        public static final a f366859a = new a();
    }

    /* compiled from: UniversalProfileCommonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lzv1/p0$b;", "Lzv1/p0;", "", PlaceTypes.ROUTE, "input", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv1.p0$b, reason: from toString */
    public static final /* data */ class Redirect implements InterfaceC88686p0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String route;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String input;

        public Redirect(@NotNull String route, @NotNull String input) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(input, "input");
            this.route = route;
            this.input = input;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getRoute() {
            return this.route;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Redirect)) {
                return false;
            }
            Redirect redirect = (Redirect) other;
            return Intrinsics.m123810e(this.route, redirect.route) && Intrinsics.m123810e(this.input, redirect.input);
        }

        public int hashCode() {
            return (this.route.hashCode() * 31) + this.input.hashCode();
        }

        @NotNull
        public String toString() {
            return "Redirect(route=" + this.route + ", input=" + this.input + ")";
        }

        public /* synthetic */ Redirect(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? "" : str2);
        }
    }
}
