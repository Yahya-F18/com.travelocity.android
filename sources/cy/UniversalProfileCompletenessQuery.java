package cy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import gy.C31015c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCompletenessModuleContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p193dy.C23670j;
import p193dy.C23672l;
import p222ey.UniversalProfileCompletenessModule;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileCompletenessQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,0*'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lcy/c;", "Lma/y0;", "Lcy/c$c;", "Lmd0/u40;", "context", "Lmd0/iu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "<init>", "(Lmd0/u40;Lmd0/iu4;Lmd0/nt4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/iu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/iu4;", "Lmd0/nt4;", "()Lmd0/nt4;", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cy.c, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileCompletenessQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f72152e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileCompletenessModuleContextInput universalProfileContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileClientInfoInput universalProfileClientInfo;

    /* compiled from: UniversalProfileCompletenessQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcy/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m61341a() {
            return "query UniversalProfileCompletenessQuery($context: ContextInput!, $universalProfileContext: UniversalProfileCompletenessModuleContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput!) { universalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { __typename completenessModule(universalProfileContext: $universalProfileContext) { __typename ...universalProfileCompletenessModule } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment Graphic on UIGraphic { __typename ...icon }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileAccountTakeOverWidget on UniversalProfileAccountTakeOverWidget { __typename ... on UniversalProfileAccountTakeOverCsrfWidget { content } }  fragment universalProfileCompletenessModuleEmailEnableAction on UniversalProfileCompletenessModuleEmailEnableAction { __typename analytics { __typename ...universalProfileAnalyticEvent } accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } }  fragment universalProfileCompletenessModuleEmailDismissAction on UniversalProfileCompletenessModuleEmailDismissAction { __typename analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileCompletenessModulePushDismissAction on UniversalProfileCompletenessModulePushDismissAction { __typename analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileCompletenessModulePushEnableAction on UniversalProfileCompletenessModulePushEnableAction { __typename analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileCompletenessModuleAddMobileDismissAction on UniversalProfileCompletenessModuleAddMobileDismissAction { __typename analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileCompletenessModuleConfirmMobileDismissAction on UniversalProfileCompletenessModuleConfirmMobileDismissAction { __typename analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment universalProfileUpdatePhoneAction on UniversalProfileUpdatePhoneAction { analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment profileCompletenessButton on UniversalProfileButton { action { __typename analytics { __typename ...universalProfileAnalyticEvent } ...universalProfileCompletenessModuleEmailEnableAction ...universalProfileCompletenessModuleEmailDismissAction ...universalProfileCompletenessModulePushDismissAction ...universalProfileCompletenessModulePushEnableAction ...universalProfileCompletenessModuleAddMobileDismissAction ...universalProfileCompletenessModuleConfirmMobileDismissAction ...universalProfileUpdatePhoneAction } button { __typename ...egdsButton } }  fragment universalProfileImpressionAnalyticEvent on UniversalProfileImpressionAnalyticEvent { __typename eventName eventVersion payload }  fragment universalProfileCompletenessModulePrompt on UniversalProfileCompletenessModulePrompt { __typename type title subtitle graphic { __typename ...Graphic } buttons { __typename ...profileCompletenessButton } action { __typename analytics { __typename ...universalProfileImpressionAnalyticEvent } } }  fragment universalProfileCompletenessModule on UniversalProfileCompletenessModule { prompts { __typename ...universalProfileCompletenessModulePrompt } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UniversalProfileCompletenessQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcy/c$b;", "", "", "__typename", "Ley/e2;", "universalProfileCompletenessModule", "<init>", "(Ljava/lang/String;Ley/e2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/e2;", "()Ley/e2;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.c$b, reason: from toString */
    public static final /* data */ class CompletenessModule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileCompletenessModule universalProfileCompletenessModule;

        public CompletenessModule(@NotNull String __typename, UniversalProfileCompletenessModule universalProfileCompletenessModule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileCompletenessModule = universalProfileCompletenessModule;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileCompletenessModule getUniversalProfileCompletenessModule() {
            return this.universalProfileCompletenessModule;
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
            if (!(other instanceof CompletenessModule)) {
                return false;
            }
            CompletenessModule completenessModule = (CompletenessModule) other;
            return Intrinsics.m123810e(this.__typename, completenessModule.__typename) && Intrinsics.m123810e(this.universalProfileCompletenessModule, completenessModule.universalProfileCompletenessModule);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileCompletenessModule universalProfileCompletenessModule = this.universalProfileCompletenessModule;
            return iHashCode + (universalProfileCompletenessModule == null ? 0 : universalProfileCompletenessModule.hashCode());
        }

        @NotNull
        public String toString() {
            return "CompletenessModule(__typename=" + this.__typename + ", universalProfileCompletenessModule=" + this.universalProfileCompletenessModule + ")";
        }
    }

    /* compiled from: UniversalProfileCompletenessQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcy/c$c;", "Lma/y0$a;", "Lcy/c$d;", "universalProfile", "<init>", "(Lcy/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcy/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcy/c$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.c$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfile universalProfile;

        public Data(@NotNull UniversalProfile universalProfile) {
            Intrinsics.checkNotNullParameter(universalProfile, "universalProfile");
            this.universalProfile = universalProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfile getUniversalProfile() {
            return this.universalProfile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.universalProfile, ((Data) other).universalProfile);
        }

        public int hashCode() {
            return this.universalProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(universalProfile=" + this.universalProfile + ")";
        }
    }

    /* compiled from: UniversalProfileCompletenessQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcy/c$d;", "", "", "__typename", "Lcy/c$b;", "completenessModule", "<init>", "(Ljava/lang/String;Lcy/c$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcy/c$b;", "()Lcy/c$b;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.c$d, reason: from toString */
    public static final /* data */ class UniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CompletenessModule completenessModule;

        public UniversalProfile(@NotNull String __typename, CompletenessModule completenessModule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.completenessModule = completenessModule;
        }

        /* renamed from: a, reason: from getter */
        public final CompletenessModule getCompletenessModule() {
            return this.completenessModule;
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
            if (!(other instanceof UniversalProfile)) {
                return false;
            }
            UniversalProfile universalProfile = (UniversalProfile) other;
            return Intrinsics.m123810e(this.__typename, universalProfile.__typename) && Intrinsics.m123810e(this.completenessModule, universalProfile.completenessModule);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CompletenessModule completenessModule = this.completenessModule;
            return iHashCode + (completenessModule == null ? 0 : completenessModule.hashCode());
        }

        @NotNull
        public String toString() {
            return "UniversalProfile(__typename=" + this.__typename + ", completenessModule=" + this.completenessModule + ")";
        }
    }

    public UniversalProfileCompletenessQuery(@NotNull ContextInput context, @NotNull UniversalProfileCompletenessModuleContextInput universalProfileContext, @NotNull UniversalProfileClientInfoInput universalProfileClientInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(universalProfileClientInfo, "universalProfileClientInfo");
        this.context = context;
        this.universalProfileContext = universalProfileContext;
        this.universalProfileClientInfo = universalProfileClientInfo;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C23670j.f82898a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileClientInfoInput getUniversalProfileClientInfo() {
        return this.universalProfileClientInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UniversalProfileCompletenessModuleContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m61341a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCompletenessQuery)) {
            return false;
        }
        UniversalProfileCompletenessQuery universalProfileCompletenessQuery = (UniversalProfileCompletenessQuery) other;
        return Intrinsics.m123810e(this.context, universalProfileCompletenessQuery.context) && Intrinsics.m123810e(this.universalProfileContext, universalProfileCompletenessQuery.universalProfileContext) && Intrinsics.m123810e(this.universalProfileClientInfo, universalProfileCompletenessQuery.universalProfileClientInfo);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.universalProfileContext.hashCode()) * 31) + this.universalProfileClientInfo.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "329ffe9c89c7b65e9f9bc9623c39b0a8a52882a74e199ba7ac360050cfc06b91";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "UniversalProfileCompletenessQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C31015c.f116073a.m92507a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C23672l.f82904a.m69610a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCompletenessQuery(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ")";
    }
}
