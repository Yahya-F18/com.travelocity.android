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
import md0.AuthenticationConfigInput;
import md0.ContextInput;
import md0.ConversationContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79542o1;
import p734xb.C82152li;
import p734xb.C82192ni;
import qa.InterfaceC62145g;
import re.VirtualAgentControlChatbotPopupItemFragment;

/* compiled from: VirtualAgentControlChatbotPopupQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-0'*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lwb/o1;", "Lma/y0;", "Lwb/o1$c;", "Lmd0/km;", "authenticationConfig", "Lmd0/u40;", "context", "Lmd0/x40;", "conversationContext", "<init>", "(Lmd0/km;Lmd0/u40;Lmd0/x40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/km;", "()Lmd0/km;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/x40;", "()Lmd0/x40;", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.o1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class VirtualAgentControlChatbotPopupQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f325275e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AuthenticationConfigInput authenticationConfig;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConversationContextInput conversationContext;

    /* compiled from: VirtualAgentControlChatbotPopupQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/o1$a;", "", "", "__typename", "Lre/sg0;", "virtualAgentControlChatbotPopupItemFragment", "<init>", "(Ljava/lang/String;Lre/sg0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/sg0;", "()Lre/sg0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.o1$a, reason: from toString */
    public static final /* data */ class Child {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlChatbotPopupItemFragment virtualAgentControlChatbotPopupItemFragment;

        public Child(@NotNull String __typename, VirtualAgentControlChatbotPopupItemFragment virtualAgentControlChatbotPopupItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.virtualAgentControlChatbotPopupItemFragment = virtualAgentControlChatbotPopupItemFragment;
        }

        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlChatbotPopupItemFragment getVirtualAgentControlChatbotPopupItemFragment() {
            return this.virtualAgentControlChatbotPopupItemFragment;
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
            if (!(other instanceof Child)) {
                return false;
            }
            Child child = (Child) other;
            return Intrinsics.m123810e(this.__typename, child.__typename) && Intrinsics.m123810e(this.virtualAgentControlChatbotPopupItemFragment, child.virtualAgentControlChatbotPopupItemFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VirtualAgentControlChatbotPopupItemFragment virtualAgentControlChatbotPopupItemFragment = this.virtualAgentControlChatbotPopupItemFragment;
            return iHashCode + (virtualAgentControlChatbotPopupItemFragment == null ? 0 : virtualAgentControlChatbotPopupItemFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Child(__typename=" + this.__typename + ", virtualAgentControlChatbotPopupItemFragment=" + this.virtualAgentControlChatbotPopupItemFragment + ")";
        }
    }

    /* compiled from: VirtualAgentControlChatbotPopupQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/o1$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.o1$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248914a() {
            return "query VirtualAgentControlChatbotPopup($authenticationConfig: AuthenticationConfigInput!, $context: ContextInput!, $conversationContext: ConversationContextInput!) { virtualAgentControlChatbotPopup(authenticationConfig: $authenticationConfig, context: $context, conversationContext: $conversationContext) { children { __typename ...VirtualAgentControlChatbotPopupItemFragment } __typename } }  fragment VirtualAgentControlChatbotPopupItemFragment on VirtualAgentControlChatbotPopupItem { avatar { image { url __typename } text } primaryText { text __typename } secondaryText { text __typename } __typename }";
        }

        public Companion() {
        }
    }

    /* compiled from: VirtualAgentControlChatbotPopupQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/o1$c;", "Lma/y0$a;", "Lwb/o1$d;", "virtualAgentControlChatbotPopup", "<init>", "(Lwb/o1$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/o1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/o1$d;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.o1$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlChatbotPopup virtualAgentControlChatbotPopup;

        public Data(@NotNull VirtualAgentControlChatbotPopup virtualAgentControlChatbotPopup) {
            Intrinsics.checkNotNullParameter(virtualAgentControlChatbotPopup, "virtualAgentControlChatbotPopup");
            this.virtualAgentControlChatbotPopup = virtualAgentControlChatbotPopup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlChatbotPopup getVirtualAgentControlChatbotPopup() {
            return this.virtualAgentControlChatbotPopup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.virtualAgentControlChatbotPopup, ((Data) other).virtualAgentControlChatbotPopup);
        }

        public int hashCode() {
            return this.virtualAgentControlChatbotPopup.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(virtualAgentControlChatbotPopup=" + this.virtualAgentControlChatbotPopup + ")";
        }
    }

    /* compiled from: VirtualAgentControlChatbotPopupQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lwb/o1$d;", "", "", "Lwb/o1$a;", "children", "", "__typename", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.o1$d, reason: from toString */
    public static final /* data */ class VirtualAgentControlChatbotPopup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Child> children;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public VirtualAgentControlChatbotPopup(List<Child> list, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.children = list;
            this.__typename = __typename;
        }

        /* renamed from: a */
        public final List<Child> m248916a() {
            return this.children;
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
            if (!(other instanceof VirtualAgentControlChatbotPopup)) {
                return false;
            }
            VirtualAgentControlChatbotPopup virtualAgentControlChatbotPopup = (VirtualAgentControlChatbotPopup) other;
            return Intrinsics.m123810e(this.children, virtualAgentControlChatbotPopup.children) && Intrinsics.m123810e(this.__typename, virtualAgentControlChatbotPopup.__typename);
        }

        public int hashCode() {
            List<Child> list = this.children;
            return ((list == null ? 0 : list.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "VirtualAgentControlChatbotPopup(children=" + this.children + ", __typename=" + this.__typename + ")";
        }
    }

    public VirtualAgentControlChatbotPopupQuery(@NotNull AuthenticationConfigInput authenticationConfig, @NotNull ContextInput context, @NotNull ConversationContextInput conversationContext) {
        Intrinsics.checkNotNullParameter(authenticationConfig, "authenticationConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationContext, "conversationContext");
        this.authenticationConfig = authenticationConfig;
        this.context = context;
        this.conversationContext = conversationContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AuthenticationConfigInput getAuthenticationConfig() {
        return this.authenticationConfig;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82152li.f339439a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ConversationContextInput getConversationContext() {
        return this.conversationContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248914a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlChatbotPopupQuery)) {
            return false;
        }
        VirtualAgentControlChatbotPopupQuery virtualAgentControlChatbotPopupQuery = (VirtualAgentControlChatbotPopupQuery) other;
        return Intrinsics.m123810e(this.authenticationConfig, virtualAgentControlChatbotPopupQuery.authenticationConfig) && Intrinsics.m123810e(this.context, virtualAgentControlChatbotPopupQuery.context) && Intrinsics.m123810e(this.conversationContext, virtualAgentControlChatbotPopupQuery.conversationContext);
    }

    public int hashCode() {
        return (((this.authenticationConfig.hashCode() * 31) + this.context.hashCode()) * 31) + this.conversationContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d142a1274eff65d4c9466f7ab97dac0a6cb2a193573be9472de6a3605b79a3cd";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "VirtualAgentControlChatbotPopup";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79542o1.f328135a.m250718a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82192ni.f339551a.m259934a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlChatbotPopupQuery(authenticationConfig=" + this.authenticationConfig + ", context=" + this.context + ", conversationContext=" + this.conversationContext + ")";
    }
}
