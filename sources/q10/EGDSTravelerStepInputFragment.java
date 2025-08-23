package q10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsLocalizedText;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTravelerStepInputFragment.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0018>%#B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J®\u0001\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b#\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b)\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b,\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b-\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b0\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b1\u0010\u001bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b4\u0010\u001bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b5\u00108R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b6\u00108R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b9\u0010\u001dR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b<\u0010(\u001a\u0004\b:\u0010\u001bR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b<\u0010\u001d¨\u0006?"}, m122960d2 = {"Lq10/w0;", "Lma/m0;", "Lq10/w0$a;", "decreaseAnalytics", "", "decreaseText", "Lq10/w0$b;", "decreaseTextTemplate", "egdsElementId", "Lq10/w0$c;", "increaseAnalytics", "increaseText", "Lq10/w0$d;", "increaseTextTemplate", Element.JSON_PROPERTY_KEY, PillElement.JSON_PROPERTY_LABEL, "", "max", "min", "step", "subLabel", "value", "<init>", "(Lq10/w0$a;Ljava/lang/String;Lq10/w0$b;Ljava/lang/String;Lq10/w0$c;Ljava/lang/String;Lq10/w0$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/w0$a;Ljava/lang/String;Lq10/w0$b;Ljava/lang/String;Lq10/w0$c;Ljava/lang/String;Lq10/w0$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;I)Lq10/w0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq10/w0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0$a;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lq10/w0$b;", "()Lq10/w0$b;", "g", "h", "Lq10/w0$c;", "()Lq10/w0$c;", "i", "j", "Lq10/w0$d;", "()Lq10/w0$d;", "k", "l", "m", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "n", "o", "I", "p", "q", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.w0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSTravelerStepInputFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DecreaseAnalytics decreaseAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String decreaseText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final DecreaseTextTemplate decreaseTextTemplate;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final IncreaseAnalytics increaseAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String increaseText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final IncreaseTextTemplate increaseTextTemplate;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String key;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Integer max;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Integer min;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final int step;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String subLabel;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final int value;

    /* compiled from: EGDSTravelerStepInputFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/w0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.w0$a, reason: from toString */
    public static final /* data */ class DecreaseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DecreaseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof DecreaseAnalytics)) {
                return false;
            }
            DecreaseAnalytics decreaseAnalytics = (DecreaseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, decreaseAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, decreaseAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DecreaseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: EGDSTravelerStepInputFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/w0$b;", "", "", "__typename", "Lge/b5;", "egdsLocalizedText", "<init>", "(Ljava/lang/String;Lge/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b5;", "()Lge/b5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.w0$b, reason: from toString */
    public static final /* data */ class DecreaseTextTemplate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsLocalizedText egdsLocalizedText;

        public DecreaseTextTemplate(@NotNull String __typename, @NotNull EgdsLocalizedText egdsLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsLocalizedText, "egdsLocalizedText");
            this.__typename = __typename;
            this.egdsLocalizedText = egdsLocalizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsLocalizedText getEgdsLocalizedText() {
            return this.egdsLocalizedText;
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
            if (!(other instanceof DecreaseTextTemplate)) {
                return false;
            }
            DecreaseTextTemplate decreaseTextTemplate = (DecreaseTextTemplate) other;
            return Intrinsics.m123810e(this.__typename, decreaseTextTemplate.__typename) && Intrinsics.m123810e(this.egdsLocalizedText, decreaseTextTemplate.egdsLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "DecreaseTextTemplate(__typename=" + this.__typename + ", egdsLocalizedText=" + this.egdsLocalizedText + ")";
        }
    }

    /* compiled from: EGDSTravelerStepInputFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/w0$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.w0$c, reason: from toString */
    public static final /* data */ class IncreaseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public IncreaseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof IncreaseAnalytics)) {
                return false;
            }
            IncreaseAnalytics increaseAnalytics = (IncreaseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, increaseAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, increaseAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "IncreaseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: EGDSTravelerStepInputFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/w0$d;", "", "", "__typename", "Lge/b5;", "egdsLocalizedText", "<init>", "(Ljava/lang/String;Lge/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b5;", "()Lge/b5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.w0$d, reason: from toString */
    public static final /* data */ class IncreaseTextTemplate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsLocalizedText egdsLocalizedText;

        public IncreaseTextTemplate(@NotNull String __typename, @NotNull EgdsLocalizedText egdsLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsLocalizedText, "egdsLocalizedText");
            this.__typename = __typename;
            this.egdsLocalizedText = egdsLocalizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsLocalizedText getEgdsLocalizedText() {
            return this.egdsLocalizedText;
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
            if (!(other instanceof IncreaseTextTemplate)) {
                return false;
            }
            IncreaseTextTemplate increaseTextTemplate = (IncreaseTextTemplate) other;
            return Intrinsics.m123810e(this.__typename, increaseTextTemplate.__typename) && Intrinsics.m123810e(this.egdsLocalizedText, increaseTextTemplate.egdsLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "IncreaseTextTemplate(__typename=" + this.__typename + ", egdsLocalizedText=" + this.egdsLocalizedText + ")";
        }
    }

    public EGDSTravelerStepInputFragment(@NotNull DecreaseAnalytics decreaseAnalytics, String str, DecreaseTextTemplate decreaseTextTemplate, String str2, @NotNull IncreaseAnalytics increaseAnalytics, String str3, IncreaseTextTemplate increaseTextTemplate, String str4, @NotNull String label, Integer num, Integer num2, int i14, String str5, int i15) {
        Intrinsics.checkNotNullParameter(decreaseAnalytics, "decreaseAnalytics");
        Intrinsics.checkNotNullParameter(increaseAnalytics, "increaseAnalytics");
        Intrinsics.checkNotNullParameter(label, "label");
        this.decreaseAnalytics = decreaseAnalytics;
        this.decreaseText = str;
        this.decreaseTextTemplate = decreaseTextTemplate;
        this.egdsElementId = str2;
        this.increaseAnalytics = increaseAnalytics;
        this.increaseText = str3;
        this.increaseTextTemplate = increaseTextTemplate;
        this.key = str4;
        this.label = label;
        this.max = num;
        this.min = num2;
        this.step = i14;
        this.subLabel = str5;
        this.value = i15;
    }

    @NotNull
    /* renamed from: a */
    public final EGDSTravelerStepInputFragment m192889a(@NotNull DecreaseAnalytics decreaseAnalytics, String decreaseText, DecreaseTextTemplate decreaseTextTemplate, String egdsElementId, @NotNull IncreaseAnalytics increaseAnalytics, String increaseText, IncreaseTextTemplate increaseTextTemplate, String key, @NotNull String label, Integer max, Integer min, int step, String subLabel, int value) {
        Intrinsics.checkNotNullParameter(decreaseAnalytics, "decreaseAnalytics");
        Intrinsics.checkNotNullParameter(increaseAnalytics, "increaseAnalytics");
        Intrinsics.checkNotNullParameter(label, "label");
        return new EGDSTravelerStepInputFragment(decreaseAnalytics, decreaseText, decreaseTextTemplate, egdsElementId, increaseAnalytics, increaseText, increaseTextTemplate, key, label, max, min, step, subLabel, value);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DecreaseAnalytics getDecreaseAnalytics() {
        return this.decreaseAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getDecreaseText() {
        return this.decreaseText;
    }

    /* renamed from: e, reason: from getter */
    public final DecreaseTextTemplate getDecreaseTextTemplate() {
        return this.decreaseTextTemplate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTravelerStepInputFragment)) {
            return false;
        }
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = (EGDSTravelerStepInputFragment) other;
        return Intrinsics.m123810e(this.decreaseAnalytics, eGDSTravelerStepInputFragment.decreaseAnalytics) && Intrinsics.m123810e(this.decreaseText, eGDSTravelerStepInputFragment.decreaseText) && Intrinsics.m123810e(this.decreaseTextTemplate, eGDSTravelerStepInputFragment.decreaseTextTemplate) && Intrinsics.m123810e(this.egdsElementId, eGDSTravelerStepInputFragment.egdsElementId) && Intrinsics.m123810e(this.increaseAnalytics, eGDSTravelerStepInputFragment.increaseAnalytics) && Intrinsics.m123810e(this.increaseText, eGDSTravelerStepInputFragment.increaseText) && Intrinsics.m123810e(this.increaseTextTemplate, eGDSTravelerStepInputFragment.increaseTextTemplate) && Intrinsics.m123810e(this.key, eGDSTravelerStepInputFragment.key) && Intrinsics.m123810e(this.label, eGDSTravelerStepInputFragment.label) && Intrinsics.m123810e(this.max, eGDSTravelerStepInputFragment.max) && Intrinsics.m123810e(this.min, eGDSTravelerStepInputFragment.min) && this.step == eGDSTravelerStepInputFragment.step && Intrinsics.m123810e(this.subLabel, eGDSTravelerStepInputFragment.subLabel) && this.value == eGDSTravelerStepInputFragment.value;
    }

    /* renamed from: f, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final IncreaseAnalytics getIncreaseAnalytics() {
        return this.increaseAnalytics;
    }

    /* renamed from: h, reason: from getter */
    public final String getIncreaseText() {
        return this.increaseText;
    }

    public int hashCode() {
        int iHashCode = this.decreaseAnalytics.hashCode() * 31;
        String str = this.decreaseText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DecreaseTextTemplate decreaseTextTemplate = this.decreaseTextTemplate;
        int iHashCode3 = (iHashCode2 + (decreaseTextTemplate == null ? 0 : decreaseTextTemplate.hashCode())) * 31;
        String str2 = this.egdsElementId;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.increaseAnalytics.hashCode()) * 31;
        String str3 = this.increaseText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        IncreaseTextTemplate increaseTextTemplate = this.increaseTextTemplate;
        int iHashCode6 = (iHashCode5 + (increaseTextTemplate == null ? 0 : increaseTextTemplate.hashCode())) * 31;
        String str4 = this.key;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.label.hashCode()) * 31;
        Integer num = this.max;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.min;
        int iHashCode9 = (((iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.step)) * 31;
        String str5 = this.subLabel;
        return ((iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31) + Integer.hashCode(this.value);
    }

    /* renamed from: i, reason: from getter */
    public final IncreaseTextTemplate getIncreaseTextTemplate() {
        return this.increaseTextTemplate;
    }

    /* renamed from: j, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: l, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* renamed from: m, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    /* renamed from: n, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* renamed from: o, reason: from getter */
    public final String getSubLabel() {
        return this.subLabel;
    }

    /* renamed from: p, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "EGDSTravelerStepInputFragment(decreaseAnalytics=" + this.decreaseAnalytics + ", decreaseText=" + this.decreaseText + ", decreaseTextTemplate=" + this.decreaseTextTemplate + ", egdsElementId=" + this.egdsElementId + ", increaseAnalytics=" + this.increaseAnalytics + ", increaseText=" + this.increaseText + ", increaseTextTemplate=" + this.increaseTextTemplate + ", key=" + this.key + ", label=" + this.label + ", max=" + this.max + ", min=" + this.min + ", step=" + this.step + ", subLabel=" + this.subLabel + ", value=" + this.value + ")";
    }
}
