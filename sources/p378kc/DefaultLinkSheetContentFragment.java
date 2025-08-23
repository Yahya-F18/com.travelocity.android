package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultLinkSheetContentFragment.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001:\n&*,1$75/(CBe\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u00103\u001a\u0004\b$\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b1\u00109\u001a\u0004\b5\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b/\u0010=R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b(\u0010@R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D¨\u0006E"}, m122960d2 = {"Lkc/gy;", "Lma/m0;", "Lkc/gy$a;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "Lkc/gy$h;", "statsLink", "Lkc/gy$f;", "pageInfo", "Lkc/gy$j;", "switch", "Lkc/gy$d;", "descriptiveLinkForm", "Lkc/gy$b;", "createTagForm", "Lkc/gy$i;", "statusMessage", "Lkc/gy$g;", "shareToBlog", "", "Lkc/gy$e;", "impressionAnalytics", "Lkc/gy$c;", "customLinkForm", "<init>", "(Lkc/gy$a;Lkc/gy$h;Lkc/gy$f;Lkc/gy$j;Lkc/gy$d;Lkc/gy$b;Lkc/gy$i;Lkc/gy$g;Ljava/util/List;Lkc/gy$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkc/gy$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/gy$a;", "e", "Lkc/gy$h;", "h", "()Lkc/gy$h;", PhoneLaunchActivity.TAG, "Lkc/gy$f;", "()Lkc/gy$f;", "g", "Lkc/gy$j;", "j", "()Lkc/gy$j;", "Lkc/gy$d;", "()Lkc/gy$d;", "i", "Lkc/gy$b;", "b", "()Lkc/gy$b;", "Lkc/gy$i;", "()Lkc/gy$i;", "k", "Lkc/gy$g;", "()Lkc/gy$g;", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", "Lkc/gy$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/gy$c;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.gy, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class DefaultLinkSheetContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseAction closeAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final StatsLink statsLink;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final PageInfo pageInfo;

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
    @NotNull
    public final ShareToBlog shareToBlog;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final CustomLinkForm customLinkForm;

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$a;", "", "", "__typename", "Lkc/c4;", "affiliatesCloseAction", "<init>", "(Ljava/lang/String;Lkc/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c4;", "()Lkc/c4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$a, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$b;", "", "", "__typename", "Lkc/l9;", "affiliatesCreateTagForm", "<init>", "(Ljava/lang/String;Lkc/l9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/l9;", "()Lkc/l9;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$b, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$c;", "", "", "__typename", "Lkc/v9;", "affiliatesCustomLinkForm", "<init>", "(Ljava/lang/String;Lkc/v9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/v9;", "()Lkc/v9;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$c, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$d;", "", "", "__typename", "Lkc/na;", "affiliatesDescriptiveLinkForm", "<init>", "(Ljava/lang/String;Lkc/na;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/na;", "()Lkc/na;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$d, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$e;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$e, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$f;", "", "", "__typename", "Lkc/ok;", "affiliatesPageInfo", "<init>", "(Ljava/lang/String;Lkc/ok;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ok;", "()Lkc/ok;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$f, reason: from toString */
    public static final /* data */ class PageInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesPageInfo affiliatesPageInfo;

        public PageInfo(@NotNull String __typename, @NotNull AffiliatesPageInfo affiliatesPageInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesPageInfo, "affiliatesPageInfo");
            this.__typename = __typename;
            this.affiliatesPageInfo = affiliatesPageInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesPageInfo getAffiliatesPageInfo() {
            return this.affiliatesPageInfo;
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
            if (!(other instanceof PageInfo)) {
                return false;
            }
            PageInfo pageInfo = (PageInfo) other;
            return Intrinsics.m123810e(this.__typename, pageInfo.__typename) && Intrinsics.m123810e(this.affiliatesPageInfo, pageInfo.affiliatesPageInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesPageInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PageInfo(__typename=" + this.__typename + ", affiliatesPageInfo=" + this.affiliatesPageInfo + ")";
        }
    }

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$g;", "", "", "__typename", "Lkc/qm;", "affiliatesShareToBlog", "<init>", "(Ljava/lang/String;Lkc/qm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/qm;", "()Lkc/qm;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$g, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$h;", "", "", "__typename", "Lkc/yo;", "affiliatesStandardLink", "<init>", "(Ljava/lang/String;Lkc/yo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/yo;", "()Lkc/yo;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$h, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$i;", "", "", "__typename", "Lkc/ce;", "affiliatesIconText", "<init>", "(Ljava/lang/String;Lkc/ce;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ce;", "()Lkc/ce;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$i, reason: from toString */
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

    /* compiled from: DefaultLinkSheetContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/gy$j;", "", "", "__typename", "Lkc/wr;", "affiliatesSwitch", "<init>", "(Ljava/lang/String;Lkc/wr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/wr;", "()Lkc/wr;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.gy$j, reason: from toString */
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

    public DefaultLinkSheetContentFragment(@NotNull CloseAction closeAction, StatsLink statsLink, @NotNull PageInfo pageInfo, Switch r54, @NotNull DescriptiveLinkForm descriptiveLinkForm, CreateTagForm createTagForm, @NotNull StatusMessage statusMessage, @NotNull ShareToBlog shareToBlog, @NotNull List<ImpressionAnalytic> impressionAnalytics, CustomLinkForm customLinkForm) {
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        Intrinsics.checkNotNullParameter(descriptiveLinkForm, "descriptiveLinkForm");
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Intrinsics.checkNotNullParameter(shareToBlog, "shareToBlog");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.closeAction = closeAction;
        this.statsLink = statsLink;
        this.pageInfo = pageInfo;
        this.switch = r54;
        this.descriptiveLinkForm = descriptiveLinkForm;
        this.createTagForm = createTagForm;
        this.statusMessage = statusMessage;
        this.shareToBlog = shareToBlog;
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

    @NotNull
    /* renamed from: e */
    public final List<ImpressionAnalytic> m117771e() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultLinkSheetContentFragment)) {
            return false;
        }
        DefaultLinkSheetContentFragment defaultLinkSheetContentFragment = (DefaultLinkSheetContentFragment) other;
        return Intrinsics.m123810e(this.closeAction, defaultLinkSheetContentFragment.closeAction) && Intrinsics.m123810e(this.statsLink, defaultLinkSheetContentFragment.statsLink) && Intrinsics.m123810e(this.pageInfo, defaultLinkSheetContentFragment.pageInfo) && Intrinsics.m123810e(this.switch, defaultLinkSheetContentFragment.switch) && Intrinsics.m123810e(this.descriptiveLinkForm, defaultLinkSheetContentFragment.descriptiveLinkForm) && Intrinsics.m123810e(this.createTagForm, defaultLinkSheetContentFragment.createTagForm) && Intrinsics.m123810e(this.statusMessage, defaultLinkSheetContentFragment.statusMessage) && Intrinsics.m123810e(this.shareToBlog, defaultLinkSheetContentFragment.shareToBlog) && Intrinsics.m123810e(this.impressionAnalytics, defaultLinkSheetContentFragment.impressionAnalytics) && Intrinsics.m123810e(this.customLinkForm, defaultLinkSheetContentFragment.customLinkForm);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ShareToBlog getShareToBlog() {
        return this.shareToBlog;
    }

    /* renamed from: h, reason: from getter */
    public final StatsLink getStatsLink() {
        return this.statsLink;
    }

    public int hashCode() {
        int iHashCode = this.closeAction.hashCode() * 31;
        StatsLink statsLink = this.statsLink;
        int iHashCode2 = (((iHashCode + (statsLink == null ? 0 : statsLink.hashCode())) * 31) + this.pageInfo.hashCode()) * 31;
        Switch r14 = this.switch;
        int iHashCode3 = (((iHashCode2 + (r14 == null ? 0 : r14.hashCode())) * 31) + this.descriptiveLinkForm.hashCode()) * 31;
        CreateTagForm createTagForm = this.createTagForm;
        int iHashCode4 = (((((((iHashCode3 + (createTagForm == null ? 0 : createTagForm.hashCode())) * 31) + this.statusMessage.hashCode()) * 31) + this.shareToBlog.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31;
        CustomLinkForm customLinkForm = this.customLinkForm;
        return iHashCode4 + (customLinkForm != null ? customLinkForm.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final StatusMessage getStatusMessage() {
        return this.statusMessage;
    }

    /* renamed from: j, reason: from getter */
    public final Switch getSwitch() {
        return this.switch;
    }

    @NotNull
    public String toString() {
        return "DefaultLinkSheetContentFragment(closeAction=" + this.closeAction + ", statsLink=" + this.statsLink + ", pageInfo=" + this.pageInfo + ", switch=" + this.switch + ", descriptiveLinkForm=" + this.descriptiveLinkForm + ", createTagForm=" + this.createTagForm + ", statusMessage=" + this.statusMessage + ", shareToBlog=" + this.shareToBlog + ", impressionAnalytics=" + this.impressionAnalytics + ", customLinkForm=" + this.customLinkForm + ")";
    }
}
