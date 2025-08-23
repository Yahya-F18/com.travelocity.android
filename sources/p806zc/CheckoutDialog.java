package p806zc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cy1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutDialog.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0016\u001d\u001aB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lzc/d;", "Lma/m0;", "Lzc/d$a;", "data", "", "", "showTrigger", "hideTrigger", "<init>", "(Lzc/d$a;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lzc/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzc/d$a;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zc.d, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CheckoutDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Data data;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> showTrigger;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> hideTrigger;

    /* compiled from: CheckoutDialog.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzc/d$a;", "", "Lzc/d$b;", "loader", "", "Lzc/d$c;", "primaryContents", "<init>", "(Lzc/d$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzc/d$b;", "()Lzc/d$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zc.d$a, reason: from toString */
    public static final /* data */ class Data {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Loader loader;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PrimaryContent> primaryContents;

        public Data(Loader loader, @NotNull List<PrimaryContent> primaryContents) {
            Intrinsics.checkNotNullParameter(primaryContents, "primaryContents");
            this.loader = loader;
            this.primaryContents = primaryContents;
        }

        /* renamed from: a, reason: from getter */
        public final Loader getLoader() {
            return this.loader;
        }

        @NotNull
        /* renamed from: b */
        public final List<PrimaryContent> m273337b() {
            return this.primaryContents;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.loader, data.loader) && Intrinsics.m123810e(this.primaryContents, data.primaryContents);
        }

        public int hashCode() {
            Loader loader = this.loader;
            return ((loader == null ? 0 : loader.hashCode()) * 31) + this.primaryContents.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loader=" + this.loader + ", primaryContents=" + this.primaryContents + ")";
        }
    }

    /* compiled from: CheckoutDialog.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lzc/d$b;", "", "Lmd0/cy1;", "size", "<init>", "(Lmd0/cy1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/cy1;", "()Lmd0/cy1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zc.d$b, reason: from toString */
    public static final /* data */ class Loader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final cy1 size;

        public Loader(@NotNull cy1 size) {
            Intrinsics.checkNotNullParameter(size, "size");
            this.size = size;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final cy1 getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loader) && this.size == ((Loader) other).size;
        }

        public int hashCode() {
            return this.size.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loader(size=" + this.size + ")";
        }
    }

    /* compiled from: CheckoutDialog.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lzc/d$c;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zc.d$c, reason: from toString */
    public static final /* data */ class PrimaryContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public PrimaryContent(@NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryContent)) {
                return false;
            }
            PrimaryContent primaryContent = (PrimaryContent) other;
            return Intrinsics.m123810e(this.text, primaryContent.text) && Intrinsics.m123810e(this.accessibility, primaryContent.accessibility);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PrimaryContent(text=" + this.text + ", accessibility=" + this.accessibility + ")";
        }
    }

    public CheckoutDialog(@NotNull Data data, @NotNull List<String> showTrigger, @NotNull List<String> hideTrigger) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(showTrigger, "showTrigger");
        Intrinsics.checkNotNullParameter(hideTrigger, "hideTrigger");
        this.data = data;
        this.showTrigger = showTrigger;
        this.hideTrigger = hideTrigger;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m273334b() {
        return this.hideTrigger;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m273335c() {
        return this.showTrigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutDialog)) {
            return false;
        }
        CheckoutDialog checkoutDialog = (CheckoutDialog) other;
        return Intrinsics.m123810e(this.data, checkoutDialog.data) && Intrinsics.m123810e(this.showTrigger, checkoutDialog.showTrigger) && Intrinsics.m123810e(this.hideTrigger, checkoutDialog.hideTrigger);
    }

    public int hashCode() {
        return (((this.data.hashCode() * 31) + this.showTrigger.hashCode()) * 31) + this.hideTrigger.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutDialog(data=" + this.data + ", showTrigger=" + this.showTrigger + ", hideTrigger=" + this.hideTrigger + ")";
    }
}
