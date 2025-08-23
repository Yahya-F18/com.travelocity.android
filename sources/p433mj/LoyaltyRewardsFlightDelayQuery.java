package p433mj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p448nj.C55229f;
import p448nj.C55231h;
import p479oj.LoyaltyRewardsFlightDelayFragment;
import p541qj.C62464b;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyRewardsFlightDelayQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003&'#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006("}, m122960d2 = {"Lmj/b;", "Lma/y0;", "Lmj/b$b;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mj.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyRewardsFlightDelayQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f209448c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: LoyaltyRewardsFlightDelayQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmj/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m164504a() {
            return "query loyaltyRewardsFlightDelayQuery($context: ContextInput!) { loyaltyRewardsFlightDelay(context: $context) { __typename ...LoyaltyRewardsFlightDelayFragment } __typename }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment IconFragment on Icon { description id token size theme __typename }  fragment clickstreamAnalyticsData on ClickstreamAnalyticsData { eventName eventVersion payload }  fragment LoyaltyRewardsFlightDelaySheetCardFragment on LoyaltyRewardsFlightDelaySheetCard { accessibility action { __typename ...uiLinkAction } icon { __typename ...IconFragment } interactionAnalytics { __typename ...clickstreamAnalyticsData } subtitle { __typename ...egdsStylizedText } title { __typename ...egdsStylizedText } triggerIcon { __typename ...IconFragment } __typename }  fragment LoyaltyRewardsFlightDelaySheetContentFragment on LoyaltyRewardsFlightDelaySheetContent { __typename ...egdsStylizedText ...LoyaltyRewardsFlightDelaySheetCardFragment }  fragment LoyaltyRewardsFlightDelayToolbarFragment on LoyaltyRewardsFlightDelayToolbar { title __typename }  fragment LoyaltyRewardsFlightDelaySheetFragment on LoyaltyRewardsFlightDelaySheet { contents { __typename ...LoyaltyRewardsFlightDelaySheetContentFragment } impressionAnalytics { __typename ...clickstreamAnalyticsData } toolbar { __typename ...LoyaltyRewardsFlightDelayToolbarFragment } __typename }  fragment LoyaltyRewardsFlightDelayBannerActionFragment on LoyaltyRewardsFlightDelayBannerAction { __typename ...UILinkActionFragment ...LoyaltyRewardsFlightDelaySheetFragment }  fragment LoyaltyRewardsFlightDelayBannerFragment on LoyaltyRewardsFlightDelayBanner { accessibility action { __typename ...LoyaltyRewardsFlightDelayBannerActionFragment } icon { __typename ...IconFragment } interactionAnalytics { __typename ...clickstreamAnalyticsData } subtitle { __typename ...egdsStylizedText } title { __typename ...egdsStylizedText } triggerIcon { __typename ...IconFragment } __typename }  fragment LoyaltyRewardsFlightDelayHeadingFragment on LoyaltyRewardsFlightDelayHeading { heading __typename }  fragment LoyaltyRewardsFlightDelayContentFragment on LoyaltyRewardsFlightDelayContent { __typename ...LoyaltyRewardsFlightDelayBannerFragment ...LoyaltyRewardsFlightDelayHeadingFragment }  fragment LoyaltyRewardsFlightDelayFragment on LoyaltyRewardsFlightDelay { contents { __typename ...LoyaltyRewardsFlightDelayContentFragment } impressionAnalytics { __typename ...clickstreamAnalyticsData } __typename }";
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltyRewardsFlightDelayQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lmj/b$b;", "Lma/y0$a;", "Lmj/b$c;", "loyaltyRewardsFlightDelay", "", "__typename", "<init>", "(Lmj/b$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmj/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmj/b$c;", "e", "Ljava/lang/String;", "b", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LoyaltyRewardsFlightDelay loyaltyRewardsFlightDelay;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Data(LoyaltyRewardsFlightDelay loyaltyRewardsFlightDelay, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.loyaltyRewardsFlightDelay = loyaltyRewardsFlightDelay;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltyRewardsFlightDelay getLoyaltyRewardsFlightDelay() {
            return this.loyaltyRewardsFlightDelay;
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
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.loyaltyRewardsFlightDelay, data.loyaltyRewardsFlightDelay) && Intrinsics.m123810e(this.__typename, data.__typename);
        }

        public int hashCode() {
            LoyaltyRewardsFlightDelay loyaltyRewardsFlightDelay = this.loyaltyRewardsFlightDelay;
            return ((loyaltyRewardsFlightDelay == null ? 0 : loyaltyRewardsFlightDelay.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loyaltyRewardsFlightDelay=" + this.loyaltyRewardsFlightDelay + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: LoyaltyRewardsFlightDelayQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmj/b$c;", "", "", "__typename", "Loj/n2;", "loyaltyRewardsFlightDelayFragment", "<init>", "(Ljava/lang/String;Loj/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/n2;", "()Loj/n2;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.b$c, reason: from toString */
    public static final /* data */ class LoyaltyRewardsFlightDelay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyRewardsFlightDelayFragment loyaltyRewardsFlightDelayFragment;

        public LoyaltyRewardsFlightDelay(@NotNull String __typename, @NotNull LoyaltyRewardsFlightDelayFragment loyaltyRewardsFlightDelayFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyRewardsFlightDelayFragment, "loyaltyRewardsFlightDelayFragment");
            this.__typename = __typename;
            this.loyaltyRewardsFlightDelayFragment = loyaltyRewardsFlightDelayFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyRewardsFlightDelayFragment getLoyaltyRewardsFlightDelayFragment() {
            return this.loyaltyRewardsFlightDelayFragment;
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
            if (!(other instanceof LoyaltyRewardsFlightDelay)) {
                return false;
            }
            LoyaltyRewardsFlightDelay loyaltyRewardsFlightDelay = (LoyaltyRewardsFlightDelay) other;
            return Intrinsics.m123810e(this.__typename, loyaltyRewardsFlightDelay.__typename) && Intrinsics.m123810e(this.loyaltyRewardsFlightDelayFragment, loyaltyRewardsFlightDelay.loyaltyRewardsFlightDelayFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyRewardsFlightDelayFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyRewardsFlightDelay(__typename=" + this.__typename + ", loyaltyRewardsFlightDelayFragment=" + this.loyaltyRewardsFlightDelayFragment + ")";
        }
    }

    public LoyaltyRewardsFlightDelayQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C55229f.f218573a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m164504a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoyaltyRewardsFlightDelayQuery) && Intrinsics.m123810e(this.context, ((LoyaltyRewardsFlightDelayQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b45c30c80c355e5add528c6f5691c84aa2afcb139fac1e2986d07cedeea6a5df";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "loyaltyRewardsFlightDelayQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62464b.f248862a.m194587a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C55231h.f218579a.m171849a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LoyaltyRewardsFlightDelayQuery(context=" + this.context + ")";
    }
}
