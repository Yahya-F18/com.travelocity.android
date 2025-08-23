package nh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import ih3.CarsDeepLinkParam;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lnh3/b;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnh3/b$a;", "Lnh3/b$b;", "Lnh3/b$c;", "Lnh3/b$d;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh3.b */
/* loaded from: classes7.dex */
public abstract class AbstractC55156b {

    /* compiled from: SearchFormDeepLinkRouter.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lnh3/b$a;", "Lnh3/b;", "Lih3/a;", "param", "<init>", "(Lih3/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lih3/a;", "()Lih3/a;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nh3.b$a, reason: from toString */
    public static final /* data */ class Car extends AbstractC55156b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsDeepLinkParam param;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Car(@NotNull CarsDeepLinkParam param) {
            super(null);
            Intrinsics.checkNotNullParameter(param, "param");
            this.param = param;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarsDeepLinkParam getParam() {
            return this.param;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Car) && Intrinsics.m123810e(this.param, ((Car) other).param);
        }

        public int hashCode() {
            return this.param.hashCode();
        }

        @NotNull
        public String toString() {
            return "Car(param=" + this.param + ")";
        }
    }

    /* compiled from: SearchFormDeepLinkRouter.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lnh3/b$b;", "Lnh3/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "param", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nh3.b$b, reason: from toString */
    public static final /* data */ class Lodging extends AbstractC55156b {

        /* renamed from: b */
        public static final int f218307b = LodgingSRPParams.$stable;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingSRPParams param;

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingSRPParams getParam() {
            return this.param;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Lodging) && Intrinsics.m123810e(this.param, ((Lodging) other).param);
        }

        public int hashCode() {
            return this.param.hashCode();
        }

        @NotNull
        public String toString() {
            return "Lodging(param=" + this.param + ")";
        }
    }

    /* compiled from: SearchFormDeepLinkRouter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lnh3/b$c;", "Lnh3/b;", "<init>", "()V", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nh3.b$c */
    public static final class c extends AbstractC55156b {
        public c() {
            super(null);
        }
    }

    /* compiled from: SearchFormDeepLinkRouter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u0004¨\u0006\u0010"}, m122960d2 = {"Lnh3/b$d;", "Lnh3/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "url", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nh3.b$d, reason: from toString */
    public static final /* data */ class WebView extends AbstractC55156b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebView) && Intrinsics.m123810e(this.url, ((WebView) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "WebView(url=" + this.url + ")";
        }
    }

    public /* synthetic */ AbstractC55156b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC55156b() {
    }
}
