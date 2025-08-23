package p473od;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialConnectionsHubSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0007\u001d\u001f'$\u001c\"\u001aBE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b\u001d\u0010 ¨\u0006*"}, m122960d2 = {"Lod/j1;", "Lma/m0;", "", "__typename", "", "Lod/j1$e;", "impressionAnalytics", "Lod/j1$c;", "footer", "navigationTitle", "Lod/j1$a;", "backButton", "Lod/j1$g;", "sections", "<init>", "(Ljava/lang/String;Ljava/util/List;Lod/j1$c;Ljava/lang/String;Lod/j1$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lod/j1$c;", "b", "()Lod/j1$c;", "g", "h", "Lod/j1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lod/j1$a;", "i", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: od.j1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SocialConnectionsHubSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Footer footer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String navigationTitle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final BackButton backButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Section> sections;

    /* compiled from: SocialConnectionsHubSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod/j1$a;", "", "", "__typename", "Lod/j1$b;", "button", "<init>", "(Ljava/lang/String;Lod/j1$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lod/j1$b;", "()Lod/j1$b;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.j1$a, reason: from toString */
    public static final /* data */ class BackButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        public BackButton(@NotNull String __typename, @NotNull Button button) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(button, "button");
            this.__typename = __typename;
            this.button = button;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Button getButton() {
            return this.button;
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
            if (!(other instanceof BackButton)) {
                return false;
            }
            BackButton backButton = (BackButton) other;
            return Intrinsics.m123810e(this.__typename, backButton.__typename) && Intrinsics.m123810e(this.button, backButton.button);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.button.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackButton(__typename=" + this.__typename + ", button=" + this.button + ")";
        }
    }

    /* compiled from: SocialConnectionsHubSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lod/j1$b;", "", "Lod/j1$d;", IconElement.JSON_PROPERTY_ICON, "", "primary", "__typename", "<init>", "(Lod/j1$d;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod/j1$d;", "()Lod/j1$d;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.j1$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Button(Icon icon, String str, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.icon = icon;
            this.primary = str;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.icon, button.icon) && Intrinsics.m123810e(this.primary, button.primary) && Intrinsics.m123810e(this.__typename, button.__typename);
        }

        public int hashCode() {
            Icon icon = this.icon;
            int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
            String str = this.primary;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(icon=" + this.icon + ", primary=" + this.primary + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: SocialConnectionsHubSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lod/j1$c;", "", "", "Lod/j1$f;", "inlineContent", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.j1$c, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InlineContent> inlineContent;

        public Footer(@NotNull List<InlineContent> inlineContent) {
            Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
            this.inlineContent = inlineContent;
        }

        @NotNull
        /* renamed from: a */
        public final List<InlineContent> m178688a() {
            return this.inlineContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Footer) && Intrinsics.m123810e(this.inlineContent, ((Footer) other).inlineContent);
        }

        public int hashCode() {
            return this.inlineContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(inlineContent=" + this.inlineContent + ")";
        }
    }

    /* compiled from: SocialConnectionsHubSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lod/j1$d;", "", "", "token", "title", "id", "", "withBackground", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.j1$d, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean withBackground;

        public Icon(@NotNull String token, String str, @NotNull String id4, Boolean bool) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.token = token;
            this.title = str;
            this.id = id4;
            this.withBackground = bool;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* renamed from: d, reason: from getter */
        public final Boolean getWithBackground() {
            return this.withBackground;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.token, icon.token) && Intrinsics.m123810e(this.title, icon.title) && Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.withBackground, icon.withBackground);
        }

        public int hashCode() {
            int iHashCode = this.token.hashCode() * 31;
            String str = this.title;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.id.hashCode()) * 31;
            Boolean bool = this.withBackground;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Icon(token=" + this.token + ", title=" + this.title + ", id=" + this.id + ", withBackground=" + this.withBackground + ")";
        }
    }

    /* compiled from: SocialConnectionsHubSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lod/j1$e;", "", "", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "eventName", "__typename", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.j1$e, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String payload;

        public ImpressionAnalytic(@NotNull String eventVersion, @NotNull String eventName, @NotNull String __typename, String str) {
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.eventVersion = eventVersion;
            this.eventName = eventName;
            this.__typename = __typename;
            this.payload = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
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
            return Intrinsics.m123810e(this.eventVersion, impressionAnalytic.eventVersion) && Intrinsics.m123810e(this.eventName, impressionAnalytic.eventName) && Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.payload, impressionAnalytic.payload);
        }

        public int hashCode() {
            int iHashCode = ((((this.eventVersion.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.__typename.hashCode()) * 31;
            String str = this.payload;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(eventVersion=" + this.eventVersion + ", eventName=" + this.eventName + ", __typename=" + this.__typename + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: SocialConnectionsHubSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lod/j1$f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.j1$f, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public InlineContent(@NotNull String text, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.text = text;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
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
            if (!(other instanceof InlineContent)) {
                return false;
            }
            InlineContent inlineContent = (InlineContent) other;
            return Intrinsics.m123810e(this.text, inlineContent.text) && Intrinsics.m123810e(this.__typename, inlineContent.__typename);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "InlineContent(text=" + this.text + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: SocialConnectionsHubSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Lod/j1$g;", "", "", "__typename", "Lod/n;", "socialConnectionsHubAcceptedSection", "Lod/z;", "socialConnectionsHubPendingSection", "Lod/o0;", "socialConnectionsHubPotentialSection", "Lod/z0;", "socialConnectionsHubSentSection", "<init>", "(Ljava/lang/String;Lod/n;Lod/z;Lod/o0;Lod/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lod/n;", "()Lod/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lod/z;", "()Lod/z;", "d", "Lod/o0;", "()Lod/o0;", "Lod/z0;", "()Lod/z0;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.j1$g, reason: from toString */
    public static final /* data */ class Section {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubPendingSection socialConnectionsHubPendingSection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubSentSection socialConnectionsHubSentSection;

        public Section(@NotNull String __typename, SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, SocialConnectionsHubPendingSection socialConnectionsHubPendingSection, SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection, SocialConnectionsHubSentSection socialConnectionsHubSentSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.socialConnectionsHubAcceptedSection = socialConnectionsHubAcceptedSection;
            this.socialConnectionsHubPendingSection = socialConnectionsHubPendingSection;
            this.socialConnectionsHubPotentialSection = socialConnectionsHubPotentialSection;
            this.socialConnectionsHubSentSection = socialConnectionsHubSentSection;
        }

        /* renamed from: a, reason: from getter */
        public final SocialConnectionsHubAcceptedSection getSocialConnectionsHubAcceptedSection() {
            return this.socialConnectionsHubAcceptedSection;
        }

        /* renamed from: b, reason: from getter */
        public final SocialConnectionsHubPendingSection getSocialConnectionsHubPendingSection() {
            return this.socialConnectionsHubPendingSection;
        }

        /* renamed from: c, reason: from getter */
        public final SocialConnectionsHubPotentialSection getSocialConnectionsHubPotentialSection() {
            return this.socialConnectionsHubPotentialSection;
        }

        /* renamed from: d, reason: from getter */
        public final SocialConnectionsHubSentSection getSocialConnectionsHubSentSection() {
            return this.socialConnectionsHubSentSection;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.m123810e(this.__typename, section.__typename) && Intrinsics.m123810e(this.socialConnectionsHubAcceptedSection, section.socialConnectionsHubAcceptedSection) && Intrinsics.m123810e(this.socialConnectionsHubPendingSection, section.socialConnectionsHubPendingSection) && Intrinsics.m123810e(this.socialConnectionsHubPotentialSection, section.socialConnectionsHubPotentialSection) && Intrinsics.m123810e(this.socialConnectionsHubSentSection, section.socialConnectionsHubSentSection);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection = this.socialConnectionsHubAcceptedSection;
            int iHashCode2 = (iHashCode + (socialConnectionsHubAcceptedSection == null ? 0 : socialConnectionsHubAcceptedSection.hashCode())) * 31;
            SocialConnectionsHubPendingSection socialConnectionsHubPendingSection = this.socialConnectionsHubPendingSection;
            int iHashCode3 = (iHashCode2 + (socialConnectionsHubPendingSection == null ? 0 : socialConnectionsHubPendingSection.hashCode())) * 31;
            SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection = this.socialConnectionsHubPotentialSection;
            int iHashCode4 = (iHashCode3 + (socialConnectionsHubPotentialSection == null ? 0 : socialConnectionsHubPotentialSection.hashCode())) * 31;
            SocialConnectionsHubSentSection socialConnectionsHubSentSection = this.socialConnectionsHubSentSection;
            return iHashCode4 + (socialConnectionsHubSentSection != null ? socialConnectionsHubSentSection.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Section(__typename=" + this.__typename + ", socialConnectionsHubAcceptedSection=" + this.socialConnectionsHubAcceptedSection + ", socialConnectionsHubPendingSection=" + this.socialConnectionsHubPendingSection + ", socialConnectionsHubPotentialSection=" + this.socialConnectionsHubPotentialSection + ", socialConnectionsHubSentSection=" + this.socialConnectionsHubSentSection + ")";
        }
    }

    public SocialConnectionsHubSuccessResponse(@NotNull String __typename, @NotNull List<ImpressionAnalytic> impressionAnalytics, Footer footer, @NotNull String navigationTitle, @NotNull BackButton backButton, @NotNull List<Section> sections) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
        Intrinsics.checkNotNullParameter(backButton, "backButton");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.__typename = __typename;
        this.impressionAnalytics = impressionAnalytics;
        this.footer = footer;
        this.navigationTitle = navigationTitle;
        this.backButton = backButton;
        this.sections = sections;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BackButton getBackButton() {
        return this.backButton;
    }

    /* renamed from: b, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: c */
    public final List<ImpressionAnalytic> m178679c() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    @NotNull
    /* renamed from: e */
    public final List<Section> m178681e() {
        return this.sections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialConnectionsHubSuccessResponse)) {
            return false;
        }
        SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse = (SocialConnectionsHubSuccessResponse) other;
        return Intrinsics.m123810e(this.__typename, socialConnectionsHubSuccessResponse.__typename) && Intrinsics.m123810e(this.impressionAnalytics, socialConnectionsHubSuccessResponse.impressionAnalytics) && Intrinsics.m123810e(this.footer, socialConnectionsHubSuccessResponse.footer) && Intrinsics.m123810e(this.navigationTitle, socialConnectionsHubSuccessResponse.navigationTitle) && Intrinsics.m123810e(this.backButton, socialConnectionsHubSuccessResponse.backButton) && Intrinsics.m123810e(this.sections, socialConnectionsHubSuccessResponse.sections);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.impressionAnalytics.hashCode()) * 31;
        Footer footer = this.footer;
        return ((((((iHashCode + (footer == null ? 0 : footer.hashCode())) * 31) + this.navigationTitle.hashCode()) * 31) + this.backButton.hashCode()) * 31) + this.sections.hashCode();
    }

    @NotNull
    public String toString() {
        return "SocialConnectionsHubSuccessResponse(__typename=" + this.__typename + ", impressionAnalytics=" + this.impressionAnalytics + ", footer=" + this.footer + ", navigationTitle=" + this.navigationTitle + ", backButton=" + this.backButton + ", sections=" + this.sections + ")";
    }
}
