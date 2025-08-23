package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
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
import p706wj.C79532l0;
import p734xb.C82263r9;
import p734xb.C82340v9;
import qa.InterfaceC62145g;
import re.LoyaltyHeritageBlockingScreenFragment;

/* compiled from: LoyaltyBlockingLaunchScreenQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005&'()#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006*"}, m122960d2 = {"Lwb/l0;", "Lma/y0;", "Lwb/l0$b;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.l0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class LoyaltyBlockingLaunchScreenQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f325124c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: LoyaltyBlockingLaunchScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/l0$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248769a() {
            return "query LoyaltyBlockingLaunchScreenQuery($context: ContextInput!) { loyaltyBlockingLaunchScreens(context: $context) { screen { __typename ... on LoyaltyHeritageBlockingScreen { __typename ...LoyaltyHeritageBlockingScreenFragment } } } }  fragment EGDSMarkFragment on Mark { description id markSize: size url { __typename ... on HttpURI { __typename relativePath value } } __typename }  fragment EGDSGraphicFragment on UIGraphic { __typename ... on Mark { __typename ...EGDSMarkFragment } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment LoyaltyEgdsStandardLinkFragment on EGDSStandardLink { action { __typename ...UILinkActionFragment } disabled size text __typename }  fragment UIPrimaryButtonFragment on UIPrimaryButton { primary accessibility disabled icon { description id size theme title withBackground __typename } analytics { linkName referrerId __typename } __typename }  fragment LoyaltyBlockingScreenButtonFragment on LoyaltyBlockingScreenButton { button { __typename ...UIPrimaryButtonFragment } action { __typename ...UILinkActionFragment } __typename }  fragment LoyaltyHeritageBlockingScreenFragment on LoyaltyHeritageBlockingScreen { brandLogo { __typename ...EGDSGraphicFragment } impressionEvent { __typename ...clientSideImpressionEventAnalytics } title subtitles primaryLink { __typename ...LoyaltyEgdsStandardLinkFragment } primaryButton { __typename ...LoyaltyBlockingScreenButtonFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltyBlockingLaunchScreenQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l0$b;", "Lma/y0$a;", "", "Lwb/l0$c;", "loyaltyBlockingLaunchScreens", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l0$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<LoyaltyBlockingLaunchScreen> loyaltyBlockingLaunchScreens;

        public Data(@NotNull List<LoyaltyBlockingLaunchScreen> loyaltyBlockingLaunchScreens) {
            Intrinsics.checkNotNullParameter(loyaltyBlockingLaunchScreens, "loyaltyBlockingLaunchScreens");
            this.loyaltyBlockingLaunchScreens = loyaltyBlockingLaunchScreens;
        }

        @NotNull
        /* renamed from: a */
        public final List<LoyaltyBlockingLaunchScreen> m248770a() {
            return this.loyaltyBlockingLaunchScreens;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.loyaltyBlockingLaunchScreens, ((Data) other).loyaltyBlockingLaunchScreens);
        }

        public int hashCode() {
            return this.loyaltyBlockingLaunchScreens.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loyaltyBlockingLaunchScreens=" + this.loyaltyBlockingLaunchScreens + ")";
        }
    }

    /* compiled from: LoyaltyBlockingLaunchScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/l0$c;", "", "Lwb/l0$e;", "screen", "<init>", "(Lwb/l0$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/l0$e;", "()Lwb/l0$e;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l0$c, reason: from toString */
    public static final /* data */ class LoyaltyBlockingLaunchScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Screen screen;

        public LoyaltyBlockingLaunchScreen(@NotNull Screen screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            this.screen = screen;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Screen getScreen() {
            return this.screen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoyaltyBlockingLaunchScreen) && Intrinsics.m123810e(this.screen, ((LoyaltyBlockingLaunchScreen) other).screen);
        }

        public int hashCode() {
            return this.screen.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyBlockingLaunchScreen(screen=" + this.screen + ")";
        }
    }

    /* compiled from: LoyaltyBlockingLaunchScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l0$d;", "", "", "__typename", "Lre/h00;", "loyaltyHeritageBlockingScreenFragment", "<init>", "(Ljava/lang/String;Lre/h00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/h00;", "()Lre/h00;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l0$d, reason: from toString */
    public static final /* data */ class OnLoyaltyHeritageBlockingScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment;

        public OnLoyaltyHeritageBlockingScreen(@NotNull String __typename, @NotNull LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyHeritageBlockingScreenFragment, "loyaltyHeritageBlockingScreenFragment");
            this.__typename = __typename;
            this.loyaltyHeritageBlockingScreenFragment = loyaltyHeritageBlockingScreenFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyHeritageBlockingScreenFragment getLoyaltyHeritageBlockingScreenFragment() {
            return this.loyaltyHeritageBlockingScreenFragment;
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
            if (!(other instanceof OnLoyaltyHeritageBlockingScreen)) {
                return false;
            }
            OnLoyaltyHeritageBlockingScreen onLoyaltyHeritageBlockingScreen = (OnLoyaltyHeritageBlockingScreen) other;
            return Intrinsics.m123810e(this.__typename, onLoyaltyHeritageBlockingScreen.__typename) && Intrinsics.m123810e(this.loyaltyHeritageBlockingScreenFragment, onLoyaltyHeritageBlockingScreen.loyaltyHeritageBlockingScreenFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyHeritageBlockingScreenFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLoyaltyHeritageBlockingScreen(__typename=" + this.__typename + ", loyaltyHeritageBlockingScreenFragment=" + this.loyaltyHeritageBlockingScreenFragment + ")";
        }
    }

    /* compiled from: LoyaltyBlockingLaunchScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l0$e;", "", "", "__typename", "Lwb/l0$d;", "onLoyaltyHeritageBlockingScreen", "<init>", "(Ljava/lang/String;Lwb/l0$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/l0$d;", "()Lwb/l0$d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l0$e, reason: from toString */
    public static final /* data */ class Screen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnLoyaltyHeritageBlockingScreen onLoyaltyHeritageBlockingScreen;

        public Screen(@NotNull String __typename, OnLoyaltyHeritageBlockingScreen onLoyaltyHeritageBlockingScreen) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onLoyaltyHeritageBlockingScreen = onLoyaltyHeritageBlockingScreen;
        }

        /* renamed from: a, reason: from getter */
        public final OnLoyaltyHeritageBlockingScreen getOnLoyaltyHeritageBlockingScreen() {
            return this.onLoyaltyHeritageBlockingScreen;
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
            if (!(other instanceof Screen)) {
                return false;
            }
            Screen screen = (Screen) other;
            return Intrinsics.m123810e(this.__typename, screen.__typename) && Intrinsics.m123810e(this.onLoyaltyHeritageBlockingScreen, screen.onLoyaltyHeritageBlockingScreen);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnLoyaltyHeritageBlockingScreen onLoyaltyHeritageBlockingScreen = this.onLoyaltyHeritageBlockingScreen;
            return iHashCode + (onLoyaltyHeritageBlockingScreen == null ? 0 : onLoyaltyHeritageBlockingScreen.hashCode());
        }

        @NotNull
        public String toString() {
            return "Screen(__typename=" + this.__typename + ", onLoyaltyHeritageBlockingScreen=" + this.onLoyaltyHeritageBlockingScreen + ")";
        }
    }

    public LoyaltyBlockingLaunchScreenQuery(@NotNull ContextInput context) {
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
        return C46463b.m146340d(C82263r9.f339742a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248769a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoyaltyBlockingLaunchScreenQuery) && Intrinsics.m123810e(this.context, ((LoyaltyBlockingLaunchScreenQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "43177e697ceecce6838788b05453ba5c2fe8db3f311b388a2e57b1e4d46151b3";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LoyaltyBlockingLaunchScreenQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79532l0.f328066a.m250708a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82340v9.f339947a.m260206a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LoyaltyBlockingLaunchScreenQuery(context=" + this.context + ")";
    }
}
