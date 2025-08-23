package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.HotelBatchingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingLinkSheetContentFragment.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001:\r,048*>B.2@<6RB\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b4\u0010:\u001a\u0004\b*\u0010;R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b0\u0010D\u001a\u0004\b.\u0010ER\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bB\u0010F\u001a\u0004\b2\u0010GR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u0010H\u001a\u0004\b@\u0010IR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\b<\u0010LR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\b6\u0010OR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006T"}, m122960d2 = {"Lkc/zz;", "Lma/m0;", "Lkc/zz$a;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "Lkc/zz$k;", "statsLink", "Lkc/zz$h;", HotelBatchingConstantsKt.LODGING_INFO, "Lkc/zz$m;", "switch", "Lkc/zz$d;", "descriptiveLinkForm", "Lkc/zz$b;", "createTagForm", "Lkc/zz$l;", "statusMessage", "Lkc/zz$e;", "downloadImages", "Lkc/zz$f;", "downloadImagesGalleryForm", "Lkc/zz$j;", "shareToBlog", "Lkc/zz$i;", "onloadAction", "", "Lkc/zz$g;", "impressionAnalytics", "Lkc/zz$c;", "customLinkForm", "<init>", "(Lkc/zz$a;Lkc/zz$k;Lkc/zz$h;Lkc/zz$m;Lkc/zz$d;Lkc/zz$b;Lkc/zz$l;Lkc/zz$e;Lkc/zz$f;Lkc/zz$j;Lkc/zz$i;Ljava/util/List;Lkc/zz$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkc/zz$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/zz$a;", "e", "Lkc/zz$k;", "k", "()Lkc/zz$k;", PhoneLaunchActivity.TAG, "Lkc/zz$h;", "h", "()Lkc/zz$h;", "g", "Lkc/zz$m;", "m", "()Lkc/zz$m;", "Lkc/zz$d;", "()Lkc/zz$d;", "i", "Lkc/zz$b;", "b", "()Lkc/zz$b;", "j", "Lkc/zz$l;", "l", "()Lkc/zz$l;", "Lkc/zz$e;", "()Lkc/zz$e;", "Lkc/zz$f;", "()Lkc/zz$f;", "Lkc/zz$j;", "()Lkc/zz$j;", "n", "Lkc/zz$i;", "()Lkc/zz$i;", "o", "Ljava/util/List;", "()Ljava/util/List;", "p", "Lkc/zz$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/zz$c;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.zz, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class LodgingLinkSheetContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseAction closeAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final StatsLink statsLink;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingInfo lodgingInfo;

    /* renamed from: g, reason: from kotlin metadata */
    public final Switch switch;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final DescriptiveLinkForm descriptiveLinkForm;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final CreateTagForm createTagForm;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final StatusMessage statusMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final DownloadImages downloadImages;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final DownloadImagesGalleryForm downloadImagesGalleryForm;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareToBlog shareToBlog;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final OnloadAction onloadAction;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final CustomLinkForm customLinkForm;

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$a;", "", "", "__typename", "Lkc/c4;", "affiliatesCloseAction", "<init>", "(Ljava/lang/String;Lkc/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c4;", "()Lkc/c4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$a, reason: from toString */
    public static final /* data */ class CloseAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCloseAction affiliatesCloseAction;

        public CloseAction(@NotNull String __typename, @NotNull AffiliatesCloseAction affiliatesCloseAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
            this.__typename = __typename;
            this.affiliatesCloseAction = affiliatesCloseAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCloseAction getAffiliatesCloseAction() {
            return this.affiliatesCloseAction;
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
            if (!(other instanceof CloseAction)) {
                return false;
            }
            CloseAction closeAction = (CloseAction) other;
            return Intrinsics.m123810e(this.__typename, closeAction.__typename) && Intrinsics.m123810e(this.affiliatesCloseAction, closeAction.affiliatesCloseAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCloseAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAction(__typename=" + this.__typename + ", affiliatesCloseAction=" + this.affiliatesCloseAction + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$b;", "", "", "__typename", "Lkc/l9;", "affiliatesCreateTagForm", "<init>", "(Ljava/lang/String;Lkc/l9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/l9;", "()Lkc/l9;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$b, reason: from toString */
    public static final /* data */ class CreateTagForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCreateTagForm affiliatesCreateTagForm;

        public CreateTagForm(@NotNull String __typename, @NotNull AffiliatesCreateTagForm affiliatesCreateTagForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCreateTagForm, "affiliatesCreateTagForm");
            this.__typename = __typename;
            this.affiliatesCreateTagForm = affiliatesCreateTagForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCreateTagForm getAffiliatesCreateTagForm() {
            return this.affiliatesCreateTagForm;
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
            if (!(other instanceof CreateTagForm)) {
                return false;
            }
            CreateTagForm createTagForm = (CreateTagForm) other;
            return Intrinsics.m123810e(this.__typename, createTagForm.__typename) && Intrinsics.m123810e(this.affiliatesCreateTagForm, createTagForm.affiliatesCreateTagForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCreateTagForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateTagForm(__typename=" + this.__typename + ", affiliatesCreateTagForm=" + this.affiliatesCreateTagForm + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$c;", "", "", "__typename", "Lkc/v9;", "affiliatesCustomLinkForm", "<init>", "(Ljava/lang/String;Lkc/v9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/v9;", "()Lkc/v9;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$c, reason: from toString */
    public static final /* data */ class CustomLinkForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCustomLinkForm affiliatesCustomLinkForm;

        public CustomLinkForm(@NotNull String __typename, @NotNull AffiliatesCustomLinkForm affiliatesCustomLinkForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCustomLinkForm, "affiliatesCustomLinkForm");
            this.__typename = __typename;
            this.affiliatesCustomLinkForm = affiliatesCustomLinkForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCustomLinkForm getAffiliatesCustomLinkForm() {
            return this.affiliatesCustomLinkForm;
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
            if (!(other instanceof CustomLinkForm)) {
                return false;
            }
            CustomLinkForm customLinkForm = (CustomLinkForm) other;
            return Intrinsics.m123810e(this.__typename, customLinkForm.__typename) && Intrinsics.m123810e(this.affiliatesCustomLinkForm, customLinkForm.affiliatesCustomLinkForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCustomLinkForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomLinkForm(__typename=" + this.__typename + ", affiliatesCustomLinkForm=" + this.affiliatesCustomLinkForm + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$d;", "", "", "__typename", "Lkc/na;", "affiliatesDescriptiveLinkForm", "<init>", "(Ljava/lang/String;Lkc/na;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/na;", "()Lkc/na;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$d, reason: from toString */
    public static final /* data */ class DescriptiveLinkForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesDescriptiveLinkForm affiliatesDescriptiveLinkForm;

        public DescriptiveLinkForm(@NotNull String __typename, @NotNull AffiliatesDescriptiveLinkForm affiliatesDescriptiveLinkForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesDescriptiveLinkForm, "affiliatesDescriptiveLinkForm");
            this.__typename = __typename;
            this.affiliatesDescriptiveLinkForm = affiliatesDescriptiveLinkForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesDescriptiveLinkForm getAffiliatesDescriptiveLinkForm() {
            return this.affiliatesDescriptiveLinkForm;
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
            if (!(other instanceof DescriptiveLinkForm)) {
                return false;
            }
            DescriptiveLinkForm descriptiveLinkForm = (DescriptiveLinkForm) other;
            return Intrinsics.m123810e(this.__typename, descriptiveLinkForm.__typename) && Intrinsics.m123810e(this.affiliatesDescriptiveLinkForm, descriptiveLinkForm.affiliatesDescriptiveLinkForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesDescriptiveLinkForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptiveLinkForm(__typename=" + this.__typename + ", affiliatesDescriptiveLinkForm=" + this.affiliatesDescriptiveLinkForm + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$e;", "", "", "__typename", "Lkc/bb;", "affiliatesDownloadImages", "<init>", "(Ljava/lang/String;Lkc/bb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/bb;", "()Lkc/bb;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$e, reason: from toString */
    public static final /* data */ class DownloadImages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesDownloadImages affiliatesDownloadImages;

        public DownloadImages(@NotNull String __typename, @NotNull AffiliatesDownloadImages affiliatesDownloadImages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesDownloadImages, "affiliatesDownloadImages");
            this.__typename = __typename;
            this.affiliatesDownloadImages = affiliatesDownloadImages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesDownloadImages getAffiliatesDownloadImages() {
            return this.affiliatesDownloadImages;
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
            if (!(other instanceof DownloadImages)) {
                return false;
            }
            DownloadImages downloadImages = (DownloadImages) other;
            return Intrinsics.m123810e(this.__typename, downloadImages.__typename) && Intrinsics.m123810e(this.affiliatesDownloadImages, downloadImages.affiliatesDownloadImages);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesDownloadImages.hashCode();
        }

        @NotNull
        public String toString() {
            return "DownloadImages(__typename=" + this.__typename + ", affiliatesDownloadImages=" + this.affiliatesDownloadImages + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$f;", "", "", "__typename", "Lkc/cb;", "affiliatesDownloadImagesGalleryForm", "<init>", "(Ljava/lang/String;Lkc/cb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/cb;", "()Lkc/cb;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$f, reason: from toString */
    public static final /* data */ class DownloadImagesGalleryForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm;

        public DownloadImagesGalleryForm(@NotNull String __typename, @NotNull AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesDownloadImagesGalleryForm, "affiliatesDownloadImagesGalleryForm");
            this.__typename = __typename;
            this.affiliatesDownloadImagesGalleryForm = affiliatesDownloadImagesGalleryForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesDownloadImagesGalleryForm getAffiliatesDownloadImagesGalleryForm() {
            return this.affiliatesDownloadImagesGalleryForm;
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
            if (!(other instanceof DownloadImagesGalleryForm)) {
                return false;
            }
            DownloadImagesGalleryForm downloadImagesGalleryForm = (DownloadImagesGalleryForm) other;
            return Intrinsics.m123810e(this.__typename, downloadImagesGalleryForm.__typename) && Intrinsics.m123810e(this.affiliatesDownloadImagesGalleryForm, downloadImagesGalleryForm.affiliatesDownloadImagesGalleryForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesDownloadImagesGalleryForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "DownloadImagesGalleryForm(__typename=" + this.__typename + ", affiliatesDownloadImagesGalleryForm=" + this.affiliatesDownloadImagesGalleryForm + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$g;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$g, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, impressionAnalytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesImpressionAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$h;", "", "", "__typename", "Lkc/di;", "affiliatesLodgingInfo", "<init>", "(Ljava/lang/String;Lkc/di;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/di;", "()Lkc/di;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$h, reason: from toString */
    public static final /* data */ class LodgingInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesLodgingInfo affiliatesLodgingInfo;

        public LodgingInfo(@NotNull String __typename, @NotNull AffiliatesLodgingInfo affiliatesLodgingInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesLodgingInfo, "affiliatesLodgingInfo");
            this.__typename = __typename;
            this.affiliatesLodgingInfo = affiliatesLodgingInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesLodgingInfo getAffiliatesLodgingInfo() {
            return this.affiliatesLodgingInfo;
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
            if (!(other instanceof LodgingInfo)) {
                return false;
            }
            LodgingInfo lodgingInfo = (LodgingInfo) other;
            return Intrinsics.m123810e(this.__typename, lodgingInfo.__typename) && Intrinsics.m123810e(this.affiliatesLodgingInfo, lodgingInfo.affiliatesLodgingInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesLodgingInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingInfo(__typename=" + this.__typename + ", affiliatesLodgingInfo=" + this.affiliatesLodgingInfo + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$i;", "", "", "__typename", "Lkc/s7;", "affiliatesCopyLinkAction", "<init>", "(Ljava/lang/String;Lkc/s7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/s7;", "()Lkc/s7;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$i, reason: from toString */
    public static final /* data */ class OnloadAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesCopyLinkAction affiliatesCopyLinkAction;

        public OnloadAction(@NotNull String __typename, AffiliatesCopyLinkAction affiliatesCopyLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesCopyLinkAction = affiliatesCopyLinkAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesCopyLinkAction getAffiliatesCopyLinkAction() {
            return this.affiliatesCopyLinkAction;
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
            if (!(other instanceof OnloadAction)) {
                return false;
            }
            OnloadAction onloadAction = (OnloadAction) other;
            return Intrinsics.m123810e(this.__typename, onloadAction.__typename) && Intrinsics.m123810e(this.affiliatesCopyLinkAction, onloadAction.affiliatesCopyLinkAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesCopyLinkAction affiliatesCopyLinkAction = this.affiliatesCopyLinkAction;
            return iHashCode + (affiliatesCopyLinkAction == null ? 0 : affiliatesCopyLinkAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnloadAction(__typename=" + this.__typename + ", affiliatesCopyLinkAction=" + this.affiliatesCopyLinkAction + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$j;", "", "", "__typename", "Lkc/qm;", "affiliatesShareToBlog", "<init>", "(Ljava/lang/String;Lkc/qm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/qm;", "()Lkc/qm;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$j, reason: from toString */
    public static final /* data */ class ShareToBlog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesShareToBlog affiliatesShareToBlog;

        public ShareToBlog(@NotNull String __typename, @NotNull AffiliatesShareToBlog affiliatesShareToBlog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesShareToBlog, "affiliatesShareToBlog");
            this.__typename = __typename;
            this.affiliatesShareToBlog = affiliatesShareToBlog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesShareToBlog getAffiliatesShareToBlog() {
            return this.affiliatesShareToBlog;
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
            if (!(other instanceof ShareToBlog)) {
                return false;
            }
            ShareToBlog shareToBlog = (ShareToBlog) other;
            return Intrinsics.m123810e(this.__typename, shareToBlog.__typename) && Intrinsics.m123810e(this.affiliatesShareToBlog, shareToBlog.affiliatesShareToBlog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesShareToBlog.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareToBlog(__typename=" + this.__typename + ", affiliatesShareToBlog=" + this.affiliatesShareToBlog + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$k;", "", "", "__typename", "Lkc/yo;", "affiliatesStandardLink", "<init>", "(Ljava/lang/String;Lkc/yo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/yo;", "()Lkc/yo;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$k, reason: from toString */
    public static final /* data */ class StatsLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesStandardLink affiliatesStandardLink;

        public StatsLink(@NotNull String __typename, @NotNull AffiliatesStandardLink affiliatesStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesStandardLink, "affiliatesStandardLink");
            this.__typename = __typename;
            this.affiliatesStandardLink = affiliatesStandardLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesStandardLink getAffiliatesStandardLink() {
            return this.affiliatesStandardLink;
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
            if (!(other instanceof StatsLink)) {
                return false;
            }
            StatsLink statsLink = (StatsLink) other;
            return Intrinsics.m123810e(this.__typename, statsLink.__typename) && Intrinsics.m123810e(this.affiliatesStandardLink, statsLink.affiliatesStandardLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatsLink(__typename=" + this.__typename + ", affiliatesStandardLink=" + this.affiliatesStandardLink + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$l;", "", "", "__typename", "Lkc/ce;", "affiliatesIconText", "<init>", "(Ljava/lang/String;Lkc/ce;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ce;", "()Lkc/ce;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$l, reason: from toString */
    public static final /* data */ class StatusMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesIconText affiliatesIconText;

        public StatusMessage(@NotNull String __typename, @NotNull AffiliatesIconText affiliatesIconText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesIconText, "affiliatesIconText");
            this.__typename = __typename;
            this.affiliatesIconText = affiliatesIconText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesIconText getAffiliatesIconText() {
            return this.affiliatesIconText;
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
            if (!(other instanceof StatusMessage)) {
                return false;
            }
            StatusMessage statusMessage = (StatusMessage) other;
            return Intrinsics.m123810e(this.__typename, statusMessage.__typename) && Intrinsics.m123810e(this.affiliatesIconText, statusMessage.affiliatesIconText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesIconText.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatusMessage(__typename=" + this.__typename + ", affiliatesIconText=" + this.affiliatesIconText + ")";
        }
    }

    /* compiled from: LodgingLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/zz$m;", "", "", "__typename", "Lkc/wr;", "affiliatesSwitch", "<init>", "(Ljava/lang/String;Lkc/wr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/wr;", "()Lkc/wr;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.zz$m, reason: from toString */
    public static final /* data */ class Switch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSwitch affiliatesSwitch;

        public Switch(@NotNull String __typename, @NotNull AffiliatesSwitch affiliatesSwitch) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSwitch, "affiliatesSwitch");
            this.__typename = __typename;
            this.affiliatesSwitch = affiliatesSwitch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSwitch getAffiliatesSwitch() {
            return this.affiliatesSwitch;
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
            if (!(other instanceof Switch)) {
                return false;
            }
            Switch r54 = (Switch) other;
            return Intrinsics.m123810e(this.__typename, r54.__typename) && Intrinsics.m123810e(this.affiliatesSwitch, r54.affiliatesSwitch);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSwitch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Switch(__typename=" + this.__typename + ", affiliatesSwitch=" + this.affiliatesSwitch + ")";
        }
    }

    public LodgingLinkSheetContentFragment(@NotNull CloseAction closeAction, StatsLink statsLink, @NotNull LodgingInfo lodgingInfo, Switch r54, @NotNull DescriptiveLinkForm descriptiveLinkForm, CreateTagForm createTagForm, @NotNull StatusMessage statusMessage, DownloadImages downloadImages, DownloadImagesGalleryForm downloadImagesGalleryForm, @NotNull ShareToBlog shareToBlog, @NotNull OnloadAction onloadAction, @NotNull List<ImpressionAnalytic> impressionAnalytics, CustomLinkForm customLinkForm) {
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        Intrinsics.checkNotNullParameter(lodgingInfo, "lodgingInfo");
        Intrinsics.checkNotNullParameter(descriptiveLinkForm, "descriptiveLinkForm");
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Intrinsics.checkNotNullParameter(shareToBlog, "shareToBlog");
        Intrinsics.checkNotNullParameter(onloadAction, "onloadAction");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.closeAction = closeAction;
        this.statsLink = statsLink;
        this.lodgingInfo = lodgingInfo;
        this.switch = r54;
        this.descriptiveLinkForm = descriptiveLinkForm;
        this.createTagForm = createTagForm;
        this.statusMessage = statusMessage;
        this.downloadImages = downloadImages;
        this.downloadImagesGalleryForm = downloadImagesGalleryForm;
        this.shareToBlog = shareToBlog;
        this.onloadAction = onloadAction;
        this.impressionAnalytics = impressionAnalytics;
        this.customLinkForm = customLinkForm;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CloseAction getCloseAction() {
        return this.closeAction;
    }

    /* renamed from: b, reason: from getter */
    public final CreateTagForm getCreateTagForm() {
        return this.createTagForm;
    }

    /* renamed from: c, reason: from getter */
    public final CustomLinkForm getCustomLinkForm() {
        return this.customLinkForm;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DescriptiveLinkForm getDescriptiveLinkForm() {
        return this.descriptiveLinkForm;
    }

    /* renamed from: e, reason: from getter */
    public final DownloadImages getDownloadImages() {
        return this.downloadImages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingLinkSheetContentFragment)) {
            return false;
        }
        LodgingLinkSheetContentFragment lodgingLinkSheetContentFragment = (LodgingLinkSheetContentFragment) other;
        return Intrinsics.m123810e(this.closeAction, lodgingLinkSheetContentFragment.closeAction) && Intrinsics.m123810e(this.statsLink, lodgingLinkSheetContentFragment.statsLink) && Intrinsics.m123810e(this.lodgingInfo, lodgingLinkSheetContentFragment.lodgingInfo) && Intrinsics.m123810e(this.switch, lodgingLinkSheetContentFragment.switch) && Intrinsics.m123810e(this.descriptiveLinkForm, lodgingLinkSheetContentFragment.descriptiveLinkForm) && Intrinsics.m123810e(this.createTagForm, lodgingLinkSheetContentFragment.createTagForm) && Intrinsics.m123810e(this.statusMessage, lodgingLinkSheetContentFragment.statusMessage) && Intrinsics.m123810e(this.downloadImages, lodgingLinkSheetContentFragment.downloadImages) && Intrinsics.m123810e(this.downloadImagesGalleryForm, lodgingLinkSheetContentFragment.downloadImagesGalleryForm) && Intrinsics.m123810e(this.shareToBlog, lodgingLinkSheetContentFragment.shareToBlog) && Intrinsics.m123810e(this.onloadAction, lodgingLinkSheetContentFragment.onloadAction) && Intrinsics.m123810e(this.impressionAnalytics, lodgingLinkSheetContentFragment.impressionAnalytics) && Intrinsics.m123810e(this.customLinkForm, lodgingLinkSheetContentFragment.customLinkForm);
    }

    /* renamed from: f, reason: from getter */
    public final DownloadImagesGalleryForm getDownloadImagesGalleryForm() {
        return this.downloadImagesGalleryForm;
    }

    @NotNull
    /* renamed from: g */
    public final List<ImpressionAnalytic> m120381g() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final LodgingInfo getLodgingInfo() {
        return this.lodgingInfo;
    }

    public int hashCode() {
        int iHashCode = this.closeAction.hashCode() * 31;
        StatsLink statsLink = this.statsLink;
        int iHashCode2 = (((iHashCode + (statsLink == null ? 0 : statsLink.hashCode())) * 31) + this.lodgingInfo.hashCode()) * 31;
        Switch r14 = this.switch;
        int iHashCode3 = (((iHashCode2 + (r14 == null ? 0 : r14.hashCode())) * 31) + this.descriptiveLinkForm.hashCode()) * 31;
        CreateTagForm createTagForm = this.createTagForm;
        int iHashCode4 = (((iHashCode3 + (createTagForm == null ? 0 : createTagForm.hashCode())) * 31) + this.statusMessage.hashCode()) * 31;
        DownloadImages downloadImages = this.downloadImages;
        int iHashCode5 = (iHashCode4 + (downloadImages == null ? 0 : downloadImages.hashCode())) * 31;
        DownloadImagesGalleryForm downloadImagesGalleryForm = this.downloadImagesGalleryForm;
        int iHashCode6 = (((((((iHashCode5 + (downloadImagesGalleryForm == null ? 0 : downloadImagesGalleryForm.hashCode())) * 31) + this.shareToBlog.hashCode()) * 31) + this.onloadAction.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31;
        CustomLinkForm customLinkForm = this.customLinkForm;
        return iHashCode6 + (customLinkForm != null ? customLinkForm.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final OnloadAction getOnloadAction() {
        return this.onloadAction;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final ShareToBlog getShareToBlog() {
        return this.shareToBlog;
    }

    /* renamed from: k, reason: from getter */
    public final StatsLink getStatsLink() {
        return this.statsLink;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final StatusMessage getStatusMessage() {
        return this.statusMessage;
    }

    /* renamed from: m, reason: from getter */
    public final Switch getSwitch() {
        return this.switch;
    }

    @NotNull
    public String toString() {
        return "LodgingLinkSheetContentFragment(closeAction=" + this.closeAction + ", statsLink=" + this.statsLink + ", lodgingInfo=" + this.lodgingInfo + ", switch=" + this.switch + ", descriptiveLinkForm=" + this.descriptiveLinkForm + ", createTagForm=" + this.createTagForm + ", statusMessage=" + this.statusMessage + ", downloadImages=" + this.downloadImages + ", downloadImagesGalleryForm=" + this.downloadImagesGalleryForm + ", shareToBlog=" + this.shareToBlog + ", onloadAction=" + this.onloadAction + ", impressionAnalytics=" + this.impressionAnalytics + ", customLinkForm=" + this.customLinkForm + ")";
    }
}
