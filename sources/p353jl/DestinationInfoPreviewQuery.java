package p353jl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.CoordinatesInput;
import md0.bm2;
import md0.v33;
import nl.C55385a;
import org.jetbrains.annotations.NotNull;
import p383kl.C40682a;
import p383kl.C40688c;
import p410ll.DestinationInfoPreviewResponse;
import qa.InterfaceC62145g;

/* compiled from: DestinationInfoPreviewQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*.(B3\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b(\u0010-R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00038\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b.\u0010+¨\u00060"}, m122960d2 = {"Ljl/a;", "Lma/y0;", "Ljl/a$b;", "Lma/w0;", "Lmd0/m50;", "coordinatesInput", "Lmd0/u40;", "context", "Lmd0/bm2;", "pageType", "<init>", "(Lma/w0;Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "b", "()Lma/w0;", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DestinationInfoPreviewQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f142154e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> coordinatesInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<bm2> pageType;

    /* compiled from: DestinationInfoPreviewQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljl/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m110692a() {
            return "query DestinationInfoPreview($coordinatesInput: CoordinatesInput, $context: ContextInput!, $pageType: PageType) { destinationInfoPreview(coordinates: $coordinatesInput, context: $context, pageType: $pageType) { __typename ...DestinationInfoPreviewResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment DestInfoSummary on DestinationInfoSummary { title accessibility icon { __typename ...icon } action { __typename ...uiLinkAction } cardType subTitle description }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment DestInfoImageSummary on DestinationInfoWithImage { title accessibility image { __typename ...image } action { __typename ...uiLinkAction } cardType subTitle description }  fragment DestinationInfoPreviewResponse on DestinationInfoPreviewResponse { title impression { __typename ...clientSideAnalytics } destinationTabs { name button { primary action { __typename ...uiLinkAction } } content { __typename ...DestInfoSummary ...DestInfoImageSummary } interaction { __typename ...clientSideAnalytics } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DestinationInfoPreviewQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljl/a$b;", "Lma/y0$a;", "Ljl/a$c;", "destinationInfoPreview", "<init>", "(Ljl/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljl/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljl/a$c;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DestinationInfoPreview destinationInfoPreview;

        public Data(DestinationInfoPreview destinationInfoPreview) {
            this.destinationInfoPreview = destinationInfoPreview;
        }

        /* renamed from: a, reason: from getter */
        public final DestinationInfoPreview getDestinationInfoPreview() {
            return this.destinationInfoPreview;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.destinationInfoPreview, ((Data) other).destinationInfoPreview);
        }

        public int hashCode() {
            DestinationInfoPreview destinationInfoPreview = this.destinationInfoPreview;
            if (destinationInfoPreview == null) {
                return 0;
            }
            return destinationInfoPreview.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(destinationInfoPreview=" + this.destinationInfoPreview + ")";
        }
    }

    /* compiled from: DestinationInfoPreviewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/a$c;", "", "", "__typename", "Lll/f0;", "destinationInfoPreviewResponse", "<init>", "(Ljava/lang/String;Lll/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/f0;", "()Lll/f0;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.a$c, reason: from toString */
    public static final /* data */ class DestinationInfoPreview {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationInfoPreviewResponse destinationInfoPreviewResponse;

        public DestinationInfoPreview(@NotNull String __typename, @NotNull DestinationInfoPreviewResponse destinationInfoPreviewResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationInfoPreviewResponse, "destinationInfoPreviewResponse");
            this.__typename = __typename;
            this.destinationInfoPreviewResponse = destinationInfoPreviewResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationInfoPreviewResponse getDestinationInfoPreviewResponse() {
            return this.destinationInfoPreviewResponse;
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
            if (!(other instanceof DestinationInfoPreview)) {
                return false;
            }
            DestinationInfoPreview destinationInfoPreview = (DestinationInfoPreview) other;
            return Intrinsics.m123810e(this.__typename, destinationInfoPreview.__typename) && Intrinsics.m123810e(this.destinationInfoPreviewResponse, destinationInfoPreview.destinationInfoPreviewResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationInfoPreviewResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationInfoPreview(__typename=" + this.__typename + ", destinationInfoPreviewResponse=" + this.destinationInfoPreviewResponse + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DestinationInfoPreviewQuery(@NotNull AbstractC46506w0<CoordinatesInput> coordinatesInput, @NotNull ContextInput context, @NotNull AbstractC46506w0<? extends bm2> pageType) {
        Intrinsics.checkNotNullParameter(coordinatesInput, "coordinatesInput");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.coordinatesInput = coordinatesInput;
        this.context = context;
        this.pageType = pageType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40682a.f158314a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CoordinatesInput> m110690b() {
        return this.coordinatesInput;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<bm2> m110691c() {
        return this.pageType;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m110692a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationInfoPreviewQuery)) {
            return false;
        }
        DestinationInfoPreviewQuery destinationInfoPreviewQuery = (DestinationInfoPreviewQuery) other;
        return Intrinsics.m123810e(this.coordinatesInput, destinationInfoPreviewQuery.coordinatesInput) && Intrinsics.m123810e(this.context, destinationInfoPreviewQuery.context) && Intrinsics.m123810e(this.pageType, destinationInfoPreviewQuery.pageType);
    }

    public int hashCode() {
        return (((this.coordinatesInput.hashCode() * 31) + this.context.hashCode()) * 31) + this.pageType.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b962ae2b8b4cbb3a5f8a3ba5149542aacd53d75e668974b5bfae4d2c91989e61";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DestinationInfoPreview";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C55385a.f219280a.m172506a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40688c.f158332a.m122239a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DestinationInfoPreviewQuery(coordinatesInput=" + this.coordinatesInput + ", context=" + this.context + ", pageType=" + this.pageType + ")";
    }
}
