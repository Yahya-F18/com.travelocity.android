package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.jt0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideImpressionAnalytics.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0019'B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010\u001c\u001a\u0004\b\u0017\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ls30/h;", "Lma/m0;", "Lmd0/jt0;", "name", "", "value", "Ls30/h$b;", "uisPrimeAnalytics", "Ls30/h$a;", "clickstreamAnalytics", "<init>", "(Lmd0/jt0;Ljava/lang/Double;Ls30/h$b;Ls30/h$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/jt0;", "b", "()Lmd0/jt0;", "getName$annotations", "()V", "e", "Ljava/lang/Double;", "()Ljava/lang/Double;", "getValue$annotations", PhoneLaunchActivity.TAG, "Ls30/h$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/h$b;", "g", "Ls30/h$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/h$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.h, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ClientSideImpressionAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final jt0 name;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Double value;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final UisPrimeAnalytics uisPrimeAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* compiled from: ClientSideImpressionAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/h$a;", "", "", "__typename", "Lke/c;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Lke/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c;", "()Lke/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h$a, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClickstreamAnalytics clickstreamAnalytics;

        public ClickstreamAnalytics(@NotNull String __typename, @NotNull ke.ClickstreamAnalytics clickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
            this.__typename = __typename;
            this.clickstreamAnalytics = clickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClickstreamAnalytics getClickstreamAnalytics() {
            return this.clickstreamAnalytics;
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
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickstreamAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalytics, clickstreamAnalytics.clickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(__typename=" + this.__typename + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
        }
    }

    /* compiled from: ClientSideImpressionAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ls30/h$b;", "", "", "__typename", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lke/p;", "clientSideIncludeUISPrimeAnalytics", "<init>", "(Ljava/lang/String;Lmd0/vr0;Lke/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/vr0;", "()Lmd0/vr0;", "Lke/p;", "()Lke/p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h$b, reason: from toString */
    public static final /* data */ class UisPrimeAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;

        public UisPrimeAnalytics(@NotNull String __typename, vr0 vr0Var, @NotNull ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideIncludeUISPrimeAnalytics, "clientSideIncludeUISPrimeAnalytics");
            this.__typename = __typename;
            this.eventType = vr0Var;
            this.clientSideIncludeUISPrimeAnalytics = clientSideIncludeUISPrimeAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideIncludeUISPrimeAnalytics getClientSideIncludeUISPrimeAnalytics() {
            return this.clientSideIncludeUISPrimeAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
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
            if (!(other instanceof UisPrimeAnalytics)) {
                return false;
            }
            UisPrimeAnalytics uisPrimeAnalytics = (UisPrimeAnalytics) other;
            return Intrinsics.m123810e(this.__typename, uisPrimeAnalytics.__typename) && this.eventType == uisPrimeAnalytics.eventType && Intrinsics.m123810e(this.clientSideIncludeUISPrimeAnalytics, uisPrimeAnalytics.clientSideIncludeUISPrimeAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            vr0 vr0Var = this.eventType;
            return ((iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode())) * 31) + this.clientSideIncludeUISPrimeAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "UisPrimeAnalytics(__typename=" + this.__typename + ", eventType=" + this.eventType + ", clientSideIncludeUISPrimeAnalytics=" + this.clientSideIncludeUISPrimeAnalytics + ")";
        }
    }

    public ClientSideImpressionAnalytics(jt0 jt0Var, Double d14, UisPrimeAnalytics uisPrimeAnalytics, ClickstreamAnalytics clickstreamAnalytics) {
        this.name = jt0Var;
        this.value = d14;
        this.uisPrimeAnalytics = uisPrimeAnalytics;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final jt0 getName() {
        return this.name;
    }

    /* renamed from: c, reason: from getter */
    public final UisPrimeAnalytics getUisPrimeAnalytics() {
        return this.uisPrimeAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSideImpressionAnalytics)) {
            return false;
        }
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = (ClientSideImpressionAnalytics) other;
        return this.name == clientSideImpressionAnalytics.name && Intrinsics.m123810e(this.value, clientSideImpressionAnalytics.value) && Intrinsics.m123810e(this.uisPrimeAnalytics, clientSideImpressionAnalytics.uisPrimeAnalytics) && Intrinsics.m123810e(this.clickstreamAnalytics, clientSideImpressionAnalytics.clickstreamAnalytics);
    }

    public int hashCode() {
        jt0 jt0Var = this.name;
        int iHashCode = (jt0Var == null ? 0 : jt0Var.hashCode()) * 31;
        Double d14 = this.value;
        int iHashCode2 = (iHashCode + (d14 == null ? 0 : d14.hashCode())) * 31;
        UisPrimeAnalytics uisPrimeAnalytics = this.uisPrimeAnalytics;
        int iHashCode3 = (iHashCode2 + (uisPrimeAnalytics == null ? 0 : uisPrimeAnalytics.hashCode())) * 31;
        ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode3 + (clickstreamAnalytics != null ? clickstreamAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClientSideImpressionAnalytics(name=" + this.name + ", value=" + this.value + ", uisPrimeAnalytics=" + this.uisPrimeAnalytics + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}
