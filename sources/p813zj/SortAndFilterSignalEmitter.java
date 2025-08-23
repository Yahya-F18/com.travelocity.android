package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import ge.EgdsBasicLocalizedText;
import ge.EgdsPill;
import ge.EgdsPlainText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vk3;
import md0.xk3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortAndFilterSignalEmitter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u001f\u001b\u001d\u0014\u0016\u0019\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lzj/mc;", "Lma/m0;", "", "signalId", "Lmd0/xk3;", ConditionalElement.JSON_PROPERTY_CONDITION, "Lzj/mc$g;", "payload", "<init>", "(Ljava/lang/String;Lmd0/xk3;Lzj/mc$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lmd0/xk3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/xk3;", PhoneLaunchActivity.TAG, "Lzj/mc$g;", "b", "()Lzj/mc$g;", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.mc, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SortAndFilterSignalEmitter implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String signalId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final xk3 condition;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Payload payload;

    /* compiled from: SortAndFilterSignalEmitter.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzj/mc$a;", "", "", "__typename", "id", "Lge/k6;", "egdsPill", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lge/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/k6;", "()Lge/k6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.mc$a, reason: from toString */
    public static final /* data */ class Filter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPill egdsPill;

        public Filter(@NotNull String __typename, String str, @NotNull EgdsPill egdsPill) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPill, "egdsPill");
            this.__typename = __typename;
            this.id = str;
            this.egdsPill = egdsPill;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPill getEgdsPill() {
            return this.egdsPill;
        }

        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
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
            if (!(other instanceof Filter)) {
                return false;
            }
            Filter filter = (Filter) other;
            return Intrinsics.m123810e(this.__typename, filter.__typename) && Intrinsics.m123810e(this.id, filter.id) && Intrinsics.m123810e(this.egdsPill, filter.egdsPill);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.id;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.egdsPill.hashCode();
        }

        @NotNull
        public String toString() {
            return "Filter(__typename=" + this.__typename + ", id=" + this.id + ", egdsPill=" + this.egdsPill + ")";
        }
    }

    /* compiled from: SortAndFilterSignalEmitter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/mc$b;", "", "", "__typename", "Lzj/mc$d;", "onEGDSPlainText", "Lzj/mc$c;", "onEGDSLocalizedText", "<init>", "(Ljava/lang/String;Lzj/mc$d;Lzj/mc$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lzj/mc$d;", "()Lzj/mc$d;", "Lzj/mc$c;", "()Lzj/mc$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.mc$b, reason: from toString */
    public static final /* data */ class FilterName {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSPlainText onEGDSPlainText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSLocalizedText onEGDSLocalizedText;

        public FilterName(@NotNull String __typename, OnEGDSPlainText onEGDSPlainText, OnEGDSLocalizedText onEGDSLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSPlainText = onEGDSPlainText;
            this.onEGDSLocalizedText = onEGDSLocalizedText;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSLocalizedText getOnEGDSLocalizedText() {
            return this.onEGDSLocalizedText;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSPlainText getOnEGDSPlainText() {
            return this.onEGDSPlainText;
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
            if (!(other instanceof FilterName)) {
                return false;
            }
            FilterName filterName = (FilterName) other;
            return Intrinsics.m123810e(this.__typename, filterName.__typename) && Intrinsics.m123810e(this.onEGDSPlainText, filterName.onEGDSPlainText) && Intrinsics.m123810e(this.onEGDSLocalizedText, filterName.onEGDSLocalizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSPlainText onEGDSPlainText = this.onEGDSPlainText;
            int iHashCode2 = (iHashCode + (onEGDSPlainText == null ? 0 : onEGDSPlainText.hashCode())) * 31;
            OnEGDSLocalizedText onEGDSLocalizedText = this.onEGDSLocalizedText;
            return iHashCode2 + (onEGDSLocalizedText != null ? onEGDSLocalizedText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FilterName(__typename=" + this.__typename + ", onEGDSPlainText=" + this.onEGDSPlainText + ", onEGDSLocalizedText=" + this.onEGDSLocalizedText + ")";
        }
    }

    /* compiled from: SortAndFilterSignalEmitter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/mc$c;", "", "", "__typename", "Lge/z;", "egdsBasicLocalizedText", "<init>", "(Ljava/lang/String;Lge/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/z;", "()Lge/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.mc$c, reason: from toString */
    public static final /* data */ class OnEGDSLocalizedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicLocalizedText egdsBasicLocalizedText;

        public OnEGDSLocalizedText(@NotNull String __typename, EgdsBasicLocalizedText egdsBasicLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicLocalizedText = egdsBasicLocalizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicLocalizedText getEgdsBasicLocalizedText() {
            return this.egdsBasicLocalizedText;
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
            if (!(other instanceof OnEGDSLocalizedText)) {
                return false;
            }
            OnEGDSLocalizedText onEGDSLocalizedText = (OnEGDSLocalizedText) other;
            return Intrinsics.m123810e(this.__typename, onEGDSLocalizedText.__typename) && Intrinsics.m123810e(this.egdsBasicLocalizedText, onEGDSLocalizedText.egdsBasicLocalizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicLocalizedText egdsBasicLocalizedText = this.egdsBasicLocalizedText;
            return iHashCode + (egdsBasicLocalizedText == null ? 0 : egdsBasicLocalizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSLocalizedText(__typename=" + this.__typename + ", egdsBasicLocalizedText=" + this.egdsBasicLocalizedText + ")";
        }
    }

    /* compiled from: SortAndFilterSignalEmitter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/mc$d;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "<init>", "(Ljava/lang/String;Lge/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/p6;", "()Lge/p6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.mc$d, reason: from toString */
    public static final /* data */ class OnEGDSPlainText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPlainText egdsPlainText;

        public OnEGDSPlainText(@NotNull String __typename, @NotNull EgdsPlainText egdsPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPlainText, "egdsPlainText");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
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
            if (!(other instanceof OnEGDSPlainText)) {
                return false;
            }
            OnEGDSPlainText onEGDSPlainText = (OnEGDSPlainText) other;
            return Intrinsics.m123810e(this.__typename, onEGDSPlainText.__typename) && Intrinsics.m123810e(this.egdsPlainText, onEGDSPlainText.egdsPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ")";
        }
    }

    /* compiled from: SortAndFilterSignalEmitter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lzj/mc$e;", "", "Lmd0/vk3;", "type", "", "filterId", "<init>", "(Lmd0/vk3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vk3;", "b", "()Lmd0/vk3;", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.mc$e, reason: from toString */
    public static final /* data */ class OnSortAndFilterBasicFilterPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final vk3 type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String filterId;

        public OnSortAndFilterBasicFilterPayload(@NotNull vk3 type, @NotNull String filterId) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(filterId, "filterId");
            this.type = type;
            this.filterId = filterId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getFilterId() {
            return this.filterId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final vk3 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnSortAndFilterBasicFilterPayload)) {
                return false;
            }
            OnSortAndFilterBasicFilterPayload onSortAndFilterBasicFilterPayload = (OnSortAndFilterBasicFilterPayload) other;
            return this.type == onSortAndFilterBasicFilterPayload.type && Intrinsics.m123810e(this.filterId, onSortAndFilterBasicFilterPayload.filterId);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.filterId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSortAndFilterBasicFilterPayload(type=" + this.type + ", filterId=" + this.filterId + ")";
        }
    }

    /* compiled from: SortAndFilterSignalEmitter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/mc$f;", "", "Lzj/mc$b;", "filterName", "", "deselectionSignalId", "Lzj/mc$a;", "filter", "<init>", "(Lzj/mc$b;Ljava/lang/String;Lzj/mc$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzj/mc$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/mc$b;", "b", "Ljava/lang/String;", "Lzj/mc$a;", "()Lzj/mc$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.mc$f, reason: from toString */
    public static final /* data */ class OnSortAndFilterSelectedFilterPillPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FilterName filterName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String deselectionSignalId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Filter filter;

        public OnSortAndFilterSelectedFilterPillPayload(@NotNull FilterName filterName, String str, @NotNull Filter filter) {
            Intrinsics.checkNotNullParameter(filterName, "filterName");
            Intrinsics.checkNotNullParameter(filter, "filter");
            this.filterName = filterName;
            this.deselectionSignalId = str;
            this.filter = filter;
        }

        /* renamed from: a, reason: from getter */
        public final String getDeselectionSignalId() {
            return this.deselectionSignalId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Filter getFilter() {
            return this.filter;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FilterName getFilterName() {
            return this.filterName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnSortAndFilterSelectedFilterPillPayload)) {
                return false;
            }
            OnSortAndFilterSelectedFilterPillPayload onSortAndFilterSelectedFilterPillPayload = (OnSortAndFilterSelectedFilterPillPayload) other;
            return Intrinsics.m123810e(this.filterName, onSortAndFilterSelectedFilterPillPayload.filterName) && Intrinsics.m123810e(this.deselectionSignalId, onSortAndFilterSelectedFilterPillPayload.deselectionSignalId) && Intrinsics.m123810e(this.filter, onSortAndFilterSelectedFilterPillPayload.filter);
        }

        public int hashCode() {
            int iHashCode = this.filterName.hashCode() * 31;
            String str = this.deselectionSignalId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.filter.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSortAndFilterSelectedFilterPillPayload(filterName=" + this.filterName + ", deselectionSignalId=" + this.deselectionSignalId + ", filter=" + this.filter + ")";
        }
    }

    /* compiled from: SortAndFilterSignalEmitter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/mc$g;", "", "", "__typename", "Lzj/mc$f;", "onSortAndFilterSelectedFilterPillPayload", "Lzj/mc$e;", "onSortAndFilterBasicFilterPayload", "<init>", "(Ljava/lang/String;Lzj/mc$f;Lzj/mc$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lzj/mc$f;", "()Lzj/mc$f;", "Lzj/mc$e;", "()Lzj/mc$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.mc$g, reason: from toString */
    public static final /* data */ class Payload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnSortAndFilterSelectedFilterPillPayload onSortAndFilterSelectedFilterPillPayload;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnSortAndFilterBasicFilterPayload onSortAndFilterBasicFilterPayload;

        public Payload(@NotNull String __typename, OnSortAndFilterSelectedFilterPillPayload onSortAndFilterSelectedFilterPillPayload, OnSortAndFilterBasicFilterPayload onSortAndFilterBasicFilterPayload) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onSortAndFilterSelectedFilterPillPayload = onSortAndFilterSelectedFilterPillPayload;
            this.onSortAndFilterBasicFilterPayload = onSortAndFilterBasicFilterPayload;
        }

        /* renamed from: a, reason: from getter */
        public final OnSortAndFilterBasicFilterPayload getOnSortAndFilterBasicFilterPayload() {
            return this.onSortAndFilterBasicFilterPayload;
        }

        /* renamed from: b, reason: from getter */
        public final OnSortAndFilterSelectedFilterPillPayload getOnSortAndFilterSelectedFilterPillPayload() {
            return this.onSortAndFilterSelectedFilterPillPayload;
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
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.m123810e(this.__typename, payload.__typename) && Intrinsics.m123810e(this.onSortAndFilterSelectedFilterPillPayload, payload.onSortAndFilterSelectedFilterPillPayload) && Intrinsics.m123810e(this.onSortAndFilterBasicFilterPayload, payload.onSortAndFilterBasicFilterPayload);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnSortAndFilterSelectedFilterPillPayload onSortAndFilterSelectedFilterPillPayload = this.onSortAndFilterSelectedFilterPillPayload;
            int iHashCode2 = (iHashCode + (onSortAndFilterSelectedFilterPillPayload == null ? 0 : onSortAndFilterSelectedFilterPillPayload.hashCode())) * 31;
            OnSortAndFilterBasicFilterPayload onSortAndFilterBasicFilterPayload = this.onSortAndFilterBasicFilterPayload;
            return iHashCode2 + (onSortAndFilterBasicFilterPayload != null ? onSortAndFilterBasicFilterPayload.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Payload(__typename=" + this.__typename + ", onSortAndFilterSelectedFilterPillPayload=" + this.onSortAndFilterSelectedFilterPillPayload + ", onSortAndFilterBasicFilterPayload=" + this.onSortAndFilterBasicFilterPayload + ")";
        }
    }

    public SortAndFilterSignalEmitter(@NotNull String signalId, @NotNull xk3 condition, @NotNull Payload payload) {
        Intrinsics.checkNotNullParameter(signalId, "signalId");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.signalId = signalId;
        this.condition = condition;
        this.payload = payload;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final xk3 getCondition() {
        return this.condition;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Payload getPayload() {
        return this.payload;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSignalId() {
        return this.signalId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortAndFilterSignalEmitter)) {
            return false;
        }
        SortAndFilterSignalEmitter sortAndFilterSignalEmitter = (SortAndFilterSignalEmitter) other;
        return Intrinsics.m123810e(this.signalId, sortAndFilterSignalEmitter.signalId) && this.condition == sortAndFilterSignalEmitter.condition && Intrinsics.m123810e(this.payload, sortAndFilterSignalEmitter.payload);
    }

    public int hashCode() {
        return (((this.signalId.hashCode() * 31) + this.condition.hashCode()) * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "SortAndFilterSignalEmitter(signalId=" + this.signalId + ", condition=" + this.condition + ", payload=" + this.payload + ")";
    }
}
