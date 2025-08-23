package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.kr2;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTextGraphicFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\b\u001e!\u0018\u001a#\u001c'%B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lre/ju;", "Lma/m0;", "", "__typename", "Lre/ju$f;", "onEGDSGraphicText", "Lre/ju$g;", "onEGDSPlainText", "Lre/ju$d;", "onEGDSBasicLocalizedText", "Lre/ju$e;", "onEGDSCardinalLocalizedText", "<init>", "(Ljava/lang/String;Lre/ju$f;Lre/ju$g;Lre/ju$d;Lre/ju$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lre/ju$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/ju$f;", PhoneLaunchActivity.TAG, "Lre/ju$g;", "()Lre/ju$g;", "g", "Lre/ju$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/ju$d;", "h", "Lre/ju$e;", "b", "()Lre/ju$e;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ju, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsTextGraphicFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnEGDSGraphicText onEGDSGraphicText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnEGDSPlainText onEGDSPlainText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnEGDSBasicLocalizedText onEGDSBasicLocalizedText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnEGDSCardinalLocalizedText onEGDSCardinalLocalizedText;

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ju$a;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$a, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IconFragment iconFragment;

        public Graphic(@NotNull String __typename, IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.iconFragment, graphic.iconFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IconFragment iconFragment = this.iconFragment;
            return iHashCode + (iconFragment == null ? 0 : iconFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/ju$b;", "", "", Element.JSON_PROPERTY_KEY, "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$b, reason: from toString */
    public static final /* data */ class Model1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String source;

        public Model1(@NotNull String key, @NotNull String source) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(source, "source");
            this.key = key;
            this.source = source;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model1)) {
                return false;
            }
            Model1 model1 = (Model1) other;
            return Intrinsics.m123810e(this.key, model1.key) && Intrinsics.m123810e(this.source, model1.source);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.source.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model1(key=" + this.key + ", source=" + this.source + ")";
        }
    }

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/ju$c;", "", "", Element.JSON_PROPERTY_KEY, "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$c, reason: from toString */
    public static final /* data */ class Model {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String source;

        public Model(@NotNull String key, @NotNull String source) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(source, "source");
            this.key = key;
            this.source = source;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.m123810e(this.key, model.key) && Intrinsics.m123810e(this.source, model.source);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.source.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(key=" + this.key + ", source=" + this.source + ")";
        }
    }

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lre/ju$d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "template", "accessibilityTemplate", "", "Lre/ju$c;", "models", "egdsElementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$d, reason: from toString */
    public static final /* data */ class OnEGDSBasicLocalizedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String template;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibilityTemplate;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Model> models;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        public OnEGDSBasicLocalizedText(@NotNull String text, @NotNull String template, String str, @NotNull List<Model> models, String str2) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(models, "models");
            this.text = text;
            this.template = template;
            this.accessibilityTemplate = str;
            this.models = models;
            this.egdsElementId = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityTemplate() {
            return this.accessibilityTemplate;
        }

        /* renamed from: b, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        @NotNull
        /* renamed from: c */
        public final List<Model> m201127c() {
            return this.models;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTemplate() {
            return this.template;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSBasicLocalizedText)) {
                return false;
            }
            OnEGDSBasicLocalizedText onEGDSBasicLocalizedText = (OnEGDSBasicLocalizedText) other;
            return Intrinsics.m123810e(this.text, onEGDSBasicLocalizedText.text) && Intrinsics.m123810e(this.template, onEGDSBasicLocalizedText.template) && Intrinsics.m123810e(this.accessibilityTemplate, onEGDSBasicLocalizedText.accessibilityTemplate) && Intrinsics.m123810e(this.models, onEGDSBasicLocalizedText.models) && Intrinsics.m123810e(this.egdsElementId, onEGDSBasicLocalizedText.egdsElementId);
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.template.hashCode()) * 31;
            String str = this.accessibilityTemplate;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.models.hashCode()) * 31;
            String str2 = this.egdsElementId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEGDSBasicLocalizedText(text=" + this.text + ", template=" + this.template + ", accessibilityTemplate=" + this.accessibilityTemplate + ", models=" + this.models + ", egdsElementId=" + this.egdsElementId + ")";
        }
    }

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u001dR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lre/ju$e;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityText", "egdsElementId", "", "Lre/ju$b;", "models", "Lre/ju$h;", "templates", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$e, reason: from toString */
    public static final /* data */ class OnEGDSCardinalLocalizedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Model1> models;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Template> templates;

        public OnEGDSCardinalLocalizedText(@NotNull String text, String str, String str2, @NotNull List<Model1> models, @NotNull List<Template> templates) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(models, "models");
            Intrinsics.checkNotNullParameter(templates, "templates");
            this.text = text;
            this.accessibilityText = str;
            this.egdsElementId = str2;
            this.models = models;
            this.templates = templates;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        /* renamed from: b, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        @NotNull
        /* renamed from: c */
        public final List<Model1> m201132c() {
            return this.models;
        }

        @NotNull
        /* renamed from: d */
        public final List<Template> m201133d() {
            return this.templates;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSCardinalLocalizedText)) {
                return false;
            }
            OnEGDSCardinalLocalizedText onEGDSCardinalLocalizedText = (OnEGDSCardinalLocalizedText) other;
            return Intrinsics.m123810e(this.text, onEGDSCardinalLocalizedText.text) && Intrinsics.m123810e(this.accessibilityText, onEGDSCardinalLocalizedText.accessibilityText) && Intrinsics.m123810e(this.egdsElementId, onEGDSCardinalLocalizedText.egdsElementId) && Intrinsics.m123810e(this.models, onEGDSCardinalLocalizedText.models) && Intrinsics.m123810e(this.templates, onEGDSCardinalLocalizedText.templates);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibilityText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.egdsElementId;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.models.hashCode()) * 31) + this.templates.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSCardinalLocalizedText(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", egdsElementId=" + this.egdsElementId + ", models=" + this.models + ", templates=" + this.templates + ")";
        }
    }

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/ju$f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "Lre/ju$a;", "graphic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lre/ju$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/ju$a;", "()Lre/ju$a;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$f, reason: from toString */
    public static final /* data */ class OnEGDSGraphicText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Graphic graphic;

        public OnEGDSGraphicText(@NotNull String text, String str, @NotNull Graphic graphic) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(graphic, "graphic");
            this.text = text;
            this.accessibility = str;
            this.graphic = graphic;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSGraphicText)) {
                return false;
            }
            OnEGDSGraphicText onEGDSGraphicText = (OnEGDSGraphicText) other;
            return Intrinsics.m123810e(this.text, onEGDSGraphicText.text) && Intrinsics.m123810e(this.accessibility, onEGDSGraphicText.accessibility) && Intrinsics.m123810e(this.graphic, onEGDSGraphicText.graphic);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibility;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.graphic.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSGraphicText(text=" + this.text + ", accessibility=" + this.accessibility + ", graphic=" + this.graphic + ")";
        }
    }

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/ju$g;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$g, reason: from toString */
    public static final /* data */ class OnEGDSPlainText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public OnEGDSPlainText(@NotNull String text, String str) {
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
            if (!(other instanceof OnEGDSPlainText)) {
                return false;
            }
            OnEGDSPlainText onEGDSPlainText = (OnEGDSPlainText) other;
            return Intrinsics.m123810e(this.text, onEGDSPlainText.text) && Intrinsics.m123810e(this.accessibility, onEGDSPlainText.accessibility);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(text=" + this.text + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: EgdsTextGraphicFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lre/ju$h;", "", "Lmd0/kr2;", "category", "", "template", "<init>", "(Lmd0/kr2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/kr2;", "()Lmd0/kr2;", "b", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ju$h, reason: from toString */
    public static final /* data */ class Template {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final kr2 category;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String template;

        public Template(@NotNull kr2 category, @NotNull String template) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(template, "template");
            this.category = category;
            this.template = template;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final kr2 getCategory() {
            return this.category;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTemplate() {
            return this.template;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Template)) {
                return false;
            }
            Template template = (Template) other;
            return this.category == template.category && Intrinsics.m123810e(this.template, template.template);
        }

        public int hashCode() {
            return (this.category.hashCode() * 31) + this.template.hashCode();
        }

        @NotNull
        public String toString() {
            return "Template(category=" + this.category + ", template=" + this.template + ")";
        }
    }

    public EgdsTextGraphicFragment(@NotNull String __typename, OnEGDSGraphicText onEGDSGraphicText, OnEGDSPlainText onEGDSPlainText, OnEGDSBasicLocalizedText onEGDSBasicLocalizedText, OnEGDSCardinalLocalizedText onEGDSCardinalLocalizedText) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onEGDSGraphicText = onEGDSGraphicText;
        this.onEGDSPlainText = onEGDSPlainText;
        this.onEGDSBasicLocalizedText = onEGDSBasicLocalizedText;
        this.onEGDSCardinalLocalizedText = onEGDSCardinalLocalizedText;
    }

    /* renamed from: a, reason: from getter */
    public final OnEGDSBasicLocalizedText getOnEGDSBasicLocalizedText() {
        return this.onEGDSBasicLocalizedText;
    }

    /* renamed from: b, reason: from getter */
    public final OnEGDSCardinalLocalizedText getOnEGDSCardinalLocalizedText() {
        return this.onEGDSCardinalLocalizedText;
    }

    /* renamed from: c, reason: from getter */
    public final OnEGDSGraphicText getOnEGDSGraphicText() {
        return this.onEGDSGraphicText;
    }

    /* renamed from: d, reason: from getter */
    public final OnEGDSPlainText getOnEGDSPlainText() {
        return this.onEGDSPlainText;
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
        if (!(other instanceof EgdsTextGraphicFragment)) {
            return false;
        }
        EgdsTextGraphicFragment egdsTextGraphicFragment = (EgdsTextGraphicFragment) other;
        return Intrinsics.m123810e(this.__typename, egdsTextGraphicFragment.__typename) && Intrinsics.m123810e(this.onEGDSGraphicText, egdsTextGraphicFragment.onEGDSGraphicText) && Intrinsics.m123810e(this.onEGDSPlainText, egdsTextGraphicFragment.onEGDSPlainText) && Intrinsics.m123810e(this.onEGDSBasicLocalizedText, egdsTextGraphicFragment.onEGDSBasicLocalizedText) && Intrinsics.m123810e(this.onEGDSCardinalLocalizedText, egdsTextGraphicFragment.onEGDSCardinalLocalizedText);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnEGDSGraphicText onEGDSGraphicText = this.onEGDSGraphicText;
        int iHashCode2 = (iHashCode + (onEGDSGraphicText == null ? 0 : onEGDSGraphicText.hashCode())) * 31;
        OnEGDSPlainText onEGDSPlainText = this.onEGDSPlainText;
        int iHashCode3 = (iHashCode2 + (onEGDSPlainText == null ? 0 : onEGDSPlainText.hashCode())) * 31;
        OnEGDSBasicLocalizedText onEGDSBasicLocalizedText = this.onEGDSBasicLocalizedText;
        int iHashCode4 = (iHashCode3 + (onEGDSBasicLocalizedText == null ? 0 : onEGDSBasicLocalizedText.hashCode())) * 31;
        OnEGDSCardinalLocalizedText onEGDSCardinalLocalizedText = this.onEGDSCardinalLocalizedText;
        return iHashCode4 + (onEGDSCardinalLocalizedText != null ? onEGDSCardinalLocalizedText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsTextGraphicFragment(__typename=" + this.__typename + ", onEGDSGraphicText=" + this.onEGDSGraphicText + ", onEGDSPlainText=" + this.onEGDSPlainText + ", onEGDSBasicLocalizedText=" + this.onEGDSBasicLocalizedText + ", onEGDSCardinalLocalizedText=" + this.onEGDSCardinalLocalizedText + ")";
    }
}
